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
