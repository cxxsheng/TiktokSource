package com.bytedance.android.livesdk.user;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes25.dex */
public final class LiveFollowScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ LiveFollowScene[] $VALUES;
    public static final LiveFollowScene END_PAGE;
    public static final LiveFollowScene FANS_CLUB_MESSAGE;
    public static final LiveFollowScene FANS_MIC_FOLLOW_GUILD;
    public static final LiveFollowScene FOLLOW_BACK;
    public static final LiveFollowScene FOLLOW_GUIDE;
    public static final LiveFollowScene KTV_DEFAULT;
    public static final LiveFollowScene KTV_HOT_PAGE;
    public static final LiveFollowScene KTV_RANK_PAGE;
    public static final LiveFollowScene LIVE_DEFAULT;
    public static final LiveFollowScene LIVE_DRAWER;
    public static final LiveFollowScene LONG_PRESS;
    public static final LiveFollowScene MATCH_USER_INFO;
    public static final LiveFollowScene MEDIA_MULTI_ANCHOR;
    public static final LiveFollowScene MEDIA_ROOM_DEFAULT;
    public static final LiveFollowScene MEDIA_USER_INFO;
    public static final LiveFollowScene MESSAGE_FOLLOW;
    public static final LiveFollowScene MULTI_ANCHOR_PANEL;
    public static final LiveFollowScene MULTI_ANCHOR_WINDOW;
    public static final LiveFollowScene MULTI_USER_ROOM_DEFAULT;
    public static final LiveFollowScene OFFICIAL_ROOM_ANCHOR;
    public static final LiveFollowScene OFFICIAL_ROOM_CHANNEL;
    public static final LiveFollowScene OFFICIAL_ROOM_DEFAULT;
    public static final LiveFollowScene PK_ANCHOR_WINDOW;
    public static final LiveFollowScene PK_BAN_USER_PANEL;
    public static final LiveFollowScene PK_DEFAULT;
    public static final LiveFollowScene PK_GUEST_INTERACT_PANEL;
    public static final LiveFollowScene PROFILE_DEFAULT;
    public static final LiveFollowScene PROFILE_ONLINE_USER;
    public static final LiveFollowScene PROFILE_PUBLIC_SCREEN;
    public static final LiveFollowScene PROFILE_USER_INFO;
    public static final LiveFollowScene RECOMMEND_ANCHOR_CARD;
    public static final LiveFollowScene RED_ENVELOPE;
    public static final LiveFollowScene REMIND_DIALOG;
    public static final LiveFollowScene REPLAY_USER_INFO;
    public static final LiveFollowScene TALK_ROOM_DEFAULT;
    public static final LiveFollowScene TALK_ROOM_GUEST_PANEL;
    public static final LiveFollowScene TALK_ROOM_INTERACT_PANEL;
    public static final LiveFollowScene USER_INFO;
    public static final LiveFollowScene VS_DANMU;
    public static final LiveFollowScene VS_FANS_MESSAGE;
    public static final LiveFollowScene VS_FOLLOW_GUIDE;
    public static final LiveFollowScene VS_LIVE_FANS_MESSAGE;
    public static final LiveFollowScene VS_ROOM_DEFAULT;
    public static final LiveFollowScene VS_USER_INFO;
    public static final LiveFollowScene VS_USER_PROFILE;
    public final int identity;
    public final String reportFromAction;
    public final String reportFromLabel;
    public final String reportFromPre = "16";

    public static EnumEntries<LiveFollowScene> getEntries() {
        return $ENTRIES;
    }

    public final int getIdentity() {
        return this.identity;
    }

    public final String getReportFromAction() {
        return this.reportFromAction;
    }

    public final String getReportFromLabel() {
        return this.reportFromLabel;
    }

    public final String getReportFromPre() {
        return this.reportFromPre;
    }

    public static LiveFollowScene[] values() {
        return (LiveFollowScene[]) $VALUES.clone();
    }

    static {
        LiveFollowScene liveFollowScene = new LiveFollowScene(0, 1, "LIVE_DEFAULT", "16", "0");
        LIVE_DEFAULT = liveFollowScene;
        LiveFollowScene liveFollowScene2 = new LiveFollowScene(1, 2, "USER_INFO", "16131", "1613101");
        USER_INFO = liveFollowScene2;
        LiveFollowScene liveFollowScene3 = new LiveFollowScene(2, 3, "PROFILE_USER_INFO", "16131", "1613101");
        PROFILE_USER_INFO = liveFollowScene3;
        LiveFollowScene liveFollowScene4 = new LiveFollowScene(3, 5, "PROFILE_PUBLIC_SCREEN", "16131", "1613103");
        PROFILE_PUBLIC_SCREEN = liveFollowScene4;
        LiveFollowScene liveFollowScene5 = new LiveFollowScene(4, 6, "PROFILE_DEFAULT", "16131", "1613104");
        PROFILE_DEFAULT = liveFollowScene5;
        LiveFollowScene liveFollowScene6 = new LiveFollowScene(5, 7, "LONG_PRESS", "16131", "1613105");
        LONG_PRESS = liveFollowScene6;
        LiveFollowScene liveFollowScene7 = new LiveFollowScene(6, 8, "FOLLOW_GUIDE", "16131", "1613106");
        FOLLOW_GUIDE = liveFollowScene7;
        LiveFollowScene liveFollowScene8 = new LiveFollowScene(7, 9, "END_PAGE", "16131", "1613107");
        END_PAGE = liveFollowScene8;
        LiveFollowScene liveFollowScene9 = new LiveFollowScene(8, 10, "REMIND_DIALOG", "16131", "1613108");
        REMIND_DIALOG = liveFollowScene9;
        LiveFollowScene liveFollowScene10 = new LiveFollowScene(9, 11, "FOLLOW_BACK", "16131", "1613109");
        FOLLOW_BACK = liveFollowScene10;
        LiveFollowScene liveFollowScene11 = new LiveFollowScene(10, 12, "MESSAGE_FOLLOW", "16131", "1613110");
        MESSAGE_FOLLOW = liveFollowScene11;
        LiveFollowScene liveFollowScene12 = new LiveFollowScene(11, 14, "MATCH_USER_INFO", "16131", "1613112");
        MATCH_USER_INFO = liveFollowScene12;
        LiveFollowScene liveFollowScene13 = new LiveFollowScene(12, 15, "REPLAY_USER_INFO", "16131", "1613113");
        REPLAY_USER_INFO = liveFollowScene13;
        LiveFollowScene liveFollowScene14 = new LiveFollowScene(13, 16, "FANS_CLUB_MESSAGE", "16131", "1613115");
        FANS_CLUB_MESSAGE = liveFollowScene14;
        LiveFollowScene liveFollowScene15 = new LiveFollowScene(14, 17, "PK_GUEST_INTERACT_PANEL", "16132", "1613201");
        PK_GUEST_INTERACT_PANEL = liveFollowScene15;
        LiveFollowScene liveFollowScene16 = new LiveFollowScene(15, 18, "PK_BAN_USER_PANEL", "16132", "1613202");
        PK_BAN_USER_PANEL = liveFollowScene16;
        LiveFollowScene liveFollowScene17 = new LiveFollowScene(16, 19, "PK_ANCHOR_WINDOW", "16132", "1613203");
        PK_ANCHOR_WINDOW = liveFollowScene17;
        LiveFollowScene liveFollowScene18 = new LiveFollowScene(17, 20, "PK_DEFAULT", "132", "13232");
        PK_DEFAULT = liveFollowScene18;
        LiveFollowScene liveFollowScene19 = new LiveFollowScene(18, 21, "OFFICIAL_ROOM_CHANNEL", "16133", "1613301");
        OFFICIAL_ROOM_CHANNEL = liveFollowScene19;
        LiveFollowScene liveFollowScene20 = new LiveFollowScene(19, 22, "OFFICIAL_ROOM_ANCHOR", "16133", "1613302");
        OFFICIAL_ROOM_ANCHOR = liveFollowScene20;
        LiveFollowScene liveFollowScene21 = new LiveFollowScene(20, 23, "OFFICIAL_ROOM_DEFAULT", "133", "13333");
        OFFICIAL_ROOM_DEFAULT = liveFollowScene21;
        LiveFollowScene liveFollowScene22 = new LiveFollowScene(21, 24, "TALK_ROOM_GUEST_PANEL", "16135", "1613501");
        TALK_ROOM_GUEST_PANEL = liveFollowScene22;
        LiveFollowScene liveFollowScene23 = new LiveFollowScene(22, 25, "TALK_ROOM_INTERACT_PANEL", "16135", "1613502");
        TALK_ROOM_INTERACT_PANEL = liveFollowScene23;
        LiveFollowScene liveFollowScene24 = new LiveFollowScene(23, 26, "TALK_ROOM_DEFAULT", "135", "13535");
        TALK_ROOM_DEFAULT = liveFollowScene24;
        LiveFollowScene liveFollowScene25 = new LiveFollowScene(24, 27, "KTV_HOT_PAGE", "16136", "1613601");
        KTV_HOT_PAGE = liveFollowScene25;
        LiveFollowScene liveFollowScene26 = new LiveFollowScene(25, 28, "KTV_RANK_PAGE", "16136", "1613602");
        KTV_RANK_PAGE = liveFollowScene26;
        LiveFollowScene liveFollowScene27 = new LiveFollowScene(26, 29, "KTV_DEFAULT", "136", "13636");
        KTV_DEFAULT = liveFollowScene27;
        LiveFollowScene liveFollowScene28 = new LiveFollowScene(27, 30, "MULTI_ANCHOR_WINDOW", "16137", "1613701");
        MULTI_ANCHOR_WINDOW = liveFollowScene28;
        LiveFollowScene liveFollowScene29 = new LiveFollowScene(28, 31, "MULTI_ANCHOR_PANEL", "16137", "1613702");
        MULTI_ANCHOR_PANEL = liveFollowScene29;
        LiveFollowScene liveFollowScene30 = new LiveFollowScene(29, 32, "FANS_MIC_FOLLOW_GUILD", "16137", "1613703");
        FANS_MIC_FOLLOW_GUILD = liveFollowScene30;
        LiveFollowScene liveFollowScene31 = new LiveFollowScene(30, 33, "MULTI_USER_ROOM_DEFAULT", "137", "13737");
        MULTI_USER_ROOM_DEFAULT = liveFollowScene31;
        LiveFollowScene liveFollowScene32 = new LiveFollowScene(31, 34, "MEDIA_USER_INFO", "16140", "1614001");
        MEDIA_USER_INFO = liveFollowScene32;
        LiveFollowScene liveFollowScene33 = new LiveFollowScene(32, 35, "MEDIA_MULTI_ANCHOR", "16140", "1614002");
        MEDIA_MULTI_ANCHOR = liveFollowScene33;
        LiveFollowScene liveFollowScene34 = new LiveFollowScene(33, 36, "MEDIA_ROOM_DEFAULT", "140", "14040");
        MEDIA_ROOM_DEFAULT = liveFollowScene34;
        LiveFollowScene liveFollowScene35 = new LiveFollowScene(34, 37, "VS_USER_INFO", "16134", "1613401");
        VS_USER_INFO = liveFollowScene35;
        LiveFollowScene liveFollowScene36 = new LiveFollowScene(35, 38, "VS_LIVE_FANS_MESSAGE", "16134", "1613402");
        VS_LIVE_FANS_MESSAGE = liveFollowScene36;
        LiveFollowScene liveFollowScene37 = new LiveFollowScene(36, 39, "VS_DANMU", "16134", "1613403");
        VS_DANMU = liveFollowScene37;
        LiveFollowScene liveFollowScene38 = new LiveFollowScene(37, 40, "VS_FOLLOW_GUIDE", "134", "13404");
        VS_FOLLOW_GUIDE = liveFollowScene38;
        LiveFollowScene liveFollowScene39 = new LiveFollowScene(38, 41, "VS_FANS_MESSAGE", "16134", "1613405");
        VS_FANS_MESSAGE = liveFollowScene39;
        LiveFollowScene liveFollowScene40 = new LiveFollowScene(39, 42, "VS_USER_PROFILE", "16134", "1613406");
        VS_USER_PROFILE = liveFollowScene40;
        LiveFollowScene liveFollowScene41 = new LiveFollowScene(40, 43, "VS_ROOM_DEFAULT", "134", "13434");
        VS_ROOM_DEFAULT = liveFollowScene41;
        LiveFollowScene liveFollowScene42 = new LiveFollowScene(41, 44, "RECOMMEND_ANCHOR_CARD", "161316", "0");
        RECOMMEND_ANCHOR_CARD = liveFollowScene42;
        LiveFollowScene liveFollowScene43 = new LiveFollowScene(42, 45, "LIVE_DRAWER", "131", "13116");
        LIVE_DRAWER = liveFollowScene43;
        LiveFollowScene liveFollowScene44 = new LiveFollowScene(43, 47, "PROFILE_ONLINE_USER", "16131", "1613102");
        PROFILE_ONLINE_USER = liveFollowScene44;
        LiveFollowScene liveFollowScene45 = new LiveFollowScene(44, 48, "RED_ENVELOPE", "16131", "1613111");
        RED_ENVELOPE = liveFollowScene45;
        LiveFollowScene[] liveFollowSceneArr = {liveFollowScene, liveFollowScene2, liveFollowScene3, liveFollowScene4, liveFollowScene5, liveFollowScene6, liveFollowScene7, liveFollowScene8, liveFollowScene9, liveFollowScene10, liveFollowScene11, liveFollowScene12, liveFollowScene13, liveFollowScene14, liveFollowScene15, liveFollowScene16, liveFollowScene17, liveFollowScene18, liveFollowScene19, liveFollowScene20, liveFollowScene21, liveFollowScene22, liveFollowScene23, liveFollowScene24, liveFollowScene25, liveFollowScene26, liveFollowScene27, liveFollowScene28, liveFollowScene29, liveFollowScene30, liveFollowScene31, liveFollowScene32, liveFollowScene33, liveFollowScene34, liveFollowScene35, liveFollowScene36, liveFollowScene37, liveFollowScene38, liveFollowScene39, liveFollowScene40, liveFollowScene41, liveFollowScene42, liveFollowScene43, liveFollowScene44, liveFollowScene45};
        $VALUES = liveFollowSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(liveFollowSceneArr);
    }

    public static LiveFollowScene valueOf(String str) {
        return (LiveFollowScene) Enum.valueOf(LiveFollowScene.class, str);
    }

    public LiveFollowScene(int i, int i2, String str, String str2, String str3) {
        this.identity = i2;
        this.reportFromLabel = str2;
        this.reportFromAction = str3;
    }
}
