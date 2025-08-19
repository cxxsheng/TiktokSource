package com.ss.android.ugc.aweme.account.business.accountmanager.ui;

import X.C0AY1;
import X.C0V17;
import X.C0VMX;
import X.C0VVK;
import X.C0VVP;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C802260VSj;
import X.ExecutorC2017607oZ;
import Y.ACListenerS40S0100000_2;
import android.app.Activity;
import android.app.Dialog;
import android.os.Bundle;
import android.text.Editable;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AlertDialog;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DoubleColorBallAnimationView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.google.common.util.concurrent.FutureCallback;
import com.google.common.util.concurrent.Futures;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.business.accountmanager.ui.TtDuplicateProfileDialog;
import com.ss.android.ugc.aweme.account.network.AccountApiInModule;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.aweme.user.UserManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes13.dex */
public final class TtDuplicateProfileDialog extends AlertDialog {
    public static final C0VVP Companion = new Object() { // from class: X.0VVP
    };
    public final Activity activity;
    public ImageView btnClear;
    public EditText etNickname;
    public boolean lastCharLengthMoreThan1Flag;
    public DoubleColorBallAnimationView loadingView;
    public final String recommendName;
    public final Lazy textColorError$delegate;
    public final Lazy textColorHint$delegate;
    public final Lazy textWatcher$delegate;
    public TextView tvHint;
    public TextView tvMessage;
    public String verifyTicket;

    @Override // android.app.Dialog
    public void onBackPressed() {
        super.onBackPressed();
        syncUserInfo2Tt(true);
    }

    private final int getTextColorError() {
        return ((Number) this.textColorError$delegate.getValue()).intValue();
    }

    private final int getTextColorHint() {
        return ((Number) this.textColorHint$delegate.getValue()).intValue();
    }

    private final C0VVK getTextWatcher() {
        return (C0VVK) this.textWatcher$delegate.getValue();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        super.dismiss();
        EditText editText = this.etNickname;
        if (editText != null) {
            editText.removeTextChangedListener(getTextWatcher());
        }
    }

