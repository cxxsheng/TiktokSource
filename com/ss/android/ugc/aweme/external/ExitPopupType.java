package com.ss.android.ugc.aweme.external;

import X.C807730Vfc;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExitPopupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExitPopupType[] $VALUES;
    public static final C807730Vfc Companion;
    public static final ExitPopupType POPUP_TYPE_LISTEN_LATER;
    public static final ExitPopupType POPUP_TYPE_LUNA_FAVOURITE;
    public static final ExitPopupType POPUP_TYPE_PROFILE_CARD;
    public final int type;

    public static EnumEntries<ExitPopupType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ExitPopupType[] values() {
        return (ExitPopupType[]) $VALUES.clone();
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0Vfc] */
    static {
        ExitPopupType exitPopupType = new ExitPopupType("POPUP_TYPE_LUNA_FAVOURITE", 0, 1);
        POPUP_TYPE_LUNA_FAVOURITE = exitPopupType;
        ExitPopupType exitPopupType2 = new ExitPopupType("POPUP_TYPE_LISTEN_LATER", 1, 7);
        POPUP_TYPE_LISTEN_LATER = exitPopupType2;
        ExitPopupType exitPopupType3 = new ExitPopupType("POPUP_TYPE_PROFILE_CARD", 2, 11288478);
        POPUP_TYPE_PROFILE_CARD = exitPopupType3;
        ExitPopupType[] exitPopupTypeArr = {exitPopupType, exitPopupType2, exitPopupType3};
        $VALUES = exitPopupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(exitPopupTypeArr);
        Companion = new Object() { // from class: X.0Vfc
        };
    }

    public static ExitPopupType valueOf(String str) {
        return (ExitPopupType) Enum.valueOf(ExitPopupType.class, str);
    }

    public ExitPopupType(String str, int i, int i2) {
        this.type = i2;
    }
}
