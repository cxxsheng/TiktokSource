package com.ss.ugc.aweme.creation.camera;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes5.dex */
public final class AutoPlayType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AutoPlayType[] $VALUES;

    @SerializedName("0")
    public static final AutoPlayType AUTO_PLAY_TYPE_DEFAULT;

    @SerializedName(ProfileManager.VERSION)
    public static final AutoPlayType AUTO_PLAY_TYPE_FIRST_APPLY_AND_SWITCH;

    @SerializedName("2")
    public static final AutoPlayType AUTO_PLAY_TYPE_FIRST_APPLY_ONLY;
    public final int value;

    public static EnumEntries<AutoPlayType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AutoPlayType[] values() {
        return (AutoPlayType[]) $VALUES.clone();
    }

    static {
        AutoPlayType autoPlayType = new AutoPlayType("AUTO_PLAY_TYPE_DEFAULT", 0, 0);
        AUTO_PLAY_TYPE_DEFAULT = autoPlayType;
        AutoPlayType autoPlayType2 = new AutoPlayType("AUTO_PLAY_TYPE_FIRST_APPLY_AND_SWITCH", 1, 1);
        AUTO_PLAY_TYPE_FIRST_APPLY_AND_SWITCH = autoPlayType2;
        AutoPlayType autoPlayType3 = new AutoPlayType("AUTO_PLAY_TYPE_FIRST_APPLY_ONLY", 2, 2);
        AUTO_PLAY_TYPE_FIRST_APPLY_ONLY = autoPlayType3;
        AutoPlayType[] autoPlayTypeArr = {autoPlayType, autoPlayType2, autoPlayType3};
        $VALUES = autoPlayTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(autoPlayTypeArr);
    }

    public static AutoPlayType valueOf(String str) {
        return (AutoPlayType) Enum.valueOf(AutoPlayType.class, str);
    }

    public AutoPlayType(String str, int i, int i2) {
        this.value = i2;
    }
}
