package com.ss.android.ugc.aweme.bizmodule.common.ai.feature;

import com.bytedance.pitaya.api.PTYNormalCallback;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.feature.store.PTYFeatureProducer;
import com.bytedance.pitaya.api.feature.store.PTYFeatureStoreInstance;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class LifeMallFeatureProducer extends PTYFeatureProducer {
    public static final LifeMallFeatureProducer INSTANCE = new LifeMallFeatureProducer();

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONObject getDictFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return null;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public String getGroupName() {
        return "life_mall_feature_producer";
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public float getNumericFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return 0.0f;
    }

    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    public JSONArray getSeqFeature(String featureName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        return null;
    }

    public final void init() {
        PTYFeatureStoreInstance.INSTANCE.getFeatureStore().registerFeatureProducer(INSTANCE, new PTYNormalCallback() { // from class: com.ss.android.ugc.aweme.bizmodule.common.ai.feature.LifeMallFeatureProducer.init.1
            @Override // com.bytedance.pitaya.api.PTYNormalCallback
            public void onResult(boolean z, PTYError pTYError) {
            }
        });
    }

    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.pitaya.api.feature.store.PTYFeatureProducer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.String getStringFeature(java.lang.String r3, org.json.JSONObject r4) {
        /*
            r2 = this;
            java.lang.String r0 = "featureName"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            java.lang.String r0 = "groupon_tab_city_code_at_now"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L3e
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r1 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            java.lang.String r0 = "pageType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIJ(r1)
            if (r0 == 0) goto L27
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LJIIJ(r1)
            java.lang.String r0 = r0.getCode()
        L22:
            if (r0 != 0) goto L26
        L24:
            java.lang.String r0 = ""
        L26:
            return r0
        L27:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LIZIZ(r1)
            if (r0 == 0) goto L33
            java.lang.String r0 = r0.getCode()
            if (r0 != 0) goto L26
        L33:
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LIZIZ(r1)
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.getCode()
            goto L22
        L3e:
            java.lang.String r0 = "device_city_code_at_now"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L24
            com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType r0 = com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType.TAB_GROUP_BUY
            com.ss.android.ugc.aweme.feed.model.NearbyCities$CityBean r0 = X.C1006140cBF.LIZIZ(r0)
            if (r0 == 0) goto L24
            java.lang.String r0 = r0.getCode()
            goto L22
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.bizmodule.common.ai.feature.LifeMallFeatureProducer.getStringFeature(java.lang.String, org.json.JSONObject):java.lang.String");
    }
}
