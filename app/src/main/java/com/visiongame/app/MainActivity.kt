package com.visiongame.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

data class Question(val category: String, val question: String, val choices: List<String>,
                    val correct: Int, val explanation: String = "")

private val bank = listOf(
    Question("الاقتصاد","ما المقصود بالتضخم؟", listOf("ارتفاع المستوى العام للأسعار","انخفاض عدد السكان","زيادة قيمة العملة","زيادة الصادرات فقط"),0),
    Question("الاقتصاد","ما وظيفة البنك المركزي الأساسية؟", listOf("إدارة السياسة النقدية","بيع المنتجات الغذائية","إدارة المدارس","تحديد أسعار كل السلع مباشرة"),0),
    Question("الطب والصحة","ما العضو الذي يضخ الدم إلى أنحاء الجسم؟", listOf("القلب","الرئة","الكبد","المعدة"),0),
    Question("الطب والصحة","ما الفيتامين الذي يساعد الجسم على امتصاص الكالسيوم؟", listOf("فيتامين D","فيتامين C","فيتامين B12","فيتامين K"),0),
    Question("الذكاء الاصطناعي","ماذا يعني اختصار AI؟", listOf("الذكاء الاصطناعي","الإنترنت الآمن","التحليل الداخلي","التفاعل الآلي"),0),
    Question("الذكاء الاصطناعي","ما المقصود بتعلّم الآلة؟", listOf("تعلم الأنظمة من البيانات","إصلاح الأجهزة يدوياً","ترجمة كل اللغات تلقائياً","زيادة سرعة الإنترنت"),0),
    Question("التاريخ","أين نشأت الحضارة المصرية القديمة؟", listOf("على ضفاف نهر النيل","في جبال الألب","في شبه الجزيرة الإيبيرية","على نهر الأمازون"),0),
    Question("التاريخ","ما اسم الكتابة القديمة المستخدمة في مصر؟", listOf("الهيروغليفية","المسمارية","اللاتينية","السنسكريتية"),0),
    Question("الجغرافيا","ما أكبر قارة من حيث المساحة؟", listOf("آسيا","أوروبا","أفريقيا","أستراليا"),0),
    Question("الجغرافيا","ما المحيط الأكبر مساحة؟", listOf("المحيط الهادئ","الأطلسي","الهندي","المتجمد الشمالي"),0),
    Question("الثقافة الإسلامية","كم عدد أركان الإسلام؟", listOf("خمسة","ثلاثة","أربعة","ستة"),0),
    Question("الثقافة الإسلامية","ما اسم الشهر الذي يصوم فيه المسلمون؟", listOf("رمضان","شوال","محرم","رجب"),0),
    Question("العلوم والتكنولوجيا","ما الغاز الذي تمتصه النباتات في عملية البناء الضوئي؟", listOf("ثاني أكسيد الكربون","الأكسجين","النيتروجين","الهيدروجين"),0),
    Question("العلوم والتكنولوجيا","ما وحدة قياس شدة التيار الكهربائي؟", listOf("الأمبير","الفولت","الواط","الأوم"),0),
    Question("الأدب والفلسفة","من مؤلف رواية «البؤساء»؟", listOf("فيكتور هوغو","نجيب محفوظ","تولستوي","شكسبير"),0),
    Question("الأدب والفلسفة","ما المقصود بالاستعارة في البلاغة؟", listOf("تشبيه حُذف أحد طرفيه","تكرار الحروف","سرد الأحداث زمنياً","تطابق نهايات الأبيات"),0),
    Question("اللغات والترجمة","ما ترجمة كلمة Apple إلى العربية؟", listOf("تفاحة","برتقالة","موزة","عنب"),0),
    Question("اللغات والترجمة","ما معنى كلمة Book باللغة الإنجليزية؟", listOf("كتاب","قلم","مدرسة","نافذة"),0),
    Question("الرياضة","كم عدد لاعبي فريق كرة القدم داخل الملعب؟", listOf("11","9","10","12"),0),
    Question("الرياضة","كل كم سنة تُقام الألعاب الأولمبية الصيفية عادةً؟", listOf("أربع سنوات","سنتان","ثلاث سنوات","خمس سنوات"),0)

    Question("الاقتصاد","ما المقصود بالناتج المحلي الإجمالي؟", listOf("قيمة السلع والخدمات النهائية المنتجة داخل الدولة","إجمالي الضرائب فقط","قيمة الواردات فقط","عدد الشركات في الدولة"),0),
    Question("الاقتصاد","ما معنى الميزانية؟", listOf("خطة للإيرادات والنفقات","قائمة بأسماء الموظفين","سعر العملة الأجنبية","حجم الصادرات فقط"),0),
    Question("الاقتصاد","ما المقصود بالادخار؟", listOf("الاحتفاظ بجزء من الدخل للمستقبل","إنفاق الدخل كله","الاقتراض لشراء الكماليات","رفع الأسعار"),0),
    Question("الاقتصاد","ماذا تعني كلمة التصدير؟", listOf("بيع السلع والخدمات إلى الخارج","شراء السلع من الخارج","تخزين السلع محلياً","إعادة تدوير المنتجات"),0),
    Question("الاقتصاد","ما وظيفة الضرائب غالباً؟", listOf("تمويل الخدمات والمرافق العامة","إلغاء العملة","منع التجارة","تحديد الطقس"),0),
    Question("الاقتصاد","ما المقصود بالعرض في السوق؟", listOf("كمية السلع التي يرغب المنتجون في بيعها","عدد المشترين فقط","مقدار الضرائب","قيمة العملة"),0),
    Question("الاقتصاد","ما المقصود بالطلب؟", listOf("رغبة وقدرة المستهلكين على الشراء","كمية السلع المخزنة فقط","عدد المصانع","قيمة الصادرات"),0),
    Question("الاقتصاد","ما العملة الرسمية للجزائر؟", listOf("الدينار الجزائري","الدرهم","الريال","اليورو"),0),
    Question("الطب والصحة","ما العضو المسؤول أساساً عن تنقية الدم من الفضلات؟", listOf("الكليتان","المعدة","الرئتان","الطحال"),0),
    Question("الطب والصحة","ما المعدل الطبيعي التقريبي لدرجة حرارة الجسم؟", listOf("37 درجة مئوية","32 درجة مئوية","40 درجة مئوية","25 درجة مئوية"),0),
    Question("الطب والصحة","أي جهاز يساعد الجسم على التنفس؟", listOf("الجهاز التنفسي","الجهاز الهضمي","الجهاز العصبي","الجهاز الهيكلي"),0),
    Question("الطب والصحة","ما العنصر الغذائي الذي يعد مصدراً رئيسياً للطاقة؟", listOf("الكربوهيدرات","الماء","الأملاح فقط","الألياف فقط"),0),
    Question("الطب والصحة","ما فائدة غسل اليدين بالماء والصابون؟", listOf("تقليل انتقال الجراثيم","زيادة العطش","رفع حرارة الجسم","تقوية النظر مباشرة"),0),
    Question("الطب والصحة","ما الجزء الذي يحمي الدماغ؟", listOf("الجمجمة","القفص الصدري","الحوض","العمود الفقري"),0),
    Question("الطب والصحة","ما اسم خلايا الدم التي تساعد على مقاومة العدوى؟", listOf("خلايا الدم البيضاء","خلايا الدم الحمراء","الصفائح فقط","الخلايا الدهنية"),0),
    Question("الطب والصحة","أي عادة تدعم صحة الأسنان؟", listOf("تنظيفها بانتظام","الإكثار من المشروبات السكرية","إهمال زيارة طبيب الأسنان","استخدام الأسنان لفتح الأشياء"),0),
    Question("الذكاء الاصطناعي","ما المقصود بالخوارزمية؟", listOf("خطوات مرتبة لحل مشكلة","نوع من البطاريات","لغة بشرية قديمة","جهاز تخزين"),0),
    Question("الذكاء الاصطناعي","ما البيانات التي تُستخدم لتدريب نموذج تعلم الآلة؟", listOf("أمثلة ومعلومات يتعلم منها","كابلات الكهرباء","شاشات العرض فقط","أسماء المستخدمين فقط"),0),
    Question("الذكاء الاصطناعي","ما المقصود بالتعرّف على الصور؟", list.of("تحليل الصور لتحديد محتواها","ضغط الملفات الصوتية","زيادة سطوع الشاشة","ترجمة النصوص الورقية"),0),
    Question("الذكاء الاصطناعي","أي مما يلي مثال على مساعد ذكي؟", listOf("نظام يجيب عن الأسئلة باللغة الطبيعية","مصباح عادي","مفتاح كهربائي","ساعة رملية"),0),
    Question("الذكاء الاصطناعي","ما المقصود بالروبوت؟", listOf("آلة تنفذ مهاماً وفق تعليمات أو برمجة","نوع من النباتات","ملف نصي","شبكة طرق"),0),
    Question("الذكاء الاصطناعي","لماذا نختبر نماذج الذكاء الاصطناعي؟", listOf("لقياس الدقة واكتشاف الأخطاء والتحيز","لزيادة حجم الشاشة","لتغيير لون الجهاز","لإلغاء الحاجة إلى البيانات"),0),
    Question("الذكاء الاصطناعي","ما المقصود بالتعرّف على الكلام؟", listOf("تحويل الصوت إلى نص أو أوامر مفهومة","تحويل الصور إلى خرائط","قياس سرعة الإنترنت","تشفير الشاشة"),0),
    Question("الذكاء الاصطناعي","ما فائدة حماية البيانات الشخصية؟", listOf("تقليل إساءة استخدامها والحفاظ على الخصوصية","زيادة الإعلانات فقط","إبطاء الأجهزة","حذف جميع التطبيقات"),0),
    Question("التاريخ","في أي عام بدأت الحرب العالمية الثانية؟", listOf("1939","1914","1945","1905"),0),
    Question("التاريخ","من القائد الذي ارتبط بتوحيد أجزاء واسعة من شبه الجزيرة العربية في القرن السابع؟", listOf("النبي محمد صلى الله عليه وسلم","الإسكندر الأكبر","يوليوس قيصر","نابليون"),0),
    Question("التاريخ","ما الحضارة التي اشتهرت بمدينة بابل؟", listOf("الحضارة البابلية","الحضارة الماياوية","الحضارة الإغريقية","الحضارة الفينيقية"),0),
    Question("التاريخ","أين تقع مدينة قرطاج الأثرية؟", listOf("تونس","مصر","العراق","اليونان"),0),
    Question("التاريخ","ما اسم الطريق التجاري القديم الذي ربط الصين بمناطق غرب آسيا وأوروبا؟", listOf("طريق الحرير","طريق التوابل البحري فقط","طريق الذهب","طريق الفضة"),0),
    Question("التاريخ","من اشتهر باختراع الطباعة بالحروف المتحركة في أوروبا؟", list.of("يوهان غوتنبرغ","غاليليو","أرسطو","ابن بطوطة"),0),
    Question("التاريخ","ما المدينة التي كانت عاصمة الدولة العباسية في أوجها؟", listOf("بغداد","القاهرة","دمشق","قرطبة"),0),
    Question("التاريخ","ما اسم الرحالة المغربي الشهير الذي جاب مناطق واسعة من العالم؟", listOf("ابن بطوطة","ابن خلدون","الإدريسي","الخوارزمي"),0),
    Question("الجغرافيا","ما عاصمة الجزائر؟", listOf("الجزائر","وهران","قسنطينة","عنابة"),0),
    Question("الجغرافيا","ما أطول نهر في أفريقيا؟", listOf("نهر النيل","نهر الكونغو","نهر النيجر","نهر السنغال"),0),
    Question("الجغرافيا","في أي قارة تقع البرازيل؟", list.of("أمريكا الجنوبية","أفريقيا","آسيا","أوروبا"),0),
    Question("الجغرافيا","ما أكبر صحراء حارة في العالم؟", list.of("الصحراء الكبرى","صحراء غوبي","صحراء أتاكاما","صحراء كالاهاري"),0),
    Question("الجغرافيا","ما المضيق الذي يفصل بين المغرب وإسبانيا؟", list.of("مضيق جبل طارق","مضيق هرمز","مضيق باب المندب","مضيق ملقا"),0),
    Question("الجغرافيا","ما عاصمة اليابان؟", list.of("طوكيو","كيوتو","أوساكا","ناغويا"),0),
    Question("الجغرافيا","أي دولة تُعرف بأرض الشمس المشرقة؟", list.of("اليابان","النرويج","كندا","المكسيك"),0),
    Question("الجغرافيا","ما السلسلة الجبلية التي تفصل أجزاء من أوروبا عن آسيا؟", list.of("جبال الأورال","جبال الأنديز","جبال الأطلس","جبال الألب الجنوبية"),0),
    Question("الثقافة الإسلامية","ما اسم الكتاب المقدس عند المسلمين؟", list.of("القرآن الكريم","الإنجيل","التوراة","الزبور"),0),
    Question("الثقافة الإسلامية","ما قبلة المسلمين في الصلاة؟", list.of("الكعبة المشرفة","المسجد الأقصى","المسجد النبوي","جبل عرفات"),0),
    Question("الثقافة الإسلامية","في أي مدينة يوجد المسجد النبوي؟", list.of("المدينة المنورة","مكة المكرمة","القدس","الطائف"),0),
    Question("الثقافة الإسلامية","ما اسم الهجرة التي تؤرخ بها السنة الهجرية؟", list.of("هجرة النبي إلى المدينة","رحلة الإسراء والمعراج","فتح مكة","غزوة بدر"),0),
    Question("الثقافة الإسلامية","كم عدد الصلوات المفروضة في اليوم والليلة؟", list.of("خمس صلوات","ثلاث صلوات","أربع صلوات","ست صلوات"),0),
    Question("الثقافة الإسلامية","ما اسم العيد الذي يأتي بعد شهر رمضان؟", list.of("عيد الفطر","عيد الأضحى","رأس السنة الهجرية","المولد النبوي"),0),
    Question("الثقافة الإسلامية","ما السورة التي تُفتتح بها المصاحف؟", list.of("الفاتحة","البقرة","الإخلاص","الناس"),0),
    Question("الثقافة الإسلامية","ما اسم الشهر الذي يؤدي فيه المسلمون فريضة الحج؟", list.of("ذو الحجة","رمضان","محرم","صفر"),0),
    Question("العلوم والتكنولوجيا","ما الكوكب المعروف بالكوكب الأحمر؟", list.of("المريخ","الزهرة","المشتري","عطارد"),0),
    Question("العلوم والتكنولوجيا","ما أقرب نجم إلى الأرض؟", list.of("الشمس","الشعرى اليمانية","النجم القطبي","منكب الجوزاء"),0),
    Question("العلوم والتكنولوجيا","ما الرمز الكيميائي للماء؟", list.of("H2O","CO2","O2","NaCl"),0),
    Question("العلوم والتكنولوجيا","ما القوة التي تجذب الأجسام نحو الأرض؟", list.of("الجاذبية","المغناطيسية فقط","الاحتكاك","الطفو"),0),
    Question("العلوم والتكنولوجيا","ما الجزء المسؤول عن التحكم في أنشطة الخلية؟", list.of("النواة","الغشاء فقط","الجدار الخلوي","الفجوة"),0),
    Question("العلوم والتكنولوجيا","ما وحدة قياس الطاقة في النظام الدولي؟", list.of("الجول","المتر","الثانية","الكيلوغرام"),0),
    Question("العلوم والتكنولوجيا","ما المعدن السائل في درجة حرارة الغرفة؟", list.of("الزئبق","الحديد","النحاس","الألومنيوم"),0),
    Question("العلوم والتكنولوجيا","ما اسم العملية التي يتحول فيها الماء السائل إلى بخار؟", list.of("التبخر","التجمد","التكاثف","الترسيب"),0),
    Question("الأدب والفلسفة","من مؤلف رواية «مئة عام من العزلة»؟", list.of("غابرييل غارسيا ماركيز","فيكتور هوغو","طه حسين","إرنست همنغواي"),0),
    Question("الأدب والفلسفة","من الشاعر الملقب بأمير الشعراء؟", list.of("أحمد شوقي","المتنبي","أبو تمام","إيليا أبو ماضي"),0),
    Question("الأدب والفلسفة","من مؤلف كتاب «المقدمة»؟", list.of("ابن خلدون","الجاحظ","ابن سينا","الفارابي"),0),
    Question("الأدب والفلسفة","ما نوع النص الذي يعرض أحداثاً وشخصيات؟", list.of("النص السردي","النص الإرشادي","النص الإحصائي","النص الجدولي"),0),
    Question("الأدب والفلسفة","ما المقصود بالقافية في الشعر؟", list.of("الأصوات المتكررة في أواخر الأبيات","بداية القصيدة","عدد الشخصيات","عنوان الديوان"),0),
    Question("الأدب والفلسفة","من كتب مسرحية «هاملت»؟", list.of("ويليام شكسبير","تشارلز ديكنز","دانتي","سرفانتس"),0),
    Question("الأدب والفلسفة","ما المقصود بالحوار في العمل الأدبي؟", list.of("تبادل الكلام بين الشخصيات","وصف المكان فقط","قائمة المصادر","عنوان الفصل"),0),
    Question("الأدب والفلسفة","أي فن أدبي يعتمد غالباً على الوزن والقافية؟", list.of("الشعر","المقال العلمي","التقرير","السيرة الذاتية فقط"),0),
    Question("اللغات والترجمة","ما جمع كلمة «كتاب»؟", list.of("كتب","كاتبون","مكتبات فقط","كتابة"),0),
    Question("اللغات والترجمة","ما ضد كلمة «سريع»؟", list.of("بطيء","قريب","قوي","واسع"),0),
    Question("اللغات والترجمة","ما اللغة الرسمية في البرازيل؟", list.of("البرتغالية","الإسبانية","الفرنسية","الإنجليزية"),0),
    Question("اللغات والترجمة","ماذا تعني كلمة باللغة الإنجليزية: Water؟", list.of("ماء","نار","هواء","تراب"),0),
    Question("اللغات والترجمة","ما علامة الترقيم التي توضع في نهاية السؤال؟", list.of("علامة الاستفهام","الفاصلة","النقطة","الفاصلة المنقوطة"),0),
    Question("اللغات والترجمة","ما اللغة التي كُتبت بها الإلياذة أصلاً؟", list.of("اليونانية القديمة","اللاتينية","العربية","الفارسية"),0),
    Question("اللغات والترجمة","ما معنى كلمة Bonjour بالفرنسية؟", list.of("مرحباً أو صباح الخير","إلى اللقاء","شكراً","من فضلك"),0),
    Question("اللغات والترجمة","ما نوع كلمة «يكتب»؟", list.of("فعل مضارع","اسم","حرف جر","فعل ماضٍ"),0),
    Question("الرياضة","كم شوطاً في مباراة كرة القدم؟", list.of("شوطان","ثلاثة أشواط","أربعة أشواط","خمسة أشواط"),0),
    Question("الرياضة","ما الرياضة التي تُستخدم فيها المضارب والريشة؟", list.of("الريشة الطائرة","كرة اليد","السباحة","المصارعة"),0),
    Question("الرياضة","كم عدد الحلقات في شعار الألعاب الأولمبية؟", list.of("خمس حلقات","أربع حلقات","ست حلقات","سبع حلقات"),0),
    Question("الرياضة","ما الدولة التي نشأت فيها رياضة الجودو؟", list.of("اليابان","البرازيل","إيطاليا","كندا"),0),
    Question("الرياضة","ما اسم البطولة العالمية الأهم للمنتخبات في كرة القدم؟", list.of("كأس العالم","دوري الأبطال","كأس القارات للأندية","كأس السوبر المحلي"),0),
    Question("الرياضة","كم لاعباً من كل فريق يشارك في ملعب كرة السلة؟", list.of("خمسة","ستة","سبعة","أحد عشر"),0),
    Question("الرياضة","ما الرياضة التي يُستخدم فيها مصطلح «ضربة إرسال»؟", list.of("التنس","رفع الأثقال","الملاكمة","الجمباز"),0),
    Question("الرياضة","ما لون البطاقة التي تعني الطرد في كرة القدم؟", list.of("الحمراء","الصفراء","الخضراء","الزرقاء"),0)

)

