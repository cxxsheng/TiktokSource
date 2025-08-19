package com.ss.android.ugc.aweme.pad_impl.screen_cast.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class PadScreenSharePopClickType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PadScreenSharePopClickType[] $VALUES;
    public static final PadScreenSharePopClickType ALLOW;
    public static final PadScreenSharePopClickType CANCEL;
    public final String value;

    public static EnumEntries<PadScreenSharePopClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static PadScreenSharePopClickType[] values() {
        return (PadScreenSharePopClickType[]) $VALUES.clone();
    }

    static {
        PadScreenSharePopClickType padScreenSharePopClickType = new PadScreenSharePopClickType("ALLOW", 0, "allow");
        ALLOW = padScreenSharePopClickType;
        PadScreenSharePopClickType padScreenSharePopClickType2 = new PadScreenSharePopClickType("CANCEL", 1, "cancel");
        CANCEL = padScreenSharePopClickType2;
        PadScreenSharePopClickType[] padScreenSharePopClickTypeArr = {padScreenSharePopClickType, padScreenSharePopClickType2};
        $VALUES = padScreenSharePopClickTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(padScreenSharePopClickTypeArr);
    }

    public static PadScreenSharePopClickType valueOf(String str) {
        return (PadScreenSharePopClickType) Enum.valueOf(PadScreenSharePopClickType.class, str);
    }

    public PadScreenSharePopClickType(String str, int i, String str2) {
        this.value = str2;
    }
}
