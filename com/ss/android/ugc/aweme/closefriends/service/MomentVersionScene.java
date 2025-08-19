package com.ss.android.ugc.aweme.closefriends.service;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes30.dex */
public final class MomentVersionScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MomentVersionScene[] $VALUES;
    public static final MomentVersionScene PATH_AWEME_V1_SOCIAL_COUNT;
    public static final MomentVersionScene PATH_CF_FEED;
    public static final MomentVersionScene PATH_IM_USER_FRIEND_RECOMMEND;
    public static final MomentVersionScene PATH_UC_COLOR_RING_REQUEST;

    public static EnumEntries<MomentVersionScene> getEntries() {
        return $ENTRIES;
    }

    public static MomentVersionScene[] values() {
        return (MomentVersionScene[]) $VALUES.clone();
    }

    static {
        MomentVersionScene momentVersionScene = new MomentVersionScene("PATH_CF_FEED", 0);
        PATH_CF_FEED = momentVersionScene;
        MomentVersionScene momentVersionScene2 = new MomentVersionScene("PATH_IM_USER_FRIEND_RECOMMEND", 1);
        PATH_IM_USER_FRIEND_RECOMMEND = momentVersionScene2;
        MomentVersionScene momentVersionScene3 = new MomentVersionScene("PATH_UC_COLOR_RING_REQUEST", 2);
        PATH_UC_COLOR_RING_REQUEST = momentVersionScene3;
        MomentVersionScene momentVersionScene4 = new MomentVersionScene("PATH_AWEME_V1_SOCIAL_COUNT", 3);
        PATH_AWEME_V1_SOCIAL_COUNT = momentVersionScene4;
        MomentVersionScene[] momentVersionSceneArr = {momentVersionScene, momentVersionScene2, momentVersionScene3, momentVersionScene4};
        $VALUES = momentVersionSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(momentVersionSceneArr);
    }

    public static MomentVersionScene valueOf(String str) {
        return (MomentVersionScene) Enum.valueOf(MomentVersionScene.class, str);
    }

    public MomentVersionScene(String str, int i) {
    }
}
