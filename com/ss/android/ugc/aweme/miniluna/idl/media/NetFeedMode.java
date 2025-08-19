package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C21320218Ov;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class NetFeedMode {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetFeedMode[] $VALUES;
    public static final C21320218Ov Companion;
    public static final NetFeedMode MIX;
    public static final NetFeedMode TRACK;
    public final String value;

    public static EnumEntries<NetFeedMode> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NetFeedMode[] values() {
        return (NetFeedMode[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.18Ov] */
    static {
        NetFeedMode netFeedMode = new NetFeedMode("TRACK", 0, "track");
        TRACK = netFeedMode;
        NetFeedMode netFeedMode2 = new NetFeedMode("MIX", 1, "mix");
        MIX = netFeedMode2;
        NetFeedMode[] netFeedModeArr = {netFeedMode, netFeedMode2};
        $VALUES = netFeedModeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netFeedModeArr);
        Companion = new Object() { // from class: X.18Ov
        };
    }

    public static NetFeedMode valueOf(String str) {
        return (NetFeedMode) Enum.valueOf(NetFeedMode.class, str);
    }

    public NetFeedMode(String str, int i, String str2) {
        this.value = str2;
    }
}
