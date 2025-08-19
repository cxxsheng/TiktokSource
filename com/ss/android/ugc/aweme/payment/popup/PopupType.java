package com.ss.android.ugc.aweme.payment.popup;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class PopupType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ PopupType[] $VALUES;
    public static final PopupType COUPON_FIRST_SHOW;
    public static final PopupType COUPON_RETAIN_SHOW;
    public final int type;

    public static EnumEntries<PopupType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static PopupType[] values() {
        return (PopupType[]) $VALUES.clone();
    }

    static {
        PopupType popupType = new PopupType("COUPON_FIRST_SHOW", 0, 1);
        COUPON_FIRST_SHOW = popupType;
        PopupType popupType2 = new PopupType("COUPON_RETAIN_SHOW", 1, 2);
        COUPON_RETAIN_SHOW = popupType2;
        PopupType[] popupTypeArr = {popupType, popupType2};
        $VALUES = popupTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(popupTypeArr);
    }

    public static PopupType valueOf(String str) {
        return (PopupType) Enum.valueOf(PopupType.class, str);
    }

    public PopupType(String str, int i, int i2) {
        this.type = i2;
    }
}
