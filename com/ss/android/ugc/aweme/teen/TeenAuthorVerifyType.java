package com.ss.android.ugc.aweme.teen;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class TeenAuthorVerifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TeenAuthorVerifyType[] $VALUES;
    public final int verifyType;
    public static final TeenAuthorVerifyType NoVerify = new TeenAuthorVerifyType("NoVerify", 0, 0);
    public static final TeenAuthorVerifyType CustomVerify = new TeenAuthorVerifyType("CustomVerify", 1, 1);
    public static final TeenAuthorVerifyType EnterpriseVerify = new TeenAuthorVerifyType("EnterpriseVerify", 2, 2);

    public static final /* synthetic */ TeenAuthorVerifyType[] $values() {
        return new TeenAuthorVerifyType[]{NoVerify, CustomVerify, EnterpriseVerify};
    }

    public static EnumEntries<TeenAuthorVerifyType> getEntries() {
        return $ENTRIES;
    }

    public final int getVerifyType() {
        return this.verifyType;
    }

    public static TeenAuthorVerifyType[] values() {
        return (TeenAuthorVerifyType[]) $VALUES.clone();
    }

    static {
        TeenAuthorVerifyType[] teenAuthorVerifyTypeArr$values = $values();
        $VALUES = teenAuthorVerifyTypeArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(teenAuthorVerifyTypeArr$values);
    }

    public static TeenAuthorVerifyType valueOf(String str) {
        return (TeenAuthorVerifyType) Enum.valueOf(TeenAuthorVerifyType.class, str);
    }

    public TeenAuthorVerifyType(String str, int i, int i2) {
        this.verifyType = i2;
    }
}
