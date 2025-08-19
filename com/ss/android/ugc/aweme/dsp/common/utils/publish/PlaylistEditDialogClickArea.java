package com.ss.android.ugc.aweme.dsp.common.utils.publish;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class PlaylistEditDialogClickArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PlaylistEditDialogClickArea[] $VALUES;
    public static final PlaylistEditDialogClickArea AddSong;
    public static final PlaylistEditDialogClickArea Edit;
    public static final PlaylistEditDialogClickArea Exit;
    public static final PlaylistEditDialogClickArea Manage;
    public final String value;

    public static EnumEntries<PlaylistEditDialogClickArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PlaylistEditDialogClickArea[] values() {
        return (PlaylistEditDialogClickArea[]) $VALUES.clone();
    }

    static {
        PlaylistEditDialogClickArea playlistEditDialogClickArea = new PlaylistEditDialogClickArea("Edit", 0, "edit");
        Edit = playlistEditDialogClickArea;
        PlaylistEditDialogClickArea playlistEditDialogClickArea2 = new PlaylistEditDialogClickArea("AddSong", 1, "add_song");
        AddSong = playlistEditDialogClickArea2;
        PlaylistEditDialogClickArea playlistEditDialogClickArea3 = new PlaylistEditDialogClickArea("Manage", 2, "manage");
        Manage = playlistEditDialogClickArea3;
        PlaylistEditDialogClickArea playlistEditDialogClickArea4 = new PlaylistEditDialogClickArea("Exit", 3, "exit");
        Exit = playlistEditDialogClickArea4;
        PlaylistEditDialogClickArea[] playlistEditDialogClickAreaArr = {playlistEditDialogClickArea, playlistEditDialogClickArea2, playlistEditDialogClickArea3, playlistEditDialogClickArea4};
        $VALUES = playlistEditDialogClickAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(playlistEditDialogClickAreaArr);
    }

    public static PlaylistEditDialogClickArea valueOf(String str) {
        return (PlaylistEditDialogClickArea) Enum.valueOf(PlaylistEditDialogClickArea.class, str);
    }

    public PlaylistEditDialogClickArea(String str, int i, String str2) {
        this.value = str2;
    }
}
