package com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush;

import X.C0FF8;
import X.C0HDD;
import X.C0XNL;
import X.C1254790ieI;
import X.C1373505Ja;
import X.C1451405fR;
import X.C15NS;
import X.C1723450uqC;
import X.C1740710vI2;
import X.C1747110vSM;
import X.C1865307Ce;
import X.C20537315Hs;
import X.C20537715Hw;
import X.C20553215Nv;
import X.C2252511CzG;
import X.C2252541CzJ;
import Y.ACListenerS50S0100000_13;
import Y.ADListenerS722S0100000_42;
import android.app.Dialog;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.dialog.AlertDialog;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scalpel.scenemanager.lancet.common.DialogLancet;
import com.google.android.material.bottomsheet.BottomSheetDialog;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.DialogTraceMonitorExp;
import com.ss.android.ugc.aweme.homepage.dialog.ab.GlobalDialogMonitorOpt;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.strategy.OpenPushContinuesChatStrategy;
import com.ss.android.ugc.aweme.im.sdk.abtest.ContinueChatTextColorSetting;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuide;
import com.ss.android.ugc.aweme.im.sdk.notification.bean.guide.PushGuideManager;
import com.ss.android.ugc.aweme.im.service.experiment.PushGuideMigrateExperiment;
import com.ss.android.ugc.aweme.im.service.openpush.DefaultIMOpenPushService;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.constant.DialogType;
import com.ss.android.ugc.aweme.teen.host.utils.TeenDialogMonitor;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ImContinuesChatOpenPushTipDialog extends BaseBottomShareDialog {
    public static boolean clickToOpenPush;
    public final String convId;
    public final EnterFrom from;
    public final String secUid;
    public static final C20537315Hs Companion = new C20537315Hs();
    public static final String pushGuideTag = "im_continues_chat_open_push_guide";
    public static final String logTag = "im_continues_chat_open_push";
    public static final String TAG = "ImContinuesChatOpenPushTipDialog";

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public int getContentResId() {
        return R.layout.__res_0x7f0d179c;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final String getConvId() {
        return this.convId;
    }

    public final EnterFrom getFrom() {
        return this.from;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes13.dex */
    public static final class EnterFrom {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ EnterFrom[] $VALUES;
        public static final EnterFrom ENTER_CHAT_ROOM;
        public static final EnterFrom FLAME_ON;

        public static EnumEntries<EnterFrom> getEntries() {
            return $ENTRIES;
        }

        public static EnterFrom[] values() {
            return (EnterFrom[]) $VALUES.clone();
        }

        static {
            EnterFrom enterFrom = new EnterFrom("ENTER_CHAT_ROOM", 0);
            ENTER_CHAT_ROOM = enterFrom;
            EnterFrom enterFrom2 = new EnterFrom("FLAME_ON", 1);
            FLAME_ON = enterFrom2;
            EnterFrom[] enterFromArr = {enterFrom, enterFrom2};
            $VALUES = enterFromArr;
            $ENTRIES = EnumEntriesKt.enumEntries(enterFromArr);
        }

        public static EnterFrom valueOf(String str) {
            return (EnterFrom) Enum.valueOf(EnterFrom.class, str);
        }

        public EnterFrom(String str, int i) {
        }
    }

    private final void bindIMUser() {
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = this.secUid;
        c0ff8.LIZJ(TAG);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS926S0100000_42(this, 239));
    }

    private final void setOnClickListener() {
        View viewFindViewById = findViewById(R.id.m4w);
        if (viewFindViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById, new ACListenerS50S0100000_13(this, 108));
        }
        View viewFindViewById2 = findViewById(R.id._1tz_res_0x7f0ab4e6);
        if (viewFindViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById2, new ACListenerS50S0100000_13(this, 109));
        }
        View viewFindViewById3 = findViewById(R.id._1t0_res_0x7f0ab4e7);
        if (viewFindViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewFindViewById3, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.im.business.chat.feature.continueschat.dialog.openpush.ImContinuesChatOpenPushTipDialog.setOnClickListener.3
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, AnonymousClass3.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(AnonymousClass3 anonymousClass3, View view) {
                    String simpleName;
                    anonymousClass3.getClass();
                    if (!C1373505Ja.LIZIZ(view, 500L)) {
                        StringBuilder sb = StringBuilderCache.get();
                        ImContinuesChatOpenPushTipDialog.Companion.getClass();
                        sb.append(ImContinuesChatOpenPushTipDialog.logTag);
                        sb.append(' ');
                        sb.append(ImContinuesChatOpenPushTipDialog.TAG);
                        sb.append(" click to open push");
                        IMLog.i(StringBuilderCache.release(sb));
                        C1747110vSM c1747110vSM = new C1747110vSM();
                        new ALambdaS926S0100000_42(ImContinuesChatOpenPushTipDialog.this, ReportExperiment.MASK_REPORT);
                        c1747110vSM.LIZ = new ALambdaS873S0100000_42(ImContinuesChatOpenPushTipDialog.this, 294);
                        DefaultIMOpenPushService.LJIILIIL().LJIIIIZZ(c1747110vSM);
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(anonymousClass3.toString());
                            sb2.append(',');
                            if (view == null) {
                                simpleName = null;
                            } else {
                                simpleName = view.getClass().getSimpleName();
                            }
                            sb2.append(simpleName);
                            sb2.append(',');
                            sb2.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb2.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.fea.con47.di.openpush.ImContinuesChatOpenPushTipDialog$setOnClickListener$3", "com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog$setOnClickListener$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void initView() {
        super.initView();
        ImageView imageView = (ImageView) findViewById(R.id.m40);
        if (imageView != null) {
            imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(logTag);
        sb.append(' ');
        sb.append(TAG);
        sb.append(" init view");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        setOnClickListener();
        bindIMUser();
        setViewBaseOnFlameStatues();
    }

    public final void setNoticeIcon() {
        View viewFindViewById = findViewById(R.id.m40);
        C20553215Nv c20553215Nv = C20553215Nv.LIZIZ;
        StreakState streakState = StreakState.LIGHT;
        WeakReference weakReference = new WeakReference(viewFindViewById);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cause_");
        sb.append("ImContinuesChatOpenPushTipDialog");
        c20553215Nv.LJJIJ(new C15NS(streakState, weakReference, StringBuilderCache.release(sb)));
    }

    public final void setNoticeTextColor() {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        String str;
        TextView textView = (TextView) findViewById(R.id.m41);
        if (textView != null) {
            Map<String, String> map = ContinueChatTextColorSetting.LIZ;
            Map map2 = (Map) ContinueChatTextColorSetting.LIZIZ.getValue();
            if (map2 != null && (str = (String) map2.get(LiveAudienceAvatarConfig.DEFAULT)) != null) {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str);
            } else {
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060198);
            }
            textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.group.view.BaseBottomShareDialog
    public void onHostResume() {
        if (C0HDD.LIZJ(C1740710vI2.LIZJ()) && clickToOpenPush) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(logTag);
            sb.append(' ');
            sb.append(TAG);
            sb.append(" dialog on resume, dismiss it");
            IMLog.i(StringBuilderCache.release(sb));
            DuxToast.showText(C1740710vI2.LIZJ(), getContext().getString(R.string.__res_0x7f1146fd));
            PushGuideManager.LJII(PushGuideManager.LIZ, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("receive_push_range", 3)));
            if (!PushGuideMigrateExperiment.LIZ()) {
                logShowReasonToRemidShow("open");
            }
            C1451405fR.LIZIZ(this);
        }
    }

    @Override // com.google.android.material.bottomsheet.BottomSheetDialog, android.app.Dialog
    public void show() {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(this);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(logTag);
        sb.append(' ');
        sb.append(TAG);
        sb.append(" set show");
        IMLog.LIZJ(StringBuilderCache.release(sb));
        PushGuideManager pushGuideManager = PushGuideManager.LIZ;
        String str = pushGuideTag;
        pushGuideManager.getClass();
        PushGuide pushGuideLJIIJ = PushGuideManager.LJIIJ(str);
        if (pushGuideLJIIJ != null) {
            pushGuideLJIIJ.LJIILLIIL();
            PushGuideManager.LJIJJ(pushGuideLJIIJ.LJFF());
            logShowReasonToRemidShow("show");
        }
        DefaultIMOpenPushService.LJIILIIL().LJIIJ("show", "flame");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(this, new ADListenerS722S0100000_42(this, 8));
    }

    private final void setViewBaseOnFlameStatues() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.convId);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(logTag);
            sb.append(' ');
            sb.append(TAG);
            sb.append(" can not get coversation");
            IMLog.LIZJ(StringBuilderCache.release(sb));
        }
        OpenPushContinuesChatStrategy.LIZ.getClass();
        OpenPushContinuesChatStrategy openPushContinuesChatStrategyLIZ = C20537715Hw.LIZ(conversationLJII);
        TextView textView = (TextView) findViewById(R.id.tv_title);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(openPushContinuesChatStrategyLIZ.LJIIIIZZ(context));
        TextView textView2 = (TextView) findViewById(R.id.yb6);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        textView2.setText(openPushContinuesChatStrategyLIZ.LJII(context2));
        View viewFindViewById = findViewById(R.id.m4z);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        viewFindViewById.setBackground(openPushContinuesChatStrategyLIZ.LJ(context3));
        TextView textView3 = (TextView) findViewById(R.id.m41);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        textView3.setText(openPushContinuesChatStrategyLIZ.LJFF(context4, conversationLJII));
        ViewGroup.LayoutParams layoutParams = findViewById(R.id.m4z).getLayoutParams();
        Context context5 = getContext();
        Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
        layoutParams.width = DuxUnitExtensionKt.LJII(openPushContinuesChatStrategyLIZ.LIZLLL(context5));
        Context context6 = getContext();
        Intrinsics.checkNotNullExpressionValue(context6, "getContext(...)");
        openPushContinuesChatStrategyLIZ.LIZJ(context6);
        layoutParams.height = DuxUnitExtensionKt.LJII(32.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(findViewById(R.id.m4z), layoutParams);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        super.show();
        DialogLancet.injectIfEnable(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(baseBottomShareDialog);
        C1254790ieI.LIZ(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        Intrinsics.checkNotNull(baseBottomShareDialog, "null cannot be cast to non-null type android.app.Dialog");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToDialog(baseBottomShareDialog);
        }
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(baseBottomShareDialog);
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(BaseBottomShareDialog baseBottomShareDialog) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        } else {
            ModalEventMonitor.record(3, baseBottomShareDialog.getClass().getName());
            INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show(baseBottomShareDialog);
        }
    }

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        DialogType dialogType;
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow(baseBottomShareDialog);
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

    public static void INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show(BaseBottomShareDialog baseBottomShareDialog) {
        INVOKESPECIAL_com_ss_android_ugc_aweme_im_business_chat_feature_continueschat_dialog_openpush_ImContinuesChatOpenPushTipDialog_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(baseBottomShareDialog);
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

    public final void logShowReasonToRemidShow(String str) {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.convId);
        if (conversationLJII == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(logTag);
            sb.append(' ');
            sb.append(TAG);
            sb.append(" can not get coversation In log mob");
            IMLog.LIZJ(StringBuilderCache.release(sb));
            return;
        }
        OpenPushContinuesChatStrategy.LIZ.getClass();
        OpenPushContinuesChatStrategy openPushContinuesChatStrategyLIZ = C20537715Hw.LIZ(conversationLJII);
        C20537315Hs c20537315Hs = Companion;
        String strLJI = openPushContinuesChatStrategyLIZ.LJI();
        c20537315Hs.getClass();
        C20537315Hs.LIZIZ(str, strLJI, "unknown");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImContinuesChatOpenPushTipDialog(Context context, String str, String str2, EnterFrom from) {
        super(context, R.style.__res_0x7f1208c9);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(from, "from");
        this.secUid = str;
        this.convId = str2;
        this.from = from;
    }
}
