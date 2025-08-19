package com.ss.android.ugc.aweme.dsp.luna.event;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes42.dex */
public final class DirectToLunaType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ DirectToLunaType[] $VALUES;
    public static final DirectToLunaType ANCHOR;
    public static final DirectToLunaType BUTTON;
    public static final DirectToLunaType CARD;
    public static final DirectToLunaType FAVORITE;
    public static final DirectToLunaType PLAYLIST_VIDEO;
    public static final DirectToLunaType POPUP;
    public static final DirectToLunaType TOAST;
    public static final DirectToLunaType TOLUNA;
    public final String value;

    public static EnumEntries<DirectToLunaType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static DirectToLunaType[] values() {
        return (DirectToLunaType[]) $VALUES.clone();
    }

    static {
        DirectToLunaType directToLunaType = new DirectToLunaType("CARD", 0, "card");
        CARD = directToLunaType;
        DirectToLunaType directToLunaType2 = new DirectToLunaType("POPUP", 1, "popup");
        POPUP = directToLunaType2;
        DirectToLunaType directToLunaType3 = new DirectToLunaType("ANCHOR", 2, "anchor");
        ANCHOR = directToLunaType3;
        DirectToLunaType directToLunaType4 = new DirectToLunaType("TOAST", 3, "toast");
        TOAST = directToLunaType4;
        DirectToLunaType directToLunaType5 = new DirectToLunaType("TOLUNA", 4, "to_luna");
        TOLUNA = directToLunaType5;
        DirectToLunaType directToLunaType6 = new DirectToLunaType("FAVORITE", 5, "favorite");
        FAVORITE = directToLunaType6;
        DirectToLunaType directToLunaType7 = new DirectToLunaType("BUTTON", 6, "btn");
        BUTTON = directToLunaType7;
        DirectToLunaType directToLunaType8 = new DirectToLunaType("PLAYLIST_VIDEO", 7, "create_playlist_video");
        PLAYLIST_VIDEO = directToLunaType8;
        DirectToLunaType[] directToLunaTypeArr = {directToLunaType, directToLunaType2, directToLunaType3, directToLunaType4, directToLunaType5, directToLunaType6, directToLunaType7, directToLunaType8};
        $VALUES = directToLunaTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(directToLunaTypeArr);
    }

    public static DirectToLunaType valueOf(String str) {
        return (DirectToLunaType) Enum.valueOf(DirectToLunaType.class, str);
    }

    public DirectToLunaType(String str, int i, String str2) {
        this.value = str2;
    }
}
