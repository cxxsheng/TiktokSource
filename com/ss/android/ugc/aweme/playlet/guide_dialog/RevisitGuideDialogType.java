package com.ss.android.ugc.aweme.playlet.guide_dialog;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes33.dex */
public final class RevisitGuideDialogType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ RevisitGuideDialogType[] $VALUES;
    public static final RevisitGuideDialogType COLLECT_TIPS_TYPE;
    public static final RevisitGuideDialogType SERIES_INNER_BACK_TIPS_TYPE;
    public final String value;

    public static EnumEntries<RevisitGuideDialogType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static RevisitGuideDialogType[] values() {
        return (RevisitGuideDialogType[]) $VALUES.clone();
    }

    static {
        RevisitGuideDialogType revisitGuideDialogType = new RevisitGuideDialogType("SERIES_INNER_BACK_TIPS_TYPE", 0, "playlet_back");
        SERIES_INNER_BACK_TIPS_TYPE = revisitGuideDialogType;
        RevisitGuideDialogType revisitGuideDialogType2 = new RevisitGuideDialogType("COLLECT_TIPS_TYPE", 1, "favourite_playlet");
        COLLECT_TIPS_TYPE = revisitGuideDialogType2;
        RevisitGuideDialogType[] revisitGuideDialogTypeArr = {revisitGuideDialogType, revisitGuideDialogType2};
        $VALUES = revisitGuideDialogTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(revisitGuideDialogTypeArr);
    }

    public static RevisitGuideDialogType valueOf(String str) {
        return (RevisitGuideDialogType) Enum.valueOf(RevisitGuideDialogType.class, str);
    }

    public RevisitGuideDialogType(String str, int i, String str2) {
        this.value = str2;
    }
}
