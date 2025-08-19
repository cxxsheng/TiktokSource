package com.bytedance.locallife.groupon.model;

import X.C0N3J;
import X.C0N3K;
import X.C0N3L;
import X.C371810EbA;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class CustomTabConfigVO {
    public static final C0N3L Companion = new Object() { // from class: X.0N3L
    };

    @SerializedName("enable_fixed")
    public final boolean enableFixedTab;

    @SerializedName("has_scroll_indicator")
    public final boolean hasScrollIndicator;

    @SerializedName("select_tab_item_text_style")
    public final C0N3J selectTabItemTextStyle;

    @SerializedName("tab_container_background")
    public final C0N3K tabContainerBackGround;

    @SerializedName("tab_item_background")
    public final C0N3K tabItemBackground;

    @SerializedName("tab_item_background_radius")
    public final C371810EbA tabItemBackgroundRadius;

    @SerializedName("tab_item_style")
    public final int tabItemStyle;

    @SerializedName("unselect_tab_item_text_style")
    public final C0N3J unselectTabItemTextStyle;

    public final CustomTabConfigVO copy(boolean z, boolean z2, int i, C0N3K c0n3k, C371810EbA c371810EbA, C0N3J c0n3j, C0N3J c0n3j2, C0N3K c0n3k2) {
        return new CustomTabConfigVO(z, z2, i, c0n3k, c371810EbA, c0n3j, c0n3j2, c0n3k2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomTabConfigVO)) {
            return false;
        }
        CustomTabConfigVO customTabConfigVO = (CustomTabConfigVO) obj;
        return this.enableFixedTab == customTabConfigVO.enableFixedTab && this.hasScrollIndicator == customTabConfigVO.hasScrollIndicator && this.tabItemStyle == customTabConfigVO.tabItemStyle && Intrinsics.areEqual(this.tabItemBackground, customTabConfigVO.tabItemBackground) && Intrinsics.areEqual(this.tabItemBackgroundRadius, customTabConfigVO.tabItemBackgroundRadius) && Intrinsics.areEqual(this.selectTabItemTextStyle, customTabConfigVO.selectTabItemTextStyle) && Intrinsics.areEqual(this.unselectTabItemTextStyle, customTabConfigVO.unselectTabItemTextStyle) && Intrinsics.areEqual(this.tabContainerBackGround, customTabConfigVO.tabContainerBackGround);
    }

    public int hashCode() {
        int i = (((((this.enableFixedTab ? 1231 : 1237) * 31) + (this.hasScrollIndicator ? 1231 : 1237)) * 31) + this.tabItemStyle) * 31;
        C0N3K c0n3k = this.tabItemBackground;
        int iHashCode = (i + (c0n3k == null ? 0 : c0n3k.hashCode())) * 31;
        C371810EbA c371810EbA = this.tabItemBackgroundRadius;
        int iHashCode2 = (iHashCode + (c371810EbA == null ? 0 : c371810EbA.hashCode())) * 31;
        C0N3J c0n3j = this.selectTabItemTextStyle;
        int iHashCode3 = (iHashCode2 + (c0n3j == null ? 0 : c0n3j.hashCode())) * 31;
        C0N3J c0n3j2 = this.unselectTabItemTextStyle;
        int iHashCode4 = (iHashCode3 + (c0n3j2 == null ? 0 : c0n3j2.hashCode())) * 31;
        C0N3K c0n3k2 = this.tabContainerBackGround;
        return iHashCode4 + (c0n3k2 != null ? c0n3k2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomTabConfigVO(enableFixedTab=");
        sb.append(this.enableFixedTab);
        sb.append(", hasScrollIndicator=");
        sb.append(this.hasScrollIndicator);
        sb.append(", tabItemStyle=");
        sb.append(this.tabItemStyle);
        sb.append(", tabItemBackground=");
        sb.append(this.tabItemBackground);
        sb.append(", tabItemBackgroundRadius=");
        sb.append(this.tabItemBackgroundRadius);
        sb.append(", selectTabItemTextStyle=");
        sb.append(this.selectTabItemTextStyle);
        sb.append(", unselectTabItemTextStyle=");
        sb.append(this.unselectTabItemTextStyle);
        sb.append(", tabContainerBackGround=");
        sb.append(this.tabContainerBackGround);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableFixedTab() {
        return this.enableFixedTab;
    }

    public final boolean getHasScrollIndicator() {
        return this.hasScrollIndicator;
    }

    public final C0N3J getSelectTabItemTextStyle() {
        return this.selectTabItemTextStyle;
    }

    public final C0N3K getTabContainerBackGround() {
        return this.tabContainerBackGround;
    }

    public final C0N3K getTabItemBackground() {
        return this.tabItemBackground;
    }

    public final C371810EbA getTabItemBackgroundRadius() {
        return this.tabItemBackgroundRadius;
    }

    public final int getTabItemStyle() {
        return this.tabItemStyle;
    }

    public final C0N3J getUnselectTabItemTextStyle() {
        return this.unselectTabItemTextStyle;
    }

    public CustomTabConfigVO() {
        this(true, true, 0, null, new C371810EbA(CollectionsKt__CollectionsKt.arrayListOf(Float.valueOf(12.0f), Float.valueOf(12.0f), Float.valueOf(12.0f), Float.valueOf(12.0f)), null, null, null, null, 30, null), new C0N3J(null, "#161823", "#161823", Float.valueOf(16.0f), null), new C0N3J(null, "#161823E6", "#161823E6", Float.valueOf(15.0f), null), new C0N3K("#FFFFFF", "#1C1D1E"));
    }

    public CustomTabConfigVO(boolean z, boolean z2, int i, C0N3K c0n3k, C371810EbA c371810EbA, C0N3J c0n3j, C0N3J c0n3j2, C0N3K c0n3k2) {
        this.enableFixedTab = z;
        this.hasScrollIndicator = z2;
        this.tabItemStyle = i;
        this.tabItemBackground = c0n3k;
        this.tabItemBackgroundRadius = c371810EbA;
        this.selectTabItemTextStyle = c0n3j;
        this.unselectTabItemTextStyle = c0n3j2;
        this.tabContainerBackGround = c0n3k2;
    }
}
