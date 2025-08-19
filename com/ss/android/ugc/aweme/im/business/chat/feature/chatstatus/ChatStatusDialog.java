package com.ss.android.ugc.aweme.im.business.chat.feature.chatstatus;

import X.C0FQE;
import X.C1254790ieI;
import X.C1435805cv;
import X.C15LD;
import X.C15LF;
import X.C1754050vdY;
import X.C1865307Ce;
import X.C1866710yZG;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C555440Ljf;
import Y.ACListenerS40S0100000_2;
import android.app.Dialog;
import android.content.Context;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.AutoRTLImageView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.abtest.ImPresentStateConfig;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ChatStatusDialog extends BaseBottomShareDialog {
    public static final C15LF Companion = new Object() { // from class: X.15LF
    };
    public ImageView closeIv;
    public DmtTextView confirmTv;
    public DmtTextView contentTv;
    public DmtTextView titleTv;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d1a93;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    private final void logEvent() {
        C1866710yZG.LJFF("show_chat_realtime_status_dialog", C1866710yZG.LIZLLL().builder());
    }

    private final void initListener() {
        ImageView imageView = this.closeIv;
        if (imageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(imageView, new ACListenerS40S0100000_2(this, 2368));
        }
        DmtTextView dmtTextView = this.confirmTv;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS40S0100000_2(this, 2369));
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        int i = UserChatStateManager.a;
        C1754050vdY.LJ().LIZ.storeBoolean("show_presence_pop_window", true);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        this.titleTv = (DmtTextView) findViewById(R.id.title);
        this.contentTv = (DmtTextView) findViewById(R.id.content);
        this.confirmTv = (DmtTextView) findViewById(R.id.c_b);
        this.closeIv = (ImageView) findViewById(R.id.close);
        bindView();
        initListener();
        logEvent();
    }

    private final void bindView() {
        CharSequence text;
        String strLIZ;
        String strLIZIZ;
        String strLIZJ;
        loadUserAvatar((AutoRTLImageView) findViewById(R.id.avatar), C0FQE.LIZIZ().getAvatarThumb());
        DmtTextView dmtTextView = this.titleTv;
        String string = null;
        if (dmtTextView != null) {
            C15LD c15ldLIZ = ImPresentStateConfig.LIZ().LIZ();
            if (c15ldLIZ != null) {
                strLIZJ = c15ldLIZ.LIZJ();
            } else {
                strLIZJ = null;
            }
            dmtTextView.setText(strLIZJ);
        }
        DmtTextView dmtTextView2 = this.contentTv;
        if (dmtTextView2 != null) {
            C15LD c15ldLIZ2 = ImPresentStateConfig.LIZ().LIZ();
            if (c15ldLIZ2 != null) {
                strLIZIZ = c15ldLIZ2.LIZIZ();
            } else {
                strLIZIZ = null;
            }
            dmtTextView2.setText(strLIZIZ);
        }
        DmtTextView dmtTextView3 = this.confirmTv;
        if (dmtTextView3 != null) {
            C15LD c15ldLIZ3 = ImPresentStateConfig.LIZ().LIZ();
            if (c15ldLIZ3 != null) {
                strLIZ = c15ldLIZ3.LIZ();
            } else {
                strLIZ = null;
            }
            dmtTextView3.setText(strLIZ);
        }
        DmtTextView dmtTextView4 = this.confirmTv;
        if (dmtTextView4 != null && (text = dmtTextView4.getText()) != null) {
            string = text.toString();
        }
        C1435805cv.LIZJ(dmtTextView4, string);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatStatusDialog(Context context) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_chatstatus_ChatStatusDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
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

    private final void loadUserAvatar(AutoRTLImageView autoRTLImageView, UrlModel urlModel) {
        if (autoRTLImageView == null) {
            return;
        }
        if (urlModel == null) {
            autoRTLImageView.setImageResource(R.drawable.im_ic_img_signin_defaultavatar);
            return;
        }
        C555440Ljf c555440Ljf = new C555440Ljf(autoRTLImageView);
        c555440Ljf.LIZ("cause_ChatStatusDialog");
        c555440Ljf.LIZ.setUrlModel(urlModel);
        c555440Ljf.LIZ.LJJIIZ = ContextCompat.getDrawable(getContext(), R.drawable.im_ic_img_signin_defaultavatar);
        CircleOptions.Builder builder = new CircleOptions.Builder();
        builder.roundAsCircle(true);
        CircleOptions circleOptionsBuild = builder.build();
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LJJ = circleOptionsBuild;
        ImFrescoHelper.LJJIJIIJI(frescoLoadParams);
    }
}
