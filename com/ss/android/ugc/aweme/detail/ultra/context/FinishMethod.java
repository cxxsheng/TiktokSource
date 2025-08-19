package com.ss.android.ugc.aweme.detail.ultra.context;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes6.dex */
public final class FinishMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FinishMethod[] $VALUES;
    public static final FinishMethod CLICK;
    public static final FinishMethod DRAG;
    public static final FinishMethod SYSTEM;

    public static EnumEntries<FinishMethod> getEntries() {
        return $ENTRIES;
    }

    public static FinishMethod[] values() {
        return (FinishMethod[]) $VALUES.clone();
    }

    static {
        FinishMethod finishMethod = new FinishMethod("CLICK", 0);
        CLICK = finishMethod;
        FinishMethod finishMethod2 = new FinishMethod("DRAG", 1);
        DRAG = finishMethod2;
        FinishMethod finishMethod3 = new FinishMethod("SYSTEM", 2);
        SYSTEM = finishMethod3;
        FinishMethod[] finishMethodArr = {finishMethod, finishMethod2, finishMethod3};
        $VALUES = finishMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(finishMethodArr);
    }

    public static FinishMethod valueOf(String str) {
        return (FinishMethod) Enum.valueOf(FinishMethod.class, str);
    }

    public FinishMethod(String str, int i) {
    }
}