private val categories = listOf("الاقتصاد","الطب والصحة","الذكاء الاصطناعي","التاريخ","الجغرافيا",
    "الثقافة الإسلامية","العلوم والتكنولوجيا","الأدب والفلسفة","اللغات والترجمة","الرياضة")

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { VisionApp() }
    }
}

@Composable
fun VisionApp() {
    val context = LocalContext.current
    val prefs = remember { context.getSharedPreferences("vision_game_stats", android.content.Context.MODE_PRIVATE) }
    var bestScore by remember { mutableIntStateOf(prefs.getInt("best_score", 0)) }
    var gamesPlayed by remember { mutableIntStateOf(prefs.getInt("games_played", 0)) }
    var screen by remember { mutableStateOf("home") }
    var mode by remember { mutableStateOf("فردي") }
    var category by remember { mutableStateOf(categories.first()) }
    var current by remember { mutableIntStateOf(0) }
    var score1 by remember { mutableIntStateOf(0) }
    var score2 by remember { mutableIntStateOf(0) }
    var player by remember { mutableIntStateOf(1) }
    var selected by remember { mutableIntStateOf(-1) }
    var answered by remember { mutableStateOf(false) }
    var round by remember { mutableIntStateOf(0) }

    val questions = remember(category) {
        bank.filter { it.category == category }.shuffled().map { item ->
            val options = item.choices.mapIndexed { index, choice -> choice to (index == item.correct) }.shuffled()
            item.copy(choices = options.map { it.first }, correct = options.indexOfFirst { it.second })
        }
    }
    val q = questions.getOrNull(current)

    MaterialTheme(colorScheme = darkColorScheme(
        primary = Color(0xFF64D8CB), secondary = Color(0xFFFFC857),
        background = Color(0xFF101827), surface = Color(0xFF1B2638),
        onBackground = Color.White, onSurface = Color.White
    )) {
        Surface(Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
            CompositionLocalProvider(androidx.compose.ui.platform.LocalLayoutDirection provides androidx.compose.ui.unit.LayoutDirection.Rtl) {
                when(screen) {
                    "stats" -> Column(Modifier.fillMaxSize().padding(22.dp), horizontalAlignment=Alignment.CenterHorizontally,
                        verticalArrangement=Arrangement.Center) {
                        Text("إحصائياتي", fontSize=28.sp, fontWeight=FontWeight.Bold)
                        Spacer(Modifier.height(22.dp))
                        Card(colors=CardDefaults.cardColors(containerColor=MaterialTheme.colorScheme.surface)) {
                            Column(Modifier.fillMaxWidth().padding(22.dp), horizontalAlignment=Alignment.CenterHorizontally) {
                                Text("أفضل نتيجة", color=Color.LightGray)
                                Text("$bestScore نقطة", fontSize=34.sp, color=MaterialTheme.colorScheme.primary, fontWeight=FontWeight.Black)
                                Spacer(Modifier.height(18.dp))
                                Text("الجولات المكتملة: $gamesPlayed", fontSize=19.sp)
                            }
                        }
                        Spacer(Modifier.height(20.dp))
                        BigButton("العودة للرئيسية") { screen="home" }
                    }
                    "home" -> Column(Modifier.fillMaxSize().verticalScroll(rememberScrollState()).padding(22.dp),
                        horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.Center) {
                        Text("VISION", fontSize = 42.sp, fontWeight = FontWeight.Black, color = MaterialTheme.colorScheme.primary)
                        Text("GAME", fontSize = 18.sp, letterSpacing = 8.sp, color = Color.LightGray)
                        Spacer(Modifier.height(12.dp))
                        Text("تحدّى معرفتك واكتشف عالماً من المعلومات", textAlign = TextAlign.Center)
                        Spacer(Modifier.height(28.dp))
                        BigButton("ابدأ اللعب") { screen = "mode" }
                        Spacer(Modifier.height(10.dp))
                        BigButton("إحصائياتي وأفضل نتيجة") { screen = "stats" }
                        Spacer(Modifier.height(12.dp))
                        Text("10 مجالات ثقافية • أسئلة متعددة الخيارات • نظام نقاط", color = Color.LightGray, textAlign = TextAlign.Center)
                    }
                    "mode" -> Column(Modifier.fillMaxSize().padding(22.dp), horizontalAlignment = Alignment.CenterHorizontally,
                        verticalArrangement = Arrangement.Center) {
                        Text("اختر طريقة اللعب", fontSize = 26.sp, fontWeight = FontWeight.Bold)
                        Spacer(Modifier.height(20.dp))
                        BigButton("لعب فردي") { mode="فردي"; screen="categories" }
                        Spacer(Modifier.height(12.dp))
                        BigButton("تحدّي محلي بين لاعبين") { mode="تحدّي محلي"; screen="categories" }
                        Spacer(Modifier.height(18.dp))
                        Text("التحدّي المحلي: يتناوب لاعبان على الإجابة على الجهاز نفسه.", color=Color.LightGray, textAlign=TextAlign.Center)
                    }
                    "categories" -> Column(Modifier.fillMaxSize().padding(18.dp)) {
                        Text("اختر المجال", fontSize=26.sp, fontWeight=FontWeight.Bold)
                        Text("طريقة اللعب: $mode", color=Color.LightGray)
                        Spacer(Modifier.height(12.dp))
                        Column(Modifier.weight(1f).verticalScroll(rememberScrollState())) {
                            categories.forEach { c ->
                                Card(Modifier.fillMaxWidth().padding(vertical=5.dp).clickable {
                                    category=c; current=0; score1=0; score2=0; player=1; round=0
                                    selected=-1; answered=false; screen="quiz"
                                }, colors=CardDefaults.cardColors(containerColor=MaterialTheme.colorScheme.surface)) {
                                    Row(Modifier.fillMaxWidth().padding(17.dp), verticalAlignment=Alignment.CenterVertically) {
                                        Text(c, fontSize=18.sp, fontWeight=FontWeight.SemiBold)
                                        Spacer(Modifier.weight(1f))
                                        Text("ابدأ ←", color=MaterialTheme.colorScheme.primary)
                                    }
                                }
                            }
                        }
                    }
                    "quiz" -> {
                        if (q == null) {
                            Column(Modifier.fillMaxSize().padding(24.dp), horizontalAlignment=Alignment.CenterHorizontally,
                                verticalArrangement=Arrangement.Center) {
                                Text("انتهت أسئلة هذا المجال في النسخة التجريبية", fontSize=23.sp, fontWeight=FontWeight.Bold, textAlign=TextAlign.Center)
                                Spacer(Modifier.height(16.dp))
                                Text(if(mode=="فردي") "نتيجتك: $score1 نقطة" else "النتيجة: اللاعب الأول $score1  •  اللاعب الثاني $score2", textAlign=TextAlign.Center)
                                Spacer(Modifier.height(20.dp))
                                BigButton("إعادة اللعب في المجال نفسه") { current=0; score1=0; score2=0; player=1; selected=-1; answered=false; screen="quiz" }
                                Spacer(Modifier.height(10.dp))
                                BigButton("العودة إلى المجالات") { screen="categories" }
                                Spacer(Modifier.height(8.dp))
                                BigButton("الرئيسية") { screen="home" }
                            }
                        } else Column(Modifier.fillMaxSize().padding(18.dp)) {
                            Row(verticalAlignment=Alignment.CenterVertically) {
                                Text(category, fontWeight=FontWeight.Bold, fontSize=20.sp)
                                Spacer(Modifier.weight(1f))
                                Text(if(mode=="فردي") "النقاط: $score1" else "اللاعب $player • $score1 : $score2",
                                    color=MaterialTheme.colorScheme.primary, fontWeight=FontWeight.Bold)
                            }
                            Spacer(Modifier.height(8.dp))
                            LinearProgressIndicator(progress={ (current+1).toFloat()/questions.size.coerceAtLeast(1) }, modifier=Modifier.fillMaxWidth())
                            Text("السؤال ${current+1} من ${questions.size}", color=Color.LightGray)
                            Spacer(Modifier.height(22.dp))
                            Card(colors=CardDefaults.cardColors(containerColor=MaterialTheme.colorScheme.surface)) {
                                Text(q.question, Modifier.fillMaxWidth().padding(20.dp), fontSize=22.sp, fontWeight=FontWeight.Bold)
                            }
                            Spacer(Modifier.height(18.dp))
                            q.choices.forEachIndexed { i, choice ->
                                val bg = when {
                                    answered && i==q.correct -> Color(0xFF176B52)
                                    answered && i==selected && i!=q.correct -> Color(0xFF813D48)
                                    else -> MaterialTheme.colorScheme.surface
                                }
                                Card(Modifier.fillMaxWidth().padding(vertical=5.dp).clickable(enabled=!answered) {
                                    selected=i; answered=true
                                    if(i==q.correct) {
                                        if(player==1) score1+=10 else score2+=10
                                        val total = if(player==1) score1 else score2
                                        if(total > bestScore) { bestScore=total; prefs.edit().putInt("best_score", total).apply() }
                                    }
                                }, colors=CardDefaults.cardColors(containerColor=bg)) {
                                    Text("${'أ'+i}. $choice", Modifier.fillMaxWidth().padding(16.dp), fontSize=17.sp)
                                }
                            }
                            if(answered) {
                                Spacer(Modifier.height(10.dp))
                                Text(if(selected==q.correct) "إجابة صحيحة! +10 نقاط" else "إجابة غير صحيحة. الإجابة الصحيحة: ${q.choices[q.correct]}",
                                    color=if(selected==q.correct) MaterialTheme.colorScheme.primary else Color(0xFFFFB4AB),
                                    fontWeight=FontWeight.Bold)
                                Spacer(Modifier.weight(1f))
                                BigButton(if(current==questions.lastIndex) "إنهاء الجولة" else "السؤال التالي") {
                                    if(current==questions.lastIndex) {
                                        gamesPlayed += 1
                                        prefs.edit().putInt("games_played", gamesPlayed).apply()
                                    }
                                    current++
                                    if(mode=="تحدّي محلي") player=if(player==1) 2 else 1
                                    selected=-1; answered=false
                                }
                            } else {
                                Spacer(Modifier.weight(1f))
                                Text("اختر إجابة واحدة من الخيارات الأربعة", color=Color.LightGray, textAlign=TextAlign.Center,
                                    modifier=Modifier.fillMaxWidth())
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
fun BigButton(label: String, onClick: () -> Unit) {
    Button(onClick=onClick, modifier=Modifier.fillMaxWidth().height(54.dp),
        shape=RoundedCornerShape(14.dp)) { Text(label, fontSize=17.sp, fontWeight=FontWeight.Bold) }
}
