package com.bytedance.ies.bullet.core.event;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes26.dex */
public final class KitActionType {
    public static final /* synthetic */ KitActionType[] $VALUES;
    public static final KitActionType Closed;
    public final String actionType = "closed";

    public static KitActionType valueOf(String str) {
        return (KitActionType) Enum.valueOf(KitActionType.class, str);
    }

    public static KitActionType[] values() {
        return (KitActionType[]) $VALUES.clone();
    }

    public final String getActionType() {
        return this.actionType;
    }

    static {
        KitActionType kitActionType = new KitActionType();
        Closed = kitActionType;
        $VALUES = new KitActionType[]{kitActionType};
    }
}
