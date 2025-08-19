package com.ss.android.ugc.aweme.poi.anchor.common.vc.popup;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class PopupViewShowStatus {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupViewShowStatus[] $VALUES;
    public static final PopupViewShowStatus HAS_SHOWED;
    public static final PopupViewShowStatus NOT_SHOW;
    public static final PopupViewShowStatus READY_TO_SHOW;
    public static final PopupViewShowStatus SHOWING;

    public static EnumEntries<PopupViewShowStatus> getEntries() {
        return $ENTRIES;
    }

    public static PopupViewShowStatus[] values() {
        return (PopupViewShowStatus[]) $VALUES.clone();
    }

    static {
        PopupViewShowStatus popupViewShowStatus = new PopupViewShowStatus("NOT_SHOW", 0);
        NOT_SHOW = popupViewShowStatus;
        PopupViewShowStatus popupViewShowStatus2 = new PopupViewShowStatus("READY_TO_SHOW", 1);
        READY_TO_SHOW = popupViewShowStatus2;
        PopupViewShowStatus popupViewShowStatus3 = new PopupViewShowStatus("SHOWING", 2);
        SHOWING = popupViewShowStatus3;
        PopupViewShowStatus popupViewShowStatus4 = new PopupViewShowStatus("HAS_SHOWED", 3);
        HAS_SHOWED = popupViewShowStatus4;
        PopupViewShowStatus[] popupViewShowStatusArr = {popupViewShowStatus, popupViewShowStatus2, popupViewShowStatus3, popupViewShowStatus4};
        $VALUES = popupViewShowStatusArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupViewShowStatusArr);
    }

    public static PopupViewShowStatus valueOf(String str) {
        return (PopupViewShowStatus) Enum.valueOf(PopupViewShowStatus.class, str);
    }

    public PopupViewShowStatus(String str, int i) {
    }
}
