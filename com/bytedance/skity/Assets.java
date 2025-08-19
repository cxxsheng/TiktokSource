package com.bytedance.skity;

import android.content.res.AssetManager;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class Assets {
    public static final Assets LIZ = new Assets();
    public static long LIZIZ;

    @JvmStatic
    public static final native long nativeInit(AssetManager assetManager);

    public static boolean LIZ(AssetManager asset) {
        Intrinsics.checkNotNullParameter(asset, "asset");
        if (LIZIZ == 0) {
            LIZIZ = nativeInit(asset);
        }
        if (LIZIZ != 0) {
            return true;
        }
        return false;
    }
}
