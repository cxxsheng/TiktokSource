package com.ss.android.ugc.aweme.base;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class InteractSceneType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractSceneType[] $VALUES;
    public static final InteractSceneType INTERACT;
    public static final InteractSceneType VIEW;

    public static EnumEntries<InteractSceneType> getEntries() {
        return $ENTRIES;
    }

    public static InteractSceneType[] values() {
        return (InteractSceneType[]) $VALUES.clone();
    }

    static {
        InteractSceneType interactSceneType = new InteractSceneType("VIEW", 0);
        VIEW = interactSceneType;
        InteractSceneType interactSceneType2 = new InteractSceneType("INTERACT", 1);
        INTERACT = interactSceneType2;
        InteractSceneType[] interactSceneTypeArr = {interactSceneType, interactSceneType2};
        $VALUES = interactSceneTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactSceneTypeArr);
    }

    public static InteractSceneType valueOf(String str) {
        return (InteractSceneType) Enum.valueOf(InteractSceneType.class, str);
    }

    public InteractSceneType(String str, int i) {
    }
}
