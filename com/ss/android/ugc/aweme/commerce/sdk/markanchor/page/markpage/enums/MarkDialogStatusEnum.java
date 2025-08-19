package com.ss.android.ugc.aweme.commerce.sdk.markanchor.page.markpage.enums;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes18.dex */
public final class MarkDialogStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MarkDialogStatusEnum[] $VALUES;
    public static final MarkDialogStatusEnum ENTER_FULL_SCREEN;
    public static final MarkDialogStatusEnum ENTER_HALF_SCREEN;
    public static final MarkDialogStatusEnum PAGE_CLOSE;
    public static final MarkDialogStatusEnum PAGE_START_DRAGGING;
    public static final MarkDialogStatusEnum START_FULL_TO_HALF_SCREEN;
    public static final MarkDialogStatusEnum START_HALF_TO_FULL_SCREEN;
    public final String status;

    public static EnumEntries<MarkDialogStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getStatus() {
        return this.status;
    }

    public static MarkDialogStatusEnum[] values() {
        return (MarkDialogStatusEnum[]) $VALUES.clone();
    }

    static {
        MarkDialogStatusEnum markDialogStatusEnum = new MarkDialogStatusEnum("ENTER_HALF_SCREEN", 0, "enterHalfScreen");
        ENTER_HALF_SCREEN = markDialogStatusEnum;
        MarkDialogStatusEnum markDialogStatusEnum2 = new MarkDialogStatusEnum("START_HALF_TO_FULL_SCREEN", 1, "startHalfToFullScreen");
        START_HALF_TO_FULL_SCREEN = markDialogStatusEnum2;
        MarkDialogStatusEnum markDialogStatusEnum3 = new MarkDialogStatusEnum("ENTER_FULL_SCREEN", 2, "enterFullScreen");
        ENTER_FULL_SCREEN = markDialogStatusEnum3;
        MarkDialogStatusEnum markDialogStatusEnum4 = new MarkDialogStatusEnum("START_FULL_TO_HALF_SCREEN", 3, "startFullToHalfScreen");
        START_FULL_TO_HALF_SCREEN = markDialogStatusEnum4;
        MarkDialogStatusEnum markDialogStatusEnum5 = new MarkDialogStatusEnum("PAGE_CLOSE", 4, "pageClose");
        PAGE_CLOSE = markDialogStatusEnum5;
        MarkDialogStatusEnum markDialogStatusEnum6 = new MarkDialogStatusEnum("PAGE_START_DRAGGING", 5, "startDragging");
        PAGE_START_DRAGGING = markDialogStatusEnum6;
        MarkDialogStatusEnum[] markDialogStatusEnumArr = {markDialogStatusEnum, markDialogStatusEnum2, markDialogStatusEnum3, markDialogStatusEnum4, markDialogStatusEnum5, markDialogStatusEnum6};
        $VALUES = markDialogStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(markDialogStatusEnumArr);
    }

    public static MarkDialogStatusEnum valueOf(String str) {
        return (MarkDialogStatusEnum) Enum.valueOf(MarkDialogStatusEnum.class, str);
    }

    public MarkDialogStatusEnum(String str, int i, String str2) {
        this.status = str2;
    }
}
