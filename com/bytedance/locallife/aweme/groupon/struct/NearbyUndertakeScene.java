package com.bytedance.locallife.aweme.groupon.struct;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class NearbyUndertakeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NearbyUndertakeScene[] $VALUES;
    public static final NearbyUndertakeScene ALL;
    public static final NearbyUndertakeScene DUAL;
    public static final NearbyUndertakeScene FULL;

    public static EnumEntries<NearbyUndertakeScene> getEntries() {
        return $ENTRIES;
    }

    public static NearbyUndertakeScene[] values() {
        return (NearbyUndertakeScene[]) $VALUES.clone();
    }

    static {
        NearbyUndertakeScene nearbyUndertakeScene = new NearbyUndertakeScene("ALL", 0);
        ALL = nearbyUndertakeScene;
        NearbyUndertakeScene nearbyUndertakeScene2 = new NearbyUndertakeScene("FULL", 1);
        FULL = nearbyUndertakeScene2;
        NearbyUndertakeScene nearbyUndertakeScene3 = new NearbyUndertakeScene("DUAL", 2);
        DUAL = nearbyUndertakeScene3;
        NearbyUndertakeScene[] nearbyUndertakeSceneArr = {nearbyUndertakeScene, nearbyUndertakeScene2, nearbyUndertakeScene3};
        $VALUES = nearbyUndertakeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(nearbyUndertakeSceneArr);
    }

    public static NearbyUndertakeScene valueOf(String str) {
        return (NearbyUndertakeScene) Enum.valueOf(NearbyUndertakeScene.class, str);
    }

    public NearbyUndertakeScene(String str, int i) {
    }
}
