package com.bytedance.common.ultra.danmaku.empty;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes14.dex */
public final class EScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EScene[] $VALUES;
    public static final EScene CLOSE = new EScene("CLOSE", 0, "empty_scene_switch_off");
    public static final EScene NOT_SUPPORT = new EScene("NOT_SUPPORT", 1, "empty_scene_un_support");
    public static final EScene NO_DANMAKU = new EScene("NO_DANMAKU", 2, "empty_scene_zero_danmaku");
    public final String trackKey;

    public static final /* synthetic */ EScene[] $values() {
        return new EScene[]{CLOSE, NOT_SUPPORT, NO_DANMAKU};
    }

    public static EnumEntries<EScene> getEntries() {
        return $ENTRIES;
    }

    public final String getTrackKey() {
        return this.trackKey;
    }

    public static EScene[] values() {
        return (EScene[]) $VALUES.clone();
    }

    static {
        EScene[] eSceneArr$values = $values();
        $VALUES = eSceneArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(eSceneArr$values);
    }

    public static EScene valueOf(String str) {
        return (EScene) Enum.valueOf(EScene.class, str);
    }

    public EScene(String str, int i, String str2) {
        this.trackKey = str2;
    }
}
