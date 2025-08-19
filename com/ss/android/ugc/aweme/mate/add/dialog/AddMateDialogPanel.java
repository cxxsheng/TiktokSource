package com.ss.android.ugc.aweme.mate.add.dialog;

import X.InterfaceC1180430giM;
import X.ViewTreeObserverOnGlobalLayoutListenerC1186150gra;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import com.GlobalProxyLancet;
import com.bytedance.dux.panel.DuxBasicPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.mate.add.dialog.AddMateDialogPanel;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes33.dex */
public final class AddMateDialogPanel extends DuxBasicPanel {
    public final String TAG = "Social_Friends_AddMateDialogPanel";
    public EditText initInputView;
    public View keyboardStandView;
    public ViewTreeObserverOnGlobalLayoutListenerC1186150gra mFakePopupWindow;
    public View mRootLayout;
    public boolean needShowKeyboard;
    public Function0<Unit> showAction;

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment
    public void dismissAllowingStateLoss() {
        RelationLog.i(this.TAG, "dismissAllowingStateLoss called");
        ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = this.mFakePopupWindow;
        if (viewTreeObserverOnGlobalLayoutListenerC1186150gra != null) {
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZ();
        }
        super.dismissAllowingStateLoss();
    }

    private final void initFakePopUpWindow() {
        ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra;
        RelationLog.i(this.TAG, "initFakePopUpWindow called");
        Context context = getContext();
        if (context == null) {
            return;
        }
        View view = this.mRootLayout;
        if (view != null) {
            viewTreeObserverOnGlobalLayoutListenerC1186150gra = new ViewTreeObserverOnGlobalLayoutListenerC1186150gra(context, view);
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.h = new InterfaceC1180430giM() { // from class: X.10ah
                @Override // X.InterfaceC1180430giM
                public final void onClosed() {
                    ViewGroup.LayoutParams layoutParams;
                    RelationLog.i(this.LIZ.TAG, "KeyboardFakePopupWindow onClosed");
                    View view2 = this.LIZ.keyboardStandView;
                    if (view2 != null) {
                        layoutParams = view2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = 0;
                        }
                    } else {
                        layoutParams = null;
                    }
                    View view3 = this.LIZ.keyboardStandView;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                    View view4 = this.LIZ.keyboardStandView;
                    if (view4 != null) {
                        view4.requestLayout();
                    }
                    View view5 = this.LIZ.keyboardStandView;
                    if (view5 != null) {
                        view5.setVisibility(8);
                    }
                }

                @Override // X.InterfaceC1180430giM
                public final void onOpened(int i) {
                    ViewGroup.LayoutParams layoutParams;
                    String str = this.LIZ.TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("KeyboardFakePopupWindow onOpened, keyboardHeight: ");
                    sb.append(i);
                    RelationLog.i(str, StringBuilderCache.release(sb));
                    View view2 = this.LIZ.keyboardStandView;
                    if (view2 != null) {
                        layoutParams = view2.getLayoutParams();
                        if (layoutParams != null) {
                            layoutParams.height = i;
                        }
                    } else {
                        layoutParams = null;
                    }
                    View view3 = this.LIZ.keyboardStandView;
                    if (view3 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                    }
                    View view4 = this.LIZ.keyboardStandView;
                    if (view4 != null) {
                        view4.requestLayout();
                    }
                    View view5 = this.LIZ.keyboardStandView;
                    if (view5 != null) {
                        view5.setVisibility(0);
                    }
                }
            };
        } else {
            viewTreeObserverOnGlobalLayoutListenerC1186150gra = null;
        }
        this.mFakePopupWindow = viewTreeObserverOnGlobalLayoutListenerC1186150gra;
        if (viewTreeObserverOnGlobalLayoutListenerC1186150gra != null) {
            viewTreeObserverOnGlobalLayoutListenerC1186150gra.LIZIZ();
        }
        RelationLog.i(this.TAG, "mFakePopupWindow shown");
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanel, androidx.fragment.app.Fragment
    public void onResume() {
        RelationLog.i(this.TAG, "onResume called");
        super.onResume();
        EditText editText = this.initInputView;
        if (editText != null) {
            editText.setFocusable(true);
        }
        EditText editText2 = this.initInputView;
        if (editText2 != null) {
            editText2.setFocusableInTouchMode(true);
        }
        EditText editText3 = this.initInputView;
        if (editText3 != null) {
            editText3.requestFocus();
        }
    }

    public final void setInitInputView(EditText editText) {
        RelationLog.i(this.TAG, "setInitInputView called");
        this.initInputView = editText;
    }

    public final void setShowAction(Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        RelationLog.i(this.TAG, "setShowAction called");
        this.showAction = action;
    }

    public final void setShowKeyboard(boolean z) {
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setShowKeyboard called with needShow: ");
        sb.append(z);
        RelationLog.i(str, StringBuilderCache.release(sb));
        this.needShowKeyboard = z;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.appcompat.app.AppCompatDialogFragment, androidx.fragment.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        Window window;
        String str = this.TAG;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateDialog called, needShowKeyboard: ");
        sb.append(this.needShowKeyboard);
        RelationLog.i(str, StringBuilderCache.release(sb));
        Dialog dialogOnCreateDialog = super.onCreateDialog(bundle);
        if (this.needShowKeyboard && (window = dialogOnCreateDialog.getWindow()) != null) {
            window.setSoftInputMode(4);
        }
        return dialogOnCreateDialog;
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Object systemService;
        InputMethodManager inputMethodManager;
        Window window;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        RelationLog.i(this.TAG, "onDismiss called");
        super.onDismiss(dialog);
        Context context = getContext();
        IBinder windowToken = null;
        if (context != null) {
            systemService = context.getSystemService("input_method");
        } else {
            systemService = null;
        }
        if ((systemService instanceof InputMethodManager) && (inputMethodManager = (InputMethodManager) systemService) != null) {
            Dialog dialog2 = getDialog();
            if (dialog2 != null && (window = dialog2.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                windowToken = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getWindowToken();
            }
            inputMethodManager.hideSoftInputFromWindow(windowToken, 0);
        }
    }

    @Override // com.bytedance.dux.panel.DuxBasicPanelFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle bundle) {
        View viewFindViewById;
        Intrinsics.checkNotNullParameter(view, "view");
        RelationLog.i(this.TAG, "onViewCreated called");
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (dialog != null) {
            viewFindViewById = dialog.findViewById(R.id.tmc);
        } else {
            viewFindViewById = null;
        }
        this.mRootLayout = viewFindViewById;
        this.keyboardStandView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.nw5);
        initFakePopUpWindow();
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setOnShowListener(new DialogInterface.OnShowListener() { // from class: X.10ai
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    RelationLog.i(this.a.TAG, "Dialog onShowListener invoked");
                    View view2 = view;
                    final AddMateDialogPanel addMateDialogPanel = this.a;
                    TimonTransmit.android_view_View_postDelayed(view2, new Runnable() { // from class: X.10aj
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            RelationLog.i(addMateDialogPanel.TAG, "Dialog onShowListener postDelayed action invoked");
                            Function0<Unit> function0 = addMateDialogPanel.showAction;
                            if (function0 != null) {
                                function0.invoke();
                            }
                        }
                    }, 150L);
                }
            });
        }
    }
}
