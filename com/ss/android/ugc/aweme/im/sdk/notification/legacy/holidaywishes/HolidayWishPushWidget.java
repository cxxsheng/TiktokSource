package com.ss.android.ugc.aweme.im.sdk.notification.legacy.holidaywishes;

import X.C0FF8;
import X.C0XNL;
import X.C1027510cji;
import X.C1730050v0q;
import X.C1754050vdY;
import X.C20433714qi;
import X.C2245551Co2;
import android.content.res.Resources;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ScenarioSayHelloContent;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import defpackage.v2;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class HolidayWishPushWidget extends BaseBannerViewNormative {
    public ScenarioSayHelloContent a;
    public EntryLightInteractionConf b;
    public final Function0<Unit> c;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.c;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowShow() {
        long jLongValue;
        super.onWindowShow();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C1754050vdY.LJ().LJLJJL(jCurrentTimeMillis + jLongValue);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        normativeBannerMobParams.getGeneralParams().put("im_push_type", "hello_festival");
        ScenarioSayHelloContent scenarioSayHelloContent = this.a;
        if (scenarioSayHelloContent != null) {
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = "";
            c0ff8.LIZ.LIZIZ = scenarioSayHelloContent.getFromSecUid();
            c0ff8.LIZ.LJ = "HolidayWishPushWidget";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS932S0100000_48(normativeBannerMobParams, 227));
        }
        return normativeBannerMobParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HolidayWishPushWidget(C2245551Co2 innerPushHandler) {
        super(innerPushHandler);
        Intrinsics.checkNotNullParameter(innerPushHandler, "innerPushHandler");
        this.c = new ALambdaS879S0100000_48(this, 300);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.hol3.HolidayWishPushWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_holidaywishes_HolidayWishPushWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismiss(boolean z) {
        super.onWindowDismiss(z);
        if (z) {
            C1754050vdY.LJ().LIZ();
        } else {
            C1754050vdY.LJ().LIZ.storeInt("key_last_scenario_push_online_time", 0);
            C1754050vdY.LJ().LIZ.storeLong("key_online_push_can_show_time", 0L);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final void bindBannerContent(BannerInfo content) throws Resources.NotFoundException {
        String strLJFF;
        String strLJFF2;
        String strLJ;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof ScenarioSayHelloContent)) {
            return;
        }
        ScenarioSayHelloContent scenarioSayHelloContent = (ScenarioSayHelloContent) content;
        this.a = scenarioSayHelloContent;
        C0FF8 c0ff8 = new C0FF8();
        String str = "";
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = scenarioSayHelloContent.getFromSecUid();
        c0ff8.LIZ.LJ = "HolidayWishPushHandler";
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS520S0200000_48(this, scenarioSayHelloContent, 61));
        EntryLightInteractionConf entryLightInteractionConfLJIIIIZZ = LightInteractionService.LIZIZ.LJIIIIZZ("holiday_greet_push", scenarioSayHelloContent.getFromSecUid());
        this.b = entryLightInteractionConfLJIIIIZZ;
        if (entryLightInteractionConfLJIIIIZZ != null) {
            strLJFF = entryLightInteractionConfLJIIIIZZ.LJFF();
        } else {
            strLJFF = null;
        }
        if (C1027510cji.LIZ(strLJFF)) {
            EntryLightInteractionConf entryLightInteractionConf = this.b;
            if (entryLightInteractionConf == null || (strLJFF2 = entryLightInteractionConf.LJFF()) == null) {
                strLJFF2 = "";
            }
            EntryLightInteractionConf entryLightInteractionConf2 = this.b;
            if (entryLightInteractionConf2 != null && (strLJ = entryLightInteractionConf2.LJ()) != null) {
                str = strLJ;
            }
            BaseBannerViewNormative.setTailText$default(this, strLJFF2, str, 0, false, 8, null);
        } else {
            String string = AppContextManager.INSTANCE.getApplicationContext().getResources().getString(R.string.__res_0x7f114962);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            BaseBannerViewNormative.setTailText$default(this, string, false, false, 6, null);
        }
        setTailTextClickListener(new ALambdaS1030S0100000_48(this, 12));
    }
}
