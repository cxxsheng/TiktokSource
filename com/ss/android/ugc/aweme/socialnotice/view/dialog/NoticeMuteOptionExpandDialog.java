package com.ss.android.ugc.aweme.socialnotice.view.dialog;

import X.C1020003s3;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1DE0;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C2256591DDy;
import X.C297930BfI;
import X.InterfaceC2256481DDn;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.pad_impl.common.custom_view.PadCustomViewServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class NoticeMuteOptionExpandDialog extends BottomSheetDialog implements InterfaceC2256481DDn {
    public static final C297930BfI Companion = new Object() { // from class: X.0BfI
    };
    public Function1<? super Integer, Unit> mCallback;
    public String mDescText;
    public int mImageResId;
    public String mLeftText;
    public String mRightText;
    public String mTitleText;

    @Override // X.InterfaceC2256481DDn
    public void executePadAdaptOperation() {
    }

    public final Function1<Integer, Unit> getMCallback() {
        return this.mCallback;
    }

    public final String getMDescText() {
        return this.mDescText;
    }

    public final int getMImageResId() {
        return this.mImageResId;
    }

    public final String getMLeftText() {
        return this.mLeftText;
    }

    public final String getMRightText() {
        return this.mRightText;
    }

    public final String getMTitleText() {
        return this.mTitleText;
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d04e7);
        INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    @Override // X.InterfaceC2256481DDn
    public C2256591DDy getPadAdaptDialogConfig() {
        return new C2256591DDy(0, false, new C1DE0(4.0f, 4.0f, 4.0f, 8.0f), null, false, false, false, false, false, false, 4091);
    }

    private final void initListener() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f4j), new ACListenerS40S0100000_2(this, 4020));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f1__res_0x7f0a2b23), new ACListenerS40S0100000_2(this, 4021));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(findViewById(R.id.f1__res_0x7f0a2b24), new ACListenerS40S0100000_2(this, 4022));
    }

    private final void initView() {
        ((TextView) findViewById(R.id.f22)).setText(this.mDescText);
        ((TextView) findViewById(R.id.eny)).setText(this.mTitleText);
        ((ImageView) findViewById(R.id.f3r)).setImageResource(this.mImageResId);
        if (!C1020003s3.LIZ(this.mLeftText, "")) {
            findViewById(R.id.f1__res_0x7f0a2b24).setVisibility(0);
            findViewById(R.id.f1__res_0x7f0a2b23).setVisibility(0);
            ((TextView) findViewById(R.id.f1__res_0x7f0a2b24)).setText(this.mRightText);
            ((TextView) findViewById(R.id.f1__res_0x7f0a2b23)).setText(this.mLeftText);
            return;
        }
        findViewById(R.id.f1__res_0x7f0a2b23).setVisibility(8);
        ((TextView) findViewById(R.id.f1__res_0x7f0a2b24)).setText(this.mRightText);
    }

    public final void setMCallback(Function1<? super Integer, Unit> function1) {
        this.mCallback = function1;
    }

    public final void setMDescText(String str) {
        this.mDescText = str;
    }

    public final void setMImageResId(int i) {
        this.mImageResId = i;
    }

    public final void setMLeftText(String str) {
        this.mLeftText = str;
    }

    public final void setMRightText(String str) {
        this.mRightText = str;
    }

    public final void setMTitleText(String str) {
        this.mTitleText = str;
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
        initListener();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
        if (bottomSheetDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((bottomSheetDialog instanceof BottomSheetDialog) || (bottomSheetDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (bottomSheetDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(bottomSheetDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_socialnotice_view_dialog_NoticeMuteOptionExpandDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(bottomSheetDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
                c2252541CzJ.LJIIIIZZ(bottomSheetDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(bottomSheetDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (bottomSheetDialog instanceof Dialog) && bottomSheetDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(bottomSheetDialog));
        }
    }

    public NoticeMuteOptionExpandDialog(Context context, String str, String str2, String str3, String str4, Function1<? super Integer, Unit> function1, int i) {
        super(context, PadCustomViewServiceImpl.LIZIZ().LJIIIIZZ(R.style.__res_0x7f120673, true));
        this.mTitleText = str;
        this.mDescText = str2;
        this.mRightText = str3;
        this.mLeftText = str4;
        this.mCallback = function1;
        this.mImageResId = i;
    }
}
