package com.ss.android.ugc.aweme.miniluna.minibar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MinibarSceneTag {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MinibarSceneTag[] $VALUES;
    public static final MinibarSceneTag NORMAL;
    public static final MinibarSceneTag SEARCH;

    public static EnumEntries<MinibarSceneTag> getEntries() {
        return $ENTRIES;
    }

    public static MinibarSceneTag[] values() {
        return (MinibarSceneTag[]) $VALUES.clone();
    }

    static {
        MinibarSceneTag minibarSceneTag = new MinibarSceneTag("NORMAL", 0);
        NORMAL = minibarSceneTag;
        MinibarSceneTag minibarSceneTag2 = new MinibarSceneTag("SEARCH", 1);
        SEARCH = minibarSceneTag2;
        MinibarSceneTag[] minibarSceneTagArr = {minibarSceneTag, minibarSceneTag2};
        $VALUES = minibarSceneTagArr;
        $ENTRIES = EnumEntriesKt.enumEntries(minibarSceneTagArr);
    }

    public static MinibarSceneTag valueOf(String str) {
        return (MinibarSceneTag) Enum.valueOf(MinibarSceneTag.class, str);
    }

    public MinibarSceneTag(String str, int i) {
    }
}
