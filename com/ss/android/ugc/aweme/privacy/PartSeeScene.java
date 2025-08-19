package com.ss.android.ugc.aweme.privacy;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PartSeeScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PartSeeScene[] $VALUES;
    public static final PartSeeScene DIGG;
    public static final PartSeeScene REPLY;
    public static final PartSeeScene SHARE;

    public static EnumEntries<PartSeeScene> getEntries() {
        return $ENTRIES;
    }

    public static PartSeeScene[] values() {
        return (PartSeeScene[]) $VALUES.clone();
    }

    static {
        PartSeeScene partSeeScene = new PartSeeScene("SHARE", 0);
        SHARE = partSeeScene;
        PartSeeScene partSeeScene2 = new PartSeeScene("DIGG", 1);
        DIGG = partSeeScene2;
        PartSeeScene partSeeScene3 = new PartSeeScene("REPLY", 2);
        REPLY = partSeeScene3;
        PartSeeScene[] partSeeSceneArr = {partSeeScene, partSeeScene2, partSeeScene3};
        $VALUES = partSeeSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(partSeeSceneArr);
    }

    public static PartSeeScene valueOf(String str) {
        return (PartSeeScene) Enum.valueOf(PartSeeScene.class, str);
    }

    public PartSeeScene(String str, int i) {
    }
}
