package com.ss.android.ugc.aweme.qrcode.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes20.dex */
public final class TargetFragment {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TargetFragment[] $VALUES;
    public static final TargetFragment QR_CODE;
    public static final TargetFragment SCAN;

    public static EnumEntries<TargetFragment> getEntries() {
        return $ENTRIES;
    }

    public static TargetFragment[] values() {
        return (TargetFragment[]) $VALUES.clone();
    }

    static {
        TargetFragment targetFragment = new TargetFragment("SCAN", 0);
        SCAN = targetFragment;
        TargetFragment targetFragment2 = new TargetFragment("QR_CODE", 1);
        QR_CODE = targetFragment2;
        TargetFragment[] targetFragmentArr = {targetFragment, targetFragment2};
        $VALUES = targetFragmentArr;
        $ENTRIES = EnumEntriesKt.enumEntries(targetFragmentArr);
    }

    public static TargetFragment valueOf(String str) {
        return (TargetFragment) Enum.valueOf(TargetFragment.class, str);
    }

    public TargetFragment(String str, int i) {
    }
}
