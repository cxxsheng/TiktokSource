package com.ss.android.ugc.aweme.shortvideo.payment;

import X.C05SO;
import X.C1323404zt;
import X.C1389190m94;
import X.C758940Tj7;
import X.C759350Tjm;
import X.InterfaceC758950Tj8;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.IBinder;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasePanelDialog;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.scalpel.scenemanager.core.SceneInterface;
import com.google.android.material.bottomsheet.BottomSheetDialogFragment;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.payment.PaymentSettingKeyboardFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS128S1100000_2;
import kotlin.jvm.internal.ALambdaS29S2100000_2;
import kotlin.jvm.internal.ALambdaS475S0200000_2;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes23.dex */
public class PaymentSettingKeyboardFragment extends BottomSheetDialogFragment implements SceneInterface {
    public View clearTextButton;
    public EditText editText;
    public C758940Tj7 keyboardWatcher;
    public final Runnable showKeyboardRunnable = new Runnable() { // from class: X.04wb
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            EditText editText = this.a.getEditText();
            if (editText != null) {
                editText.requestFocus();
            }
            Context context = this.a.getContext();
            if (context != null) {
                PaymentSettingKeyboardFragment paymentSettingKeyboardFragment = this.a;
                Object systemService = context.getSystemService("input_method");
                Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager) systemService).showSoftInput(paymentSettingKeyboardFragment.getEditText(), 1);
            }
        }
    };
    public DuxTextView submitButton;
    public C1389190m94 viewModel;

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/shortvideo/payment/PaymentSettingKeyboardFragment";
    }

    @Override // com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "PaymentSettingKeyboardFragment";
    }

    public EditText getEditText() {
        return this.editText;
    }

    public DuxTextView getSubmitButton() {
        return this.submitButton;
    }

    public C1389190m94 getViewModel() {
        return this.viewModel;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        C758940Tj7 c758940Tj7 = this.keyboardWatcher;
        if (c758940Tj7 != null) {
            C759350Tjm c759350Tjm = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
            c759350Tjm.LJ.clear();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        View view = getView();
        if (view != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.showKeyboardRunnable);
        }
        View view2 = getView();
        if (view2 != null) {
            TimonTransmit.android_view_View_postDelayed(view2, this.showKeyboardRunnable, 100L);
        }
        C758940Tj7 c758940Tj7 = this.keyboardWatcher;
        if (c758940Tj7 != null) {
            C759350Tjm c759350Tjm = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(c759350Tjm.LIZ.getViewTreeObserver(), c759350Tjm.LJFF);
            C759350Tjm c759350Tjm2 = (C759350Tjm) c758940Tj7.LIZIZ.getValue();
            c759350Tjm2.getClass();
            c759350Tjm2.LJ.add(c758940Tj7);
        }
    }

    public void setEditText(EditText editText) {
        this.editText = editText;
    }

    public void setSubmitButton(DuxTextView duxTextView) {
        this.submitButton = duxTextView;
    }

    public void setViewModel(C1389190m94 c1389190m94) {
        this.viewModel = c1389190m94;
    }

    public final void mobPageShow(String str) {
        if (str.length() == 0) {
            return;
        }
        CreativeMonitorExperiment.LJII("paidvideo_edit_sub_page_show", new ALambdaS128S1100000_2(this, str, 13));
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialogFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        return new DuxBasePanelDialog(contextRequireContext, getTheme());
    }

    private final void bindEditText(View view) {
        setEditText((EditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s71));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s72);
        this.clearTextButton = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS16S0200000_2(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this, 1056));
        }
        EditText editText = getEditText();
        if (editText != null) {
            editText.addTextChangedListener(new TextWatcher() { // from class: X.05SL
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    boolean z;
                    DuxTextView submitButton = this.a.getSubmitButton();
                    int i = 0;
                    if (submitButton != null) {
                        if (editable != null && editable.length() != 0) {
                            z = false;
                        } else {
                            z = true;
                        }
                        submitButton.setEnabled(!z);
                    }
                    View view2 = this.a.clearTextButton;
                    if (view2 != null) {
                        if (editable == null || editable.length() == 0) {
                            i = 8;
                        }
                        view2.setVisibility(i);
                    }
                }
            });
        }
    }

    private final void bindViewModel(View view) {
        FragmentActivity activity;
        if (getViewModel() == null && getActivity() != null && (activity = getActivity()) != null) {
            setViewModel((C1389190m94) ViewModelProviders.of(activity).get(C1389190m94.class));
        }
        C1389190m94 viewModel = getViewModel();
        if (viewModel != null) {
            viewModel.h.observe(getViewLifecycleOwner(), new C1323404zt(new ALambdaS475S0200000_2(view, this, 53)));
        }
    }

    public final void mobClick(String contentType) {
        MutableLiveData<C05SO> mutableLiveData;
        C05SO value;
        String str;
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        C1389190m94 viewModel = getViewModel();
        if (viewModel != null && (mutableLiveData = viewModel.h) != null && (value = mutableLiveData.getValue()) != null && (str = value.LJI) != null && str.length() != 0) {
            CreativeMonitorExperiment.LJII("paidvideo_edit_sub_page_click", new ALambdaS29S2100000_2(this, str, contentType, 2));
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120692);
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.keyboardWatcher = new C758940Tj7(activity);
        }
        C758940Tj7 c758940Tj7 = this.keyboardWatcher;
        if (c758940Tj7 != null) {
            c758940Tj7.LIZ(new InterfaceC758950Tj8() { // from class: X.05SM
                @Override // X.InterfaceC758950Tj8
                public final void onKeyboardShow(int i) {
                }

                @Override // X.InterfaceC758950Tj8
                public final void LJII(int i) {
                    this.a.dismiss();
                }
            });
        }
    }

    @Override // androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        IBinder windowToken;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        EditText editText = getEditText();
        if (editText != null) {
            editText.clearFocus();
        }
        Context context = getContext();
        if (context != null) {
            Object systemService = context.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            InputMethodManager inputMethodManager = (InputMethodManager) systemService;
            EditText editText2 = getEditText();
            if (editText2 != null) {
                windowToken = editText2.getWindowToken();
            } else {
                windowToken = null;
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 1);
        }
        super.onDismiss(dialog);
    }

    public void bindSubmitButton(View view) {
        boolean z;
        Editable text;
        Intrinsics.checkNotNullParameter(view, "view");
        setSubmitButton((DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.s75));
        DuxTextView submitButton = getSubmitButton();
        if (submitButton != null) {
            EditText editText = getEditText();
            if (editText != null && (text = editText.getText()) != null && text.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            submitButton.setEnabled(!z);
        }
        DuxTextView submitButton2 = getSubmitButton();
        if (submitButton2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(submitButton2, new ACListenerS16S0200000_2(submitButton2, this, 1057));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ehu);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackgroundResource(R.color.transparent);
        }
        bindEditText(view);
        bindSubmitButton(view);
        bindViewModel(view);
        if (getDialog() instanceof DuxBasePanelDialog) {
            Dialog dialog = getDialog();
            Intrinsics.checkNotNull(dialog, "null cannot be cast to non-null type com.bytedance.dux.panel.DuxBasePanelDialog");
            DuxBasePanelDialog duxBasePanelDialog = (DuxBasePanelDialog) dialog;
            duxBasePanelDialog.removeMinHeight();
            duxBasePanelDialog.hideHeader();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d129f, viewGroup, false);
    }
}
