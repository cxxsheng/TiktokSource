package com.ss.android.ugc.aweme.dsp.guider;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes12.dex */
public final class OpenType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ OpenType[] $VALUES;
    public static final OpenType AUTHORIZE_POPUP;

    public static EnumEntries<OpenType> getEntries() {
        return $ENTRIES;
    }

    public static OpenType[] values() {
        return (OpenType[]) $VALUES.clone();
    }

    static {
        OpenType openType = new OpenType();
        AUTHORIZE_POPUP = openType;
        OpenType[] openTypeArr = {openType};
        $VALUES = openTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(openTypeArr);
    }

    public static OpenType valueOf(String str) {
        return (OpenType) Enum.valueOf(OpenType.class, str);
    }
}
