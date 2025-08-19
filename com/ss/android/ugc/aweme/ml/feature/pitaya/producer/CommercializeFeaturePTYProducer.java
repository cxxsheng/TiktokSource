package com.ss.android.ugc.aweme.ml.feature.pitaya.producer;

import X.C19948612uf;
import X.C595102Dq;
import com.bytedance.pitaya.api.feature.store.PTYFeatureProducer;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CommercializeFeaturePTYProducer extends PTYFeatureProducer {
    public static final CommercializeFeaturePTYProducer INSTANCE = new CommercializeFeaturePTYProducer();

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getGroupName() {
        return "commercialize";
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONObject getDictFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("commercialize");
        if (c19948612ufLJIIL != null) {
            return c19948612ufLJIIL.LJ(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public float getNumericFeature(String featureName, JSONObject jSONObject) {
        Number numberLJIIIIZZ;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("commercialize");
        if (c19948612ufLJIIL != null && (numberLJIIIIZZ = c19948612ufLJIIL.LJIIIIZZ(featureName, jSONObject)) != null) {
            return numberLJIIIIZZ.floatValue();
        }
        return 0.0f;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONArray getSeqFeature(String featureName, JSONObject jSONObject) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("commercialize");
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
        C19948612uf c19948612ufLJIIL = C595102Dq.LIZ().LJIIL("commercialize");
        if (c19948612ufLJIIL != null) {
            return c19948612ufLJIIL.LJIIIZ(featureName, jSONObject);
        }
        return null;
    }
}
