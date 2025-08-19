package com.bytedance.android.livesdk.revenue.user;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes39.dex */
public final class RevLiveFollowScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevLiveFollowScene[] $VALUES;
    public static final RevLiveFollowScene MultiAnchor;
    public static final RevLiveFollowScene MultiAnchorPanel;
    public static final RevLiveFollowScene PK;
    public static final RevLiveFollowScene PkBanUserPanel;
    public static final RevLiveFollowScene ProfilePublicScreen;
    public static final RevLiveFollowScene RedPacket;
    public static final RevLiveFollowScene UserInfo;

    public static EnumEntries<RevLiveFollowScene> getEntries() {
        return $ENTRIES;
    }

    public static RevLiveFollowScene[] values() {
        return (RevLiveFollowScene[]) $VALUES.clone();
    }

    static {
        RevLiveFollowScene revLiveFollowScene = new RevLiveFollowScene("RedPacket", 0);
        RedPacket = revLiveFollowScene;
        RevLiveFollowScene revLiveFollowScene2 = new RevLiveFollowScene("UserInfo", 1);
        UserInfo = revLiveFollowScene2;
        RevLiveFollowScene revLiveFollowScene3 = new RevLiveFollowScene("ProfilePublicScreen", 2);
        ProfilePublicScreen = revLiveFollowScene3;
        RevLiveFollowScene revLiveFollowScene4 = new RevLiveFollowScene("MultiAnchor", 3);
        MultiAnchor = revLiveFollowScene4;
        RevLiveFollowScene revLiveFollowScene5 = new RevLiveFollowScene("PK", 4);
        PK = revLiveFollowScene5;
        RevLiveFollowScene revLiveFollowScene6 = new RevLiveFollowScene("PkBanUserPanel", 5);
        PkBanUserPanel = revLiveFollowScene6;
        RevLiveFollowScene revLiveFollowScene7 = new RevLiveFollowScene("MultiAnchorPanel", 6);
        MultiAnchorPanel = revLiveFollowScene7;
        RevLiveFollowScene[] revLiveFollowSceneArr = {revLiveFollowScene, revLiveFollowScene2, revLiveFollowScene3, revLiveFollowScene4, revLiveFollowScene5, revLiveFollowScene6, revLiveFollowScene7};
        $VALUES = revLiveFollowSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revLiveFollowSceneArr);
    }

    public static RevLiveFollowScene valueOf(String str) {
        return (RevLiveFollowScene) Enum.valueOf(RevLiveFollowScene.class, str);
    }

    public RevLiveFollowScene(String str, int i) {
    }
}
