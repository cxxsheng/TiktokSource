package io.github.alexzhirkevich.compottie.internal.animation.expressions;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes54.dex */
public final class VariableType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ VariableType[] $VALUES;
    public static final VariableType Const;
    public static final VariableType Let;
    public static final VariableType Var;

    public static EnumEntries<VariableType> getEntries() {
        return $ENTRIES;
    }

    public static VariableType[] values() {
        return (VariableType[]) $VALUES.clone();
    }

    static {
        VariableType variableType = new VariableType("Var", 0);
        Var = variableType;
        VariableType variableType2 = new VariableType("Let", 1);
        Let = variableType2;
        VariableType variableType3 = new VariableType("Const", 2);
        Const = variableType3;
        VariableType[] variableTypeArr = {variableType, variableType2, variableType3};
        $VALUES = variableTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(variableTypeArr);
    }

    public static VariableType valueOf(String str) {
        return (VariableType) Enum.valueOf(VariableType.class, str);
    }

    public VariableType(String str, int i) {
    }
}
