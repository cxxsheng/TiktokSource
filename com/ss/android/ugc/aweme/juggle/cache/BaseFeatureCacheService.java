package com.ss.android.ugc.aweme.juggle.cache;

import X.C411900Fyj;
import X.InterfaceC2304241F1f;
import X.InterfaceC411910Fyk;
import java.util.List;
import java.util.Map;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public abstract class BaseFeatureCacheService<Feature> implements InterfaceC2304241F1f<Feature> {
    public final ReentrantLock LIZ = new ReentrantLock();
    public final BaseFeatureCacheService$featureCache$1 LIZIZ = new BaseFeatureCacheService$featureCache$1(this);
    public final BaseFeatureCacheService$defaultCache$1 LIZJ = new BaseFeatureCacheService$defaultCache$1(this);

    @Override // X.InterfaceC2304241F1f
    public final Feature LIZIZ(String key, List<?> source) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(source, "source");
        if (this.LIZJ.containsKey((Object) key)) {
            return null;
        }
        Feature feature = (Feature) this.LIZIZ.get((Object) key);
        if (feature == null) {
            this.LIZ.lock();
            try {
                if (this.LIZJ.containsKey((Object) key)) {
                    return null;
                }
                Feature feature2 = (Feature) this.LIZIZ.get((Object) key);
                if (feature2 == null) {
                    Map<Integer, InterfaceC411910Fyk<?>> map = C411900Fyj.LIZ;
                    Feature feature3 = (Feature) C411900Fyj.LIZ(getType(), source);
                    if (feature3 == null) {
                        this.LIZJ.put(key, null);
                    } else {
                        this.LIZIZ.put(key, feature3);
                    }
                    return feature3;
                }
                return feature2;
            } finally {
                this.LIZ.unlock();
            }
        }
        return feature;
    }
}
