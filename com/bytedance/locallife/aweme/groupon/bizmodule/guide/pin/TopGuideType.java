package com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin;

import X.C981000bWh;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes17.dex */
public final class TopGuideType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ TopGuideType[] $VALUES;
    public static final C981000bWh Companion;
    public static final TopGuideType GuideTypeBottomPanel;
    public static final TopGuideType GuideTypeDialog;
    public static final TopGuideType GuideTypeEnhanceSnackBar;
    public static final TopGuideType GuideTypeFeedCard;
    public static final TopGuideType GuideTypeSnackBar;
    public static final TopGuideType GuideTypeUnknown;
    public final int value;

    public static EnumEntries<TopGuideType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }

    public static TopGuideType[] values() {
        return (TopGuideType[]) $VALUES.clone();
    }

    static {
        TopGuideType topGuideType = new TopGuideType("GuideTypeUnknown", 0, 0);
        GuideTypeUnknown = topGuideType;
        TopGuideType topGuideType2 = new TopGuideType("GuideTypeSnackBar", 1, 1);
        GuideTypeSnackBar = topGuideType2;
        TopGuideType topGuideType3 = new TopGuideType("GuideTypeBottomPanel", 2, 2);
        GuideTypeBottomPanel = topGuideType3;
        TopGuideType topGuideType4 = new TopGuideType("GuideTypeFeedCard", 3, 3);
        GuideTypeFeedCard = topGuideType4;
        TopGuideType topGuideType5 = new TopGuideType("GuideTypeDialog", 4, 4);
        GuideTypeDialog = topGuideType5;
        TopGuideType topGuideType6 = new TopGuideType("GuideTypeEnhanceSnackBar", 5, 5);
        GuideTypeEnhanceSnackBar = topGuideType6;
        TopGuideType[] topGuideTypeArr = {topGuideType, topGuideType2, topGuideType3, topGuideType4, topGuideType5, topGuideType6};
        $VALUES = topGuideTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(topGuideTypeArr);
        Companion = new C981000bWh();
    }

    public static TopGuideType valueOf(String str) {
        return (TopGuideType) Enum.valueOf(TopGuideType.class, str);
    }

    public TopGuideType(String str, int i, int i2) {
        this.value = i2;
    }
}
