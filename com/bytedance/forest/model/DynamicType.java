package com.bytedance.forest.model;

import kotlin.Deprecated;

@Deprecated(message = "use waitGeckoUpdate instead")
/* loaded from: classes26.dex */
public final class DynamicType {
    public static final DynamicType INSTANCE = new DynamicType();

    public final boolean asWaitGeckoUpdate(int i) {
        return i == 1 || i == 2;
    }
}
