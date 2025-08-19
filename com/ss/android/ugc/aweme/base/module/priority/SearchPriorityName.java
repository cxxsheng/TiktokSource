package com.ss.android.ugc.aweme.base.module.priority;

import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes15.dex */
public final class SearchPriorityName {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ SearchPriorityName[] $VALUES;
    public static final SearchPriorityName BOTTOM_BAR_ENTER;
    public static final SearchPriorityName BOTTOM_BAR_HOT_SEARCH;
    public static final SearchPriorityName BOTTOM_BAR_MIX_ENTER;
    public static final SearchPriorityName BOTTOM_BAR_PLAYLET_SEARCH;
    public static final SearchPriorityName BOTTOM_BAR_READING_ENTER;
    public static final SearchPriorityName BOTTOM_BAR_RELATED_ENTER;
    public static final SearchPriorityName DEFAULT;
    public static final SearchPriorityName LEFT_TOP_HOT_SEARCH;
    public static final SearchPriorityName LEFT_TOP_TAG;
    public static final SearchPriorityName LYNX_ANCHOR;
    public static final SearchPriorityName NATIVE_ANCHOR;
    public static final SearchPriorityName NORMAL_ANCHOR;
    public static final SearchPriorityName NORMAL_SUB_ANCHOR;
    public static final SearchPriorityName NORMAL_SUB_POI_ANCHOR;
    public static final SearchPriorityName POI_ANCHOR;
    public static final SearchPriorityName VIDEO_CHAPTER_ENTER;
    public static final SearchPriorityName VIDEO_COVER;
    public static final SearchPriorityName VIDEO_COVER_NORMAL;
    public static final SearchPriorityName VIDEO_COVER_PAID;
    public static final SearchPriorityName VIDEO_COVER_PAID_IAA;
    public final String desc;
    public final String nameValue;
    public final int priority;

