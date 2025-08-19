package com.ss.android.ugc.aweme.port.in.common;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcQuerySource {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcQuerySource[] $VALUES;
    public static final AigcQuerySource BACKGROUND_FRONTIER;
    public static final AigcQuerySource COLD_START;
    public static final AigcQuerySource DEFAULT;
    public static final AigcQuerySource DRAFT_PAGE;
    public static final AigcQuerySource EDIT_PAGE;
    public static final AigcQuerySource IM_DETAIL;
    public static final AigcQuerySource NOTICE;
    public static final AigcQuerySource WARM_START;
    public final String value;

    public static EnumEntries<AigcQuerySource> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static AigcQuerySource[] values() {
        return (AigcQuerySource[]) $VALUES.clone();
    }

    static {
        AigcQuerySource aigcQuerySource = new AigcQuerySource("IM_DETAIL", 0, "im_detail");
        IM_DETAIL = aigcQuerySource;
        AigcQuerySource aigcQuerySource2 = new AigcQuerySource("EDIT_PAGE", 1, "edit_page");
        EDIT_PAGE = aigcQuerySource2;
        AigcQuerySource aigcQuerySource3 = new AigcQuerySource("COLD_START", 2, "cold_start");
        COLD_START = aigcQuerySource3;
        AigcQuerySource aigcQuerySource4 = new AigcQuerySource("WARM_START", 3, "warm_start");
        WARM_START = aigcQuerySource4;
        AigcQuerySource aigcQuerySource5 = new AigcQuerySource("DRAFT_PAGE", 4, "draft_page");
        DRAFT_PAGE = aigcQuerySource5;
        AigcQuerySource aigcQuerySource6 = new AigcQuerySource("NOTICE", 5, "notice");
        NOTICE = aigcQuerySource6;
        AigcQuerySource aigcQuerySource7 = new AigcQuerySource("BACKGROUND_FRONTIER", 6, "background_frontier");
        BACKGROUND_FRONTIER = aigcQuerySource7;
        AigcQuerySource aigcQuerySource8 = new AigcQuerySource("DEFAULT", 7, "default");
        DEFAULT = aigcQuerySource8;
        AigcQuerySource[] aigcQuerySourceArr = {aigcQuerySource, aigcQuerySource2, aigcQuerySource3, aigcQuerySource4, aigcQuerySource5, aigcQuerySource6, aigcQuerySource7, aigcQuerySource8};
        $VALUES = aigcQuerySourceArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcQuerySourceArr);
    }

    public static AigcQuerySource valueOf(String str) {
        return (AigcQuerySource) Enum.valueOf(AigcQuerySource.class, str);
    }

    public AigcQuerySource(String str, int i, String str2) {
        this.value = str2;
    }
}
