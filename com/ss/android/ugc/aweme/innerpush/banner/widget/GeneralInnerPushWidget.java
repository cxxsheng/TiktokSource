package com.ss.android.ugc.aweme.innerpush.banner.widget;

import X.C0XNL;
import X.C2249061Cth;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.banner.widget.model.GeneralPushExtraContent;
import com.ss.android.ugc.aweme.innerpush.mob.InnerPushBizMobUtils;
import com.ss.android.ugc.aweme.innerpush.tools.ExceptionMonitor;
import com.ss.android.ugc.aweme.innerpush.tools.FrescoLoadParamsBuilder;
import com.ss.android.ugc.aweme.innerpush.tools.ImFrescoHelper;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushLog2;
import com.ss.android.ugc.aweme.innerpush.tools.InnerPushModuleTag;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class GeneralInnerPushWidget extends BaseBannerView {
    public static final Companion Companion = new Companion();
    public final FrameLayout avatarContainer;
    public final CircleImageView avatarIv;
    public final View contentView;
    public InnerPushContent curInAppPushMessage;
    public final DmtTextView descriptionTv;
    public GeneralPushExtraContent extraContent;
    public final CircleImageView mAvatarIconIv;
    public final FrameLayout mAvatarIconIvFl;
    public final DmtTextView mDescriptionFirstTv;
    public DmtTextView mPushActionTv;
    public final View mRootView;
    public final DmtTextView nameSecondTv;
    public final DmtTextView nameTag;
    public final DmtTextView nameTv;
    public final Lazy openForcedByDeepLinkList$delegate;
    public final LinearLayout textContainer;

    public static final class Companion {
    }

    public boolean com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        logInAppPushEvent("show");
    }

    private final List<String> getOpenForcedByDeepLinkList() {
        return (List) this.openForcedByDeepLinkList$delegate.getValue();
    }

    public final void recordBtmInfo() throws JSONException {
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        if (innerPushContent != null && innerPushContent.getSchema() != null) {
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            StartNodeInfo startNodeInfo = new StartNodeInfo();
            startNodeInfo.setType("inner_push");
            startNodeInfo.getExtraInfo().putOpt("schema", innerPushContent.getSchema());
            btmSDK.externalEvoke(startNodeInfo);
        }
    }

    public GeneralInnerPushWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1d52, this);
        this.mRootView = viewInflate;
        this.contentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.avatarContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_container);
        this.mAvatarIconIvFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bev);
        this.textContainer = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._0b8_res_0x7f0aabba);
        this.mAvatarIconIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bet);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.nameTag = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rx_);
        this.nameSecondTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rya);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.mDescriptionFirstTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.fxe);
        this.mPushActionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.openForcedByDeepLinkList$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(732));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.banner.widget.GeneralInnerPushWidget.1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1__onClick$___twin___(View view) {
                Integer openByDeepLink;
                GeneralInnerPushWidget generalInnerPushWidget = GeneralInnerPushWidget.this;
                InnerPushContent innerPushContent = generalInnerPushWidget.curInAppPushMessage;
                if (innerPushContent != null) {
                    try {
                        generalInnerPushWidget.logInAppPushEvent("click");
                        generalInnerPushWidget.recordBtmInfo();
                        if (generalInnerPushWidget.forceOpenByDeepLink(innerPushContent.getBusinessType())) {
                            generalInnerPushWidget.openByDeepLink(innerPushContent.getSchema());
                            return;
                        }
                        GeneralPushExtraContent generalPushExtraContent = generalInnerPushWidget.extraContent;
                        boolean z = false;
                        if (generalPushExtraContent != null && (openByDeepLink = generalPushExtraContent.getOpenByDeepLink()) != null && openByDeepLink.intValue() == 1) {
                            z = true;
                        }
                        if (z) {
                            generalInnerPushWidget.openByDeepLink(innerPushContent.getSchema());
                            InnerPushModuleTag innerPushModuleTag = InnerPushModuleTag.GENERAL;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("openByDeeplink : ");
                            sb.append(innerPushContent.getBusinessType());
                            InnerPushLog2.i(innerPushModuleTag, StringBuilderCache.release(sb), null);
                            return;
                        }
                        C2249061Cth.LIZLLL();
                        boolean zLJIIJJI = C2249061Cth.LJFF.LJIIJJI(null, innerPushContent.getSchema());
                        InnerPushModuleTag innerPushModuleTag2 = InnerPushModuleTag.GENERAL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("router open result: ");
                        sb2.append(zLJIIJJI);
                        sb2.append(" with url: ");
                        sb2.append(innerPushContent.getSchema());
                        InnerPushLog2.i(innerPushModuleTag2, StringBuilderCache.release(sb2), null);
                        if (!zLJIIJJI) {
                            generalInnerPushWidget.openByDeepLink(innerPushContent.getSchema());
                        }
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.GeneralInnerPushWidget$1", "com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1__onClick$___twin___", "java/lang/Throwable", ProfileManager.VERSION);
                        ExceptionMonitor.INSTANCE.report("OnClickCustomInnerPushWidget", innerPushContent.getBusinessType(), th, innerPushContent.toString());
                    }
                }
            }

            public static void com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                } else {
                    OperateMonitor.onClick(view, anonymousClass1.getClass().getName());
                    com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(anonymousClass1, view);
                }
            }

            public static void com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(AnonymousClass1 anonymousClass1, View view) {
                String simpleName;
                anonymousClass1.com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(anonymousClass1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.w.GeneralInnerPushWidget$1", "com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInAppPushEvent("slide_up");
        }
    }

    public final boolean forceOpenByDeepLink(String str) {
        return CollectionsKt___CollectionsKt.contains(getOpenForcedByDeepLinkList(), str);
    }

    public final void logInAppPushEvent(String str) {
        InnerPushBizMobUtils.INSTANCE.logGeneralInnerPush(this.curInAppPushMessage, str, getInnerPushRequestId());
    }

    private final void bindAvatarIcon(String str) {
        this.mAvatarIconIvFl.setVisibility(0);
        FrescoLoadParamsBuilder frescoLoadParamsBuilder = new FrescoLoadParamsBuilder(this.mAvatarIconIv);
        frescoLoadParamsBuilder.setUrl(str);
        ImFrescoHelper.loadFresco(frescoLoadParamsBuilder.build());
    }

    private final GeneralPushExtraContent getExtContentFromExtStr(String str) {
        try {
            return (GeneralPushExtraContent) GsonUtil.fromJson(str, GeneralPushExtraContent.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.gen18", "gext1con2fext1str2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    private final void showAvatarIfNeed(String str) {
        if (TextUtils.isEmpty(str)) {
            this.avatarContainer.setVisibility(8);
        } else {
            ImFrescoHelper.bindAvatar(this.avatarIv, str, false, "innerpush");
        }
    }

    private final void showAvatarIconIfNeed(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                Intrinsics.checkNotNull(str);
                bindAvatarIcon(str);
                return;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.gen18", "savicifnee", "java/lang/Throwable", ProfileManager.VERSION);
                return;
            }
        }
        this.mAvatarIconIvFl.setVisibility(8);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof InnerPushContent)) {
            return;
        }
        InnerPushContent innerPushContent = (InnerPushContent) content;
        showAvatarIfNeed(innerPushContent.getAvatarUrl());
        DmtTextView nameTv = this.nameTv;
        Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
        showTextViewIfNeed(nameTv, innerPushContent.getTitle());
        DmtTextView descriptionTv = this.descriptionTv;
        Intrinsics.checkNotNullExpressionValue(descriptionTv, "descriptionTv");
        showTextViewIfNeed(descriptionTv, (String) innerPushContent.getDescription());
        this.curInAppPushMessage = innerPushContent;
        extComponentsFromExtraStr(innerPushContent.getExtraStr());
    }

    private final void extComponentsFromExtraStr(String str) {
        String extraStr;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        InnerPushContent innerPushContent = this.curInAppPushMessage;
        if (innerPushContent != null) {
            extraStr = innerPushContent.getExtraStr();
        } else {
            extraStr = null;
        }
        GeneralPushExtraContent extContentFromExtStr = getExtContentFromExtStr(extraStr);
        this.extraContent = extContentFromExtStr;
        if (extContentFromExtStr != null) {
            if (this.nameTv.getVisibility() == 8) {
                DmtTextView nameTv = this.nameTv;
                Intrinsics.checkNotNullExpressionValue(nameTv, "nameTv");
                showTextViewIfNeed(nameTv, extContentFromExtStr.getExtTitle());
            } else {
                DmtTextView nameSecondTv = this.nameSecondTv;
                Intrinsics.checkNotNullExpressionValue(nameSecondTv, "nameSecondTv");
                showTextViewIfNeed(nameSecondTv, extContentFromExtStr.getExtTitle());
            }
            DmtTextView nameTag = this.nameTag;
            Intrinsics.checkNotNullExpressionValue(nameTag, "nameTag");
            showTextViewIfNeed(nameTag, extContentFromExtStr.getExtTag());
            DmtTextView mDescriptionFirstTv = this.mDescriptionFirstTv;
            Intrinsics.checkNotNullExpressionValue(mDescriptionFirstTv, "mDescriptionFirstTv");
            showTextViewIfNeed(mDescriptionFirstTv, extContentFromExtStr.getExtContent());
            DmtTextView mPushActionTv = this.mPushActionTv;
            Intrinsics.checkNotNullExpressionValue(mPushActionTv, "mPushActionTv");
            showTextViewIfNeed(mPushActionTv, extContentFromExtStr.getExtButtonText());
            showAvatarIconIfNeed(extContentFromExtStr.getExtImageUrl());
        }
    }

    public final void openByDeepLink(String str) {
        if (str != null) {
            try {
                Intent intent = new Intent(getContext(), DeepLinkServiceImpl.LIZ().DeepLinkHandlerActivity_class());
                intent.setData(Uri.parse(str));
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DeepLinkServiceImpl.LIZ().deeplink(currentActivity, intent, DeepLinkEnv$FromScene.INNER_PUSH);
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.inn.ban.w.gen18", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                InnerPushContent innerPushContent = this.curInAppPushMessage;
                if (innerPushContent != null) {
                    ExceptionMonitor.INSTANCE.report("openByDeepLink", innerPushContent.getBusinessType(), th, innerPushContent.toString());
                } else {
                    InnerPushLog2.e(InnerPushModuleTag.ERROR, "openByDeepLink error", null, th);
                }
            }
        }
    }

    private final void showTextViewIfNeed(DmtTextView dmtTextView, String str) {
        if (!TextUtils.isEmpty(str)) {
            dmtTextView.setVisibility(0);
            dmtTextView.setText(str);
        } else {
            dmtTextView.setVisibility(8);
        }
    }

    public final void setLeftMargin(View view, int i) {
        if (view == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.leftMargin = i;
        marginLayoutParams.setMarginStart(i);
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(GeneralInnerPushWidget generalInnerPushWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(generalInnerPushWidget.com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, generalInnerPushWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.ban.w.gen18", "com_ss_android_ugc_aweme_innerpush_banner_widget_GeneralInnerPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
