package com.ss.android.ugc.aweme.compliance.api.services.antiaddiction.mask.user;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes22.dex */
public final class UserMaskScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ UserMaskScene[] $VALUES;
    public static final UserMaskScene FEED;
    public static final UserMaskScene LIVE;
    public static final UserMaskScene PREVIEW;

    public static EnumEntries<UserMaskScene> getEntries() {
        return $ENTRIES;
    }

    public static UserMaskScene[] values() {
        return (UserMaskScene[]) $VALUES.clone();
    }

    static {
        UserMaskScene userMaskScene = new UserMaskScene("FEED", 0);
        FEED = userMaskScene;
        UserMaskScene userMaskScene2 = new UserMaskScene("LIVE", 1);
        LIVE = userMaskScene2;
        UserMaskScene userMaskScene3 = new UserMaskScene("PREVIEW", 2);
        PREVIEW = userMaskScene3;
        UserMaskScene[] userMaskSceneArr = {userMaskScene, userMaskScene2, userMaskScene3};
        $VALUES = userMaskSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(userMaskSceneArr);
    }

    public static UserMaskScene valueOf(String str) {
        return (UserMaskScene) Enum.valueOf(UserMaskScene.class, str);
    }

    public UserMaskScene(String str, int i) {
    }
}
