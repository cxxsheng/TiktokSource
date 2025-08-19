package com.bytedance.android.shopping.api.mall.model;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class MallCategoryTab {

    @SerializedName("animation")
    public final MallCategoryTabAnimation animation;

    @SerializedName("btm_code")
    public final String btmCode;

    @SerializedName("component_id")
    public final String componentId;

    @SerializedName("customized_mall_bg_skin")
    public final CustomizedMallBgSkin customizedMallBgSkin;

    @SerializedName("docked_id")
    public final String dockedId;

    @SerializedName("bubble")
    public final MallCategoryTabBubble guide;

    @SerializedName("guide_icon")
    public final MallCategoryTabGuideIcon guideIcon;

    @SerializedName("icon_conf")
    public final TabIcon iconConf;
    public boolean isCacheData;

    @SerializedName("link")
    public final String link;

    @SerializedName("module_id")
    public final String moduleId;

    @SerializedName("name")
    public final String name;

    @SerializedName("native_container_type")
    public final Integer nativeContainerType;

    @SerializedName("page_disable_refresh")
    public final Boolean pageDisableRefresh;

    @SerializedName("support_resource")
    public final List<Integer> supportResource;

    @SerializedName("tab_container_type")
    public final Integer tabContainerType;

    @SerializedName("tab_id")
    public final String tabId;

    @SerializedName("tab_type")
    public final Integer tabType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title;

    public final MallCategoryTab copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, TabIcon tabIcon, MallCategoryTabAnimation mallCategoryTabAnimation, Integer num3, CustomizedMallBgSkin customizedMallBgSkin, String str8, Boolean bool, List<Integer> list, MallCategoryTabGuideIcon mallCategoryTabGuideIcon, MallCategoryTabBubble mallCategoryTabBubble, boolean z) {
        return new MallCategoryTab(str, str2, str3, str4, str5, str6, str7, num, num2, tabIcon, mallCategoryTabAnimation, num3, customizedMallBgSkin, str8, bool, list, mallCategoryTabGuideIcon, mallCategoryTabBubble, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MallCategoryTab)) {
            return false;
        }
        MallCategoryTab mallCategoryTab = (MallCategoryTab) obj;
        return Intrinsics.areEqual(this.moduleId, mallCategoryTab.moduleId) && Intrinsics.areEqual(this.componentId, mallCategoryTab.componentId) && Intrinsics.areEqual(this.tabId, mallCategoryTab.tabId) && Intrinsics.areEqual(this.dockedId, mallCategoryTab.dockedId) && Intrinsics.areEqual(this.name, mallCategoryTab.name) && Intrinsics.areEqual(this.title, mallCategoryTab.title) && Intrinsics.areEqual(this.link, mallCategoryTab.link) && Intrinsics.areEqual(this.tabType, mallCategoryTab.tabType) && Intrinsics.areEqual(this.nativeContainerType, mallCategoryTab.nativeContainerType) && Intrinsics.areEqual(this.iconConf, mallCategoryTab.iconConf) && Intrinsics.areEqual(this.animation, mallCategoryTab.animation) && Intrinsics.areEqual(this.tabContainerType, mallCategoryTab.tabContainerType) && Intrinsics.areEqual(this.customizedMallBgSkin, mallCategoryTab.customizedMallBgSkin) && Intrinsics.areEqual(this.btmCode, mallCategoryTab.btmCode) && Intrinsics.areEqual(this.pageDisableRefresh, mallCategoryTab.pageDisableRefresh) && Intrinsics.areEqual(this.supportResource, mallCategoryTab.supportResource) && Intrinsics.areEqual(this.guideIcon, mallCategoryTab.guideIcon) && Intrinsics.areEqual(this.guide, mallCategoryTab.guide) && this.isCacheData == mallCategoryTab.isCacheData;
    }

    public int hashCode() {
        String str = this.moduleId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.componentId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tabId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dockedId;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.name;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.title;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.link;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.tabType;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.nativeContainerType;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        TabIcon tabIcon = this.iconConf;
        int iHashCode10 = (iHashCode9 + (tabIcon == null ? 0 : tabIcon.hashCode())) * 31;
        MallCategoryTabAnimation mallCategoryTabAnimation = this.animation;
        int iHashCode11 = (iHashCode10 + (mallCategoryTabAnimation == null ? 0 : mallCategoryTabAnimation.hashCode())) * 31;
        Integer num3 = this.tabContainerType;
        int iHashCode12 = (iHashCode11 + (num3 == null ? 0 : num3.hashCode())) * 31;
        CustomizedMallBgSkin customizedMallBgSkin = this.customizedMallBgSkin;
        int iHashCode13 = (iHashCode12 + (customizedMallBgSkin == null ? 0 : customizedMallBgSkin.hashCode())) * 31;
        String str8 = this.btmCode;
        int iHashCode14 = (iHashCode13 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool = this.pageDisableRefresh;
        int iHashCode15 = (iHashCode14 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Integer> list = this.supportResource;
        int iHashCode16 = (iHashCode15 + (list == null ? 0 : list.hashCode())) * 31;
        MallCategoryTabGuideIcon mallCategoryTabGuideIcon = this.guideIcon;
        int iHashCode17 = (iHashCode16 + (mallCategoryTabGuideIcon == null ? 0 : mallCategoryTabGuideIcon.hashCode())) * 31;
        MallCategoryTabBubble mallCategoryTabBubble = this.guide;
        return ((iHashCode17 + (mallCategoryTabBubble != null ? mallCategoryTabBubble.hashCode() : 0)) * 31) + (this.isCacheData ? 1231 : 1237);
    }

    public String toString() {
        return "MallCategoryTab(moduleId=" + this.moduleId + ", componentId=" + this.componentId + ", tabId=" + this.tabId + ", dockedId=" + this.dockedId + ", name=" + this.name + ", title=" + this.title + ", link=" + this.link + ", tabType=" + this.tabType + ", nativeContainerType=" + this.nativeContainerType + ", iconConf=" + this.iconConf + ", animation=" + this.animation + ", tabContainerType=" + this.tabContainerType + ", customizedMallBgSkin=" + this.customizedMallBgSkin + ", btmCode=" + this.btmCode + ", pageDisableRefresh=" + this.pageDisableRefresh + ", supportResource=" + this.supportResource + ", guideIcon=" + this.guideIcon + ", guide=" + this.guide + ", isCacheData=" + this.isCacheData + ')';
    }

    public final MallCategoryTabAnimation getAnimation() {
        return this.animation;
    }

    public final String getBtmCode() {
        return this.btmCode;
    }

    public final String getComponentId() {
        return this.componentId;
    }

    public final CustomizedMallBgSkin getCustomizedMallBgSkin() {
        return this.customizedMallBgSkin;
    }

    public final String getDockedId() {
        return this.dockedId;
    }

    public final MallCategoryTabBubble getGuide() {
        return this.guide;
    }

    public final MallCategoryTabGuideIcon getGuideIcon() {
        return this.guideIcon;
    }

    public final TabIcon getIconConf() {
        return this.iconConf;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getModuleId() {
        return this.moduleId;
    }

    public final String getName() {
        return this.name;
    }

    public final Integer getNativeContainerType() {
        return this.nativeContainerType;
    }

    public final Boolean getPageDisableRefresh() {
        return this.pageDisableRefresh;
    }

    public final List<Integer> getSupportResource() {
        return this.supportResource;
    }

    public final Integer getTabContainerType() {
        return this.tabContainerType;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final Integer getTabType() {
        return this.tabType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isCacheData() {
        return this.isCacheData;
    }

    public MallCategoryTab() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false);
    }

    public final void setCacheData(boolean z) {
        this.isCacheData = z;
    }

    public MallCategoryTab(String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, Integer num2, TabIcon tabIcon, MallCategoryTabAnimation mallCategoryTabAnimation, Integer num3, CustomizedMallBgSkin customizedMallBgSkin, String str8, Boolean bool, List<Integer> list, MallCategoryTabGuideIcon mallCategoryTabGuideIcon, MallCategoryTabBubble mallCategoryTabBubble, boolean z) {
        this.moduleId = str;
        this.componentId = str2;
        this.tabId = str3;
        this.dockedId = str4;
        this.name = str5;
        this.title = str6;
        this.link = str7;
        this.tabType = num;
        this.nativeContainerType = num2;
        this.iconConf = tabIcon;
        this.animation = mallCategoryTabAnimation;
        this.tabContainerType = num3;
        this.customizedMallBgSkin = customizedMallBgSkin;
        this.btmCode = str8;
        this.pageDisableRefresh = bool;
        this.supportResource = list;
        this.guideIcon = mallCategoryTabGuideIcon;
        this.guide = mallCategoryTabBubble;
        this.isCacheData = z;
    }
}
