package com.ss.android.ugc.aweme.discover.mixfeed.viewholder.quick.viewmodel;

import X.C0UM8;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QuestionnaireStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuestionnaireStatusEnum[] $VALUES;
    public static final C0UM8 Companion;
    public static final QuestionnaireStatusEnum INIT;
    public static final QuestionnaireStatusEnum SHOWED;
    public static final QuestionnaireStatusEnum SHOWING;
    public static final QuestionnaireStatusEnum UNKNOW;
    public final int value;

    public static EnumEntries<QuestionnaireStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static QuestionnaireStatusEnum[] values() {
        return (QuestionnaireStatusEnum[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0UM8] */
    static {
        QuestionnaireStatusEnum questionnaireStatusEnum = new QuestionnaireStatusEnum("UNKNOW", 0, -1);
        UNKNOW = questionnaireStatusEnum;
        QuestionnaireStatusEnum questionnaireStatusEnum2 = new QuestionnaireStatusEnum("INIT", 1, 0);
        INIT = questionnaireStatusEnum2;
        QuestionnaireStatusEnum questionnaireStatusEnum3 = new QuestionnaireStatusEnum("SHOWING", 2, 1);
        SHOWING = questionnaireStatusEnum3;
        QuestionnaireStatusEnum questionnaireStatusEnum4 = new QuestionnaireStatusEnum("SHOWED", 3, 2);
        SHOWED = questionnaireStatusEnum4;
        QuestionnaireStatusEnum[] questionnaireStatusEnumArr = {questionnaireStatusEnum, questionnaireStatusEnum2, questionnaireStatusEnum3, questionnaireStatusEnum4};
        $VALUES = questionnaireStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(questionnaireStatusEnumArr);
        Companion = new Object() { // from class: X.0UM8
        };
    }

    public static QuestionnaireStatusEnum valueOf(String str) {
        return (QuestionnaireStatusEnum) Enum.valueOf(QuestionnaireStatusEnum.class, str);
    }

    public QuestionnaireStatusEnum(String str, int i, int i2) {
        this.value = i2;
    }
}
