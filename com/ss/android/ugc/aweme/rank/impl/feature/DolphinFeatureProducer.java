package com.ss.android.ugc.aweme.rank.impl.feature;

import X.C13DN;
import X.C13EC;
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
public final class DolphinFeatureProducer extends PTYFeatureProducer {
    public static final DolphinFeatureProducer INSTANCE = new DolphinFeatureProducer();
    public static final C13DN dolphinFeatureProducer = C13EC.LIZIZ.getFeatureCenter();
    public static boolean initSuccess;

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getGroupName() {
        C13DN c13dn = dolphinFeatureProducer;
        if (c13dn != null) {
            c13dn.getGroupName();
            return "ad_custom_feature_center";
        }
        return "ad_custom_feature_center";
    }

    public final void registerDolphinFeatureProducer() {
        if (initSuccess) {
            return;
        }
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureProducer(this, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.rank.impl.feature.DolphinFeatureProducer.registerDolphinFeatureProducer.1
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
                Integer numValueOf;
                Integer numValueOf2;
                if (z) {
                    DolphinFeatureProducer.initSuccess = true;
                }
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
                StringBuilderCache.release(sb);
            }
        });
    }

    public final void unregisterDolphinFeatureProducer() {
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().unregisterFeatureProducer(getGroupName());
        initSuccess = false;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONObject getDictFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DN c13dn = dolphinFeatureProducer;
        if (c13dn != null) {
            return c13dn.LIZ(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONArray getSeqFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DN c13dn = dolphinFeatureProducer;
        if (c13dn != null) {
            return c13dn.LIZLLL(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getStringFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DN c13dn = dolphinFeatureProducer;
        if (c13dn != null) {
            return c13dn.LIZIZ(featureName, jSONObject);
        }
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public float getNumericFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        C13DN c13dn = dolphinFeatureProducer;
        if (c13dn != null) {
            return c13dn.LIZJ(featureName, jSONObject);
        }
        return -1.0f;
    }
}
