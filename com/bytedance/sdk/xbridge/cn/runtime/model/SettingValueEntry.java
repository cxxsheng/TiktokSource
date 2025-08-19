package com.bytedance.sdk.xbridge.cn.runtime.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SettingValueEntry {
    public final String LIZ;
    public final Object LIZIZ;

    public SettingValueEntry(String key, Object value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZ = key;
        this.LIZIZ = value;
    }
}
