package com.ss.android.ugc.aweme.im.b2c.dialog;

import X.C1254790ieI;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2252511CzG;
import X.C2252541CzJ;
import android.app.Dialog;
import android.content.Context;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class B2CMarkConversationDialog extends BaseBottomShareDialog {
    public boolean closeFromOp;
    public ImageView closeIv;
    public DmtTextView confirmTv;
    public RemoteImageView guideImage;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a7f;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1866710yZG.LJFF("im_chat_tagLayer_mv", C1866710yZG.LIZLLL().builder());
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00be A[PHI: r0
      0x00be: PHI (r0v11 com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig) = 
      (r0v10 com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig)
      (r0v24 com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig)
     binds: [B:9:0x004c, B:14:0x006a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void initView() {
        /*
            r6 = this;
            super.initView()
            r0 = 2131379893(0x7f0a46b5, float:1.838006E38)
            android.view.View r0 = r6.findViewById(r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = (com.ss.android.ugc.aweme.base.ui.RemoteImageView) r0
            r6.guideImage = r0
            r0 = 2131368301(0x7f0a196d, float:1.8356548E38)
            android.view.View r0 = r6.findViewById(r0)
            com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = (com.bytedance.ies.dmt.ui.widget.DmtTextView) r0
            r6.confirmTv = r0
            r0 = 2131367228(0x7f0a153c, float:1.8354372E38)
            android.view.View r0 = r6.findViewById(r0)
            android.widget.ImageView r0 = (android.widget.ImageView) r0
            r6.closeIv = r0
            com.bytedance.ies.dmt.ui.widget.DmtTextView r2 = r6.confirmTv
            if (r2 == 0) goto L32
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2343(0x927, float:3.283E-42)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L32:
            android.widget.ImageView r2 = r6.closeIv
            if (r2 == 0) goto L40
            Y.ACListenerS40S0100000_2 r1 = new Y.ACListenerS40S0100000_2
            r0 = 2344(0x928, float:3.285E-42)
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(r2, r1)
        L40:
            Y.ADListenerS696S0100000_2 r1 = new Y.ADListenerS696S0100000_2
            r0 = 10
            r1.<init>(r6, r0)
            com.GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(r6, r1)
            com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig r0 = com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager.LIZLLL
            if (r0 != 0) goto Lbe
            X.0vdY r1 = X.C1754050vdY.LJ()
            java.lang.String r0 = "sp_key_im_enterprise_tag_guide_config"
            java.lang.String r1 = r1.LJJJJLI(r0)
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L68
            java.lang.Class<com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig> r0 = com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig.class
            java.lang.Object r0 = X.C0K4F.LIZIZ(r0, r1)
            com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig r0 = (com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig) r0
            com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager.LIZLLL = r0
        L68:
            com.ss.android.ugc.aweme.im.b2c.api.ConsultingTagGuideConfig r0 = com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager.LIZLLL
            if (r0 != 0) goto Lbe
            r2 = 0
        L6d:
            X.0Ljf r5 = new X.0Ljf
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r6.guideImage
            r5.<init>(r0)
            java.lang.String r0 = "cause_B2CMarkConversationDialog"
            r5.LIZ(r0)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r5.LIZ
            r1 = 1
            r0.setAutoPlayAnimations(r1)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r5.LIZ
            r0.LIZLLL = r2
            r0.LJJIII = r1
            r0.LJJII = r1
            com.bytedance.lighten.core.CircleOptions$Builder r4 = new com.bytedance.lighten.core.CircleOptions$Builder
            r4.<init>()
            X.0zEv r3 = new X.0zEv
            android.content.Context r0 = r6.getContext()
            r1 = 1101004800(0x41a00000, float:20.0)
            float r2 = X.C1300104w8.LIZ(r0, r1)
            android.content.Context r0 = r6.getContext()
            float r1 = X.C1300104w8.LIZ(r0, r1)
            r0 = 0
            r3.<init>(r2, r1, r0, r0)
            r4.LJFF = r3
            com.bytedance.lighten.core.CircleOptions r1 = r4.build()
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r5.LIZ
            r0.LJJ = r1
            X.0O3P r1 = new X.0O3P
            r1.<init>()
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r5.LIZ
            r0.setFrescoDisplayListener(r1)
            com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams r0 = r5.LIZ
            com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper.loadFresco(r0)
            return
        Lbe:
            java.lang.String r2 = r0.getGifUrl()
            goto L6d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.b2c.dialog.B2CMarkConversationDialog.initView():void");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2CMarkConversationDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
        if (baseBottomShareDialog instanceof AlertDialog) {
            dialogType = DialogType.INTERNAL_ALERT;
        } else if ((baseBottomShareDialog instanceof BottomSheetDialog) || (baseBottomShareDialog instanceof com.bytedance.dux.panel.BottomSheetDialog)) {
            dialogType = DialogType.BOTTOM_SHEET;
        } else if (baseBottomShareDialog.getClass().getSimpleName().equals("AwemeCancelableProgressDialog")) {
            dialogType = DialogType.CANCELABLE_PROGRESS_DIALOG;
        } else {
            dialogType = null;
        }
        com.ss.android.ugc.aweme.teen.host.lancet.DialogLancet.addEyeProtectionMaskView(baseBottomShareDialog, dialogType);
        TeenDialogMonitor.INSTANCE.monitorDialogShow(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CMarkConversationDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
        if (GlobalDialogMonitorOpt.LIZ()) {
            if ((baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                C2252541CzJ.LIZIZ.LIZJ(baseBottomShareDialog);
            }
        } else {
            C2252541CzJ c2252541CzJ = C2252541CzJ.LIZIZ;
            if (c2252541CzJ.LIZIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
                c2252541CzJ.LJIIIIZZ(baseBottomShareDialog);
            }
        }
        if (DialogTraceMonitorExp.LIZ() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            C2252541CzJ.LIZIZ.LJIIJJI(baseBottomShareDialog);
        }
        C2252511CzG c2252511CzG = C2252511CzG.LIZIZ;
        if (c2252511CzG.enable() && (baseBottomShareDialog instanceof Dialog) && baseBottomShareDialog != null) {
            c2252511CzG.LIZIZ(new C1865307Ce(baseBottomShareDialog));
        }
    }
}
