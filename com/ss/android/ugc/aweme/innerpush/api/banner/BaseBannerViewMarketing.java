package com.ss.android.ugc.aweme.innerpush.api.banner;

import X.C0XNL;
import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushMarketingThemeColorSettings;
import com.ss.android.ugc.aweme.innerpush.api.handler.AbsBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.InnerPushServiceHandler;
import com.ss.android.ugc.aweme.innerpush.api.handler.LocalBaseInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushTemplateInfo;
import com.ss.android.ugc.aweme.innerpush.api.model.MarketingBannerBuildParams;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public abstract class BaseBannerViewMarketing extends BaseBannerView {
    public final IInnerPushHandler innerPushHandler;
    public BannerImgRes mContentLeftBg;
    public BannerImgRes mContentRightBg;
    public String mFrontDesc;
    public String mFrontTitleLeft;
    public String mFrontTitleRight;
    public BannerImgRes mFullBg;
    public String mHeader;
    public BannerImgRes mHeaderIcon;
    public String mMainDesc;
    public BannerImgRes mMainDescIcon;
    public String mMainTitle;
    public BannerImgRes mMainTitleIcon;
    public String mMarketingStyle;
    public Function0<Unit> mRootViewClickListener;
    public String mTailAction;
    public Function0<Unit> mTailActionClickListener;
    public String mThemeColor;
    public NormativeBannerMobParams packedMobParams;

    public abstract void bindBannerContent(BannerInfo bannerInfo);

    public boolean com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public abstract NormativeBannerMobParams providerMobParams();

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    public final IInnerPushHandler getInnerPushHandler() {
        return this.innerPushHandler;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        logInnerPushEvent("show");
    }

    private final NormativeBannerMobParams assembleMobParams() {
        NormativeBannerMobParams normativeBannerMobParamsProviderMobParams = providerMobParams();
        normativeBannerMobParamsProviderMobParams.setBannerCenterRequestId(getInnerPushRequestId());
        if (normativeBannerMobParamsProviderMobParams.getInnerPushMessage() == null) {
            IInnerPushHandler iInnerPushHandler = this.innerPushHandler;
            if (iInnerPushHandler instanceof AbsBaseInnerPushHandler) {
                normativeBannerMobParamsProviderMobParams.setInnerPushMessage(((AbsBaseInnerPushHandler) iInnerPushHandler).getLastShowMsg());
            }
        }
        if (this.innerPushHandler instanceof LocalBaseInnerPushHandler) {
            normativeBannerMobParamsProviderMobParams.getGeneralParams().put("template_id", String.valueOf(((LocalBaseInnerPushHandler) this.innerPushHandler).templateID()));
            normativeBannerMobParamsProviderMobParams.getGeneralParams().put("group_tag", ((LocalBaseInnerPushHandler) this.innerPushHandler).imcGroup());
            normativeBannerMobParamsProviderMobParams.getGeneralParams().put("type_tag", ((LocalBaseInnerPushHandler) this.innerPushHandler).imcType());
        }
        this.packedMobParams = normativeBannerMobParamsProviderMobParams;
        return normativeBannerMobParamsProviderMobParams;
    }

    private final void addContentView() {
        View viewBindLayout;
        assembleMobParams();
        MarketingBannerBuildParams marketingBannerBuildParams = new MarketingBannerBuildParams("", "#FF3344", "", new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), "", "", "", "", new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), "", new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0), "", null, null);
        marketingBannerBuildParams.setMarketingStyle(this.mMarketingStyle);
        marketingBannerBuildParams.setThemeColor(this.mThemeColor);
        marketingBannerBuildParams.setHeader(this.mHeader);
        marketingBannerBuildParams.setHeaderIcon(this.mHeaderIcon);
        marketingBannerBuildParams.setFullBg(this.mFullBg);
        marketingBannerBuildParams.setContentLeftBg(this.mContentLeftBg);
        marketingBannerBuildParams.setContentRightBg(this.mContentRightBg);
        marketingBannerBuildParams.setFrontTitleLeft(this.mFrontTitleLeft);
        marketingBannerBuildParams.setFrontTitleRight(this.mFrontTitleRight);
        marketingBannerBuildParams.setFrontDesc(this.mFrontDesc);
        marketingBannerBuildParams.setMainTitle(this.mMainTitle);
        marketingBannerBuildParams.setMainTitleIcon(this.mMainTitleIcon);
        marketingBannerBuildParams.setMainDesc(this.mMainDesc);
        marketingBannerBuildParams.setMainDescIcon(this.mMainDescIcon);
        marketingBannerBuildParams.setTailAction(this.mTailAction);
        marketingBannerBuildParams.setRootViewClickListener(new ALambdaS890S0100000_6(this, 693));
        marketingBannerBuildParams.setTailActionClickListener(new ALambdaS837S0100000_6(this, 303));
        InnerPushServiceHandler innerPushServiceHandler = InnerPushServiceHandler.INSTANCE;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        BaseNormativeBanner baseNormativeBannerBuildNormativeBanner = innerPushServiceHandler.buildNormativeBanner(context, this.mMarketingStyle);
        if (baseNormativeBannerBuildNormativeBanner != null && (viewBindLayout = baseNormativeBannerBuildNormativeBanner.bindLayout(marketingBannerBuildParams)) != null) {
            addView(viewBindLayout);
        }
    }

    public final void setRootViewClickListener(Function0<Unit> function0) {
        this.mRootViewClickListener = function0;
    }

    public final void setTailActionClickListener(Function0<Unit> function0) {
        this.mTailActionClickListener = function0;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInnerPushEvent("slide_up");
        }
    }

    public final void setContentLeftBg(int i) {
        this.mContentLeftBg.setRes(i);
    }

    public final void setContentRightBg(int i) {
        this.mContentRightBg.setRes(i);
    }

    public final void setFrontDesc(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.mFrontDesc = desc;
    }

    public final void setFrontTitleLeft(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mFrontTitleLeft = title;
    }

    public final void setFrontTitleRight(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mFrontTitleRight = title;
    }

    public final void setFullBg(int i) {
        this.mFullBg.setRes(i);
    }

    public final void setHeader(String header) {
        Intrinsics.checkNotNullParameter(header, "header");
        this.mHeader = header;
    }

    public final void setHeaderIcon(int i) {
        this.mHeaderIcon.setRes(i);
    }

    public final void setMainDesc(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        this.mMainDesc = desc;
    }

    public final void setMainDescIcon(int i) {
        this.mMainDescIcon.setRes(i);
    }

    public final void setMainTitle(String title) {
        Intrinsics.checkNotNullParameter(title, "title");
        this.mMainTitle = title;
    }

    public final void setMainTitleIcon(int i) {
        this.mMainTitleIcon.setRes(i);
    }

    public final void setMarketingStyle(String style) {
        Intrinsics.checkNotNullParameter(style, "style");
        this.mMarketingStyle = style;
    }

    public final void setTailAction(String action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.mTailAction = action;
    }

    public final void setContentLeftBg(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.mContentLeftBg.setRes(urlModel);
    }

    public final void setContentRightBg(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.mContentRightBg.setRes(urlModel);
    }

    public final void setFullBg(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.mFullBg.setRes(urlModel);
    }

    public final void setHeaderIcon(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.mHeaderIcon.setRes(urlModel);
    }

    public final void setMainDescIcon(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.mMainDescIcon.setRes(urlModel);
    }

    public final void setMainTitleIcon(UrlModel urlModel) {
        Intrinsics.checkNotNullParameter(urlModel, "urlModel");
        this.mMainTitleIcon.setRes(urlModel);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    @Deprecated(message = "业务方无需继承")
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        bindBannerContent(content);
        addContentView();
    }

    public final void setContentLeftBg(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mContentLeftBg.setRes(url);
    }

    public final void setContentRightBg(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mContentRightBg.setRes(url);
    }

    public final void setFullBg(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mFullBg.setRes(url);
    }

    public final void setHeaderIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mHeaderIcon.setRes(url);
    }

    public final void setMainDescIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mMainDescIcon.setRes(url);
    }

    public final void setMainTitleIcon(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.mMainTitleIcon.setRes(url);
    }

    public final void setThemeColor(String color) {
        Intrinsics.checkNotNullParameter(color, "color");
        if (ArraysKt___ArraysKt.contains(InnerPushMarketingThemeColorSettings.INSTANCE.getColors(), color)) {
            this.mThemeColor = color;
        }
    }

    public BaseBannerViewMarketing(IInnerPushHandler innerPushHandler) {
        Intrinsics.checkNotNullParameter(innerPushHandler, "innerPushHandler");
        this.innerPushHandler = innerPushHandler;
        this.mMarketingStyle = "coupon";
        this.mThemeColor = "#FF3344";
        this.mHeader = "";
        this.mHeaderIcon = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mFullBg = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mContentLeftBg = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mContentRightBg = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mFrontTitleLeft = "";
        this.mFrontTitleRight = "";
        this.mFrontDesc = "";
        this.mMainTitle = "";
        this.mMainTitleIcon = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mMainDesc = "";
        this.mMainDescIcon = new BannerImgRes(null, null, -1, AvatarResType.STATIC, "", 0);
        this.mTailAction = "";
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, new View.OnClickListener() { // from class: com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(this, view);
            }

            public final void com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1__onClick$___twin___(View view) {
                if (NoDoubleClickUtils.isDoubleClick(this)) {
                    return;
                }
                Function0<Unit> function0 = this.mRootViewClickListener;
                if (function0 != null) {
                    function0.invoke();
                }
                BaseBannerView.dismiss$default(this, false, false, null, 7, null);
                this.logInnerPushEvent("click_others");
            }

            public static void com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1_com_ss_android_ugc_aweme_lancet_view_OperateLancet_onClick(BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1 baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1, View view) {
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1, view);
                } else {
                    OperateMonitor.onClick(view, baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1.getClass().getName());
                    com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1, view);
                }
            }

            public static void com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick(BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1 baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1, View view) {
                String simpleName;
                baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1.com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1__onClick$___twin___(view);
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(baseBannerViewMarketing$special$$inlined$setDebounceClickListener$1.toString());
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
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1", "com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing$special$$inlined$setDebounceClickListener$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void logInnerPushEvent(String str) {
        InnerPushTemplateInfo templateInfo;
        Long templateId;
        NormativeBannerMobParams normativeBannerMobParams = this.packedMobParams;
        if (normativeBannerMobParams != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (!normativeBannerMobParams.getGeneralParams().isEmpty()) {
                linkedHashMap.putAll(normativeBannerMobParams.getGeneralParams());
            }
            switch (str.hashCode()) {
                case -1272607767:
                    if (str.equals("slide_up") && (!normativeBannerMobParams.getSlideUpParams().isEmpty())) {
                        linkedHashMap.putAll(normativeBannerMobParams.getSlideUpParams());
                        break;
                    }
                    break;
                case 3529469:
                    if (str.equals("show") && (!normativeBannerMobParams.getShowParams().isEmpty())) {
                        linkedHashMap.putAll(normativeBannerMobParams.getShowParams());
                        break;
                    }
                    break;
                case 264013544:
                    if (str.equals("click_detail")) {
                        if (!normativeBannerMobParams.getClickParams().isEmpty()) {
                            linkedHashMap.putAll(normativeBannerMobParams.getClickParams());
                        }
                        if (!normativeBannerMobParams.getClickDetailParams().isEmpty()) {
                            linkedHashMap.putAll(normativeBannerMobParams.getClickDetailParams());
                            break;
                        }
                    }
                    break;
                case 592433658:
                    if (str.equals("click_others")) {
                        if (!normativeBannerMobParams.getClickParams().isEmpty()) {
                            linkedHashMap.putAll(normativeBannerMobParams.getClickParams());
                        }
                        if (!normativeBannerMobParams.getClickOthersParams().isEmpty()) {
                            linkedHashMap.putAll(normativeBannerMobParams.getClickOthersParams());
                            break;
                        }
                    }
                    break;
            }
            InnerPushMessage innerPushMessage = normativeBannerMobParams.getInnerPushMessage();
            if (innerPushMessage != null && (templateInfo = innerPushMessage.getTemplateInfo()) != null) {
                String str2 = "";
                if (!TextUtils.isEmpty(templateInfo.getGroupTag())) {
                    String groupTag = templateInfo.getGroupTag();
                    if (groupTag == null) {
                        groupTag = "";
                    }
                    linkedHashMap.put("group_tag", groupTag);
                }
                if (!TextUtils.isEmpty(templateInfo.getTypeTag())) {
                    String typeTag = templateInfo.getTypeTag();
                    if (typeTag != null) {
                        str2 = typeTag;
                    }
                    linkedHashMap.put("type_tag", str2);
                }
                InnerPushMessage innerPushMessage2 = normativeBannerMobParams.getInnerPushMessage();
                Long templateId2 = null;
                if (innerPushMessage2 != null && innerPushMessage2.getTemplateId() != null) {
                    InnerPushMessage innerPushMessage3 = normativeBannerMobParams.getInnerPushMessage();
                    if (innerPushMessage3 != null) {
                        templateId = innerPushMessage3.getTemplateId();
                    } else {
                        templateId = null;
                    }
                    Intrinsics.checkNotNull(templateId);
                    if (templateId.longValue() > 0) {
                        InnerPushMessage innerPushMessage4 = normativeBannerMobParams.getInnerPushMessage();
                        if (innerPushMessage4 != null) {
                            templateId2 = innerPushMessage4.getTemplateId();
                        }
                        linkedHashMap.put("template_id", String.valueOf(templateId2));
                    }
                }
            }
            BannerWindowConfig config = getConfig();
            if (config != null) {
                linkedHashMap.put("show_duration", String.valueOf(config.getShowDuration()));
            }
            linkedHashMap.remove("action_type");
            InnerPushServiceHandler.INSTANCE.logInnerPushEvent(new InnerPushMobParams(str, linkedHashMap, getInnerPushRequestId()), normativeBannerMobParams.getInnerPushMessage());
        }
    }

    public static boolean com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(BaseBannerViewMarketing baseBannerViewMarketing, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(baseBannerViewMarketing.com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, baseBannerViewMarketing);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.inn.api.ban.BaseBannerViewMarketing", "com_ss_android_ugc_aweme_innerpush_api_banner_BaseBannerViewMarketing_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
