package com.ss.android.ugc.aweme.feed.bottombtn.framework.constrant;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class BtnEntryAnimation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ BtnEntryAnimation[] $VALUES;
    public static final BtnEntryAnimation DEFAULT;
    public static final BtnEntryAnimation NONE;
    public final int value;

    public static EnumEntries<BtnEntryAnimation> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static BtnEntryAnimation[] values() {
        return (BtnEntryAnimation[]) $VALUES.clone();
    }

    static {
        BtnEntryAnimation btnEntryAnimation = new BtnEntryAnimation("DEFAULT", 0, 0);
        DEFAULT = btnEntryAnimation;
        BtnEntryAnimation btnEntryAnimation2 = new BtnEntryAnimation("NONE", 1, 1);
        NONE = btnEntryAnimation2;
        BtnEntryAnimation[] btnEntryAnimationArr = {btnEntryAnimation, btnEntryAnimation2};
        $VALUES = btnEntryAnimationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(btnEntryAnimationArr);
    }

    public static BtnEntryAnimation valueOf(String str) {
        return (BtnEntryAnimation) Enum.valueOf(BtnEntryAnimation.class, str);
    }

    public BtnEntryAnimation(String str, int i, int i2) {
        this.value = i2;
    }
}
