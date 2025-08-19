package com.ss.android.ugc.aweme.feed.plato.business.experience.ab;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.pitaya.api.feature.FeatureCoreFactory;
import com.bytedance.pitaya.api.feature.IFeatureCore;
import com.bytedance.pitaya.api.feature.IKVStore;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

@ABKey("pitaya_feature_get_opt")
/* loaded from: classes12.dex */
public final class PitayaFeatureGetOpt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(404));

    public static Object LIZ(String storeName, String featureName) {
        IKVStore iKVStoreCreateKVStore;
        IKVStore iKVStoreCreateInMemoryKVStore;
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        if (((Boolean) LIZ.getValue()).booleanValue()) {
            IFeatureCore featureCore = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
            if (featureCore != null && (iKVStoreCreateInMemoryKVStore = featureCore.createInMemoryKVStore(storeName)) != null) {
                return iKVStoreCreateInMemoryKVStore.getValueForKey(featureName);
            }
            return null;
        }
        IFeatureCore featureCore2 = FeatureCoreFactory.INSTANCE.getFeatureCore(String.valueOf(AppContextManager.INSTANCE.getAppId()));
        if (featureCore2 != null && (iKVStoreCreateKVStore = featureCore2.createKVStore(storeName)) != null) {
            return iKVStoreCreateKVStore.getValueForKey(featureName);
        }
        return null;
    }
}
