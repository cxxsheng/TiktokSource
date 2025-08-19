package com.bytedance.android.ug.legacy.material;

import android.os.SystemClock;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoader;
import com.bytedance.ies.bullet.kit.resourceloader.ResourceLoaderService;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.bullet.service.base.resourceloader.config.TaskConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS37S0000100_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class MaterialLynxGeckoPreloader {
    public static volatile boolean LIZ;
    public static final CopyOnWriteArraySet<String> LIZIZ = new CopyOnWriteArraySet<>();

    public static boolean LIZ(String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        return LIZIZ.contains(channelName);
    }

    public static void LIZIZ(final String channelName) {
        Intrinsics.checkNotNullParameter(channelName, "channelName");
        CrashlyticsWrapper.log(4, "MaterialLynxGeckoPreloader", "preload start");
        if (LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload loading, resource is loading, isLoading=");
            sb.append(LIZ);
            CrashlyticsWrapper.log(4, "MaterialLynxGeckoPreloader", StringBuilderCache.release(sb));
            return;
        }
        if (LIZ(channelName)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("preload success, resource has already exist, isLoading=");
            sb2.append(LIZ);
            CrashlyticsWrapper.log(4, "MaterialLynxGeckoPreloader", StringBuilderCache.release(sb2));
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        ResourceLoaderService resourceLoaderServiceWith = ResourceLoader.INSTANCE.with("default_bid", "default_bid");
        TaskConfig taskConfig = new TaskConfig("");
        taskConfig.setChannel(channelName);
        taskConfig.setDynamic(1);
        LIZ = true;
        resourceLoaderServiceWith.loadAsync("", taskConfig, new Function1<ResourceInfo, Unit>() { // from class: com.bytedance.android.ug.legacy.material.MaterialLynxGeckoPreloader$preload$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ResourceInfo resourceInfo) {
                ResourceInfo it = resourceInfo;
                Intrinsics.checkNotNullParameter(it, "it");
                MaterialLynxGeckoPreloader.LIZIZ.add(channelName);
                MaterialLynxGeckoPreloader.LIZ = false;
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("preload success, time_cost=");
                sb3.append(jElapsedRealtime2);
                sb3.append(", isLoading=");
                sb3.append(MaterialLynxGeckoPreloader.LIZ);
                CrashlyticsWrapper.log(4, "MaterialLynxGeckoPreloader", StringBuilderCache.release(sb3));
                return Unit.INSTANCE;
            }
        }, new ALambdaS37S0000100_40(jElapsedRealtime, 0));
    }
}
