package com.example.clg_management

import android.content.res.ColorStateList
import android.os.Bundle
import android.view.View
import android.widget.ImageButton
import android.widget.ImageView
import android.widget.LinearLayout
import android.widget.TextView
import androidx.activity.OnBackPressedCallback
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.google.android.material.button.MaterialButton
import com.google.android.material.card.MaterialCardView
import com.google.android.material.textfield.TextInputEditText
import com.google.android.material.textfield.TextInputLayout

class MainActivity : AppCompatActivity() {

    private enum class ScreenStep {
        BRANCH_SELECTION,
        EVENT_SELECTION,
        REGISTRATION_FORM,
        THANK_YOU
    }

    private data class EventItem(
        val title: String,
        val description: String,
        val iconResId: Int,
        val iconBgColorResId: Int
    )

    private var currentStep = ScreenStep.BRANCH_SELECTION
    private var selectedBranch = ""
    private var selectedEventName = ""
    private var currentEventsList: List<EventItem> = emptyList()

    // Layout Containers
    private lateinit var layoutBranchSelection: LinearLayout
    private lateinit var layoutEventSelection: LinearLayout
    private lateinit var layoutRegistration: LinearLayout
    private lateinit var layoutThankYou: LinearLayout

    // Step 1: Branch Cards
    private lateinit var cardBranchCse: MaterialCardView
    private lateinit var cardBranchIt: MaterialCardView
    private lateinit var cardBranchEce: MaterialCardView

    // Step 2: Event Selection Views
    private lateinit var btnBackBranch: ImageButton
    private lateinit var tvEventSelectionHeading: TextView
    private lateinit var cardEvent1: MaterialCardView
    private lateinit var cardEvent1IconBg: MaterialCardView
    private lateinit var ivEvent1Icon: ImageView
    private lateinit var tvEvent1Title: TextView
    private lateinit var tvEvent1Desc: TextView

    private lateinit var cardEvent2: MaterialCardView
    private lateinit var cardEvent2IconBg: MaterialCardView
    private lateinit var ivEvent2Icon: ImageView
    private lateinit var tvEvent2Title: TextView
    private lateinit var tvEvent2Desc: TextView

    private lateinit var cardEvent3: MaterialCardView
    private lateinit var cardEvent3IconBg: MaterialCardView
    private lateinit var ivEvent3Icon: ImageView
    private lateinit var tvEvent3Title: TextView
    private lateinit var tvEvent3Desc: TextView

    // Step 3: Registration Form Views
    private lateinit var btnBackForm: ImageButton
    private lateinit var tvSelectedEventBadge: TextView
    private lateinit var tilName: TextInputLayout
    private lateinit var etName: TextInputEditText
    private lateinit var tilRollNo: TextInputLayout
    private lateinit var etRollNo: TextInputEditText
    private lateinit var tilDepartment: TextInputLayout
    private lateinit var etDepartment: TextInputEditText
    private lateinit var btnNext: MaterialButton