    private final void initView() {
        this.tvMessage = (TextView) findViewById(R.id.xpe);
        this.tvHint = (TextView) findViewById(R.id.tv_hint);
        this.etNickname = (EditText) findViewById(R.id.hxu);
        this.loadingView = (DoubleColorBallAnimationView) findViewById(R.id.gbi);
        ImageView imageView = (ImageView) findViewById(R.id.cf3);
        this.btnClear = imageView;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 1251));
        }
        View viewFindViewById = findViewById(R.id.b1w);
        View viewFindViewById2 = findViewById(R.id.bph);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS40S0100000_2(this, 1252));
        }
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS40S0100000_2(this, 1253));
        }
        setCanceledOnTouchOutside(false);
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        EditText editText = this.etNickname;
        if (editText != null) {
            editText.addTextChangedListener(getTextWatcher());
        }
        TextView textView = this.tvMessage;
        if (textView != null) {
            textView.setText(getContext().getString(R.string.__res_0x7f1108fa, this.recommendName));
        }
        EditText editText2 = this.etNickname;
        if (editText2 != null) {
            String str = UserManager.c;
            C0VMX.LIZ.getClass();
            editText2.setText(UserManager.LIZLLL().LIZ());
        }
        Window window = getWindow();
        if (window != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 131080);
            window.setSoftInputMode(4);
        }
        TrackerAttributionWrapper.LIZLLL("nickname_repetition_popup_show", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "com.ss.android.ugc.aweme.account.business.accountmanager.mob.AccountManagerMob", "onTtDuplicateProfileShow", "()V", "0");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AlertDialog alertDialog) {
        super.show();
        DialogLancet.injectIfEnable(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(alertDialog);
        C1254790ieI.LIZ(alertDialog);
    }

    @Override // androidx.appcompat.app.AlertDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) throws Throwable {
        super.onCreate(bundle);
        setContentView(R.layout.__res_0x7f0d03c1);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AlertDialog alertDialog) {
        Intrinsics.checkNotNull(alertDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(alertDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(alertDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AlertDialog alertDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        } else {
            ModalEventMonitor.record(3, alertDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(alertDialog);
        }
    }

    @Override // android.app.Dialog, android.view.Window.Callback
    public boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        DoubleColorBallAnimationView doubleColorBallAnimationView = this.loadingView;
        if ((doubleColorBallAnimationView == null || !doubleColorBallAnimationView.LIZ()) && super.dispatchTouchEvent(ev)) {
            return true;
        }
        return false;
    }

    public final void showToast(String str) {
        Activity activity = this.activity;
        if (!activity.isFinishing()) {
            DmtToast.makeNeutralToast(activity, str).show();
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AlertDialog alertDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(alertDialog);
        if (alertDialog instanceof com.bytedance.ies.uikit.dialog.AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((alertDialog instanceof BottomSheetDialog) || (alertDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (alertDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(alertDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(alertDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AlertDialog alertDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_account_business_accountmanager_ui_TtDuplicateProfileDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(alertDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((alertDialog instanceof Dialog) && alertDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(alertDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
                c2252541CzJ.LJIIIIZZ(alertDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (alertDialog instanceof Dialog) && alertDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(alertDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (alertDialog instanceof Dialog) && alertDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(alertDialog));
        }
    }

    public final void syncUserInfo2Tt(final boolean z) {
        Editable text;
        String string = this.recommendName;
        if (!z) {
            EditText editText = this.etNickname;
            if (editText != null && (text = editText.getText()) != null && !StringsKt__StringsKt.isBlank(text) && text.length() <= 20) {
                if (!NetworkUtils.isNetworkAvailable(getContext())) {
                    showHint("当前网络异常，操作失败", true);
                    return;
                } else {
                    string = text.toString();
                    toggleLoading(true);
                    C802260VSj.LJ(true);
                }
            } else {
                return;
            }
        } else {
            dismiss();
            C802260VSj.LJ(false);
        }
        final String string2 = getContext().getString(R.string.__res_0x7f1108f6);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        final String string3 = getContext().getString(R.string.__res_0x7f1108fd);
        Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        Futures.addCallback(AccountApiInModule.LIZIZ.syncUserInfo2Tt(AppContextManager.INSTANCE.getAppId(), this.verifyTicket, string), new FutureCallback<C0V17<C0AY1>>() { // from class: X.0V2t
            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onFailure(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                C802260VSj.LJFF(-1, "fail", !z, false);
                if (z) {
                    this.dismiss();
                } else {
                    this.toggleLoading(false);
                    this.showHint("当前系统服务器异常，操作失败", true);
                }
            }

            @Override // com.google.common.util.concurrent.FutureCallback
            public final void onSuccess(C0V17<C0AY1> c0v17) {
                String strLIZ;
                Integer numLIZIZ;
                String strLIZJ;
                Integer numLIZIZ2;
                String strLIZ2;
                int iIntValue;
                String strLIZ3;
                C0V0Q c0v0qLIZ;
                Integer numLIZIZ3;
                C0V17<C0AY1> c0v172 = c0v17;
                String str = "";
                boolean z2 = true;
                if (z) {
                    if (c0v172 != null && c0v172.LIZIZ()) {
                        this.showToast(string2);
                    } else {
                        z2 = false;
                    }
                    if (c0v172 != null && (c0v0qLIZ = c0v172.LIZ()) != null && (numLIZIZ3 = c0v0qLIZ.LIZIZ()) != null) {
                        iIntValue = numLIZIZ3.intValue();
                    } else {
                        iIntValue = 0;
                        if (c0v172 != null) {
                        }
                        C802260VSj.LJFF(iIntValue, str, false, z2);
                        return;
                    }
                    C0V0Q c0v0qLIZ2 = c0v172.LIZ();
                    if (c0v0qLIZ2 != null && (strLIZ3 = c0v0qLIZ2.LIZ()) != null) {
                        str = strLIZ3;
                    }
                    C802260VSj.LJFF(iIntValue, str, false, z2);
                    return;
                }
                this.toggleLoading(false);
                String str2 = "当前系统服务器异常，操作失败";
                int iIntValue2 = -1;
                if (c0v172 == null) {
                    this.showHint("当前系统服务器异常，操作失败", true);
                    C802260VSj.LJFF(-1, "null", true, false);
                    return;
                }
                if (!c0v172.LIZIZ()) {
                    TtDuplicateProfileDialog ttDuplicateProfileDialog = this;
                    C0V0Q c0v0qLIZ3 = c0v172.LIZ();
                    if (c0v0qLIZ3 != null && (strLIZ2 = c0v0qLIZ3.LIZ()) != null) {
                        str2 = strLIZ2;
                    }
                    ttDuplicateProfileDialog.showHint(str2, true);
                    C0V0Q c0v0qLIZ4 = c0v172.LIZ();
                    if (c0v0qLIZ4 != null && (numLIZIZ2 = c0v0qLIZ4.LIZIZ()) != null) {
                        iIntValue2 = numLIZIZ2.intValue();
                    }
                    C0V0Q c0v0qLIZ5 = c0v172.LIZ();
                    if (c0v0qLIZ5 == null || (strLIZ = c0v0qLIZ5.LIZ()) == null) {
                        strLIZ = "unknown";
                    }
                    C802260VSj.LJFF(iIntValue2, strLIZ, true, false);
                    C0V0Q c0v0qLIZ6 = c0v172.LIZ();
                    if (c0v0qLIZ6 == null || (numLIZIZ = c0v0qLIZ6.LIZIZ()) == null || numLIZIZ.intValue() != 1020) {
                        return;
                    }
                    TtDuplicateProfileDialog ttDuplicateProfileDialog2 = this;
                    C0AY1 c0ay1 = (C0AY1) c0v172.LIZ();
                    if (c0ay1 == null || (strLIZJ = c0ay1.LIZJ()) == null) {
                        strLIZJ = this.verifyTicket;
                    }
                    ttDuplicateProfileDialog2.verifyTicket = strLIZJ;
                    return;
                }
                this.dismiss();
                this.showToast(string3);
                C802260VSj.LJFF(0, "", true, true);
            }
        }, ExecutorC2017607oZ.b);
    }

    public final void toggleLoading(boolean z) {
        DoubleColorBallAnimationView doubleColorBallAnimationView;
        DoubleColorBallAnimationView doubleColorBallAnimationView2;
        if (z) {
            DoubleColorBallAnimationView doubleColorBallAnimationView3 = this.loadingView;
            if ((doubleColorBallAnimationView3 != null && !doubleColorBallAnimationView3.LIZ()) || (doubleColorBallAnimationView2 = this.loadingView) == null || doubleColorBallAnimationView2.getVisibility() != 0) {
                DoubleColorBallAnimationView doubleColorBallAnimationView4 = this.loadingView;
                if (doubleColorBallAnimationView4 != null) {
                    doubleColorBallAnimationView4.setVisibility(0);
                }
                DoubleColorBallAnimationView doubleColorBallAnimationView5 = this.loadingView;
                if (doubleColorBallAnimationView5 != null) {
                    doubleColorBallAnimationView5.LIZIZ();
                    return;
                }
                return;
            }
            return;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView6 = this.loadingView;
        if ((doubleColorBallAnimationView6 == null || !doubleColorBallAnimationView6.LIZ()) && ((doubleColorBallAnimationView = this.loadingView) == null || doubleColorBallAnimationView.getVisibility() != 0)) {
            return;
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView7 = this.loadingView;
        if (doubleColorBallAnimationView7 != null) {
            doubleColorBallAnimationView7.setVisibility(4);
        }
        DoubleColorBallAnimationView doubleColorBallAnimationView8 = this.loadingView;
        if (doubleColorBallAnimationView8 == null) {
            return;
        }
        doubleColorBallAnimationView8.LIZJ();
    }

    public final void showHint(String str, boolean z) {
        if (z) {
            TextView textView = this.tvHint;
            if (textView != null) {
                textView.setText(str);
            }
            TextView textView2 = this.tvHint;
            if (textView2 != null) {
                textView2.setTextColor(getTextColorError());
                return;
            }
            return;
        }
        TextView textView3 = this.tvHint;
        if (textView3 != null) {
            textView3.setText(str);
        }
        TextView textView4 = this.tvHint;
        if (textView4 == null) {
            return;
        }
        textView4.setTextColor(getTextColorHint());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TtDuplicateProfileDialog(Activity activity, String verifyTicket, String recommendName) {
        super(activity, R.style.__res_0x7f120644);
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(verifyTicket, "verifyTicket");
        Intrinsics.checkNotNullParameter(recommendName, "recommendName");
        this.activity = activity;
        this.verifyTicket = verifyTicket;
        this.recommendName = recommendName;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.textWatcher$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS850S0100000_19(this, 99));
        this.textColorError$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS300S0000000_4.get$arr$(161));
        this.textColorHint$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS317S0000000_19.get$arr$(176));
    }
}
