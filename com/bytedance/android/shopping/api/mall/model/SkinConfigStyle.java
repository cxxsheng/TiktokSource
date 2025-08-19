package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class SkinConfigStyle {

    @SerializedName("cycle_activity_style")
    public final DailyFloorChannelStyle cycleActivityStyle;

    @SerializedName("daily_floor_channel_style")
    public final DailyFloorChannelStyle dailyFloorChannelStyle;

    @SerializedName("page_style")
    public final SkinConfigPage pageStyle;

    @SerializedName("search_style")
    public final SearchStyle searchStyle;

    @SerializedName("sec_kill_channel_style")
    public final SecKillChannelStyle secKillChannelStyle;

    @SerializedName("sub_tab_style")
    public final Map<String, Object> subTabStyle;

    @SerializedName("tool_list_style")
    public final ToolListStyle toolListStyle;

    public final SkinConfigStyle copy(SkinConfigPage skinConfigPage, Map<String, ? extends Object> map, SearchStyle searchStyle, ToolListStyle toolListStyle, SecKillChannelStyle secKillChannelStyle, DailyFloorChannelStyle dailyFloorChannelStyle, DailyFloorChannelStyle dailyFloorChannelStyle2) {
        return new SkinConfigStyle(skinConfigPage, map, searchStyle, toolListStyle, secKillChannelStyle, dailyFloorChannelStyle, dailyFloorChannelStyle2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkinConfigStyle)) {
            return false;
        }
        SkinConfigStyle skinConfigStyle = (SkinConfigStyle) obj;
        return Intrinsics.areEqual(this.pageStyle, skinConfigStyle.pageStyle) && Intrinsics.areEqual(this.subTabStyle, skinConfigStyle.subTabStyle) && Intrinsics.areEqual(this.searchStyle, skinConfigStyle.searchStyle) && Intrinsics.areEqual(this.toolListStyle, skinConfigStyle.toolListStyle) && Intrinsics.areEqual(this.secKillChannelStyle, skinConfigStyle.secKillChannelStyle) && Intrinsics.areEqual(this.dailyFloorChannelStyle, skinConfigStyle.dailyFloorChannelStyle) && Intrinsics.areEqual(this.cycleActivityStyle, skinConfigStyle.cycleActivityStyle);
    }

    public int hashCode() {
        SkinConfigPage skinConfigPage = this.pageStyle;
        int iHashCode = (skinConfigPage == null ? 0 : skinConfigPage.hashCode()) * 31;
        Map<String, Object> map = this.subTabStyle;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        SearchStyle searchStyle = this.searchStyle;
        int iHashCode3 = (iHashCode2 + (searchStyle == null ? 0 : searchStyle.hashCode())) * 31;
        ToolListStyle toolListStyle = this.toolListStyle;
        int iHashCode4 = (iHashCode3 + (toolListStyle == null ? 0 : toolListStyle.hashCode())) * 31;
        SecKillChannelStyle secKillChannelStyle = this.secKillChannelStyle;
        int iHashCode5 = (iHashCode4 + (secKillChannelStyle == null ? 0 : secKillChannelStyle.hashCode())) * 31;
        DailyFloorChannelStyle dailyFloorChannelStyle = this.dailyFloorChannelStyle;
        int iHashCode6 = (iHashCode5 + (dailyFloorChannelStyle == null ? 0 : dailyFloorChannelStyle.hashCode())) * 31;
        DailyFloorChannelStyle dailyFloorChannelStyle2 = this.cycleActivityStyle;
        return iHashCode6 + (dailyFloorChannelStyle2 != null ? dailyFloorChannelStyle2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkinConfigStyle(pageStyle=");
        sb.append(this.pageStyle);
        sb.append(", subTabStyle=");
        sb.append(this.subTabStyle);
        sb.append(", searchStyle=");
        sb.append(this.searchStyle);
        sb.append(", toolListStyle=");
        sb.append(this.toolListStyle);
        sb.append(", secKillChannelStyle=");
        sb.append(this.secKillChannelStyle);
        sb.append(", dailyFloorChannelStyle=");
        sb.append(this.dailyFloorChannelStyle);
        sb.append(", cycleActivityStyle=");
        sb.append(this.cycleActivityStyle);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static final class BadgeStyle {

        @SerializedName("bg_color")
        public final String bgColor;

        @SerializedName("border_color")
        public final String borderColor;

        @SerializedName("text_color")
        public final String textColor;

        public final BadgeStyle copy(String str, String str2, String str3) {
            return new BadgeStyle(str, str2, str3);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof BadgeStyle)) {
                return false;
            }
            BadgeStyle badgeStyle = (BadgeStyle) obj;
            return Intrinsics.areEqual(this.borderColor, badgeStyle.borderColor) && Intrinsics.areEqual(this.textColor, badgeStyle.textColor) && Intrinsics.areEqual(this.bgColor, badgeStyle.bgColor);
        }

        public int hashCode() {
            String str = this.borderColor;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.textColor;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.bgColor;
            return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("BadgeStyle(borderColor=");
            sb.append(this.borderColor);
            sb.append(", textColor=");
            sb.append(this.textColor);
            sb.append(", bgColor=");
            sb.append(this.bgColor);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBgColor() {
            return this.bgColor;
        }

        public final String getBorderColor() {
            return this.borderColor;
        }

        public final String getTextColor() {
            return this.textColor;
        }

        public BadgeStyle() {
            this(null, null, null);
        }

        public BadgeStyle(String str, String str2, String str3) {
            this.borderColor = str;
            this.textColor = str2;
            this.bgColor = str3;
        }
    }

    public static final class CycleActivityStyle {

        @SerializedName("bg_url")
        public final String bgUrl;

        public final String getBgUrl() {
            return this.bgUrl;
        }

        public CycleActivityStyle() {
            this(null);
        }

        public CycleActivityStyle(String str) {
            this.bgUrl = str;
        }
    }

    public static final class DailyFloorChannelStyle {

        @SerializedName("bg_url")
        public final String bgUrl;

        public final String getBgUrl() {
            return this.bgUrl;
        }

        public DailyFloorChannelStyle() {
            this(null);
        }

        public DailyFloorChannelStyle(String str) {
            this.bgUrl = str;
        }
    }

    public static final class SearchStyle {

        @SerializedName("badge_style")
        public final BadgeStyle badgeStyle;

        public final SearchStyle copy(BadgeStyle badgeStyle) {
            return new SearchStyle(badgeStyle);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof SearchStyle) && Intrinsics.areEqual(this.badgeStyle, ((SearchStyle) obj).badgeStyle);
        }

        public int hashCode() {
            BadgeStyle badgeStyle = this.badgeStyle;
            if (badgeStyle == null) {
                return 0;
            }
            return badgeStyle.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("SearchStyle(badgeStyle=");
            sb.append(this.badgeStyle);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final BadgeStyle getBadgeStyle() {
            return this.badgeStyle;
        }

        public SearchStyle() {
            this(null);
        }

        public SearchStyle(BadgeStyle badgeStyle) {
            this.badgeStyle = badgeStyle;
        }
    }

    public static final class SecKillChannelStyle {

        @SerializedName("bg_url")
        public final String bgUrl;

        public final String getBgUrl() {
            return this.bgUrl;
        }

        public SecKillChannelStyle() {
            this(null);
        }

        public SecKillChannelStyle(String str) {
            this.bgUrl = str;
        }
    }

    public static final class ToolListStyle {

        @SerializedName("bg_color")
        public final String bg_color;

        public final ToolListStyle copy(String str) {
            return new ToolListStyle(str);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ToolListStyle) && Intrinsics.areEqual(this.bg_color, ((ToolListStyle) obj).bg_color);
        }

        public int hashCode() {
            String str = this.bg_color;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ToolListStyle(bg_color=");
            sb.append(this.bg_color);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final String getBg_color() {
            return this.bg_color;
        }

        public ToolListStyle() {
            this(null);
        }

        public ToolListStyle(String str) {
            this.bg_color = str;
        }
    }

    public final DailyFloorChannelStyle getCycleActivityStyle() {
        return this.cycleActivityStyle;
    }

    public final DailyFloorChannelStyle getDailyFloorChannelStyle() {
        return this.dailyFloorChannelStyle;
    }

    public final SkinConfigPage getPageStyle() {
        return this.pageStyle;
    }

    public final SearchStyle getSearchStyle() {
        return this.searchStyle;
    }

    public final SecKillChannelStyle getSecKillChannelStyle() {
        return this.secKillChannelStyle;
    }

    public final Map<String, Object> getSubTabStyle() {
        return this.subTabStyle;
    }

    public final ToolListStyle getToolListStyle() {
        return this.toolListStyle;
    }

    public SkinConfigStyle() {
        this(null, null, null, null, null, null, null);
    }

    public SkinConfigStyle(SkinConfigPage skinConfigPage, Map<String, ? extends Object> map, SearchStyle searchStyle, ToolListStyle toolListStyle, SecKillChannelStyle secKillChannelStyle, DailyFloorChannelStyle dailyFloorChannelStyle, DailyFloorChannelStyle dailyFloorChannelStyle2) {
        this.pageStyle = skinConfigPage;
        this.subTabStyle = map;
        this.searchStyle = searchStyle;
        this.toolListStyle = toolListStyle;
        this.secKillChannelStyle = secKillChannelStyle;
        this.dailyFloorChannelStyle = dailyFloorChannelStyle;
        this.cycleActivityStyle = dailyFloorChannelStyle2;
    }
}
