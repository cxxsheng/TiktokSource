package com.bytedance.sonic.base;

import X.C1792090wcu;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.sonic.base.service.SonicService;
import com.bytedance.sonic.base.service.io.SonicAppLoader;
import com.bytedance.sonic.base.service.io.SonicLoaderService;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt___MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SonicApp {
    public long LIZ;
    public Handler LIZIZ;
    public ContextWrapper LIZJ;
    public final LinkedHashMap<Class<?>, SonicService> LIZLLL;

    private final native void nativeBootstrap(long j);

    private final native void nativeOnPause(long j);

    private final native void nativeOnResume(long j);

    public SonicApp() {
        SonicAppKt.LIZ.getValue();
        this.LIZLLL = new LinkedHashMap<>();
    }

    public final void destroy() {
        Iterator it = CollectionsKt___CollectionsKt.reversed(MapsKt___MapsKt.toList(this.LIZLLL)).iterator();
        while (it.hasNext()) {
            ((SonicService) ((Pair) it.next()).getSecond()).onDestroy();
        }
        this.LIZLLL.clear();
        this.LIZ = 0L;
        C1792090wcu.LIZIZ("SonicApp", "SonicApp destroyed.");
    }

    public final void pause() {
        nativeOnPause(this.LIZ);
        Iterator<Map.Entry<Class<?>, SonicService>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onPause();
        }
        C1792090wcu.LIZIZ("SonicApp", "SonicApp paused.");
    }

    public final void resume() {
        nativeOnResume(this.LIZ);
        Iterator<Map.Entry<Class<?>, SonicService>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onResume();
        }
        C1792090wcu.LIZIZ("SonicApp", "SonicApp resumed.");
    }

    public final void setHandler(Handler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.LIZIZ = handler;
    }

    public final <T extends SonicService> T getService(Class<T> interfaceClass) {
        Intrinsics.checkNotNullParameter(interfaceClass, "interfaceClass");
        SonicService sonicService = this.LIZLLL.get(interfaceClass);
        if (sonicService != null) {
            return (T) sonicService;
        }
        throw new NullPointerException("null cannot be cast to non-null type T");
    }

    public final <T extends SonicService> void registerService(Class<T> interfaceClass, T service) {
        Intrinsics.checkNotNullParameter(interfaceClass, "interfaceClass");
        Intrinsics.checkNotNullParameter(service, "service");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("register service: ");
        sb.append(interfaceClass.getName());
        C1792090wcu.LIZIZ("SonicApp", StringBuilderCache.release(sb));
        this.LIZLLL.put(interfaceClass, service);
    }

    public final void bootstrap(long j, ContextWrapper bootstrapCtx) {
        Intrinsics.checkNotNullParameter(bootstrapCtx, "bootstrapCtx");
        this.LIZ = j;
        this.LIZJ = bootstrapCtx;
        nativeBootstrap(j);
        Iterator<Map.Entry<Class<?>, SonicService>> it = this.LIZLLL.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onInit(this);
        }
        SonicAppLoader sonicAppLoader = new SonicAppLoader((SonicLoaderService) getService(SonicLoaderService.class));
        long j2 = this.LIZ;
        ContextWrapper contextWrapper = this.LIZJ;
        if (contextWrapper == null) {
            Intrinsics.throwUninitializedPropertyAccessException("ctx");
        }
        AssetManager assets = contextWrapper.getAssets();
        Intrinsics.checkNotNullExpressionValue(assets, "ctx.assets");
        sonicAppLoader.LIZ(j2, assets);
    }
}
