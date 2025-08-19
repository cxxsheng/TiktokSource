package com.bytedance.android.xr.xrsdk_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class ServerActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServerActionType[] $VALUES;
    public static final ServerActionType CREATE = new ServerActionType("CREATE", 0, 0);
    public static final ServerActionType JOIN = new ServerActionType("JOIN", 1, 1);
    public final int value;

    public static final /* synthetic */ ServerActionType[] $values() {
        return new ServerActionType[]{CREATE, JOIN};
    }

    public static EnumEntries<ServerActionType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static ServerActionType[] values() {
        return (ServerActionType[]) $VALUES.clone();
    }

    static {
        ServerActionType[] serverActionTypeArr$values = $values();
        $VALUES = serverActionTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(serverActionTypeArr$values);
    }

    public static ServerActionType valueOf(String str) {
        return (ServerActionType) Enum.valueOf(ServerActionType.class, str);
    }

    public ServerActionType(String str, int i, int i2) {
        this.value = i2;
    }
}
