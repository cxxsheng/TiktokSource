package com.ss.android.ugc.aweme.im.b2c.dialog;

import X.C1254790ieI;
import X.C1849320y7D;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C555440Ljf;
import X.C559630LqQ;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS48S0200000_36;
import Y.ADListenerS696S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.b2c.api.ConsultingModeGuideConfig;
import com.ss.android.ugc.aweme.im.b2c.manager.EnterpriseModeManager;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.FragmentCompactApi;
import com.ss.android.ugc.aweme.im.sdk.module.session.rips.MessagesFragment3;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class B2CModeGuideDialog extends BaseBottomShareDialog {
    public DuxButton cancelTv;
    public boolean closeFromOp;
    public ImageView closeIv;
    public DmtTextView confirmTv;
    public DmtTextView contentTv;
    public RemoteImageView guideImage;
    public DmtTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a7d;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        Integer style;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        C1866710yZG.LJFF("im_list_evLeadLayer_mv", ((C1849320y7D) C1866710yZG.LIZLLL()).builder());
        ConsultingModeGuideConfig consultingModeGuideConfigLIZ = EnterpriseModeManager.LIZ();
        if (consultingModeGuideConfigLIZ != null && (style = consultingModeGuideConfigLIZ.getStyle()) != null && style.intValue() == 1 && !EnterpriseModeManager.LIZJ()) {
            EnterpriseModeManager.LJIIJ(true, false);
            Object obj = (FragmentCompactApi) RipsDslKt.getRipsService(getMContext(), FragmentCompactApi.class, RipsScene.SessionList);
            if (obj instanceof MessagesFragment3) {
                EnterpriseModeManager.LJII((Fragment) obj);
            } else {
                if (obj != null) {
                    return;
                }
                C559630LqQ.LJFF("force change to b2c EnterpriseMode failed, cannot found MessagesFragment", false, false, false, 14);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        String hintImgUrl;
        String title;
        String description;
        String confirm;
        String cancel;
        super.initView();
        this.guideImage = (RemoteImageView) findViewById(R.id.kdz);
        this.titleTv = (DmtTextView) findViewById(R.id.title);
        this.contentTv = (DmtTextView) findViewById(R.id.content);
        this.cancelTv = (DuxButton) findViewById(R.id.cancel_btn);
        this.confirmTv = (DmtTextView) findViewById(R.id.c_b);
        this.closeIv = (ImageView) findViewById(R.id.close);
        ConsultingModeGuideConfig consultingModeGuideConfigLIZ = EnterpriseModeManager.LIZ();
        String cancel2 = null;
        if (consultingModeGuideConfigLIZ != null) {
            hintImgUrl = consultingModeGuideConfigLIZ.getHintImgUrl();
        } else {
            hintImgUrl = null;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(this.guideImage);
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getContext(), R.drawable.im_icon_b2c_guide);
        if (hintImgUrl != null && hintImgUrl.length() != 0) {
            c555440Ljf.LIZ.LIZLLL = hintImgUrl;
        } else {
            c555440Ljf.LIZ.LJ = R.drawable.im_icon_b2c_guide;
        }
        c555440Ljf.LIZ("cause_B2CModeGuideDialog");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        DmtTextView dmtTextView = this.titleTv;
        if (consultingModeGuideConfigLIZ != null) {
            title = consultingModeGuideConfigLIZ.getTitle();
        } else {
            title = null;
        }
        setTextContent(dmtTextView, title);
        DmtTextView dmtTextView2 = this.contentTv;
        if (consultingModeGuideConfigLIZ != null) {
            description = consultingModeGuideConfigLIZ.getDescription();
        } else {
            description = null;
        }
        setTextContent(dmtTextView2, description);
        DmtTextView dmtTextView3 = this.confirmTv;
        if (consultingModeGuideConfigLIZ != null) {
            confirm = consultingModeGuideConfigLIZ.getConfirm();
        } else {
            confirm = null;
        }
        setTextContent(dmtTextView3, confirm);
        if (consultingModeGuideConfigLIZ != null) {
            cancel = consultingModeGuideConfigLIZ.getCancel();
        } else {
            cancel = null;
        }
        if (TextUtils.isEmpty(cancel)) {
            DuxButton duxButton = this.cancelTv;
            if (duxButton != null) {
                duxButton.setVisibility(8);
            }
        } else {
            DuxButton duxButton2 = this.cancelTv;
            if (duxButton2 != null) {
                duxButton2.setVisibility(0);
            }
            DuxButton duxButton3 = this.cancelTv;
            if (duxButton3 != null) {
                if (consultingModeGuideConfigLIZ != null) {
                    cancel2 = consultingModeGuideConfigLIZ.getCancel();
                }
                duxButton3.setText(cancel2);
            }
        }
        DmtTextView dmtTextView4 = this.confirmTv;
        if (dmtTextView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView4, new ACListenerS48S0200000_36(consultingModeGuideConfigLIZ, this, 4));
        }
        DuxButton duxButton4 = this.cancelTv;
        if (duxButton4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxButton4, new ACListenerS16S0200000_2(consultingModeGuideConfigLIZ, this, 609));
        }
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2345));
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS696S0100000_2(this, 11));
        setCancelable(false);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public B2CModeGuideDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_b2c_dialog_B2CModeGuideDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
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

    private final void setTextContent(DmtTextView dmtTextView, String str) {
        if (TextUtils.isEmpty(str)) {
            if (dmtTextView != null) {
                dmtTextView.setVisibility(8);
            }
        } else {
            if (dmtTextView == null) {
                return;
            }
            dmtTextView.setVisibility(0);
            dmtTextView.setText(str);
        }
    }
}
