

    package dz.herfati.app

import android.app.Activity
import android.os.Bundle
import android.graphics.Color
import android.view.Gravity
import android.widget.*

class MainActivity : Activity() {

    private val green = Color.rgb(8, 127, 91)
    private val dark = Color.rgb(20, 45, 39)

    private val jobs = listOf(
        "إصلاح تسرب ماء" to "العطاف - 30 نقطة",
        "تركيب سخان ماء" to "عين الدفلى - 50 نقطة",
        "إصلاح شوديار" to "العطاف - 100 نقطة",
        "تركيب مكيف" to "العطاف - 150 نقطة"
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        home()
    }

    private fun home() {
        val layout = createLayout("حرفتي DZ")

        val subtitle = TextView(this)
        subtitle.text = "منصة تجمع الحرفيين والزبائن في الجزائر"
        subtitle.textSize = 17f
        subtitle.gravity = Gravity.CENTER
        layout.addView(subtitle)

        addButton(layout, "طلب خدمة") { customerPage() }
        addButton(layout, "فضاء الحرفيين") { workerPage() }
        addButton(layout, "شراء النقاط") { paymentPage() }

        setContentView(layout)
    }

    private fun customerPage() {
        val layout = createLayout("طلب خدمة")

        val service = EditText(this)
        service.hint = "نوع الخدمة المطلوبة"
        layout.addView(service)

        val area = EditText(this)
        area.hint = "الولاية والبلدية"
        layout.addView(area)

        val details = EditText(this)
        details.hint = "تفاصيل الطلب"
        layout.addView(details)

        val phone = EditText(this)
        phone.hint = "رقم الهاتف"
        phone.inputType = 3
        layout.addView(phone)

        addButton(layout, "إرسال الطلب") {
            Toast.makeText(
                this,
                "إرسال الطلب يحتاج ربط قاعدة البيانات",
                Toast.LENGTH_LONG
            ).show()
        }

        addButton(layout, "رجوع") { home() }
        setContentView(layout)
    }

    private fun workerPage() {
        val layout = createLayout("عروض العمل")

        for (job in jobs) {
            val item = TextView(this)
            item.text = "${job.first}\n${job.second}"
            item.textSize = 18f
            item.setPadding(15, 20, 15, 20)
            item.setTextColor(dark)
            layout.addView(item)

            addButton(layout, "عرض العمل") {
                Toast.makeText(
                    this,
                    "قريباً: التواصل مع الزبون",
                    Toast.LENGTH_SHORT
                ).show()
            }
        }

        addButton(layout, "رجوع") { home() }
        setContentView(layout)
    }

    private fun paymentPage() {
        val layout = createLayout("شراء النقاط")

        val info = TextView(this)
        info.text = """
            شراء النقاط في حرفتي DZ

            الدفع عبر:
            CCP
            BaridiMob

            بعد التحويل يتم التحقق من الدفع
            وإضافة النقاط إلى حسابك.
        """.trimIndent()

        info.textSize = 18f
        info.setPadding(10, 20, 10, 20)
        layout.addView(info)

        addButton(layout, "رجوع") { home() }
        setContentView(layout)
    }

    private fun createLayout(titleText: String): LinearLayout {
        val layout = LinearLayout(this)
        layout.orientation = LinearLayout.VERTICAL
        layout.gravity = Gravity.CENTER_HORIZONTAL
        layout.setPadding(20, 25, 20, 25)
        layout.setBackgroundColor(Color.WHITE)

        val title = TextView(this)
        title.text = titleText
        title.textSize = 28f
        title.setTextColor(green)
        title.gravity = Gravity.CENTER
        title.setPadding(0, 0, 0, 25)

        layout.addView(title)
        return layout
    }

    private fun addButton(
        layout: LinearLayout,
        text: String,
        action: () -> Unit
    ) {
        val button = Button(this)
        button.text = text
        button.setTextColor(Color.WHITE)
        button.setBackgroundColor(green)
        button.setOnClickListener { action() }

        val params = LinearLayout.LayoutParams(
            LinearLayout.LayoutParams.MATCH_PARENT,
            60
        )
        params.setMargins(0, 10, 0, 10)
        layout.addView(button, params)
    }
}
