package com.bytedance.locallife.pdp.action;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class JSBroadcastType {
    public static final /* synthetic */ JSBroadcastType[] $VALUES;
    public static final JSBroadcastType OPEN_RATE;
    public final int type = 1;

    public static JSBroadcastType valueOf(String str) {
        return (JSBroadcastType) Enum.valueOf(JSBroadcastType.class, str);
    }

    public static JSBroadcastType[] values() {
        return (JSBroadcastType[]) $VALUES.clone();
    }

    public final int getType() {
        return this.type;
    }

    static {
        JSBroadcastType jSBroadcastType = new JSBroadcastType();
        OPEN_RATE = jSBroadcastType;
        $VALUES = new JSBroadcastType[]{jSBroadcastType};
    }
}
