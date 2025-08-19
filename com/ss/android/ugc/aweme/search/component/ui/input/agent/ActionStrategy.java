package com.ss.android.ugc.aweme.search.component.ui.input.agent;

import defpackage.d2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes20.dex */
public interface ActionStrategy {
    void LIZ(d2 d2Var);

    ActionType getActionType();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ActionType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ActionType[] $VALUES;
        public static final ActionType CreationAssistant;
        public static final ActionType DeepSeek;
        public static final ActionType Inspiration;
        public static final ActionType Question;
        public static final ActionType SendQuery;
        public static final ActionType Shoot;
        public final int actionType;

        public static EnumEntries<ActionType> getEntries() {
            return $ENTRIES;
        }

        public final int getActionType() {
            return this.actionType;
        }

        public static ActionType[] values() {
            return (ActionType[]) $VALUES.clone();
        }

        static {
            ActionType actionType = new ActionType("CreationAssistant", 0, 0);
            CreationAssistant = actionType;
            ActionType actionType2 = new ActionType("Question", 1, 1);
            Question = actionType2;
            ActionType actionType3 = new ActionType("Shoot", 2, 2);
            Shoot = actionType3;
            ActionType actionType4 = new ActionType("SendQuery", 3, 3);
            SendQuery = actionType4;
            ActionType actionType5 = new ActionType("DeepSeek", 4, 4);
            DeepSeek = actionType5;
            ActionType actionType6 = new ActionType("Inspiration", 5, 10001);
            Inspiration = actionType6;
            ActionType[] actionTypeArr = {actionType, actionType2, actionType3, actionType4, actionType5, actionType6};
            $VALUES = actionTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(actionTypeArr);
        }

        public static ActionType valueOf(String str) {
            return (ActionType) Enum.valueOf(ActionType.class, str);
        }

        public ActionType(String str, int i, int i2) {
            this.actionType = i2;
        }
    }
}
