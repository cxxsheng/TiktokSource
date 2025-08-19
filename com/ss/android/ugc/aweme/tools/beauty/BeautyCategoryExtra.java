package com.ss.android.ugc.aweme.tools.beauty;

import com.bytedance.common.profilesdk.ProfileManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class BeautyCategoryExtra {

    @SerializedName("ab_group")
    public final String abGroup;

    @SerializedName("category_default")
    public boolean beautyModeDefault;

    @SerializedName("categoryid")
    public String categoryId;

    /* renamed from: default, reason: not valid java name */
    @SerializedName("default")
    public final boolean f73default;

    @SerializedName("exclusive")
    public final boolean exclusive;

    @SerializedName("gender")
    public final String panelType;

    @SerializedName("parentid")
    public String parentId;

    @SerializedName("Primary_panel_icon")
    public String primaryPanelIcon;

    @SerializedName("primary_panel_icon_list")
    public List<String> primaryPanelIconList;

    @SerializedName("Primary_panel_name")
    public String primaryPanelName;

    @SerializedName("region_1")
    public final boolean regionD;

    @SerializedName("showSwitch")
    public boolean showSwitch;

    @SerializedName("showTips")
    public boolean showTips;

    private Object[] getObjects() {
        return new Object[]{this.abGroup, Boolean.valueOf(this.regionD), Boolean.valueOf(this.f73default), this.panelType, Boolean.valueOf(this.exclusive), Boolean.valueOf(this.showTips), Boolean.valueOf(this.showSwitch), this.categoryId, this.parentId, this.primaryPanelIcon, this.primaryPanelIconList, this.primaryPanelName, Boolean.valueOf(this.beautyModeDefault)};
    }

    public final BeautyCategoryExtra copy(String abGroup, boolean z, boolean z2, String panelType, boolean z3, boolean z4, boolean z5, String categoryId, String parentId, String primaryPanelIcon, List<String> primaryPanelIconList, String primaryPanelName, boolean z6) {
        Intrinsics.checkNotNullParameter(abGroup, "abGroup");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(primaryPanelIcon, "primaryPanelIcon");
        Intrinsics.checkNotNullParameter(primaryPanelIconList, "primaryPanelIconList");
        Intrinsics.checkNotNullParameter(primaryPanelName, "primaryPanelName");
        return new BeautyCategoryExtra(abGroup, z, z2, panelType, z3, z4, z5, categoryId, parentId, primaryPanelIcon, primaryPanelIconList, primaryPanelName, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof BeautyCategoryExtra) {
            return CheckNpe.checkEqual(((BeautyCategoryExtra) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("BeautyCategoryExtra:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final String getAbGroup() {
        return this.abGroup;
    }

    public final boolean getBeautyModeDefault() {
        return this.beautyModeDefault;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final boolean getDefault() {
        return this.f73default;
    }

    public final boolean getExclusive() {
        return this.exclusive;
    }

    public final String getPanelType() {
        return this.panelType;
    }

    public final String getParentId() {
        return this.parentId;
    }

    public final String getPrimaryPanelIcon() {
        return this.primaryPanelIcon;
    }

    public final List<String> getPrimaryPanelIconList() {
        return this.primaryPanelIconList;
    }

    public final String getPrimaryPanelName() {
        return this.primaryPanelName;
    }

    public final boolean getRegionD() {
        return this.regionD;
    }

    public final boolean getShowSwitch() {
        return this.showSwitch;
    }

    public final boolean getShowTips() {
        return this.showTips;
    }

    public BeautyCategoryExtra() {
        this(ProfileManager.VERSION, false, false, BeautyCategoryGender.MALE.getFlag(), false, false, false, "", "", "", new ArrayList(), "", false);
    }

    public final void setBeautyModeDefault(boolean z) {
        this.beautyModeDefault = z;
    }

    public final void setShowSwitch(boolean z) {
        this.showSwitch = z;
    }

    public final void setShowTips(boolean z) {
        this.showTips = z;
    }

    public final void setCategoryId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryId = str;
    }

    public final void setParentId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.parentId = str;
    }

    public final void setPrimaryPanelIcon(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryPanelIcon = str;
    }

    public final void setPrimaryPanelIconList(List<String> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.primaryPanelIconList = list;
    }

    public final void setPrimaryPanelName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.primaryPanelName = str;
    }

    public BeautyCategoryExtra(String abGroup, boolean z, boolean z2, String panelType, boolean z3, boolean z4, boolean z5, String categoryId, String parentId, String primaryPanelIcon, List<String> primaryPanelIconList, String primaryPanelName, boolean z6) {
        Intrinsics.checkNotNullParameter(abGroup, "abGroup");
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(parentId, "parentId");
        Intrinsics.checkNotNullParameter(primaryPanelIcon, "primaryPanelIcon");
        Intrinsics.checkNotNullParameter(primaryPanelIconList, "primaryPanelIconList");
        Intrinsics.checkNotNullParameter(primaryPanelName, "primaryPanelName");
        this.abGroup = abGroup;
        this.regionD = z;
        this.f73default = z2;
        this.panelType = panelType;
        this.exclusive = z3;
        this.showTips = z4;
        this.showSwitch = z5;
        this.categoryId = categoryId;
        this.parentId = parentId;
        this.primaryPanelIcon = primaryPanelIcon;
        this.primaryPanelIconList = primaryPanelIconList;
        this.primaryPanelName = primaryPanelName;
        this.beautyModeDefault = z6;
    }
}