    // Step 4: Thank You Summary Views
    private lateinit var tvSummaryBranch: TextView
    private lateinit var tvSummaryEvent: TextView
    private lateinit var tvSummaryName: TextView
    private lateinit var tvSummaryRollNo: TextView
    private lateinit var tvSummaryDept: TextView
    private lateinit var btnHome: MaterialButton

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        initializeViews()
        setupClickListeners()
        setupBackNavigation()
    }

    private fun initializeViews() {
        layoutBranchSelection = findViewById(R.id.layout_branch_selection)
        layoutEventSelection = findViewById(R.id.layout_event_selection)
        layoutRegistration = findViewById(R.id.layout_registration)
        layoutThankYou = findViewById(R.id.layout_thank_you)

        // Branch Cards
        cardBranchCse = findViewById(R.id.card_branch_cse)
        cardBranchIt = findViewById(R.id.card_branch_it)
        cardBranchEce = findViewById(R.id.card_branch_ece)

        // Events Navigation & Cards
        btnBackBranch = findViewById(R.id.btn_back_branch)
        tvEventSelectionHeading = findViewById(R.id.tv_event_selection_heading)

        cardEvent1 = findViewById(R.id.card_event_1)
        cardEvent1IconBg = findViewById(R.id.card_event_1_icon_bg)
        ivEvent1Icon = findViewById(R.id.iv_event_1_icon)
        tvEvent1Title = findViewById(R.id.tv_event_1_title)
        tvEvent1Desc = findViewById(R.id.tv_event_1_desc)

        cardEvent2 = findViewById(R.id.card_event_2)
        cardEvent2IconBg = findViewById(R.id.card_event_2_icon_bg)
        ivEvent2Icon = findViewById(R.id.iv_event_2_icon)
        tvEvent2Title = findViewById(R.id.tv_event_2_title)
        tvEvent2Desc = findViewById(R.id.tv_event_2_desc)

        cardEvent3 = findViewById(R.id.card_event_3)
        cardEvent3IconBg = findViewById(R.id.card_event_3_icon_bg)
        ivEvent3Icon = findViewById(R.id.iv_event_3_icon)
        tvEvent3Title = findViewById(R.id.tv_event_3_title)
        tvEvent3Desc = findViewById(R.id.tv_event_3_desc)

        // Registration Form
        btnBackForm = findViewById(R.id.btn_back_form)
        tvSelectedEventBadge = findViewById(R.id.tv_selected_event_badge)
        tilName = findViewById(R.id.til_name)
        etName = findViewById(R.id.et_name)
        tilRollNo = findViewById(R.id.til_roll_no)
        etRollNo = findViewById(R.id.et_roll_no)
        tilDepartment = findViewById(R.id.til_department)
        etDepartment = findViewById(R.id.et_department)
        btnNext = findViewById(R.id.btn_next)

        // Thank You Summary
        tvSummaryBranch = findViewById(R.id.tv_summary_branch)
        tvSummaryEvent = findViewById(R.id.tv_summary_event)
        tvSummaryName = findViewById(R.id.tv_summary_name)
        tvSummaryRollNo = findViewById(R.id.tv_summary_roll_no)
        tvSummaryDept = findViewById(R.id.tv_summary_dept)
        btnHome = findViewById(R.id.btn_home)
    }

    private fun setupClickListeners() {
        // Step 1: Branch Selection
        cardBranchCse.setOnClickListener {
            openBranchEvents(getString(R.string.branch_cse), getCseEvents())
        }

        cardBranchIt.setOnClickListener {
            openBranchEvents(getString(R.string.branch_it), getItEvents())
        }

        cardBranchEce.setOnClickListener {
            openBranchEvents(getString(R.string.branch_ece), getEceEvents())
        }

        // Step 2: Events Back Button
        btnBackBranch.setOnClickListener {
            showStep(ScreenStep.BRANCH_SELECTION)
        }

        // Step 2: Event Cards Clicked
        cardEvent1.setOnClickListener {
            if (currentEventsList.isNotEmpty()) {
                openRegistrationForm(currentEventsList[0])
            }
        }

        cardEvent2.setOnClickListener {
            if (currentEventsList.size > 1) {
                openRegistrationForm(currentEventsList[1])
            }
        }

        cardEvent3.setOnClickListener {
            if (currentEventsList.size > 2) {
                openRegistrationForm(currentEventsList[2])
            }
        }

        // Step 3: Registration Form Buttons
        btnBackForm.setOnClickListener {
            showStep(ScreenStep.EVENT_SELECTION)
        }

        btnNext.setOnClickListener {
            validateAndSubmitForm()
        }

        // Step 4: Thank You Back to Home Button
        btnHome.setOnClickListener {
            resetForm()
            showStep(ScreenStep.BRANCH_SELECTION)
        }
    }

    private fun openBranchEvents(branchName: String, events: List<EventItem>) {
        selectedBranch = branchName
        currentEventsList = events
        tvEventSelectionHeading.text = getString(R.string.branch_events_title, branchName)

        // Populate Event Card 1
        if (events.isNotEmpty()) {
            val e1 = events[0]
            tvEvent1Title.text = e1.title
            tvEvent1Desc.text = e1.description
            ivEvent1Icon.setImageResource(e1.iconResId)
            cardEvent1IconBg.setCardBackgroundColor(
                ColorStateList.valueOf(ContextCompat.getColor(this, e1.iconBgColorResId))
            )
        }

        // Populate Event Card 2
        if (events.size > 1) {
            val e2 = events[1]
            tvEvent2Title.text = e2.title
            tvEvent2Desc.text = e2.description
            ivEvent2Icon.setImageResource(e2.iconResId)
            cardEvent2IconBg.setCardBackgroundColor(
                ColorStateList.valueOf(ContextCompat.getColor(this, e2.iconBgColorResId))
            )
        }

        // Populate Event Card 3
        if (events.size > 2) {
            val e3 = events[2]
            tvEvent3Title.text = e3.title
            tvEvent3Desc.text = e3.description
            ivEvent3Icon.setImageResource(e3.iconResId)
            cardEvent3IconBg.setCardBackgroundColor(
                ColorStateList.valueOf(ContextCompat.getColor(this, e3.iconBgColorResId))
            )
        }

        showStep(ScreenStep.EVENT_SELECTION)
    }

    private fun openRegistrationForm(event: EventItem) {
        selectedEventName = event.title
        tvSelectedEventBadge.text = getString(R.string.event_badge_text, selectedBranch, selectedEventName)
        etDepartment.setText(selectedBranch)
        clearFormErrors()
        showStep(ScreenStep.REGISTRATION_FORM)
    }

    private fun validateAndSubmitForm() {
        val name = etName.text.toString().trim()
        val rollNo = etRollNo.text.toString().trim()
        val department = etDepartment.text.toString().trim()

        var isValid = true

        if (name.isEmpty()) {
            tilName.error = getString(R.string.error_name_required)
            isValid = false
        } else {
            tilName.error = null
        }

        if (rollNo.isEmpty()) {
            tilRollNo.error = getString(R.string.error_roll_required)
            isValid = false
        } else {
            tilRollNo.error = null
        }

        if (department.isEmpty()) {
            tilDepartment.error = getString(R.string.error_dept_required)
            isValid = false
        } else {
            tilDepartment.error = null
        }

        if (isValid) {
            tvSummaryBranch.text = selectedBranch
            tvSummaryEvent.text = selectedEventName
            tvSummaryName.text = name
            tvSummaryRollNo.text = rollNo
            tvSummaryDept.text = department

            showStep(ScreenStep.THANK_YOU)
        }
    }

    private fun clearFormErrors() {
        tilName.error = null
        tilRollNo.error = null
        tilDepartment.error = null
    }

    private fun resetForm() {
        etName.setText("")
        etRollNo.setText("")
        etDepartment.setText("")
        clearFormErrors()
        selectedBranch = ""
        selectedEventName = ""
    }

    private fun showStep(step: ScreenStep) {
        currentStep = step
        layoutBranchSelection.visibility = if (step == ScreenStep.BRANCH_SELECTION) View.VISIBLE else View.GONE
        layoutEventSelection.visibility = if (step == ScreenStep.EVENT_SELECTION) View.VISIBLE else View.GONE
        layoutRegistration.visibility = if (step == ScreenStep.REGISTRATION_FORM) View.VISIBLE else View.GONE
        layoutThankYou.visibility = if (step == ScreenStep.THANK_YOU) View.VISIBLE else View.GONE
    }

    private fun setupBackNavigation() {
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                when (currentStep) {
                    ScreenStep.REGISTRATION_FORM -> {
                        showStep(ScreenStep.EVENT_SELECTION)
                    }
                    ScreenStep.EVENT_SELECTION -> {
                        showStep(ScreenStep.BRANCH_SELECTION)
                    }
                    ScreenStep.THANK_YOU -> {
                        resetForm()
                        showStep(ScreenStep.BRANCH_SELECTION)
                    }
                    ScreenStep.BRANCH_SELECTION -> {
                        isEnabled = false
                        onBackPressedDispatcher.onBackPressed()
                    }
                }
            }
        })
    }

    // Branch Events Configuration
    private fun getEceEvents(): List<EventItem> {
        return listOf(
            EventItem(getString(R.string.event_chess), getString(R.string.event_chess_desc), R.drawable.ic_chess, R.color.chess_bg),
            EventItem(getString(R.string.event_carroms), getString(R.string.event_carroms_desc), R.drawable.ic_carroms, R.color.carroms_bg),
            EventItem(getString(R.string.event_table_tennis), getString(R.string.event_table_tennis_desc), R.drawable.ic_table_tennis, R.color.tt_bg)
        )
    }

    private fun getItEvents(): List<EventItem> {
        return listOf(
            EventItem(getString(R.string.event_bgmi), getString(R.string.event_bgmi_desc), R.drawable.ic_bgmi, R.color.bgmi_bg),
            EventItem(getString(R.string.event_badminton), getString(R.string.event_badminton_desc), R.drawable.ic_badminton, R.color.badminton_bg),
            EventItem(getString(R.string.event_hackathon), getString(R.string.event_hackathon_desc), R.drawable.ic_hackathon, R.color.hackathon_bg)
        )
    }

    private fun getCseEvents(): List<EventItem> {
        return listOf(
            EventItem(getString(R.string.event_cricket), getString(R.string.event_cricket_desc), R.drawable.ic_cricket, R.color.cricket_bg),
            EventItem(getString(R.string.event_hackathon), getString(R.string.event_hackathon_desc), R.drawable.ic_hackathon, R.color.hackathon_bg),
            EventItem(getString(R.string.event_fitness), getString(R.string.event_fitness_desc), R.drawable.ic_fitness, R.color.fitness_bg)
        )
    }
}