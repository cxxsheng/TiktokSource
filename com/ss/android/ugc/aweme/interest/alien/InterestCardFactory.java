package com.ss.android.ugc.aweme.interest.alien;

import X.AbstractC1674240tYp;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.alien_card.template.BusinessIdModel;
import com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.FeedCardTemplateInfo;
import com.ss.ugc.aweme.FeedEventCardInfo;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class InterestCardFactory extends AbsAlienCardFactory {
    public static InterestCardFactory LJJ() {
        return new InterestCardFactory();
    }

    @Override // X.InterfaceC1677240tdf
    public final BusinessIdModel getBusinessId() {
        return BusinessIdModel.INTEREST_RECOMMEND;
    }

    @Override // com.ss.android.ugc.aweme.feed.alien_card.template.type.lynxs.factory.AbsAlienCardFactory
    public final AbstractC1674240tYp LJIILLIIL() {
        return new AbstractC1674240tYp() { // from class: X.03Pm
            public final JSONObject l;

            @Override // X.AbstractC1674240tYp
            public final List<String> LJIIJ() {
                return CollectionsKt__CollectionsJVMKt.listOf("stats_interest_points");
            }

            {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("interest_card_seq", new JSONArray());
                this.l = jSONObject;
            }

            @Override // X.AbstractC1674240tYp
            public final void LJIJJLI(String eventName, JSONObject optJSONObject) {
                FeedEventCardInfo feedEventCardInfo;
                FeedCardTemplateInfo feedCardTemplateInfo;
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                Intrinsics.checkNotNullParameter(optJSONObject, "optJSONObject");
                super.LJIJJLI(eventName, optJSONObject);
                if (Intrinsics.areEqual(eventName, "stats_interest_points")) {
                    try {
                        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(new JSONObject(JSONObjectProtectorUtils.getString(optJSONObject, "stats_json")), "interest_card_seq");
                        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
                        int length = jSONArray.length();
                        for (int i = 0; i < length; i++) {
                            JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                            Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                            JSONObjectProtectorUtils.getJSONArray(this.l, "interest_card_seq").put(jSONObject);
                        }
                        Aweme aweme = this.a;
                        if (aweme != null && (feedEventCardInfo = aweme.feedEventCardInfo) != null && (feedCardTemplateInfo = feedEventCardInfo.feedCardTemplate) != null) {
                            feedCardTemplateInfo.transInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.l);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.int27.alien.InterestCardCallBack", "onJsBroadCastEventT", "java/lang/Exception", ProfileManager.VERSION);
                        EnsureManager.ensureNotReachHere(e);
                    }
                }
            }
        };
    }
}
