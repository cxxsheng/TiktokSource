package com.ss.android.ugc.aweme.dsp.common.utils;

import X.C2196021AqL;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class LunaUserStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LunaUserStatus[] $VALUES;
    public static final C2196021AqL Companion;
    public static final LunaUserStatus New;
    public static final LunaUserStatus Old;
    public static final LunaUserStatus UnKnow;
    public final String status;

    public static EnumEntries<LunaUserStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static LunaUserStatus[] values() {
        return (LunaUserStatus[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.1AqL] */
    static {
        LunaUserStatus lunaUserStatus = new LunaUserStatus("UnKnow", 0, "unknow");
        UnKnow = lunaUserStatus;
        LunaUserStatus lunaUserStatus2 = new LunaUserStatus("New", 1, "new");
        New = lunaUserStatus2;
        LunaUserStatus lunaUserStatus3 = new LunaUserStatus("Old", 2, "olde");
        Old = lunaUserStatus3;
        LunaUserStatus[] lunaUserStatusArr = {lunaUserStatus, lunaUserStatus2, lunaUserStatus3};
        $VALUES = lunaUserStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(lunaUserStatusArr);
        Companion = new Object() { // from class: X.1AqL
        };
    }

    public static LunaUserStatus valueOf(String str) {
        return (LunaUserStatus) Enum.valueOf(LunaUserStatus.class, str);
    }

    public LunaUserStatus(String str, int i, String str2) {
        this.status = str2;
    }
}
