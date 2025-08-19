package com.bytedance.push.interfaze;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes3.dex */
public final class IPushService$PushType {
    public static final /* synthetic */ IPushService$PushType[] $VALUES;
    public static final IPushService$PushType OPPO;
    public final int type = 10;

    public int getType() {
        return this.type;
    }

    static {
        IPushService$PushType iPushService$PushType = new IPushService$PushType();
        OPPO = iPushService$PushType;
        $VALUES = new IPushService$PushType[]{iPushService$PushType};
    }

    public static IPushService$PushType[] values() {
        return (IPushService$PushType[]) $VALUES.clone();
    }

    public static IPushService$PushType valueOf(String str) {
        return (IPushService$PushType) Enum.valueOf(IPushService$PushType.class, str);
    }
}
