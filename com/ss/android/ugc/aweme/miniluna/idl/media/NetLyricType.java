package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C2198371Au8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class NetLyricType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetLyricType[] $VALUES;
    public static final C2198371Au8 Companion;
    public static final NetLyricType KRC;
    public static final NetLyricType LRC;
    public final String value;

    public static EnumEntries<NetLyricType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NetLyricType[] values() {
        return (NetLyricType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Au8] */
    static {
        NetLyricType netLyricType = new NetLyricType("LRC", 0, "lrc");
        LRC = netLyricType;
        NetLyricType netLyricType2 = new NetLyricType("KRC", 1, "krc");
        KRC = netLyricType2;
        NetLyricType[] netLyricTypeArr = {netLyricType, netLyricType2};
        $VALUES = netLyricTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netLyricTypeArr);
        Companion = new Object() { // from class: X.1Au8
        };
    }

    public static NetLyricType valueOf(String str) {
        return (NetLyricType) Enum.valueOf(NetLyricType.class, str);
    }

    public NetLyricType(String str, int i, String str2) {
        this.value = str2;
    }
}
