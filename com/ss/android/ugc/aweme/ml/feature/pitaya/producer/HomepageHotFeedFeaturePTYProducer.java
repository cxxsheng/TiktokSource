package com.ss.android.ugc.aweme.ml.feature.pitaya.producer;

import X.C1259500ilt;
import X.C19948612uf;
import X.C595102Dq;
import com.bytedance.pitaya.api.feature.store.PTYFeatureProducer;
import java.util.LinkedHashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class HomepageHotFeedFeaturePTYProducer extends PTYFeatureProducer {
    public static final HomepageHotFeedFeaturePTYProducer INSTANCE = new HomepageHotFeedFeaturePTYProducer();

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getGroupName() {
        return "homepage_hot_feed";
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONObject getDictFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("homepage_hot_feed");
        if (c19948612ufLJIIL != null) {
            return c19948612ufLJIIL.LJ(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONArray getSeqFeature(String featureName, JSONObject jSONObject) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("homepage_hot_feed");
        if (c19948612ufLJIIL != null) {
            objLJFF = c19948612ufLJIIL.LJFF(featureName, jSONObject);
        } else {
            objLJFF = null;
        }
        if (!(objLJFF instanceof JSONArray)) {
            return null;
        }
        return (JSONArray) objLJFF;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getStringFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("homepage_hot_feed");
        if (c19948612ufLJIIL != null) {
            return c19948612ufLJIIL.LJIIIZ(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public float getNumericFeature(String featureName, JSONObject jSONObject) {
        int iOptInt;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (Intrinsics.areEqual(featureName, "feed_swipes_ts")) {
            if (jSONObject != null) {
                iOptInt = jSONObject.optInt("last_swipes_index", 0);
                if (iOptInt >= 0) {
                    Set<String> set = C1259500ilt.LIZ;
                    Float f = (Float) ((LinkedHashMap) C1259500ilt.LJII).get(Integer.valueOf(iOptInt));
                    if (f == null) {
                        return -1.0f;
                    }
                    return f.floatValue();
                }
            } else {
                iOptInt = -1;
            }
            Set<String> set2 = C1259500ilt.LIZ;
            Float f2 = (Float) ((LinkedHashMap) C1259500ilt.LJII).get(Integer.valueOf(C1259500ilt.LIZLLL + iOptInt));
            if (f2 == null) {
                return -1.0f;
            }
            return f2.floatValue();
        }
        if (!Intrinsics.areEqual(featureName, "feed_current_swipe")) {
            return -1.0f;
        }
        Set<String> set3 = C1259500ilt.LIZ;
        return C1259500ilt.LIZLLL;
    }
}
