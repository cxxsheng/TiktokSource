package com.ss.android.ugc.aweme.closefriends.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class TutorialBtnType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TutorialBtnType[] $VALUES;
    public static final TutorialBtnType ADD_FRIENDS;
    public static final TutorialBtnType PUBLISH;
    public static final TutorialBtnType WIDGET;
    public final int value;

    public static EnumEntries<TutorialBtnType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TutorialBtnType[] values() {
        return (TutorialBtnType[]) $VALUES.clone();
    }

    static {
        TutorialBtnType tutorialBtnType = new TutorialBtnType("ADD_FRIENDS", 0, 1);
        ADD_FRIENDS = tutorialBtnType;
        TutorialBtnType tutorialBtnType2 = new TutorialBtnType("PUBLISH", 1, 2);
        PUBLISH = tutorialBtnType2;
        TutorialBtnType tutorialBtnType3 = new TutorialBtnType("WIDGET", 2, 3);
        WIDGET = tutorialBtnType3;
        TutorialBtnType[] tutorialBtnTypeArr = {tutorialBtnType, tutorialBtnType2, tutorialBtnType3};
        $VALUES = tutorialBtnTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(tutorialBtnTypeArr);
    }

    public static TutorialBtnType valueOf(String str) {
        return (TutorialBtnType) Enum.valueOf(TutorialBtnType.class, str);
    }

    public TutorialBtnType(String str, int i, int i2) {
        this.value = i2;
    }
}
