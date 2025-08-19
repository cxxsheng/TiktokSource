package com.ss.android.ugc.aweme.live.util.ai;

import X.C13DO;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.feature.store.PTYFeatureProducer;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class PTYFeatureProducerUtil extends PTYFeatureProducer {
    public static final PTYFeatureProducerUtil INSTANCE = new PTYFeatureProducerUtil();
    public static C13DO liveFeatureProducer;

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getGroupName() {
        C13DO c13do = liveFeatureProducer;
        if (c13do != null) {
            c13do.getGroupName();
            return "live_group";
        }
        return "live_group";
    }

    public final void unregisterFeatureProducer() {
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().unregisterFeatureProducer(getGroupName());
        liveFeatureProducer = null;
    }

    public final boolean registerFeatureProducer(C13DO c13do) {
        if (c13do == null) {
            return false;
        }
        liveFeatureProducer = c13do;
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureProducer(this, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.live.util.ai.PTYFeatureProducerUtil.registerFeatureProducer.1
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResult: success:");
                sb.append(z);
                sb.append(" error:");
                sb.append(pTYError);
                sb.append(" code-");
                List<String> stacks = null;
                if (pTYError != null) {
                    numValueOf = Integer.valueOf(pTYError.getCode());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                sb.append(" subCode-");
                if (pTYError != null) {
                    numValueOf2 = Integer.valueOf(pTYError.getSubCode());
                } else {
                    numValueOf2 = null;
                }
                sb.append(numValueOf2);
                sb.append(" stacks-");
                if (pTYError != null) {
                    stacks = pTYError.getStacks();
                }
                sb.append(stacks);
                Logger.d("LAI-PTYFeatureProducerUtil", StringBuilderCache.release(sb));
            }
        });
        return true;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONObject getDictFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DO c13do = liveFeatureProducer;
        if (c13do != null) {
            return c13do.LIZLLL(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONArray getSeqFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DO c13do = liveFeatureProducer;
        if (c13do != null) {
            c13do.LIZJ(featureName);
            return null;
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getStringFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DO c13do = liveFeatureProducer;
        if (c13do != null) {
            return c13do.LIZ(featureName);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public float getNumericFeature(String featureName, JSONObject jSONObject) {
        Float fLIZIZ;
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DO c13do = liveFeatureProducer;
        if (c13do != null && (fLIZIZ = c13do.LIZIZ(featureName)) != null) {
            return fLIZIZ.floatValue();
        }
        return 0.0f;
    }
}
