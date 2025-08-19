package com.ss.android.ugc.aweme.dsp.guider;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes23.dex */
public final class CompleteMethod {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CompleteMethod[] $VALUES;
    public static final CompleteMethod ACTION_COMPLETE;
    public static final CompleteMethod ACTION_REFUSE;
    public static final CompleteMethod AUTO_COMPLETE;
    public static final CompleteMethod CLICK_PAGE;
    public static final CompleteMethod OTHERS;

    public static EnumEntries<CompleteMethod> getEntries() {
        return $ENTRIES;
    }

    public static CompleteMethod[] values() {
        return (CompleteMethod[]) $VALUES.clone();
    }

    static {
        CompleteMethod completeMethod = new CompleteMethod("ACTION_COMPLETE", 0);
        ACTION_COMPLETE = completeMethod;
        CompleteMethod completeMethod2 = new CompleteMethod("AUTO_COMPLETE", 1);
        AUTO_COMPLETE = completeMethod2;
        CompleteMethod completeMethod3 = new CompleteMethod("CLICK_PAGE", 2);
        CLICK_PAGE = completeMethod3;
        CompleteMethod completeMethod4 = new CompleteMethod("ACTION_REFUSE", 3);
        ACTION_REFUSE = completeMethod4;
        CompleteMethod completeMethod5 = new CompleteMethod("OTHERS", 4);
        OTHERS = completeMethod5;
        CompleteMethod[] completeMethodArr = {completeMethod, completeMethod2, completeMethod3, completeMethod4, completeMethod5};
        $VALUES = completeMethodArr;
        $ENTRIES = EnumEntriesKt.enumEntries(completeMethodArr);
    }

    public static CompleteMethod valueOf(String str) {
        return (CompleteMethod) Enum.valueOf(CompleteMethod.class, str);
    }

    public CompleteMethod(String str, int i) {
    }
}
