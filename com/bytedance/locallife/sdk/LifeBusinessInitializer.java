package com.bytedance.locallife.sdk;

import X.C1912150zkY;
import com.bytedance.android.life.service.map.LifeCollectMap;
import com.bytedance.android.locallife.core.service.LifeServiceManager;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class LifeBusinessInitializer {
    public static final LifeBusinessInitializer INSTANCE = new LifeBusinessInitializer();

    public final void init() {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        LifeCollectMap map = C1912150zkY.LIZ;
        Intrinsics.checkNotNullExpressionValue(map, "map");
        LifeServiceManager.LIZ.putAll(map);
    }
}
