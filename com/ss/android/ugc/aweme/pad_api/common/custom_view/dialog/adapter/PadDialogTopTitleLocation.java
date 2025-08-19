package com.ss.android.ugc.aweme.pad_api.common.custom_view.dialog.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PadDialogTopTitleLocation {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadDialogTopTitleLocation[] $VALUES;
    public static final PadDialogTopTitleLocation CENTER;
    public static final PadDialogTopTitleLocation END;
    public static final PadDialogTopTitleLocation START;

    public static EnumEntries<PadDialogTopTitleLocation> getEntries() {
        return $ENTRIES;
    }

    public static PadDialogTopTitleLocation[] values() {
        return (PadDialogTopTitleLocation[]) $VALUES.clone();
    }

    static {
        PadDialogTopTitleLocation padDialogTopTitleLocation = new PadDialogTopTitleLocation("CENTER", 0);
        CENTER = padDialogTopTitleLocation;
        PadDialogTopTitleLocation padDialogTopTitleLocation2 = new PadDialogTopTitleLocation("END", 1);
        END = padDialogTopTitleLocation2;
        PadDialogTopTitleLocation padDialogTopTitleLocation3 = new PadDialogTopTitleLocation("START", 2);
        START = padDialogTopTitleLocation3;
        PadDialogTopTitleLocation[] padDialogTopTitleLocationArr = {padDialogTopTitleLocation, padDialogTopTitleLocation2, padDialogTopTitleLocation3};
        $VALUES = padDialogTopTitleLocationArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padDialogTopTitleLocationArr);
    }

    public static PadDialogTopTitleLocation valueOf(String str) {
        return (PadDialogTopTitleLocation) Enum.valueOf(PadDialogTopTitleLocation.class, str);
    }

    public PadDialogTopTitleLocation(String str, int i) {
    }
}
