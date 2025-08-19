package com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GuideActionType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideActionType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final GuideActionType COLLECT;

    @SerializedName("3")
    public static final GuideActionType PURCHASE;

    @SerializedName("2")
    public static final GuideActionType SUBSCRIBE;

    @SerializedName(ProfileManager.VERSION)
    public static final GuideActionType UNKNOWN;

    public static EnumEntries<GuideActionType> getEntries() {
        return $ENTRIES;
    }

    public static GuideActionType[] values() {
        return (GuideActionType[]) $VALUES.clone();
    }

    static {
        GuideActionType guideActionType = new GuideActionType("UNKNOWN", 0);
        UNKNOWN = guideActionType;
        GuideActionType guideActionType2 = new GuideActionType("COLLECT", 1);
        COLLECT = guideActionType2;
        GuideActionType guideActionType3 = new GuideActionType("SUBSCRIBE", 2);
        SUBSCRIBE = guideActionType3;
        GuideActionType guideActionType4 = new GuideActionType("PURCHASE", 3);
        PURCHASE = guideActionType4;
        GuideActionType[] guideActionTypeArr = {guideActionType, guideActionType2, guideActionType3, guideActionType4};
        $VALUES = guideActionTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideActionTypeArr);
    }

    public static GuideActionType valueOf(String str) {
        return (GuideActionType) Enum.valueOf(GuideActionType.class, str);
    }

    public GuideActionType(String str, int i) {
    }
}
