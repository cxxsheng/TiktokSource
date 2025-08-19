package com.ss.android.ugc.aweme.interfaces;

import android.content.Intent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PreloadHelperFactoryDefault implements IPreloadHelperFactory {
    public static final Companion Companion = new Companion();
    public static final PreloadHelperFactoryDefault instance = new PreloadHelperFactoryDefault();

    @JvmStatic
    public static final IPreloadHelperFactory getInstance() {
        return Companion.getInstance();
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public IPreloadHelper<?> createOrGetPreloadHelper(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public IPreloadHelper<?> getPreloadHelper(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public String getScene(String str, Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public void markCacheHit(String scene, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory
    public void preload(String scene, IPreloadHelper<?> preloadHelper, Intent intent) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(preloadHelper, "preloadHelper");
        Intrinsics.checkNotNullParameter(intent, "intent");
    }

    public static final class Companion {
        @JvmStatic
        public final IPreloadHelperFactory getInstance() {
            return PreloadHelperFactoryDefault.instance;
        }
    }
}
