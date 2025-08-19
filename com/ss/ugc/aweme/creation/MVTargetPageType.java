package com.ss.ugc.aweme.creation;

import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class MVTargetPageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MVTargetPageType[] $VALUES;

    @SerializedName("0")
    public static final MVTargetPageType MVTARGETPAGETYPE_ALBUM;
    public final int value;

    public static EnumEntries<MVTargetPageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static MVTargetPageType[] values() {
        return (MVTargetPageType[]) $VALUES.clone();
    }

    static {
        MVTargetPageType mVTargetPageType = new MVTargetPageType("MVTARGETPAGETYPE_ALBUM", 0, 0);
        MVTARGETPAGETYPE_ALBUM = mVTargetPageType;
        MVTargetPageType[] mVTargetPageTypeArr = {mVTargetPageType};
        $VALUES = mVTargetPageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mVTargetPageTypeArr);
    }

    public static MVTargetPageType valueOf(String str) {
        return (MVTargetPageType) Enum.valueOf(MVTargetPageType.class, str);
    }

    public MVTargetPageType(String str, int i, int i2) {
        this.value = i2;
    }
}
