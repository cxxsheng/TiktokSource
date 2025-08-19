package com.ss.android.ugc.aweme.account.business.ui;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class AccountOtherLoginSectionItemStyle {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AccountOtherLoginSectionItemStyle[] $VALUES;
    public static final AccountOtherLoginSectionItemStyle HORIZONTAL_STYLE;
    public static final AccountOtherLoginSectionItemStyle VERTICAL_STYLE;

    public static EnumEntries<AccountOtherLoginSectionItemStyle> getEntries() {
        return $ENTRIES;
    }

    public static AccountOtherLoginSectionItemStyle[] values() {
        return (AccountOtherLoginSectionItemStyle[]) $VALUES.clone();
    }

    static {
        AccountOtherLoginSectionItemStyle accountOtherLoginSectionItemStyle = new AccountOtherLoginSectionItemStyle("HORIZONTAL_STYLE", 0);
        HORIZONTAL_STYLE = accountOtherLoginSectionItemStyle;
        AccountOtherLoginSectionItemStyle accountOtherLoginSectionItemStyle2 = new AccountOtherLoginSectionItemStyle("VERTICAL_STYLE", 1);
        VERTICAL_STYLE = accountOtherLoginSectionItemStyle2;
        AccountOtherLoginSectionItemStyle[] accountOtherLoginSectionItemStyleArr = {accountOtherLoginSectionItemStyle, accountOtherLoginSectionItemStyle2};
        $VALUES = accountOtherLoginSectionItemStyleArr;
        $ENTRIES = EnumEntriesKt.enumEntries(accountOtherLoginSectionItemStyleArr);
    }

    public static AccountOtherLoginSectionItemStyle valueOf(String str) {
        return (AccountOtherLoginSectionItemStyle) Enum.valueOf(AccountOtherLoginSectionItemStyle.class, str);
    }

    public AccountOtherLoginSectionItemStyle(String str, int i) {
    }
}
