package com.bytedance.salamander.endlive;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class FOLLOW_ANIMATION {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FOLLOW_ANIMATION[] $VALUES;
    public static final FOLLOW_ANIMATION END;
    public static final FOLLOW_ANIMATION FOLLOWING;
    public final long value;

    public static EnumEntries<FOLLOW_ANIMATION> getEntries() {
        return $ENTRIES;
    }

    public final long getValue() {
        return this.value;
    }

    public static FOLLOW_ANIMATION[] values() {
        return (FOLLOW_ANIMATION[]) $VALUES.clone();
    }

    static {
        FOLLOW_ANIMATION follow_animation = new FOLLOW_ANIMATION("FOLLOWING", 0, 0L);
        FOLLOWING = follow_animation;
        FOLLOW_ANIMATION follow_animation2 = new FOLLOW_ANIMATION("END", 1, 1L);
        END = follow_animation2;
        FOLLOW_ANIMATION[] follow_animationArr = {follow_animation, follow_animation2};
        $VALUES = follow_animationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(follow_animationArr);
    }

    public static FOLLOW_ANIMATION valueOf(String str) {
        return (FOLLOW_ANIMATION) Enum.valueOf(FOLLOW_ANIMATION.class, str);
    }

    public FOLLOW_ANIMATION(String str, int i, long j) {
        this.value = j;
    }
}
