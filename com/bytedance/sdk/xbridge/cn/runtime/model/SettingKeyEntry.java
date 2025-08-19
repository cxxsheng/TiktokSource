package com.bytedance.sdk.xbridge.cn.runtime.model;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class SettingKeyEntry {
    public final String LIZ;
    public final SettingValueType LIZIZ;

    public SettingKeyEntry(String key, SettingValueType type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = key;
        this.LIZIZ = type;
    }
}
