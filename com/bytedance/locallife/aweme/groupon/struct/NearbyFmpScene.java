package com.bytedance.locallife.aweme.groupon.struct;

import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class NearbyFmpScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyFmpScene[] $VALUES;
    public static final NearbyFmpScene BOTH_SHOW;
    public static final NearbyFmpScene NONE_SHOW;
    public static final NearbyFmpScene ONLY_DIAMOND;
    public static final NearbyFmpScene ONLY_FEED;
    public final String value;

    public static EnumEntries<NearbyFmpScene> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static NearbyFmpScene[] values() {
        return (NearbyFmpScene[]) $VALUES.clone();
    }

    static {
        NearbyFmpScene nearbyFmpScene = new NearbyFmpScene("NONE_SHOW", 0, ProfileManager.VERSION);
        NONE_SHOW = nearbyFmpScene;
        NearbyFmpScene nearbyFmpScene2 = new NearbyFmpScene("ONLY_DIAMOND", 1, "2");
        ONLY_DIAMOND = nearbyFmpScene2;
        NearbyFmpScene nearbyFmpScene3 = new NearbyFmpScene("ONLY_FEED", 2, "3");
        ONLY_FEED = nearbyFmpScene3;
        NearbyFmpScene nearbyFmpScene4 = new NearbyFmpScene("BOTH_SHOW", 3, "4");
        BOTH_SHOW = nearbyFmpScene4;
        NearbyFmpScene[] nearbyFmpSceneArr = {nearbyFmpScene, nearbyFmpScene2, nearbyFmpScene3, nearbyFmpScene4};
        $VALUES = nearbyFmpSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyFmpSceneArr);
    }

    public static NearbyFmpScene valueOf(String str) {
        return (NearbyFmpScene) Enum.valueOf(NearbyFmpScene.class, str);
    }

    public NearbyFmpScene(String str, int i, String str2) {
        this.value = str2;
    }
}