    public static EnumEntries<SearchPriorityName> getEntries() {
        return $ENTRIES;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getNameValue() {
        return this.nameValue;
    }

    public final int getPriority() {
        return this.priority;
    }

    public static SearchPriorityName[] values() {
        return (SearchPriorityName[]) $VALUES.clone();
    }

    static {
        SearchPriorityName searchPriorityName = new SearchPriorityName("DEFAULT", 0, 100000, "默认不需要优先级的占位", "default");
        DEFAULT = searchPriorityName;
        SearchPriorityName searchPriorityName2 = new SearchPriorityName("NORMAL_ANCHOR", 1, ReportExperiment.REPORT_RANDOM_MAX, "通用锚点", "normal_anchor");
        NORMAL_ANCHOR = searchPriorityName2;
        SearchPriorityName searchPriorityName3 = new SearchPriorityName("NATIVE_ANCHOR", 2, 3000, "NATIVE锚点", "native_anchor");
        NATIVE_ANCHOR = searchPriorityName3;
        SearchPriorityName searchPriorityName4 = new SearchPriorityName("LYNX_ANCHOR", 3, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "LYNX锚点", "lynx_anchor");
        LYNX_ANCHOR = searchPriorityName4;
        SearchPriorityName searchPriorityName5 = new SearchPriorityName("POI_ANCHOR", 4, 1000, "POI锚点", "poi_anchor");
        POI_ANCHOR = searchPriorityName5;
        SearchPriorityName searchPriorityName6 = new SearchPriorityName("NORMAL_SUB_ANCHOR", 5, 4200, "通用子锚点", "normal_sub_anchor");
        NORMAL_SUB_ANCHOR = searchPriorityName6;
        SearchPriorityName searchPriorityName7 = new SearchPriorityName("NORMAL_SUB_POI_ANCHOR", 6, MessageConstant.MessageType.MESSAGE_ALARM, "通用poi锚点", "normal_poi_anchor");
        NORMAL_SUB_POI_ANCHOR = searchPriorityName7;
        SearchPriorityName searchPriorityName8 = new SearchPriorityName("BOTTOM_BAR_ENTER", 7, 6000, "底Bar", "bottom_bar");
        BOTTOM_BAR_ENTER = searchPriorityName8;
        SearchPriorityName searchPriorityName9 = new SearchPriorityName("BOTTOM_BAR_MIX_ENTER", 8, 5000, "视频合集", "mix_enter");
        BOTTOM_BAR_MIX_ENTER = searchPriorityName9;
        SearchPriorityName searchPriorityName10 = new SearchPriorityName("BOTTOM_BAR_PLAYLET_SEARCH", 9, ReportExperiment.REPORT_RANDOM_MAX, "短剧", "playley_enter");
        BOTTOM_BAR_PLAYLET_SEARCH = searchPriorityName10;
        SearchPriorityName searchPriorityName11 = new SearchPriorityName("BOTTOM_BAR_RELATED_ENTER", 10, 3000, "相关视频", "related_enter");
        BOTTOM_BAR_RELATED_ENTER = searchPriorityName11;
        SearchPriorityName searchPriorityName12 = new SearchPriorityName("BOTTOM_BAR_HOT_SEARCH", 11, Constants.ASSEMBLE_PUSH_RETRY_INTERVAL, "热点小黄条", "hot_search");
        BOTTOM_BAR_HOT_SEARCH = searchPriorityName12;
        SearchPriorityName searchPriorityName13 = new SearchPriorityName("BOTTOM_BAR_READING_ENTER", 12, 1000, "相关阅读", "reading_enter");
        BOTTOM_BAR_READING_ENTER = searchPriorityName13;
        SearchPriorityName searchPriorityName14 = new SearchPriorityName("VIDEO_CHAPTER_ENTER", 13, 999, "章节信息", "chapter_enter");
        VIDEO_CHAPTER_ENTER = searchPriorityName14;
        SearchPriorityName searchPriorityName15 = new SearchPriorityName("VIDEO_COVER", 14, 1000, "视频封面", "video_cover");
        VIDEO_COVER = searchPriorityName15;
        SearchPriorityName searchPriorityName16 = new SearchPriorityName("VIDEO_COVER_PAID", 15, 999, "付费视频封面", "video_cover_paid");
        VIDEO_COVER_PAID = searchPriorityName16;
        SearchPriorityName searchPriorityName17 = new SearchPriorityName("VIDEO_COVER_PAID_IAA", 16, 999, "付费视频封面", "video_cover_paid_iaa");
        VIDEO_COVER_PAID_IAA = searchPriorityName17;
        SearchPriorityName searchPriorityName18 = new SearchPriorityName("VIDEO_COVER_NORMAL", 17, 998, "普通视频封面", "video_cover_normal");
        VIDEO_COVER_NORMAL = searchPriorityName18;
        SearchPriorityName searchPriorityName19 = new SearchPriorityName("LEFT_TOP_TAG", 18, 1000, "付费/精选/共创", "left_top_tag_group");
        LEFT_TOP_TAG = searchPriorityName19;
        SearchPriorityName searchPriorityName20 = new SearchPriorityName("LEFT_TOP_HOT_SEARCH", 19, 999, "热榜", "left_top_hot_search");
        LEFT_TOP_HOT_SEARCH = searchPriorityName20;
        SearchPriorityName[] searchPriorityNameArr = {searchPriorityName, searchPriorityName2, searchPriorityName3, searchPriorityName4, searchPriorityName5, searchPriorityName6, searchPriorityName7, searchPriorityName8, searchPriorityName9, searchPriorityName10, searchPriorityName11, searchPriorityName12, searchPriorityName13, searchPriorityName14, searchPriorityName15, searchPriorityName16, searchPriorityName17, searchPriorityName18, searchPriorityName19, searchPriorityName20};
        $VALUES = searchPriorityNameArr;
        $ENTRIES = EnumEntriesKt.enumEntries(searchPriorityNameArr);
    }

    public static SearchPriorityName valueOf(String str) {
        return (SearchPriorityName) Enum.valueOf(SearchPriorityName.class, str);
    }

    public SearchPriorityName(String str, int i, int i2, String str2, String str3) {
        this.priority = i2;
        this.desc = str2;
        this.nameValue = str3;
    }
}
