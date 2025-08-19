package com.ss.android.ugc.aweme.profile.ui.widget;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C296320Bch;
import Y.ACListenerS40S0100000_2;
import Y.AContinuationS658S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.Selection;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatDialog;
import androidx.appcompat.widget.AppCompatEditText;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes52.dex */
public class OneLineInputDialog extends AppCompatDialog {
    public static final C296320Bch Companion = new Object() { // from class: X.0Bch
    };
    public View rootView;

    public final String defaultInput() {
        return "";
    }

    public final int maxInputLength() {
        return 20;
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void cancel() {
        KeyboardUtils.dismissKeyboard(findViewById(R.id.hwj));
        super.cancel();
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        KeyboardUtils.dismissKeyboard(findViewById(R.id.hwj));
        super.dismiss();
    }

    public final View getRootView() {
        View view = this.rootView;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("rootView");
        return null;
    }

    @Override // android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        Task.delay(100L).continueWith(new AContinuationS658S0100000_2(this, 12), Task.UI_THREAD_EXECUTOR);
    }

    public final void showToastAfterBeyondMaxInputLength() {
        DmtToast.makeNegativeToast(getContext(), getContext().getString(R.string.__res_0x7f110d33)).show();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(AppCompatDialog appCompatDialog) {
        super.show();
        DialogLancet.injectIfEnable(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(appCompatDialog);
        C1254790ieI.LIZ(appCompatDialog);
    }

    public final void setRootView(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.rootView = view;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public OneLineInputDialog(Context context) {
        this(context, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(AppCompatDialog appCompatDialog) {
        Intrinsics.checkNotNull(appCompatDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(appCompatDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(appCompatDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(AppCompatDialog appCompatDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        } else {
            ModalEventMonitor.record(3, appCompatDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(appCompatDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(AppCompatDialog appCompatDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(appCompatDialog);
        if (appCompatDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((appCompatDialog instanceof BottomSheetDialog) || (appCompatDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (appCompatDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(appCompatDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(appCompatDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(AppCompatDialog appCompatDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_profile_ui_widget_OneLineInputDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(appCompatDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(appCompatDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
                c2252541CzJ.LJIIIIZZ(appCompatDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(appCompatDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (appCompatDialog instanceof Dialog) && appCompatDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(appCompatDialog));
        }
    }

    public final void afterTextChanged(Editable s) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(s, "s");
        if (s.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ((ImageView) findViewById(R.id.cdj)).setVisibility(4);
        } else {
            ((ImageView) findViewById(R.id.cdj)).setVisibility(0);
        }
        if (StringsKt__StringsKt.trim((CharSequence) s.toString()).toString().length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            ((TextView) findViewById(R.id.d5y)).setEnabled(true);
            findViewById(R.id.d5y).setAlpha(1.0f);
        } else {
            ((TextView) findViewById(R.id.d5y)).setEnabled(false);
            findViewById(R.id.d5y).setAlpha(0.34f);
        }
    }

    @Override // androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        requestWindowFeature(1);
        Window window = getWindow();
        Intrinsics.checkNotNull(window);
        window.setLayout(-1, -2);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d2a60, (ViewGroup) null);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        setRootView(viewInflate);
        setContentView(getRootView());
        ((TextView) findViewById(R.id.hwj)).addTextChangedListener(new SimpleTextWatcher() { // from class: X.05Lc
            @Override // com.ss.android.ugc.aweme.base.ui.SimpleTextWatcher, android.text.TextWatcher
            public final void afterTextChanged(Editable s) {
                String strSubstring;
                Intrinsics.checkNotNullParameter(s, "s");
                if (Character.codePointCount(s, 0, s.length()) > this.a.maxInputLength()) {
                    this.a.showToastAfterBeyondMaxInputLength();
                    int selectionEnd = Selection.getSelectionEnd(s);
                    String string = s.toString();
                    String strSubstring2 = "";
                    if (selectionEnd == 0) {
                        strSubstring = "";
                    } else {
                        strSubstring = string.substring(0, selectionEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    }
                    if (selectionEnd != string.length()) {
                        strSubstring2 = string.substring(selectionEnd);
                        Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    }
                    int iCodePointCount = Character.codePointCount(strSubstring2, 0, strSubstring2.length());
                    StringBuilder sb = new StringBuilder();
                    int iMaxInputLength = this.a.maxInputLength() - iCodePointCount;
                    for (int i = 0; i < iMaxInputLength; i++) {
                        sb.append(Character.toChars(Character.codePointAt(strSubstring, sb.length())));
                    }
                    sb.append(strSubstring2);
                    ((TextView) this.a.findViewById(R.id.hwj)).setText(sb.toString());
                    Selection.setSelection(((AppCompatEditText) this.a.findViewById(R.id.hwj)).getText(), Math.min(((TextView) this.a.findViewById(R.id.hwj)).length() - strSubstring2.length(), ((TextView) this.a.findViewById(R.id.hwj)).length()));
                }
                this.a.afterTextChanged(s);
            }
        });
        ((TextView) findViewById(R.id.hwj)).setText(defaultInput());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.cdj), new ACListenerS40S0100000_2(this, 3579));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.b5b), new ACListenerS40S0100000_2(this, 3580));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OneLineInputDialog(Context context, int i) {
        super(context, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
