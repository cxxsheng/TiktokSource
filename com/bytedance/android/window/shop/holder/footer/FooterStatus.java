package com.bytedance.android.window.shop.holder.footer;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class FooterStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ FooterStatus[] $VALUES;
    public static final FooterStatus LOADING;
    public static final FooterStatus NOTHING;
    public static final FooterStatus NO_MORE;

    public static EnumEntries<FooterStatus> getEntries() {
        return $ENTRIES;
    }

    public static FooterStatus[] values() {
        return (FooterStatus[]) $VALUES.clone();
    }

    static {
        FooterStatus footerStatus = new FooterStatus("LOADING", 0);
        LOADING = footerStatus;
        FooterStatus footerStatus2 = new FooterStatus("NO_MORE", 1);
        NO_MORE = footerStatus2;
        FooterStatus footerStatus3 = new FooterStatus("NOTHING", 2);
        NOTHING = footerStatus3;
        FooterStatus[] footerStatusArr = {footerStatus, footerStatus2, footerStatus3};
        $VALUES = footerStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(footerStatusArr);
    }

    public static FooterStatus valueOf(String str) {
        return (FooterStatus) Enum.valueOf(FooterStatus.class, str);
    }

    public FooterStatus(String str, int i) {
    }
}
