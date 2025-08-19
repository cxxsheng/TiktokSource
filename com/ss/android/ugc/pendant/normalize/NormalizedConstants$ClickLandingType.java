package com.ss.android.ugc.pendant.normalize;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes19.dex */
public final class NormalizedConstants$ClickLandingType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ NormalizedConstants$ClickLandingType[] $VALUES;
    public static final NormalizedConstants$ClickLandingType ANCHOR_TASK_PAGE;
    public static final NormalizedConstants$ClickLandingType DETAIL;
    public static final NormalizedConstants$ClickLandingType NET_REQUEST;
    public static final NormalizedConstants$ClickLandingType NONE;
    public static final NormalizedConstants$ClickLandingType POPUP;
    public static final NormalizedConstants$ClickLandingType TASK_PAGE;
    public static final NormalizedConstants$ClickLandingType TASK_PAGE_AFTER_LOGIN;
    public final String type;

    public static EnumEntries<NormalizedConstants$ClickLandingType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static NormalizedConstants$ClickLandingType[] values() {
        return (NormalizedConstants$ClickLandingType[]) $VALUES.clone();
    }

    static {
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType = new NormalizedConstants$ClickLandingType("TASK_PAGE", 0, "task_page");
        TASK_PAGE = normalizedConstants$ClickLandingType;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType2 = new NormalizedConstants$ClickLandingType("DETAIL", 1, "detail");
        DETAIL = normalizedConstants$ClickLandingType2;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType3 = new NormalizedConstants$ClickLandingType("ANCHOR_TASK_PAGE", 2, "anchor_task_page");
        ANCHOR_TASK_PAGE = normalizedConstants$ClickLandingType3;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType4 = new NormalizedConstants$ClickLandingType("NET_REQUEST", 3, "net_request");
        NET_REQUEST = normalizedConstants$ClickLandingType4;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType5 = new NormalizedConstants$ClickLandingType("TASK_PAGE_AFTER_LOGIN", 4, "task_page_after_login");
        TASK_PAGE_AFTER_LOGIN = normalizedConstants$ClickLandingType5;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType6 = new NormalizedConstants$ClickLandingType("NONE", 5, "none");
        NONE = normalizedConstants$ClickLandingType6;
        NormalizedConstants$ClickLandingType normalizedConstants$ClickLandingType7 = new NormalizedConstants$ClickLandingType("POPUP", 6, "popup");
        POPUP = normalizedConstants$ClickLandingType7;
        NormalizedConstants$ClickLandingType[] normalizedConstants$ClickLandingTypeArr = {normalizedConstants$ClickLandingType, normalizedConstants$ClickLandingType2, normalizedConstants$ClickLandingType3, normalizedConstants$ClickLandingType4, normalizedConstants$ClickLandingType5, normalizedConstants$ClickLandingType6, normalizedConstants$ClickLandingType7};
        $VALUES = normalizedConstants$ClickLandingTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(normalizedConstants$ClickLandingTypeArr);
    }

    public static NormalizedConstants$ClickLandingType valueOf(String str) {
        return (NormalizedConstants$ClickLandingType) Enum.valueOf(NormalizedConstants$ClickLandingType.class, str);
    }

    public NormalizedConstants$ClickLandingType(String str, int i, String str2) {
        this.type = str2;
    }
}
