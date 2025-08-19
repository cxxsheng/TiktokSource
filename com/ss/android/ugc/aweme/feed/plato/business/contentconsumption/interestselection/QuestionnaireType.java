package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.interestselection;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes28.dex */
public final class QuestionnaireType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuestionnaireType[] $VALUES;
    public static final QuestionnaireType TYPE_21;
    public static final QuestionnaireType TYPE_31;
    public static final QuestionnaireType TYPE_36;
    public static final QuestionnaireType TYPE_LEFT;

    public static EnumEntries<QuestionnaireType> getEntries() {
        return $ENTRIES;
    }

    public static QuestionnaireType[] values() {
        return (QuestionnaireType[]) $VALUES.clone();
    }

    static {
        QuestionnaireType questionnaireType = new QuestionnaireType("TYPE_31", 0);
        TYPE_31 = questionnaireType;
        QuestionnaireType questionnaireType2 = new QuestionnaireType("TYPE_21", 1);
        TYPE_21 = questionnaireType2;
        QuestionnaireType questionnaireType3 = new QuestionnaireType("TYPE_LEFT", 2);
        TYPE_LEFT = questionnaireType3;
        QuestionnaireType questionnaireType4 = new QuestionnaireType("TYPE_36", 3);
        TYPE_36 = questionnaireType4;
        QuestionnaireType[] questionnaireTypeArr = {questionnaireType, questionnaireType2, questionnaireType3, questionnaireType4};
        $VALUES = questionnaireTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(questionnaireTypeArr);
    }

    public static QuestionnaireType valueOf(String str) {
        return (QuestionnaireType) Enum.valueOf(QuestionnaireType.class, str);
    }

    public QuestionnaireType(String str, int i) {
    }
}
