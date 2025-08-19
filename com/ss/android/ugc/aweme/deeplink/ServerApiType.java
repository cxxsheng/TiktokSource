package com.ss.android.ugc.aweme.deeplink;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class ServerApiType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ServerApiType[] $VALUES;
    public static final ServerApiType FEED;
    public static final ServerApiType NEW_USER_GUIDE;
    public static final ServerApiType SUGGEST;
    public final int type;

    public static EnumEntries<ServerApiType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ServerApiType[] values() {
        return (ServerApiType[]) $VALUES.clone();
    }

    static {
        ServerApiType serverApiType = new ServerApiType("FEED", 0, 1);
        FEED = serverApiType;
        ServerApiType serverApiType2 = new ServerApiType("SUGGEST", 1, 2);
        SUGGEST = serverApiType2;
        ServerApiType serverApiType3 = new ServerApiType("NEW_USER_GUIDE", 2, 3);
        NEW_USER_GUIDE = serverApiType3;
        ServerApiType[] serverApiTypeArr = {serverApiType, serverApiType2, serverApiType3};
        $VALUES = serverApiTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(serverApiTypeArr);
    }

    public static ServerApiType valueOf(String str) {
        return (ServerApiType) Enum.valueOf(ServerApiType.class, str);
    }

    public ServerApiType(String str, int i, int i2) {
        this.type = i2;
    }
}
