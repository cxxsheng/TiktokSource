package com.ss.android.ugc.aweme.familiar.notice.service;

import X.C084T;
import X.C0LTI;
import X.C0LTJ;
import X.C205105157k;
import X.C2200651Axo;
import X.InterfaceC463880I0x;
import com.bytedance.keva.Keva;
import com.bytedance.user.engagement.service.model.DonationTiming;
import com.ss.android.ugc.aweme.experiment.XiaoyiFamiliarDonationIntervalExperiment;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.share.command.UrlStruct;
import com.ss.android.ugc.aweme.xiaoyi.FACardType;
import com.ss.android.ugc.aweme.xiaoyi.FeatureType;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class FamiliarDonationProviderImpl implements C0LTI {
    public static final Lazy<Keva> LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(337));

    @Override // X.C0LTI
    public final JSONArray LIZIZ(JSONArray jSONArray) {
        return null;
    }

    @Override // X.C0LTI
    public final C084T getRequestParams() {
        return null;
    }

    @Override // X.C0LTI
    public final FeatureType LIZLLL() {
        return FeatureType.FRIEND_UPDATE;
    }

    @Override // X.C0LTI
    public final JSONArray LIZ() {
        return LJFF(true);
    }

    @Override // X.C0LTI
    public final boolean LIZJ(InterfaceC463880I0x trigger) {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        if (LJFF(false) == null) {
            return false;
        }
        return true;
    }

    @Override // X.C0LTI
    public final C0LTJ LJ(InterfaceC463880I0x trigger) throws JSONException {
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        final JSONArray jSONArrayLJFF = LJFF(true);
        if (jSONArrayLJFF != null) {
            return new C0LTJ(jSONArrayLJFF) { // from class: X.13Ip
                public final JSONArray LIZ;

                @Override // X.C0LTJ
                public final DonationTiming LIZ() {
                    return DonationTiming.MAIN_BACKGROUND;
                }

                @Override // X.C0LTJ
                public final JSONArray LIZIZ() {
                    return this.LIZ;
                }

                @Override // X.C0LTJ
                public final FACardType getCardType() {
                    return FACardType.ONE_MULTI_TWO;
                }

                {
                    Intrinsics.checkNotNullParameter(jSONArrayLJFF, "donationInfo");
                    this.LIZ = jSONArrayLJFF;
                }
            };
        }
        return null;
    }

    public static JSONArray LJFF(boolean z) throws JSONException {
        C2200651Axo c2200651AxoLJIIIIZZ;
        C2200651Axo c2200651AxoLJIIIIZZ2;
        Object objFirstOrNull;
        List<String> urlListImpl;
        C205105157k c205105157kLIZIZ = NoticeManager.LIZIZ(53);
        if (c205105157kLIZIZ != null && c205105157kLIZIZ.LJIIIIZZ() != null && (c2200651AxoLJIIIIZZ = c205105157kLIZIZ.LJIIIIZZ()) != null && c2200651AxoLJIIIIZZ.LIZ() != null && (c2200651AxoLJIIIIZZ2 = c205105157kLIZIZ.LJIIIIZZ()) != null) {
            Lazy<Keva> lazy = LIZ;
            if (lazy.getValue().getLong("last_donation_aid", 0L) != c2200651AxoLJIIIIZZ2.LJFF() && System.currentTimeMillis() - lazy.getValue().getLong("last_recommend_time", 0L) > ((Number) XiaoyiFamiliarDonationIntervalExperiment.LIZ.getValue()).intValue() * 3600000) {
                if (z) {
                    lazy.getValue().storeLong("last_recommend_time", System.currentTimeMillis());
                    lazy.getValue().storeLong("last_donation_aid", c2200651AxoLJIIIIZZ2.LJFF());
                }
                long jLJFF = c2200651AxoLJIIIIZZ2.LJFF();
                UrlStruct urlStructLIZ = c2200651AxoLJIIIIZZ2.LIZ();
                if (urlStructLIZ == null || (urlListImpl = urlStructLIZ.getUrlListImpl()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlListImpl)) == null) {
                    objFirstOrNull = "";
                }
                String strLIZIZ = c2200651AxoLJIIIIZZ2.LIZIZ();
                String strValueOf = String.valueOf(NoticeManager.LJI(new int[]{53}));
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("unreadCount", strValueOf);
                jSONObject.put("videoId", jLJFF);
                jSONObject.put("authorAvatar", objFirstOrNull);
                jSONObject.put("authorName", strLIZIZ);
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(jSONObject);
                return jSONArray;
            }
        }
        return null;
    }
}
