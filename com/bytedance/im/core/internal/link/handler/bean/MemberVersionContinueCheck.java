package com.bytedance.im.core.internal.link.handler.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class MemberVersionContinueCheck {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MemberVersionContinueCheck[] $VALUES;
    public static final MemberVersionContinueCheck CONTINUE;
    public static final MemberVersionContinueCheck IGNORE;
    public static final MemberVersionContinueCheck PULL;

    public static EnumEntries<MemberVersionContinueCheck> getEntries() {
        return $ENTRIES;
    }

    public static MemberVersionContinueCheck[] values() {
        return (MemberVersionContinueCheck[]) $VALUES.clone();
    }

    static {
        MemberVersionContinueCheck memberVersionContinueCheck = new MemberVersionContinueCheck("IGNORE", 0);
        IGNORE = memberVersionContinueCheck;
        MemberVersionContinueCheck memberVersionContinueCheck2 = new MemberVersionContinueCheck("CONTINUE", 1);
        CONTINUE = memberVersionContinueCheck2;
        MemberVersionContinueCheck memberVersionContinueCheck3 = new MemberVersionContinueCheck("PULL", 2);
        PULL = memberVersionContinueCheck3;
        MemberVersionContinueCheck[] memberVersionContinueCheckArr = {memberVersionContinueCheck, memberVersionContinueCheck2, memberVersionContinueCheck3};
        $VALUES = memberVersionContinueCheckArr;
        $ENTRIES = EnumEntriesKt.enumEntries(memberVersionContinueCheckArr);
    }

    public static MemberVersionContinueCheck valueOf(String str) {
        return (MemberVersionContinueCheck) Enum.valueOf(MemberVersionContinueCheck.class, str);
    }

    public MemberVersionContinueCheck(String str, int i) {
    }
}
