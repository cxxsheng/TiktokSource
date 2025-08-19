package com.ss.android.ugc.aweme.goldbooster_api.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class DialogCloseWay {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DialogCloseWay[] $VALUES;
    public static final DialogCloseWay BACK;
    public static final DialogCloseWay CLOSE_BTN;
    public static final DialogCloseWay COUNT_DOWN_END;
    public static final DialogCloseWay DIALOG_OVERLAP;
    public final String value;

    public static EnumEntries<DialogCloseWay> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DialogCloseWay[] values() {
        return (DialogCloseWay[]) $VALUES.clone();
    }

    static {
        DialogCloseWay dialogCloseWay = new DialogCloseWay("CLOSE_BTN", 0, "close_btn");
        CLOSE_BTN = dialogCloseWay;
        DialogCloseWay dialogCloseWay2 = new DialogCloseWay("BACK", 1, "back");
        BACK = dialogCloseWay2;
        DialogCloseWay dialogCloseWay3 = new DialogCloseWay("COUNT_DOWN_END", 2, "count_down_end");
        COUNT_DOWN_END = dialogCloseWay3;
        DialogCloseWay dialogCloseWay4 = new DialogCloseWay("DIALOG_OVERLAP", 3, "dialog_overlap");
        DIALOG_OVERLAP = dialogCloseWay4;
        DialogCloseWay[] dialogCloseWayArr = {dialogCloseWay, dialogCloseWay2, dialogCloseWay3, dialogCloseWay4};
        $VALUES = dialogCloseWayArr;
        $ENTRIES = EnumEntriesKt.enumEntries(dialogCloseWayArr);
    }

    public static DialogCloseWay valueOf(String str) {
        return (DialogCloseWay) Enum.valueOf(DialogCloseWay.class, str);
    }

    public DialogCloseWay(String str, int i, String str2) {
        this.value = str2;
    }
}
