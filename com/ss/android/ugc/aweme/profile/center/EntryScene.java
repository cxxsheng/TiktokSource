package com.ss.android.ugc.aweme.profile.center;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EntryScene {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntryScene[] $VALUES;
    public static final EntryScene PERSONAL_PAGE;
    public final int value = 0;

    public static EnumEntries<EntryScene> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntryScene[] values() {
        return (EntryScene[]) $VALUES.clone();
    }

    static {
        EntryScene entryScene = new EntryScene();
        PERSONAL_PAGE = entryScene;
        EntryScene[] entrySceneArr = {entryScene};
        $VALUES = entrySceneArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entrySceneArr);
    }

    public static EntryScene valueOf(String str) {
        return (EntryScene) Enum.valueOf(EntryScene.class, str);
    }
}
