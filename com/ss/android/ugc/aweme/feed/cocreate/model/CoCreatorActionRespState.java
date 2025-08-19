package com.ss.android.ugc.aweme.feed.cocreate.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class CoCreatorActionRespState {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ CoCreatorActionRespState[] $VALUES;
    public static final CoCreatorActionRespState StatusCodeAccepted;
    public static final CoCreatorActionRespState StatusCodeFail;
    public static final CoCreatorActionRespState StatusCodeNotLogin;
    public static final CoCreatorActionRespState StatusCodePrivacy;
    public static final CoCreatorActionRespState StatusCodeRejected;
    public static final CoCreatorActionRespState StatusCodeSuccess;
    public final int value;

    public static EnumEntries<CoCreatorActionRespState> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static CoCreatorActionRespState[] values() {
        return (CoCreatorActionRespState[]) $VALUES.clone();
    }

    static {
        CoCreatorActionRespState coCreatorActionRespState = new CoCreatorActionRespState("StatusCodeSuccess", 0, 1);
        StatusCodeSuccess = coCreatorActionRespState;
        CoCreatorActionRespState coCreatorActionRespState2 = new CoCreatorActionRespState("StatusCodeFail", 1, 2);
        StatusCodeFail = coCreatorActionRespState2;
        CoCreatorActionRespState coCreatorActionRespState3 = new CoCreatorActionRespState("StatusCodePrivacy", 2, 3);
        StatusCodePrivacy = coCreatorActionRespState3;
        CoCreatorActionRespState coCreatorActionRespState4 = new CoCreatorActionRespState("StatusCodeAccepted", 3, 4);
        StatusCodeAccepted = coCreatorActionRespState4;
        CoCreatorActionRespState coCreatorActionRespState5 = new CoCreatorActionRespState("StatusCodeRejected", 4, 5);
        StatusCodeRejected = coCreatorActionRespState5;
        CoCreatorActionRespState coCreatorActionRespState6 = new CoCreatorActionRespState("StatusCodeNotLogin", 5, 8);
        StatusCodeNotLogin = coCreatorActionRespState6;
        CoCreatorActionRespState[] coCreatorActionRespStateArr = {coCreatorActionRespState, coCreatorActionRespState2, coCreatorActionRespState3, coCreatorActionRespState4, coCreatorActionRespState5, coCreatorActionRespState6};
        $VALUES = coCreatorActionRespStateArr;
        $ENTRIES = EnumEntriesKt.enumEntries(coCreatorActionRespStateArr);
    }

    public static CoCreatorActionRespState valueOf(String str) {
        return (CoCreatorActionRespState) Enum.valueOf(CoCreatorActionRespState.class, str);
    }

    public CoCreatorActionRespState(String str, int i, int i2) {
        this.value = i2;
    }
}
