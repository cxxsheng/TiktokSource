package com.ss.android.ugc.aweme.im.service.contact.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes49.dex */
public final class IMUserDataElement {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ IMUserDataElement[] $VALUES;
    public static final IMUserDataElement Block;
    public static final IMUserDataElement Follow;
    public static final IMUserDataElement IMBizInfo;
    public static final IMUserDataElement NotSee;
    public static final IMUserDataElement UserDetail;

    public static EnumEntries<IMUserDataElement> getEntries() {
        return $ENTRIES;
    }

    public static IMUserDataElement[] values() {
        return (IMUserDataElement[]) $VALUES.clone();
    }

    static {
        IMUserDataElement iMUserDataElement = new IMUserDataElement("Follow", 0);
        Follow = iMUserDataElement;
        IMUserDataElement iMUserDataElement2 = new IMUserDataElement("IMBizInfo", 1);
        IMBizInfo = iMUserDataElement2;
        IMUserDataElement iMUserDataElement3 = new IMUserDataElement("UserDetail", 2);
        UserDetail = iMUserDataElement3;
        IMUserDataElement iMUserDataElement4 = new IMUserDataElement("Block", 3);
        Block = iMUserDataElement4;
        IMUserDataElement iMUserDataElement5 = new IMUserDataElement("NotSee", 4);
        NotSee = iMUserDataElement5;
        IMUserDataElement[] iMUserDataElementArr = {iMUserDataElement, iMUserDataElement2, iMUserDataElement3, iMUserDataElement4, iMUserDataElement5};
        $VALUES = iMUserDataElementArr;
        $ENTRIES = EnumEntriesKt.enumEntries(iMUserDataElementArr);
    }

    public static IMUserDataElement valueOf(String str) {
        return (IMUserDataElement) Enum.valueOf(IMUserDataElement.class, str);
    }

    public IMUserDataElement(String str, int i) {
    }
}
