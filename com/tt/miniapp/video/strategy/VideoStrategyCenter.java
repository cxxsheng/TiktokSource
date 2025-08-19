package com.tt.miniapp.video.strategy;

import com.tt.miniapp.video.strategy.module.IVideoStrategyModule;
import com.tt.miniapp.video.strategy.module.impl.VideoSelectionStrategyModule;
import com.tt.miniapp.video.strategy.module.impl.VideoSrStrategyModule;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class VideoStrategyCenter {
    public static final VideoStrategyCenter INSTANCE = new VideoStrategyCenter();
    public static final ConcurrentHashMap<Class<? extends IVideoStrategyModule>, IVideoStrategyModule> modules;

    static {
        ConcurrentHashMap<Class<? extends IVideoStrategyModule>, IVideoStrategyModule> concurrentHashMap = new ConcurrentHashMap<>();
        modules = concurrentHashMap;
        concurrentHashMap.put(VideoSelectionStrategyModule.class, new VideoSelectionStrategyModule());
        concurrentHashMap.put(VideoSrStrategyModule.class, new VideoSrStrategyModule());
    }

    public final <T extends IVideoStrategyModule> T getModule(Class<T> cls) {
        Intrinsics.checkNotNullParameter(cls, "cls");
        IVideoStrategyModule iVideoStrategyModule = modules.get(cls);
        Intrinsics.checkNotNull(iVideoStrategyModule, "null cannot be cast to non-null type T of com.tt.miniapp.video.strategy.VideoStrategyCenter.getModule");
        return (T) iVideoStrategyModule;
    }
}
