package com.ss.android.ugc.aweme.sticker.repository.api.util;

import X.C0RWL;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class EffectDownloadedMemoryCache {
    public static final EffectDownloadedMemoryCache LIZ = new EffectDownloadedMemoryCache();
    public static final ConcurrentHashMap<String, C0RWL> LIZIZ = new ConcurrentHashMap<>();

    public final void clear() {
        LIZIZ.clear();
    }

    public static void LIZ(String effectId, boolean z) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        ConcurrentHashMap<String, C0RWL> concurrentHashMap = LIZIZ;
        C0RWL c0rwl = concurrentHashMap.get(effectId);
        if (c0rwl == null) {
            concurrentHashMap.put(effectId, new C0RWL(Boolean.valueOf(z), Long.valueOf(System.currentTimeMillis()), 12));
        } else {
            c0rwl.LIZ = Long.valueOf(System.currentTimeMillis());
            c0rwl.LIZIZ = Boolean.valueOf(z);
        }
    }
}
