package com.bytedance.ies.ugc.aweme.learning.model;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class ExternalFlowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ ExternalFlowType[] $VALUES;
    public static final ExternalFlowType CARD_LIST;
    public static final ExternalFlowType FULL_SCREEN;
    public final int type;

    public static EnumEntries<ExternalFlowType> getEntries() {
        return $ENTRIES;
    }

    public final int getType() {
        return this.type;
    }

    public static ExternalFlowType[] values() {
        return (ExternalFlowType[]) $VALUES.clone();
    }

    static {
        ExternalFlowType externalFlowType = new ExternalFlowType("CARD_LIST", 0, 0);
        CARD_LIST = externalFlowType;
        ExternalFlowType externalFlowType2 = new ExternalFlowType("FULL_SCREEN", 1, 1);
        FULL_SCREEN = externalFlowType2;
        ExternalFlowType[] externalFlowTypeArr = {externalFlowType, externalFlowType2};
        $VALUES = externalFlowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(externalFlowTypeArr);
    }

    public static ExternalFlowType valueOf(String str) {
        return (ExternalFlowType) Enum.valueOf(ExternalFlowType.class, str);
    }

    public ExternalFlowType(String str, int i, int i2) {
        this.type = i2;
    }
}
