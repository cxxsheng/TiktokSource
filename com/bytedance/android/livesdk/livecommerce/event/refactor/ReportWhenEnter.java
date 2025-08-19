package com.bytedance.android.livesdk.livecommerce.event.refactor;

import X.InterfaceC637510Osk;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes7.dex */
public final class ReportWhenEnter implements InterfaceC637510Osk<Integer> {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ReportWhenEnter[] $VALUES;
    public static final ReportWhenEnter NO;
    public static final ReportWhenEnter YES;
    public final int value;

    public static EnumEntries<ReportWhenEnter> getEntries() {
        return $ENTRIES;
    }

    public static ReportWhenEnter[] values() {
        return (ReportWhenEnter[]) $VALUES.clone();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // X.InterfaceC637510Osk
    public Integer getValue() {
        return Integer.valueOf(this.value);
    }

    static {
        ReportWhenEnter reportWhenEnter = new ReportWhenEnter("YES", 0, 1);
        YES = reportWhenEnter;
        ReportWhenEnter reportWhenEnter2 = new ReportWhenEnter("NO", 1, 0);
        NO = reportWhenEnter2;
        ReportWhenEnter[] reportWhenEnterArr = {reportWhenEnter, reportWhenEnter2};
        $VALUES = reportWhenEnterArr;
        $ENTRIES = EnumEntriesKt.enumEntries(reportWhenEnterArr);
    }

    public static ReportWhenEnter valueOf(String str) {
        return (ReportWhenEnter) Enum.valueOf(ReportWhenEnter.class, str);
    }

    public ReportWhenEnter(String str, int i, int i2) {
        this.value = i2;
    }
}
