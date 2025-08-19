package com.ss.android.ugc.aweme.miniluna.share;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class ShareItemType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ShareItemType[] $VALUES;
    public static final ShareItemType Album;
    public static final ShareItemType Artist;
    public static final ShareItemType Comment;
    public static final ShareItemType Playlist;
    public static final ShareItemType Track;
    public static final ShareItemType UgcVideo;
    public static final ShareItemType Video;
    public static final ShareItemType Webpage;
    public final String value;

    public static EnumEntries<ShareItemType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static ShareItemType[] values() {
        return (ShareItemType[]) $VALUES.clone();
    }

    static {
        ShareItemType shareItemType = new ShareItemType("Artist", 0, "artist");
        Artist = shareItemType;
        ShareItemType shareItemType2 = new ShareItemType("Album", 1, "album");
        Album = shareItemType2;
        ShareItemType shareItemType3 = new ShareItemType("Track", 2, "track");
        Track = shareItemType3;
        ShareItemType shareItemType4 = new ShareItemType("Playlist", 3, "playlist");
        Playlist = shareItemType4;
        ShareItemType shareItemType5 = new ShareItemType("Video", 4, "mv");
        Video = shareItemType5;
        ShareItemType shareItemType6 = new ShareItemType("Webpage", 5, "webpage");
        Webpage = shareItemType6;
        ShareItemType shareItemType7 = new ShareItemType("Comment", 6, UGCMonitor.EVENT_COMMENT);
        Comment = shareItemType7;
        ShareItemType shareItemType8 = new ShareItemType("UgcVideo", 7, "ugc_video");
        UgcVideo = shareItemType8;
        ShareItemType[] shareItemTypeArr = {shareItemType, shareItemType2, shareItemType3, shareItemType4, shareItemType5, shareItemType6, shareItemType7, shareItemType8};
        $VALUES = shareItemTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(shareItemTypeArr);
    }

    public static ShareItemType valueOf(String str) {
        return (ShareItemType) Enum.valueOf(ShareItemType.class, str);
    }

    public ShareItemType(String str, int i, String str2) {
        this.value = str2;
    }
}
