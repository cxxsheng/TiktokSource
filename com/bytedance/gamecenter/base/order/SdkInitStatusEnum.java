package com.bytedance.gamecenter.base.order;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes35.dex */
public final class SdkInitStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SdkInitStatusEnum[] $VALUES;
    public static final SdkInitStatusEnum DEFAULT;
    public static final SdkInitStatusEnum INIT_FINISH;
    public static final SdkInitStatusEnum WAIT_INIT;
    public final int v;

    public static EnumEntries<SdkInitStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public final int getV() {
        return this.v;
    }

    public static SdkInitStatusEnum[] values() {
        return (SdkInitStatusEnum[]) $VALUES.clone();
    }

    static {
        SdkInitStatusEnum sdkInitStatusEnum = new SdkInitStatusEnum("DEFAULT", 0, -1);
        DEFAULT = sdkInitStatusEnum;
        SdkInitStatusEnum sdkInitStatusEnum2 = new SdkInitStatusEnum("INIT_FINISH", 1, 0);
        INIT_FINISH = sdkInitStatusEnum2;
        SdkInitStatusEnum sdkInitStatusEnum3 = new SdkInitStatusEnum("WAIT_INIT", 2, 1);
        WAIT_INIT = sdkInitStatusEnum3;
        SdkInitStatusEnum[] sdkInitStatusEnumArr = {sdkInitStatusEnum, sdkInitStatusEnum2, sdkInitStatusEnum3};
        $VALUES = sdkInitStatusEnumArr;
        $ENTRIES = EnumEntriesKt.enumEntries(sdkInitStatusEnumArr);
    }

    public static SdkInitStatusEnum valueOf(String str) {
        return (SdkInitStatusEnum) Enum.valueOf(SdkInitStatusEnum.class, str);
    }

    public SdkInitStatusEnum(String str, int i, int i2) {
        this.v = i2;
    }
}
