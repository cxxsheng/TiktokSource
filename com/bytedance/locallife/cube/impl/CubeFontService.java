package com.bytedance.locallife.cube.impl;

import X.InterfaceC1914000znX;
import X.InterfaceC2292741Ehx;
import android.content.res.AssetManager;
import android.graphics.Typeface;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class CubeFontService implements InterfaceC1914000znX {
    public final ConcurrentHashMap<InterfaceC2292741Ehx, TypefaceCache.LazyProvider> lazyProviderMap = new ConcurrentHashMap<>();

    @Override // X.InterfaceC1914000znX
    public boolean containsTypeface(String fontFamilyName) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        return TypefaceCache.containsTypeface(fontFamilyName);
    }

    public void addLazyProviderWrapper(InterfaceC2292741Ehx cubeLazyProvider) {
        Intrinsics.checkNotNullParameter(cubeLazyProvider, "cubeLazyProvider");
        TypefaceCache.LazyProvider lazyProvider = new TypefaceCache.LazyProvider() { // from class: X.1Ehw
            @Override // com.lynx.tasm.behavior.shadow.text.TypefaceCache.LazyProvider
            public final Typeface getTypeface(String str, int i) {
                throw null;
            }
        };
        TypefaceCache.addLazyProvider(lazyProvider);
        this.lazyProviderMap.put(cubeLazyProvider, lazyProvider);
    }

    public void removeLazyProviderWrapper(InterfaceC2292741Ehx cubeLazyProvider) {
        Intrinsics.checkNotNullParameter(cubeLazyProvider, "cubeLazyProvider");
        if (this.lazyProviderMap.containsKey(cubeLazyProvider)) {
            this.lazyProviderMap.remove(cubeLazyProvider);
        }
    }

    @Override // X.InterfaceC1914000znX
    public void cacheTypeface(String fontFamilyName, int i, Typeface typeface) {
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(typeface, "typeface");
        TypefaceCache.cacheTypeface(fontFamilyName, i, typeface);
    }

    public void cacheTypefaceFromAssets(AssetManager assetManager, String fontFamilyName, int i, String path) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(path, "path");
        TypefaceCache.cacheTypefaceFromAssets(assetManager, fontFamilyName, i, path);
    }

    public Typeface getTypefaceFromAssets(AssetManager assetManager, String fontFamilyName, int i, String path) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        Intrinsics.checkNotNullParameter(fontFamilyName, "fontFamilyName");
        Intrinsics.checkNotNullParameter(path, "path");
        return TypefaceCache.getTypefaceFromAssets(assetManager, fontFamilyName, i, path);
    }
}
