package com.ss.android.ugc.aweme.live.msgcenter.interfaces;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ReleaseScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReleaseScene[] $VALUES;
    public static final ReleaseScene DEFAULT;
    public static final ReleaseScene EXIT_ROOM;

    public static EnumEntries<ReleaseScene> getEntries() {
        return $ENTRIES;
    }

    public static ReleaseScene[] values() {
        return (ReleaseScene[]) $VALUES.clone();
    }

    static {
        ReleaseScene releaseScene = new ReleaseScene("EXIT_ROOM", 0);
        EXIT_ROOM = releaseScene;
        ReleaseScene releaseScene2 = new ReleaseScene("DEFAULT", 1);
        DEFAULT = releaseScene2;
        ReleaseScene[] releaseSceneArr = {releaseScene, releaseScene2};
        $VALUES = releaseSceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(releaseSceneArr);
    }

    public static ReleaseScene valueOf(String str) {
        return (ReleaseScene) Enum.valueOf(ReleaseScene.class, str);
    }

    public ReleaseScene(String str, int i) {
    }
}
