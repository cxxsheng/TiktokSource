package com.bytedance.android.ug.legacy.material.userservey;

import X.C0XNL;
import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.deeplink.DeepLinkEnv$FromScene;
import com.ss.android.ugc.aweme.innerpush.api.banner.AvatarResType;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1011S0100000_25;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SurveySearchBannerNB extends BaseBannerViewNormative {
    public final Function0<Unit> a;
    public SurveyResearchContent b;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.a;
    }

    public final SurveyResearchContent getSurveyBannerInfo() {
        return this.b;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        Function0<Unit> onWindowShow;
        super.onWindowShow();
        SurveyResearchContent surveyResearchContent = this.b;
        if (surveyResearchContent != null && (onWindowShow = surveyResearchContent.getOnWindowShow()) != null) {
            onWindowShow.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        return new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
    }

    public final void setSurveyBannerInfo(SurveyResearchContent surveyResearchContent) {
        this.b = surveyResearchContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SurveySearchBannerNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.a = new ALambdaS856S0100000_25(this, 27);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ug.leg.mat.use61.sur13", "com_bytedance_android_ug_legacy_material_userservey_SurveySearchBannerNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) {
        String avatarUrl;
        String title;
        String buttonText;
        Intrinsics.checkNotNullParameter(content, "content");
        if (content instanceof SurveyResearchContent) {
            this.b = (SurveyResearchContent) content;
            setAvatarStyle("circle");
            SurveyResearchContent surveyResearchContent = this.b;
            CharSequence description = null;
            if (surveyResearchContent != null) {
                avatarUrl = surveyResearchContent.getAvatarUrl();
            } else {
                avatarUrl = null;
            }
            BaseBannerViewNormative.setAvatarLeftImgRes$default(this, avatarUrl, AvatarResType.STATIC, (String) null, 4, (Object) null);
            SurveyResearchContent surveyResearchContent2 = this.b;
            String str = "";
            if (surveyResearchContent2 == null || (title = surveyResearchContent2.getTitle()) == null) {
                title = "";
            }
            BaseBannerViewNormative.setTitleMain$default(this, title, 0, 2, null);
            SurveyResearchContent surveyResearchContent3 = this.b;
            if (surveyResearchContent3 != null) {
                description = surveyResearchContent3.getDescription();
            }
            BaseBannerViewNormative.setDescriptionMain$default(this, description, false, 0, 6, null);
            SurveyResearchContent surveyResearchContent4 = this.b;
            if (surveyResearchContent4 != null && (buttonText = surveyResearchContent4.getButtonText()) != null) {
                str = buttonText;
            }
            BaseBannerViewNormative.setTailText$default(this, str, false, false, 6, null);
            setTailTextClickListener(new ALambdaS1011S0100000_25(this, 0));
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
                CatcherTrace.reportThrowable(th, "c.b.a.ug.leg.mat.use61.sur13", "opbdeelin", "java/lang/Throwable", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("openByDeepLink error: ");
                sb.append(th);
                ALog.e("SurveySearchBannerNB", StringBuilderCache.release(sb));
            }
        }
        BaseBannerView.dismiss$default(this, false, false, null, 7, null);
    }
}
