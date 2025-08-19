package com.ss.android.ugc.aweme.dsp.common.utils;

import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DialogTouchArea {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogTouchArea[] $VALUES;
    public static final DialogTouchArea Arrow;
    public static final DialogTouchArea ArtistDescription;
    public static final DialogTouchArea ArtistName;
    public static final DialogTouchArea Author;
    public static final DialogTouchArea BackgroundImage;
    public static final DialogTouchArea CloseBtn;
    public static final DialogTouchArea CollectBtn;
    public static final DialogTouchArea CommentIcon;
    public static final DialogTouchArea CommentInfo;
    public static final DialogTouchArea CommentSlogan;
    public static final DialogTouchArea ConfirmBtn;
    public static final DialogTouchArea Cover;
    public static final DialogTouchArea DivideLine;
    public static final DialogTouchArea DownloadBtn;
    public static final DialogTouchArea DownloadCancel;
    public static final DialogTouchArea InstallBtn;
    public static final DialogTouchArea LikeIcon;
    public static final DialogTouchArea ListSongCover;
    public static final DialogTouchArea ListSongInfo;
    public static final DialogTouchArea ListenInAwemeTitle;
    public static final DialogTouchArea Lyric;
    public static final DialogTouchArea Play;
    public static final DialogTouchArea PlayIcon;
    public static final DialogTouchArea SubTitle;
    public static final DialogTouchArea Title;
    public final String value;

    public static EnumEntries<DialogTouchArea> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DialogTouchArea[] values() {
        return (DialogTouchArea[]) $VALUES.clone();
    }

    static {
        DialogTouchArea dialogTouchArea = new DialogTouchArea("Arrow", 0, "arrow");
        Arrow = dialogTouchArea;
        DialogTouchArea dialogTouchArea2 = new DialogTouchArea("Play", 1, "play");
        Play = dialogTouchArea2;
        DialogTouchArea dialogTouchArea3 = new DialogTouchArea("Cover", 2, "cover");
        Cover = dialogTouchArea3;
        DialogTouchArea dialogTouchArea4 = new DialogTouchArea("Author", 3, "author");
        Author = dialogTouchArea4;
        DialogTouchArea dialogTouchArea5 = new DialogTouchArea("Title", 4, MiPushMessage.KEY_TITLE);
        Title = dialogTouchArea5;
        DialogTouchArea dialogTouchArea6 = new DialogTouchArea("ListenInAwemeTitle", 5, "listen_in_aweme_title");
        ListenInAwemeTitle = dialogTouchArea6;
        DialogTouchArea dialogTouchArea7 = new DialogTouchArea("SubTitle", 6, "sub_title");
        SubTitle = dialogTouchArea7;
        DialogTouchArea dialogTouchArea8 = new DialogTouchArea("Lyric", 7, "lyric");
        Lyric = dialogTouchArea8;
        DialogTouchArea dialogTouchArea9 = new DialogTouchArea("BackgroundImage", 8, "background_image");
        BackgroundImage = dialogTouchArea9;
        DialogTouchArea dialogTouchArea10 = new DialogTouchArea("CloseBtn", 9, "close");
        CloseBtn = dialogTouchArea10;
        DialogTouchArea dialogTouchArea11 = new DialogTouchArea("ConfirmBtn", 10, "confirm");
        ConfirmBtn = dialogTouchArea11;
        DialogTouchArea dialogTouchArea12 = new DialogTouchArea("CollectBtn", 11, "collect_button");
        CollectBtn = dialogTouchArea12;
        DialogTouchArea dialogTouchArea13 = new DialogTouchArea("ArtistName", 12, "artist_name");
        ArtistName = dialogTouchArea13;
        DialogTouchArea dialogTouchArea14 = new DialogTouchArea("ArtistDescription", 13, "artist_description");
        ArtistDescription = dialogTouchArea14;
        DialogTouchArea dialogTouchArea15 = new DialogTouchArea("PlayIcon", 14, "playIcon");
        PlayIcon = dialogTouchArea15;
        DialogTouchArea dialogTouchArea16 = new DialogTouchArea("LikeIcon", 15, "likeIcon");
        LikeIcon = dialogTouchArea16;
        DialogTouchArea dialogTouchArea17 = new DialogTouchArea("CommentIcon", 16, "commentIcon");
        CommentIcon = dialogTouchArea17;
        DialogTouchArea dialogTouchArea18 = new DialogTouchArea("DivideLine", 17, "divide_line");
        DivideLine = dialogTouchArea18;
        DialogTouchArea dialogTouchArea19 = new DialogTouchArea("ListSongCover", 18, "list_song_cover");
        ListSongCover = dialogTouchArea19;
        DialogTouchArea dialogTouchArea20 = new DialogTouchArea("ListSongInfo", 19, "list_song_info");
        ListSongInfo = dialogTouchArea20;
        DialogTouchArea dialogTouchArea21 = new DialogTouchArea("DownloadCancel", 20, "download_cancel");
        DownloadCancel = dialogTouchArea21;
        DialogTouchArea dialogTouchArea22 = new DialogTouchArea("CommentInfo", 21, "comment_info");
        CommentInfo = dialogTouchArea22;
        DialogTouchArea dialogTouchArea23 = new DialogTouchArea("CommentSlogan", 22, "comment_slogan");
        CommentSlogan = dialogTouchArea23;
        DialogTouchArea dialogTouchArea24 = new DialogTouchArea("DownloadBtn", 23, "download");
        DownloadBtn = dialogTouchArea24;
        DialogTouchArea dialogTouchArea25 = new DialogTouchArea("InstallBtn", 24, "install");
        InstallBtn = dialogTouchArea25;
        DialogTouchArea[] dialogTouchAreaArr = {dialogTouchArea, dialogTouchArea2, dialogTouchArea3, dialogTouchArea4, dialogTouchArea5, dialogTouchArea6, dialogTouchArea7, dialogTouchArea8, dialogTouchArea9, dialogTouchArea10, dialogTouchArea11, dialogTouchArea12, dialogTouchArea13, dialogTouchArea14, dialogTouchArea15, dialogTouchArea16, dialogTouchArea17, dialogTouchArea18, dialogTouchArea19, dialogTouchArea20, dialogTouchArea21, dialogTouchArea22, dialogTouchArea23, dialogTouchArea24, dialogTouchArea25};
        $VALUES = dialogTouchAreaArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogTouchAreaArr);
    }

    public static DialogTouchArea valueOf(String str) {
        return (DialogTouchArea) Enum.valueOf(DialogTouchArea.class, str);
    }

    public DialogTouchArea(String str, int i, String str2) {
        this.value = str2;
    }
}
