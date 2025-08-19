package com.ss.android.ugc.aweme.im.service.security;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes29.dex */
public final class LinkScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LinkScene[] $VALUES;
    public static final LinkScene AUDIO;
    public static final LinkScene BATCH_OPERATOR;
    public static final LinkScene CHANGE_ANSWER;
    public static final LinkScene CREATE_GROUP;
    public static final LinkScene DANMU_EMOJI;
    public static final LinkScene DETAIL_MEDIA;
    public static final LinkScene FACIAL_GUESS;
    public static final LinkScene FAST_CHAT;
    public static final LinkScene FAST_MEDIA;
    public static final LinkScene INNER_PUSH;
    public static final LinkScene LIGHT_INTERACT;
    public static final LinkScene LIGHT_INTERACT_SERVICE;
    public static final LinkScene LIVE_ADVANCE;
    public static final LinkScene MY_FAVORITE;
    public static final LinkScene OUT_SHARE;
    public static final LinkScene REPLY_EMOJI;
    public static final LinkScene SEND_FILE;
    public static final LinkScene SHARE_ENGINE;
    public static final LinkScene SHARE_MERGE;
    public static final LinkScene SHARE_USER_PROFILE;
    public static final LinkScene UNKNOWN;
    public static final LinkScene UPLOAD;
    public static final LinkScene WHITE_LIST;

    public static EnumEntries<LinkScene> getEntries() {
        return $ENTRIES;
    }

    public static LinkScene[] values() {
        return (LinkScene[]) $VALUES.clone();
    }

    static {
        LinkScene linkScene = new LinkScene("LIGHT_INTERACT", 0);
        LIGHT_INTERACT = linkScene;
        LinkScene linkScene2 = new LinkScene("LIGHT_INTERACT_SERVICE", 1);
        LIGHT_INTERACT_SERVICE = linkScene2;
        LinkScene linkScene3 = new LinkScene("FAST_MEDIA", 2);
        FAST_MEDIA = linkScene3;
        LinkScene linkScene4 = new LinkScene("CREATE_GROUP", 3);
        CREATE_GROUP = linkScene4;
        LinkScene linkScene5 = new LinkScene("OUT_SHARE", 4);
        OUT_SHARE = linkScene5;
        LinkScene linkScene6 = new LinkScene("FAST_CHAT", 5);
        FAST_CHAT = linkScene6;
        LinkScene linkScene7 = new LinkScene("SHARE_ENGINE", 6);
        SHARE_ENGINE = linkScene7;
        LinkScene linkScene8 = new LinkScene("SHARE_MERGE", 7);
        SHARE_MERGE = linkScene8;
        LinkScene linkScene9 = new LinkScene("UPLOAD", 8);
        UPLOAD = linkScene9;
        LinkScene linkScene10 = new LinkScene("BATCH_OPERATOR", 9);
        BATCH_OPERATOR = linkScene10;
        LinkScene linkScene11 = new LinkScene("INNER_PUSH", 10);
        INNER_PUSH = linkScene11;
        LinkScene linkScene12 = new LinkScene("CHANGE_ANSWER", 11);
        CHANGE_ANSWER = linkScene12;
        LinkScene linkScene13 = new LinkScene("MY_FAVORITE", 12);
        MY_FAVORITE = linkScene13;
        LinkScene linkScene14 = new LinkScene("WHITE_LIST", 13);
        WHITE_LIST = linkScene14;
        LinkScene linkScene15 = new LinkScene("LIVE_ADVANCE", 14);
        LIVE_ADVANCE = linkScene15;
        LinkScene linkScene16 = new LinkScene("SHARE_USER_PROFILE", 15);
        SHARE_USER_PROFILE = linkScene16;
        LinkScene linkScene17 = new LinkScene("UNKNOWN", 16);
        UNKNOWN = linkScene17;
        LinkScene linkScene18 = new LinkScene("AUDIO", 17);
        AUDIO = linkScene18;
        LinkScene linkScene19 = new LinkScene("DETAIL_MEDIA", 18);
        DETAIL_MEDIA = linkScene19;
        LinkScene linkScene20 = new LinkScene("SEND_FILE", 19);
        SEND_FILE = linkScene20;
        LinkScene linkScene21 = new LinkScene("DANMU_EMOJI", 20);
        DANMU_EMOJI = linkScene21;
        LinkScene linkScene22 = new LinkScene("FACIAL_GUESS", 21);
        FACIAL_GUESS = linkScene22;
        LinkScene linkScene23 = new LinkScene("REPLY_EMOJI", 22);
        REPLY_EMOJI = linkScene23;
        LinkScene[] linkSceneArr = {linkScene, linkScene2, linkScene3, linkScene4, linkScene5, linkScene6, linkScene7, linkScene8, linkScene9, linkScene10, linkScene11, linkScene12, linkScene13, linkScene14, linkScene15, linkScene16, linkScene17, linkScene18, linkScene19, linkScene20, linkScene21, linkScene22, linkScene23};
        $VALUES = linkSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(linkSceneArr);
    }

    public static LinkScene valueOf(String str) {
        return (LinkScene) Enum.valueOf(LinkScene.class, str);
    }

    public LinkScene(String str, int i) {
    }
}
