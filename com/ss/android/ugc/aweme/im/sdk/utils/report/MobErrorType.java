package com.ss.android.ugc.aweme.im.sdk.utils.report;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes11.dex */
public final class MobErrorType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MobErrorType[] $VALUES;
    public static final MobErrorType BIZ_ERROR;
    public static final MobErrorType ILLEGAL_PARAMS;
    public static final MobErrorType MISS_PARAMS;
    public static final MobErrorType PARAMS_OVERRIDE;
    public final String value;

    public static EnumEntries<MobErrorType> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }

    public static MobErrorType[] values() {
        return (MobErrorType[]) $VALUES.clone();
    }

    static {
        MobErrorType mobErrorType = new MobErrorType("BIZ_ERROR", 0, "业务异常");
        BIZ_ERROR = mobErrorType;
        MobErrorType mobErrorType2 = new MobErrorType("PARAMS_OVERRIDE", 1, "字段覆盖");
        PARAMS_OVERRIDE = mobErrorType2;
        MobErrorType mobErrorType3 = new MobErrorType("MISS_PARAMS", 2, "缺失字段");
        MISS_PARAMS = mobErrorType3;
        MobErrorType mobErrorType4 = new MobErrorType("ILLEGAL_PARAMS", 3, "字段校验失败");
        ILLEGAL_PARAMS = mobErrorType4;
        MobErrorType[] mobErrorTypeArr = {mobErrorType, mobErrorType2, mobErrorType3, mobErrorType4};
        $VALUES = mobErrorTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(mobErrorTypeArr);
    }

    public static MobErrorType valueOf(String str) {
        return (MobErrorType) Enum.valueOf(MobErrorType.class, str);
    }

    public MobErrorType(String str, int i, String str2) {
        this.value = str2;
    }
}
