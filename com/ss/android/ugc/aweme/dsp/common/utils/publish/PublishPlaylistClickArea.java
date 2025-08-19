package com.ss.android.ugc.aweme.dsp.common.utils.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PublishPlaylistClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PublishPlaylistClickArea[] $VALUES;
    public static final PublishPlaylistClickArea Create;
    public static final PublishPlaylistClickArea EnterPlaylist;
    public static final PublishPlaylistClickArea Exit;
    public static final PublishPlaylistClickArea SelectPlaylist;
    public final String value;

    public static EnumEntries<PublishPlaylistClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PublishPlaylistClickArea[] values() {
        return (PublishPlaylistClickArea[]) $VALUES.clone();
    }

    static {
        PublishPlaylistClickArea publishPlaylistClickArea = new PublishPlaylistClickArea("Create", 0, "create");
        Create = publishPlaylistClickArea;
        PublishPlaylistClickArea publishPlaylistClickArea2 = new PublishPlaylistClickArea("EnterPlaylist", 1, "enter_playlist");
        EnterPlaylist = publishPlaylistClickArea2;
        PublishPlaylistClickArea publishPlaylistClickArea3 = new PublishPlaylistClickArea("SelectPlaylist", 2, "select_playlist");
        SelectPlaylist = publishPlaylistClickArea3;
        PublishPlaylistClickArea publishPlaylistClickArea4 = new PublishPlaylistClickArea("Exit", 3, "exit");
        Exit = publishPlaylistClickArea4;
        PublishPlaylistClickArea[] publishPlaylistClickAreaArr = {publishPlaylistClickArea, publishPlaylistClickArea2, publishPlaylistClickArea3, publishPlaylistClickArea4};
        $VALUES = publishPlaylistClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(publishPlaylistClickAreaArr);
    }

    public static PublishPlaylistClickArea valueOf(String str) {
        return (PublishPlaylistClickArea) Enum.valueOf(PublishPlaylistClickArea.class, str);
    }

    public PublishPlaylistClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
