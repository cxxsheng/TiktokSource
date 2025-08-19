package com.ss.android.ugc.aweme.miniluna.idl.media;

import X.C18Q6;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes40.dex */
public final class NetFeedItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NetFeedItemType[] $VALUES;
    public static final C18Q6 Companion;
    public static final NetFeedItemType TRACK;
    public static final NetFeedItemType VIDEO_TRACK;
    public final String value;

    public static EnumEntries<NetFeedItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NetFeedItemType[] values() {
        return (NetFeedItemType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.18Q6] */
    static {
        NetFeedItemType netFeedItemType = new NetFeedItemType("TRACK", 0, "track");
        TRACK = netFeedItemType;
        NetFeedItemType netFeedItemType2 = new NetFeedItemType("VIDEO_TRACK", 1, "video_track_mix");
        VIDEO_TRACK = netFeedItemType2;
        NetFeedItemType[] netFeedItemTypeArr = {netFeedItemType, netFeedItemType2};
        $VALUES = netFeedItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(netFeedItemTypeArr);
        Companion = new Object() { // from class: X.18Q6
        };
    }

    public static NetFeedItemType valueOf(String str) {
        return (NetFeedItemType) Enum.valueOf(NetFeedItemType.class, str);
    }

    public NetFeedItemType(String str, int i, String str2) {
        this.value = str2;
    }
}
