package com.ss.android.ugc.aweme.questionnaire;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class QuestionnaireState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ QuestionnaireState[] $VALUES;
    public static final QuestionnaireState QuestionnaireClosed;
    public static final QuestionnaireState QuestionnaireNone;
    public static final QuestionnaireState QuestionnaireShown;
    public static final QuestionnaireState QuestionnaireSubmitted;
    public final int state;

    public static EnumEntries<QuestionnaireState> getEntries() {
        return $ENTRIES;
    }

    public final int getState() {
        return this.state;
    }

    public static QuestionnaireState[] values() {
        return (QuestionnaireState[]) $VALUES.clone();
    }

    static {
        QuestionnaireState questionnaireState = new QuestionnaireState("QuestionnaireNone", 0, 0);
        QuestionnaireNone = questionnaireState;
        QuestionnaireState questionnaireState2 = new QuestionnaireState("QuestionnaireShown", 1, 1);
        QuestionnaireShown = questionnaireState2;
        QuestionnaireState questionnaireState3 = new QuestionnaireState("QuestionnaireClosed", 2, 2);
        QuestionnaireClosed = questionnaireState3;
        QuestionnaireState questionnaireState4 = new QuestionnaireState("QuestionnaireSubmitted", 3, 3);
        QuestionnaireSubmitted = questionnaireState4;
        QuestionnaireState[] questionnaireStateArr = {questionnaireState, questionnaireState2, questionnaireState3, questionnaireState4};
        $VALUES = questionnaireStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(questionnaireStateArr);
    }

    public static QuestionnaireState valueOf(String str) {
        return (QuestionnaireState) Enum.valueOf(QuestionnaireState.class, str);
    }

    public QuestionnaireState(String str, int i, int i2) {
        this.state = i2;
    }
}
