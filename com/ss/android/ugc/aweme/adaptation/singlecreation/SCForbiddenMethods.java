package com.ss.android.ugc.aweme.adaptation.singlecreation;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes46.dex */
public final class SCForbiddenMethods {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SCForbiddenMethods[] $VALUES;
    public static final SCForbiddenMethods FINISH;
    public static final SCForbiddenMethods GET_INTENT;
    public static final SCForbiddenMethods GET_LIFECYCLE;
    public static final SCForbiddenMethods GET_VIEW_MODEL_STORE;
    public final String methodName;

    public static EnumEntries<SCForbiddenMethods> getEntries() {
        return $ENTRIES;
    }

    public final String getMethodName() {
        return this.methodName;
    }

    public static SCForbiddenMethods[] values() {
        return (SCForbiddenMethods[]) $VALUES.clone();
    }

    static {
        SCForbiddenMethods sCForbiddenMethods = new SCForbiddenMethods("FINISH", 0, "finish");
        FINISH = sCForbiddenMethods;
        SCForbiddenMethods sCForbiddenMethods2 = new SCForbiddenMethods("GET_INTENT", 1, "getIntent");
        GET_INTENT = sCForbiddenMethods2;
        SCForbiddenMethods sCForbiddenMethods3 = new SCForbiddenMethods("GET_LIFECYCLE", 2, "getLifecycle");
        GET_LIFECYCLE = sCForbiddenMethods3;
        SCForbiddenMethods sCForbiddenMethods4 = new SCForbiddenMethods("GET_VIEW_MODEL_STORE", 3, "getViewModelStore");
        GET_VIEW_MODEL_STORE = sCForbiddenMethods4;
        SCForbiddenMethods[] sCForbiddenMethodsArr = {sCForbiddenMethods, sCForbiddenMethods2, sCForbiddenMethods3, sCForbiddenMethods4};
        $VALUES = sCForbiddenMethodsArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sCForbiddenMethodsArr);
    }

    public static SCForbiddenMethods valueOf(String str) {
        return (SCForbiddenMethods) Enum.valueOf(SCForbiddenMethods.class, str);
    }

    public SCForbiddenMethods(String str, int i, String str2) {
        this.methodName = str2;
    }
}
