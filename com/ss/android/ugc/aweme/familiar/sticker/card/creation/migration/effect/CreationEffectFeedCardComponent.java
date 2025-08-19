package com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.effect;

import X.AbstractC1676830td0;
import X.C1675320taZ;
import X.C8400039v;
import X.InterfaceC1659530tB6;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.familiar.sticker.card.creation.migration.CreationFeedCardMigrate;
import com.ss.android.ugc.aweme.feed.alien_card.template.ab.CreationCardPreloadOptimize;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS63S1000000_12;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CreationEffectFeedCardComponent extends AbstractC1676830td0 {
    public final InterfaceC1659530tB6 b;
    public final String c;
    public final Lazy d;

    @Override // X.AbstractC1676830td0
    public boolean filterCardOnRecommendRefresh(Aweme aweme) {
        if (!((Boolean) this.d.getValue()).booleanValue() || !Intrinsics.areEqual(CreationFeedCardMigrate.LIZIZ().LIZLLL(), Boolean.TRUE) || CreationFeedCardMigrate.LIZ(this.c) == null || !ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            return true;
        }
        return C8400039v.LIZ(this.c);
    }

    @Override // X.AbstractC1676830td0
    public void onCardInsert(final C1675320taZ cardInfo) {
        Intrinsics.checkNotNullParameter(cardInfo, "cardInfo");
        if (!((Boolean) this.d.getValue()).booleanValue()) {
            return;
        }
        if (((Boolean) CreationCardPreloadOptimize.LIZ.getValue()).booleanValue()) {
            ThreadPoolHelper.getDefaultExecutor().execute(new Runnable() { // from class: X.0vkL
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.preloadEffectIfNeed(cardInfo);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.car.cre2.mig.ef.CreationEffectFeedCardComponent$onCardInsert$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        } else {
            preloadEffectIfNeed(cardInfo);
        }
    }

    public final void preloadEffectIfNeed(C1675320taZ c1675320taZ) {
        FeedEventCardInfo feedEventCardInfo;
        FeedCardTemplateInfo feedCardTemplateInfo;
        String str;
        Aweme aweme = c1675320taZ.LIZIZ;
        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null && (str = feedCardTemplateInfo.serverData) != null) {
            JSONObject jSONObject = new JSONObject(str);
            Integer numValueOf = Integer.valueOf(jSONObject.optInt("card_type"));
            if (numValueOf != null && numValueOf.intValue() == 2 && jSONObject != null) {
                try {
                    JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "new_face_sticker");
                    if (jSONObject2 != null) {
                        String string = JSONObjectProtectorUtils.getString(jSONObject2, "effect_id");
                        if (string != null) {
                            IExternalService.Companion.asyncSpi(null).execute(new ALambdaS63S1000000_12(string, 61));
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fa.st.car.cre2.mig.ef.cre33", "preefifnee", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    public CreationEffectFeedCardComponent(InterfaceC1659530tB6 feedContext, String scene) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.b = feedContext;
        this.c = scene;
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 180));
    }
}
