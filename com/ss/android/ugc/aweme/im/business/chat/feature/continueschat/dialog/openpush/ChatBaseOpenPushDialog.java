package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush;

import X.C0FF8;
import X.C0HDD;
import X.C0XNL;
import X.C1254790ieI;
import X.C1373505Ja;
import X.C1451405fR;
import X.C14UL;
import X.C15LA;
import X.C1740710vI2;
import X.C1747110vSM;
import X.C1865307Ce;
import X.C2252511CzG;
import X.C2252541CzJ;
import X.C387380F0r;
import X.InterfaceC371120Ea3;
import Y.ACListenerS50S0100000_13;
import Y.ADListenerS722S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideScene;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideMigrateExperiment;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.awemepushapi.PushGuideHeaderContentModel;
import com.ss.android.ugc.awemepushapi.PushGuideMessage;
import com.ss.android.ugc.exview.ImImageView;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ChatBaseOpenPushDialog extends BaseBottomShareDialog {
    public static final C15LA Companion = new Object() { // from class: X.15LA
    };
    public boolean clickToOpenPush;
    public final String enterFrom;
    public PushGuide pushGuide;
    public final PushGuideMessage pushGuideMsg;
    public final String secUid;

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d179d;
    }

    public final String getSource() {
        return "ChatBaseOpenPushDialog";
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final int getSmallIconResId() {
        PushGuideMessage pushGuideMessage = this.pushGuideMsg;
        if (pushGuideMessage != null) {
            return pushGuideMessage.getIconResId();
        }
        return R.drawable.im_push_tip_dialog_blue_bell;
    }

    private final void setOnClickListener() {
        View viewFindViewById = findViewById(R.id._1to_res_0x7f0ab4da);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(this, 106));
        }
        View viewFindViewById2 = findViewById(R.id.tv_button_2);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ChatBaseOpenPushDialog.setOnClickListener.2
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass2.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass2 anonymousClass2, View view) {
                    String simpleName;
                    anonymousClass2.getClass();
                    if (!C1373505Ja.LIZIZ(view, 500L)) {
                        C1747110vSM c1747110vSM = new C1747110vSM();
                        new ALambdaS920S0100000_36(ChatBaseOpenPushDialog.this, 104);
                        c1747110vSM.LIZ = new ALambdaS867S0100000_36(ChatBaseOpenPushDialog.this, 270);
                        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",2,");
                            sb.append(anonymousClass2.toString());
                            sb.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.ChatBaseOpenPushDialog$setOnClickListener$2", "com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog$setOnClickListener$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        View viewFindViewById3 = findViewById(R.id.m4w);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new ACListenerS50S0100000_13(this, 107));
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = this.enterFrom;
        pushGuideManager.getClass();
        this.pushGuide = PushGuideManager.LJIIJ(str);
        bindView();
        setOnClickListener();
        DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "close_friend");
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        PushGuide pushGuide = this.pushGuide;
        if (pushGuide != null) {
            pushGuide.LJIILLIIL();
        }
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = this.enterFrom;
        pushGuideManager.getClass();
        PushGuideManager.LJIJJ(str);
        C14UL.LIZJ(PushGuideScene.CHAT);
        logShowReasonToRemindShow("show");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 7));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void onHostResume() {
        if (C0HDD.LIZJ(C1740710vI2.LIZJ()) && this.clickToOpenPush) {
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("receive_push_range", 3)));
            if (!PushGuideMigrateExperiment.LIZ()) {
                logShowReasonToRemindShow("open");
                DuxToast.showText(C1740710vI2.LIZJ(), getContext().getString(R.string.__res_0x7f1146fd));
            }
            PushGuide pushGuide = this.pushGuide;
            if (pushGuide != null) {
                pushGuide.LJ();
            }
        }
        if (this.clickToOpenPush) {
            C1451405fR.LIZIZ(this);
        }
    }

    private final void bindView() {
        PushGuideHeaderContentModel pushGuideHeaderContentModel;
        String leftBtnText;
        String content;
        String title;
        List<PushGuideHeaderContentModel> headerContentModels;
        PushGuideMessage pushGuideMessage = this.pushGuideMsg;
        String rightBtnText = null;
        if (pushGuideMessage != null && (headerContentModels = pushGuideMessage.getHeaderContentModels()) != null) {
            pushGuideHeaderContentModel = (PushGuideHeaderContentModel) CollectionsKt___CollectionsKt.first((List) headerContentModels);
        } else {
            pushGuideHeaderContentModel = null;
        }
        TextView textView = (TextView) findViewById(R.id.tv_title);
        if (textView != null) {
            if (pushGuideHeaderContentModel != null) {
                title = pushGuideHeaderContentModel.getTitle();
            } else {
                title = null;
            }
            textView.setText(title);
        }
        TextView textView2 = (TextView) findViewById(R.id.yb6);
        if (textView2 != null) {
            if (pushGuideHeaderContentModel != null) {
                content = pushGuideHeaderContentModel.getContent();
            } else {
                content = null;
            }
            textView2.setText(content);
        }
        TextView textView3 = (TextView) findViewById(R.id._1to_res_0x7f0ab4da);
        if (textView3 != null) {
            PushGuideMessage pushGuideMessage2 = this.pushGuideMsg;
            if (pushGuideMessage2 != null) {
                leftBtnText = pushGuideMessage2.getLeftBtnText();
            } else {
                leftBtnText = null;
            }
            textView3.setText(leftBtnText);
        }
        TextView textView4 = (TextView) findViewById(R.id.tv_button_2);
        if (textView4 != null) {
            PushGuideMessage pushGuideMessage3 = this.pushGuideMsg;
            if (pushGuideMessage3 != null) {
                rightBtnText = pushGuideMessage3.getRightBtnText();
            }
            textView4.setText(rightBtnText);
        }
        bindAvatar(pushGuideHeaderContentModel);
        ImImageView imImageView = (ImImageView) findViewById(R.id.ylu);
        if (imImageView != null) {
            imImageView.setImageResource(getSmallIconResId());
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public final void logShowReasonToRemindShow(String str) {
        PushGuide pushGuide = this.pushGuide;
        if (pushGuide != null) {
            PushGuideManager.LJIILJJIL(PushGuideManager.LIZ, pushGuide, str, null, null, null, null, null, 124);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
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

    private final void bindAvatar(PushGuideHeaderContentModel pushGuideHeaderContentModel) {
        String avatarUrl;
        ALambdaS926S0100000_42 aLambdaS926S0100000_42 = new ALambdaS926S0100000_42(this, 238);
        String avatarUrl2 = null;
        if (pushGuideHeaderContentModel != null) {
            avatarUrl = pushGuideHeaderContentModel.getAvatarUrl();
        } else {
            avatarUrl = null;
        }
        if (TextUtils.isEmpty(avatarUrl)) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZIZ = this.secUid;
            c0ff8.LIZJ(getSource());
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS892S0100000_8(aLambdaS926S0100000_42, (Function1<? super InterfaceC371120Ea3, C387380F0r>) 179));
            return;
        }
        if (pushGuideHeaderContentModel != null) {
            avatarUrl2 = pushGuideHeaderContentModel.getAvatarUrl();
        }
        aLambdaS926S0100000_42.invoke(avatarUrl2);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ChatBaseOpenPushDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChatBaseOpenPushDialog(Context context, String str, String enterFrom, PushGuideMessage pushGuideMessage) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.secUid = str;
        this.enterFrom = enterFrom;
        this.pushGuideMsg = pushGuideMessage;
    }
}
