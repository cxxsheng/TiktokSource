package com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class GuideNotifyType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideNotifyType[] $VALUES;

    @SerializedName(ProfileManager.VERSION)
    public static final GuideNotifyType ONLINE;

    @SerializedName(ProfileManager.VERSION)
    public static final GuideNotifyType UNKNOWN;

    @SerializedName("2")
    public static final GuideNotifyType UPDATE;

    public static EnumEntries<GuideNotifyType> getEntries() {
        return $ENTRIES;
    }

    public static GuideNotifyType[] values() {
        return (GuideNotifyType[]) $VALUES.clone();
    }

    static {
        GuideNotifyType guideNotifyType = new GuideNotifyType("UNKNOWN", 0);
        UNKNOWN = guideNotifyType;
        GuideNotifyType guideNotifyType2 = new GuideNotifyType("ONLINE", 1);
        ONLINE = guideNotifyType2;
        GuideNotifyType guideNotifyType3 = new GuideNotifyType("UPDATE", 2);
        UPDATE = guideNotifyType3;
        GuideNotifyType[] guideNotifyTypeArr = {guideNotifyType, guideNotifyType2, guideNotifyType3};
        $VALUES = guideNotifyTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideNotifyTypeArr);
    }

    public static GuideNotifyType valueOf(String str) {
        return (GuideNotifyType) Enum.valueOf(GuideNotifyType.class, str);
    }

    public GuideNotifyType(String str, int i) {
    }
}
