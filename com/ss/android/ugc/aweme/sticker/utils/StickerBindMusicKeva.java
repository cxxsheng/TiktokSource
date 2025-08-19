package com.ss.android.ugc.aweme.sticker.utils;

import com.bytedance.keva.Keva;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class StickerBindMusicKeva {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(554));

    @JvmStatic
    public static final String LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        return ((Keva) LIZ.getValue()).getString(str, null);
    }

    @JvmStatic
    public static final void LIZ(String musicId, String musicPath) {
        Intrinsics.checkNotNullParameter(musicId, "musicId");
        Intrinsics.checkNotNullParameter(musicPath, "musicPath");
        ((Keva) LIZ.getValue()).storeString(musicId, musicPath);
    }
}
