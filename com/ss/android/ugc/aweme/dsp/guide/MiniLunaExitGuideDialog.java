package com.ss.android.ugc.aweme.dsp.guide;

import X.C1098904Bk;
import X.C1254790ieI;
import X.C1865307Ce;
import X.C1900440zRf;
import X.C2189971Aga;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C807720Vfb;
import X.C807740Vfd;
import Y.ACListenerS16S0200000_2;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.external.ExitPopupType;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class MiniLunaExitGuideDialog extends BottomSheetDialog {
    public final ExitPopupType exitPopupType;
    public static final C807720Vfb Companion = new Object() { // from class: X.0Vfb
    };
    public static final float CORNER_RADIUS_TITLE_IMAGE = C1098904Bk.LIZIZ(12);

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        setContentView(R.layout.__res_0x7f0d242e);
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
    }

    private final void initView() {
        GenericDraweeHierarchy genericDraweeHierarchy;
        float f = CORNER_RADIUS_TITLE_IMAGE;
        RoundingParams roundingParamsFromCornersRadii = RoundingParams.fromCornersRadii(f, f, 0.0f, 0.0f);
        DraweeView draweeView = (DraweeView) findViewById(R.id.kgt);
        if (draweeView != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
            genericDraweeHierarchy.setRoundingParams(roundingParamsFromCornersRadii);
        }
        Pair<String, String> titleAndContent = getTitleAndContent(this.exitPopupType);
        String first = titleAndContent.getFirst();
        String second = titleAndContent.getSecond();
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            textView.setText(first);
        }
        TextView textView2 = (TextView) findViewById(R.id.tv_content);
        if (textView2 != null) {
            textView2.setText(second);
        }
        View viewFindViewById = findViewById(R.id._10l_res_0x7f0ab5f0);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS16S0200000_2(viewFindViewById, this, 447));
        }
        View viewFindViewById2 = findViewById(R.id.iv_close);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS16S0200000_2(viewFindViewById2, this, 448));
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        super.show();
        DialogLancet.injectIfEnable(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(bottomSheetDialog);
        C1254790ieI.LIZ(bottomSheetDialog);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, androidx.appcompat.app.AppCompatDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        initView();
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BottomSheetDialog bottomSheetDialog) {
        Intrinsics.checkNotNull(bottomSheetDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(bottomSheetDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(bottomSheetDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BottomSheetDialog bottomSheetDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        } else {
            ModalEventMonitor.record(3, bottomSheetDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(bottomSheetDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(bottomSheetDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BottomSheetDialog bottomSheetDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_dsp_guide_MiniLunaExitGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(bottomSheetDialog);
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

    private final Pair<String, String> getTitleAndContent(ExitPopupType exitPopupType) {
        C2189971Aga c2189971AgaLIZ = C807740Vfd.LIZ();
        if (exitPopupType == ExitPopupType.POPUP_TYPE_LISTEN_LATER) {
            String strLJII = c2189971AgaLIZ.LJII();
            if (strLJII == null || strLJII.length() <= 0) {
                strLJII = C1900440zRf.LJFF(R.string.__res_0x7f115c0f);
            }
            String strLJFF = c2189971AgaLIZ.LJFF();
            if (strLJFF == null || strLJFF.length() <= 0) {
                strLJFF = C1900440zRf.LJFF(R.string.__res_0x7f115c12);
            }
            return new Pair<>(strLJII, strLJFF);
        }
        String strLJIIIIZZ = c2189971AgaLIZ.LJIIIIZZ();
        if (strLJIIIIZZ == null || strLJIIIIZZ.length() <= 0) {
            strLJIIIIZZ = C1900440zRf.LJFF(R.string.__res_0x7f115c10);
        }
        String strLJI = c2189971AgaLIZ.LJI();
        if (strLJI == null || strLJI.length() <= 0) {
            strLJI = C1900440zRf.LJFF(R.string.__res_0x7f115c11);
        }
        return new Pair<>(strLJIIIIZZ, strLJI);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniLunaExitGuideDialog(Context context, ExitPopupType exitPopupType) {
        super(context, R.style.__res_0x7f1206fc);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(exitPopupType, "exitPopupType");
        this.exitPopupType = exitPopupType;
    }
}
