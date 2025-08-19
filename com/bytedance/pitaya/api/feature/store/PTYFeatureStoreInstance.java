package com.bytedance.pitaya.api.feature.store;

import com.bytedance.pitaya.jniwrapper.ReflectionCall;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class PTYFeatureStoreInstance implements ReflectionCall {
    public static final PTYFeatureStoreInstance INSTANCE = new PTYFeatureStoreInstance();
    public static final IFeatureStore featureStore = new AndroidFeatureStore();
    public static final Set<FeatureStoreReadyListener> listeners = new LinkedHashSet();

    public interface FeatureStoreReadyListener {
        void onReady();
    }

    public final IFeatureStore getFeatureStore() {
        return featureStore;
    }

    public final void notifyAllListener$pitayacore_release(IFeatureStore featureStore2) {
        Intrinsics.checkNotNullParameter(featureStore2, "featureStore");
        synchronized (this) {
            Iterator<T> it = listeners.iterator();
            while (it.hasNext()) {
                ((FeatureStoreReadyListener) it.next()).onReady();
            }
        }
    }

    public final void registerReadyListener(FeatureStoreReadyListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        synchronized (this) {
            IFeatureStore iFeatureStore = featureStore;
            Intrinsics.checkNotNull(iFeatureStore, "null cannot be cast to non-null type com.bytedance.pitaya.api.feature.store.AndroidFeatureStore");
            if (((AndroidFeatureStore) iFeatureStore).getInnerFeatureStore() != null) {
                listener.onReady();
            } else {
                listeners.add(listener);
            }
        }
    }
}
