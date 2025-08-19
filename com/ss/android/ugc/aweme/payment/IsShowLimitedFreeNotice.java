package com.ss.android.ugc.aweme.payment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class IsShowLimitedFreeNotice {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IsShowLimitedFreeNotice[] $VALUES;
    public static final IsShowLimitedFreeNotice NOT_SHOW;
    public static final IsShowLimitedFreeNotice SHOW;
    public final int type;

    public static EnumEntries<IsShowLimitedFreeNotice> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static IsShowLimitedFreeNotice[] values() {
        return (IsShowLimitedFreeNotice[]) $VALUES.clone();
    }

    static {
        IsShowLimitedFreeNotice isShowLimitedFreeNotice = new IsShowLimitedFreeNotice("NOT_SHOW", 0, 0);
        NOT_SHOW = isShowLimitedFreeNotice;
        IsShowLimitedFreeNotice isShowLimitedFreeNotice2 = new IsShowLimitedFreeNotice("SHOW", 1, 1);
        SHOW = isShowLimitedFreeNotice2;
        IsShowLimitedFreeNotice[] isShowLimitedFreeNoticeArr = {isShowLimitedFreeNotice, isShowLimitedFreeNotice2};
        $VALUES = isShowLimitedFreeNoticeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(isShowLimitedFreeNoticeArr);
    }

    public static IsShowLimitedFreeNotice valueOf(String str) {
        return (IsShowLimitedFreeNotice) Enum.valueOf(IsShowLimitedFreeNotice.class, str);
    }

    public IsShowLimitedFreeNotice(String str, int i, int i2) {
        this.type = i2;
    }
}
