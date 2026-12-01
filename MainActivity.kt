package dz.herfati.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.view.View
import android.widget.*

class MainActivity : Activity() {
    private val green = Color.rgb(8, 127, 91)
    private val dark = Color.rgb(20, 45, 39)
    private val jobs = listOf(
        Job("إصلاح تسرب ماء", "العطاف", "30 نقطة"),
        Job("تركيب سخان ماء", "عين الدفلى", "50 نقطة"),
        Job("إصلاح شوديار", "العطاف", "100 نقطة"),
        Job("تركيب مكيف", "العطاف", "150 نقطة")
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        showHome()
    }

    private fun base(): LinearLayout = LinearLayout(this).apply {
        orientation = LinearLayout.VERTICAL
        setPadding(28, 24, 28, 24)
        setBackgroundColor(Color.rgb(248, 250, 249))
    }

    private fun title(text: String): TextView = TextView(this).apply {
        this.text = text; textSize = 26f; setTextColor(dark); gravity = Gravity.CENTER
        setPadding(0, 18, 0, 18)
    }

    private fun button(text: String, action: () -> Unit): Button = Button(this).apply {
        this.text = text; setTextColor(Color.WHITE); setBackgroundColor(green)
        setOnClickListener { action() }
    }

    private fun showHome() {
        val root = base()
        root.addView(title("حرفتي DZ"))
        val intro = TextView(this).apply {
            text = "منصة تربط الزبائن بالحرفيين في الجزائر\n\nالنسخة الأولية — واجهة تجريبية"
            textSize = 18f; gravity = Gravity.CENTER; setTextColor(dark)
            setPadding(0, 10, 0, 30)
        }
        root.addView(intro)
        root.addView(button("أنا زبون — طلب خدمة") { showCustomer() })
        root.addView(button("أنا حرفي — عروض العمل") { showTradesperson() })
        root.addView(button("شراء نقاط عبر CCP / بريدي موب") { showPayment() })
        setContentView(root)
    }

    private fun showCustomer() {
        val root = base(); root.addView(title("طلب خدمة"))
        val service = EditText(this).apply { hint = "نوع الخدمة (سباكة، تدفئة، تكييف...)" }
        val area = EditText(this).apply { hint = "البلدية / المنطقة" }
        val details = EditText(this).apply { hint = "اشرح واش تحتاج"; minLines = 3 }
        val phone = EditText(this).apply { hint = "رقم هاتفك"; inputType = 3 }
        root.addView(service); root.addView(area); root.addView(details); root.addView(phone)
        root.addView(button("نشر الطلب (تجريبي)") {
            Toast.makeText(this, "هذه نسخة واجهة فقط؛ نشر الطلب يحتاج خادم وقاعدة بيانات.", Toast.LENGTH_LONG).show()
        })
        root.addView(button("رجوع") { showHome() }); setContentView(root)
    }

    private fun showTradesperson() {
        val root = base(); root.addView(title("عروض العمل"))
        jobs.forEach { job ->
            val card = TextView(this).apply {
                text = "${job.name}\n${job.area} • ${job.points}\nاضغط لقبول العرض"
                textSize = 17f; setTextColor(dark); setPadding(16, 18, 16, 18)
                setBackgroundColor(Color.WHITE)
                setOnClickListener { Toast.makeText(this@MainActivity, "القبول وخصم النقاط وإظهار الهاتف تحتاج خادمًا آمنًا.", Toast.LENGTH_LONG).show() }
            }
            root.addView(card)
            val gap = View(this); gap.layoutParams = LinearLayout.LayoutParams(1, 12); root.addView(gap)
        }
        root.addView(button("رجوع") { showHome() }); setContentView(root)
    }

    private fun showPayment() {
        val root = base(); root.addView(title("شراء النقاط"))
        root.addView(TextView(this).apply {
            text = "طريقة الدفع المعتمدة مبدئيًا: تحويل إلى CCP عبر بريدي موب.\n\nرقم CCP واسم صاحب الحساب يضافان من لوحة الإدارة. بعد التحويل، يرسل الحرفي مرجع العملية، ويؤكد المسؤول وصول المبلغ قبل إضافة النقاط.\n\nلا ترسل معلومات البطاقة الذهبية أو الرقم السري داخل التطبيق."
            textSize = 17f; setTextColor(dark)
        })
        root.addView(button("إرسال إثبات التحويل (تجريبي)") { Toast.makeText(this, "رفع الإثبات وتأكيد التحويل غير مفعّلين في هذه النسخة.", Toast.LENGTH_LONG).show() })
        root.addView(button("رجوع") { showHome() }); setContentView(root)
    }

    data class Job(val name: String, val area: String, val points: String)
}
