package com.bytedance.sonic.base.service.io;

import android.content.res.AssetManager;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class SonicAppLoader {
    public final SonicLoaderService LIZ;

    private final native void nativeRegister(long j, SonicAppLoader sonicAppLoader, AssetManager assetManager);

    private final byte[] loadSync(String str) {
        return this.LIZ.loadSync(str);
    }

    public SonicAppLoader(SonicLoaderService impl) {
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.LIZ = impl;
    }

    private final String loadMedia(String str) {
        Uri uriLoadMedia = this.LIZ.loadMedia(str);
        if (uriLoadMedia != null) {
            return uriLoadMedia.toString();
        }
        return null;
    }

    private final void load(String str, long j) {
        this.LIZ.load(str, new ResolverImpl(j));
    }

    private final void loadUrl(String str, long j) {
        this.LIZ.loadUrl(str, new ResolverImpl(j));
    }

    public final void LIZ(long j, AssetManager assetManager) {
        Intrinsics.checkNotNullParameter(assetManager, "assetManager");
        nativeRegister(j, this, assetManager);
    }
}
