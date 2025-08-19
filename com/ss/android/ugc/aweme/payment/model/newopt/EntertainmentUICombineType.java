package com.ss.android.ugc.aweme.payment.model.newopt;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class EntertainmentUICombineType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ EntertainmentUICombineType[] $VALUES;
    public static final EntertainmentUICombineType DEFAULT_MODE;
    public static final EntertainmentUICombineType STANDBY_MODE;
    public final int value;

    public static EnumEntries<EntertainmentUICombineType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static EntertainmentUICombineType[] values() {
        return (EntertainmentUICombineType[]) $VALUES.clone();
    }

    static {
        EntertainmentUICombineType entertainmentUICombineType = new EntertainmentUICombineType("DEFAULT_MODE", 0, 0);
        DEFAULT_MODE = entertainmentUICombineType;
        EntertainmentUICombineType entertainmentUICombineType2 = new EntertainmentUICombineType("STANDBY_MODE", 1, 1);
        STANDBY_MODE = entertainmentUICombineType2;
        EntertainmentUICombineType[] entertainmentUICombineTypeArr = {entertainmentUICombineType, entertainmentUICombineType2};
        $VALUES = entertainmentUICombineTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(entertainmentUICombineTypeArr);
    }

    public static EntertainmentUICombineType valueOf(String str) {
        return (EntertainmentUICombineType) Enum.valueOf(EntertainmentUICombineType.class, str);
    }

    public EntertainmentUICombineType(String str, int i, int i2) {
        this.value = i2;
    }
}
