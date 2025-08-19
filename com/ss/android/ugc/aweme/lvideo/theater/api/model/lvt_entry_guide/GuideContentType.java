package com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class GuideContentType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ GuideContentType[] $VALUES;

    @SerializedName("3")
    public static final GuideContentType LIVE;

    @SerializedName("2")
    public static final GuideContentType LONG_VIDEO;

    @SerializedName(ProfileManager.VERSION)
    public static final GuideContentType PLAYLET;

    @SerializedName(ProfileManager.VERSION)
    public static final GuideContentType UNKNOWN;

    public static EnumEntries<GuideContentType> getEntries() {
        return $ENTRIES;
    }

    public static GuideContentType[] values() {
        return (GuideContentType[]) $VALUES.clone();
    }

    static {
        GuideContentType guideContentType = new GuideContentType("UNKNOWN", 0);
        UNKNOWN = guideContentType;
        GuideContentType guideContentType2 = new GuideContentType("PLAYLET", 1);
        PLAYLET = guideContentType2;
        GuideContentType guideContentType3 = new GuideContentType("LONG_VIDEO", 2);
        LONG_VIDEO = guideContentType3;
        GuideContentType guideContentType4 = new GuideContentType("LIVE", 3);
        LIVE = guideContentType4;
        GuideContentType[] guideContentTypeArr = {guideContentType, guideContentType2, guideContentType3, guideContentType4};
        $VALUES = guideContentTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(guideContentTypeArr);
    }

    public static GuideContentType valueOf(String str) {
        return (GuideContentType) Enum.valueOf(GuideContentType.class, str);
    }

    public GuideContentType(String str, int i) {
    }
}
