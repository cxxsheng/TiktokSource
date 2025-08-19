package com.ss.android.ugc.aweme.hubble.feed.mob;

import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes13.dex */
public final class Constants$C2CardShowType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ Constants$C2CardShowType[] $VALUES;
    public static final Constants$C2CardShowType HOTSTART_REFRESH;
    public static final Constants$C2CardShowType INITIATIVE_REFRESH;
    public static final Constants$C2CardShowType INNER_PAGE_RETURN_REFRESH;
    public static final Constants$C2CardShowType NORMAL;
    public static final Constants$C2CardShowType OTHER_PAGE_RETURN_REFRESH;
    public static final Constants$C2CardShowType RETRY_REFRESH;
    public final String type;

    public static EnumEntries<Constants$C2CardShowType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }

    public static Constants$C2CardShowType[] values() {
        return (Constants$C2CardShowType[]) $VALUES.clone();
    }

    static {
        Constants$C2CardShowType constants$C2CardShowType = new Constants$C2CardShowType("NORMAL", 0, LiveAudienceAvatarConfig.DEFAULT);
        NORMAL = constants$C2CardShowType;
        Constants$C2CardShowType constants$C2CardShowType2 = new Constants$C2CardShowType("HOTSTART_REFRESH", 1, "hotstart_refresh");
        HOTSTART_REFRESH = constants$C2CardShowType2;
        Constants$C2CardShowType constants$C2CardShowType3 = new Constants$C2CardShowType("OTHER_PAGE_RETURN_REFRESH", 2, "other_page_return_refresh");
        OTHER_PAGE_RETURN_REFRESH = constants$C2CardShowType3;
        Constants$C2CardShowType constants$C2CardShowType4 = new Constants$C2CardShowType("INNER_PAGE_RETURN_REFRESH", 3, "inner_page_return_refresh");
        INNER_PAGE_RETURN_REFRESH = constants$C2CardShowType4;
        Constants$C2CardShowType constants$C2CardShowType5 = new Constants$C2CardShowType("INITIATIVE_REFRESH", 4, "initiative_refresh");
        INITIATIVE_REFRESH = constants$C2CardShowType5;
        Constants$C2CardShowType constants$C2CardShowType6 = new Constants$C2CardShowType("RETRY_REFRESH", 5, "retry_refresh");
        RETRY_REFRESH = constants$C2CardShowType6;
        Constants$C2CardShowType[] constants$C2CardShowTypeArr = {constants$C2CardShowType, constants$C2CardShowType2, constants$C2CardShowType3, constants$C2CardShowType4, constants$C2CardShowType5, constants$C2CardShowType6};
        $VALUES = constants$C2CardShowTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(constants$C2CardShowTypeArr);
    }

    public static Constants$C2CardShowType valueOf(String str) {
        return (Constants$C2CardShowType) Enum.valueOf(Constants$C2CardShowType.class, str);
    }

    public Constants$C2CardShowType(String str, int i, String str2) {
        this.type = str2;
    }
}
