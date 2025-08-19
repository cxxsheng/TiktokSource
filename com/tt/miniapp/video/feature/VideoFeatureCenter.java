package com.tt.miniapp.video.feature;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.tt.miniapp.video.feature.supplier.IFeatureSupplier;
import com.tt.miniapp.video.feature.supplier.impl.DeviceScoreFeatureSupplier;
import com.tt.miniapp.video.feature.supplier.impl.FirstVideoFeatureSupplier;
import com.tt.miniapp.video.feature.supplier.impl.NetworkLevelFeatureSupplier;
import com.tt.miniapp.video.feature.supplier.impl.NetworkTypeFeatureSupplier;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class VideoFeatureCenter extends ContextService<BdpAppContext> {
    public final ConcurrentHashMap<String, IFeatureSupplier<?>> featureMap;

    public final Map<String, IFeatureSupplier<?>> getFeatureMap() {
        return MapsKt__MapsKt.toMap(this.featureMap);
    }

    public final void addSupplier(IFeatureSupplier<?> supplier) {
        Intrinsics.checkNotNullParameter(supplier, "supplier");
        this.featureMap.put(supplier.getKey(), supplier);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoFeatureCenter(BdpAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        ConcurrentHashMap<String, IFeatureSupplier<?>> concurrentHashMap = new ConcurrentHashMap<>();
        this.featureMap = concurrentHashMap;
        concurrentHashMap.put("device_score", DeviceScoreFeatureSupplier.INSTANCE);
        concurrentHashMap.put("network_type", NetworkTypeFeatureSupplier.INSTANCE);
        concurrentHashMap.put("network_level", NetworkLevelFeatureSupplier.INSTANCE);
        concurrentHashMap.put("first_video", new FirstVideoFeatureSupplier(appContext));
    }

    public final <T> T getFeature(String key, FeatureContext context) {
        T t2;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(context, "context");
        IFeatureSupplier<?> iFeatureSupplier = this.featureMap.get(key);
        if (iFeatureSupplier == null || (t2 = (T) iFeatureSupplier.get(context)) == null) {
            return null;
        }
        return t2;
    }
}
