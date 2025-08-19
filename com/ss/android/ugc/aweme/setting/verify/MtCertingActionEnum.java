package com.ss.android.ugc.aweme.setting.verify;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class MtCertingActionEnum {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ MtCertingActionEnum[] $VALUES;

    @SerializedName("0")
    public static final MtCertingActionEnum CA_EMPTY = new MtCertingActionEnum("CA_EMPTY", 0);

    @SerializedName(ProfileManager.VERSION)
    public static final MtCertingActionEnum CA_CERTING = new MtCertingActionEnum("CA_CERTING", 1);

    @SerializedName("2")
    public static final MtCertingActionEnum CA_UPDATING = new MtCertingActionEnum("CA_UPDATING", 2);

    public static final /* synthetic */ MtCertingActionEnum[] $values() {
        return new MtCertingActionEnum[]{CA_EMPTY, CA_CERTING, CA_UPDATING};
    }

    public static EnumEntries<MtCertingActionEnum> getEntries() {
        return $ENTRIES;
    }

    public static MtCertingActionEnum[] values() {
        return (MtCertingActionEnum[]) $VALUES.clone();
    }

    static {
        MtCertingActionEnum[] mtCertingActionEnumArr$values = $values();
        $VALUES = mtCertingActionEnumArr$values;
        $ENTRIES = EnumEntriesKt.enumEntries(mtCertingActionEnumArr$values);
    }

    public static MtCertingActionEnum valueOf(String str) {
        return (MtCertingActionEnum) Enum.valueOf(MtCertingActionEnum.class, str);
    }

    public MtCertingActionEnum(String str, int i) {
    }
}
