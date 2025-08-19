package com.ss.android.ugc.aweme.setting.verify;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MtCertStatusEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MtCertStatusEnum[] $VALUES;

    @SerializedName("0")
    public static final MtCertStatusEnum CS_EMPTY = new MtCertStatusEnum("CS_EMPTY", 0);

    @SerializedName(ProfileManager.VERSION)
    public static final MtCertStatusEnum CS_CERTED = new MtCertStatusEnum("CS_CERTED", 1);

    @SerializedName("2")
    public static final MtCertStatusEnum CS_CERTING = new MtCertStatusEnum("CS_CERTING", 2);

    @SerializedName("3")
    public static final MtCertStatusEnum CS_DENIED = new MtCertStatusEnum("CS_DENIED", 3);

    public static final /* synthetic */ MtCertStatusEnum[] $values() {
        return new MtCertStatusEnum[]{CS_EMPTY, CS_CERTED, CS_CERTING, CS_DENIED};
    }

    public static EnumEntries<MtCertStatusEnum> getEntries() {
        return $ENTRIES;
    }

    public static MtCertStatusEnum[] values() {
        return (MtCertStatusEnum[]) $VALUES.clone();
    }

    static {
        MtCertStatusEnum[] mtCertStatusEnumArr$values = $values();
        $VALUES = mtCertStatusEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mtCertStatusEnumArr$values);
    }

    public static MtCertStatusEnum valueOf(String str) {
        return (MtCertStatusEnum) Enum.valueOf(MtCertStatusEnum.class, str);
    }

    public MtCertStatusEnum(String str, int i) {
    }
}
