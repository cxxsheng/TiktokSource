package com.ss.android.ugc.aweme.aigc.model.monitor;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes2.dex */
public final class AigcQueryType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ AigcQueryType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final AigcQueryType Polling;

    @SerializedName("2")
    public static final AigcQueryType WS;

    @SerializedName("value")
    public final int value;

    public static EnumEntries<AigcQueryType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static AigcQueryType[] values() {
        return (AigcQueryType[]) $VALUES.clone();
    }

    static {
        AigcQueryType aigcQueryType = new AigcQueryType("Polling", 0, 1);
        Polling = aigcQueryType;
        AigcQueryType aigcQueryType2 = new AigcQueryType("WS", 1, 2);
        WS = aigcQueryType2;
        AigcQueryType[] aigcQueryTypeArr = {aigcQueryType, aigcQueryType2};
        $VALUES = aigcQueryTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(aigcQueryTypeArr);
    }

    public static AigcQueryType valueOf(String str) {
        return (AigcQueryType) Enum.valueOf(AigcQueryType.class, str);
    }

    public AigcQueryType(String str, int i, int i2) {
        this.value = i2;
    }
}
