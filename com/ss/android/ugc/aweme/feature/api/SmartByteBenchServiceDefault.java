package com.ss.android.ugc.aweme.feature.api;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class SmartByteBenchServiceDefault implements SmartByteBenchService {
    @Override // com.ss.android.ugc.aweme.feature.api.SmartByteBenchService
    public Object getByteBenchScore(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return Float.valueOf(0.0f);
    }
}
