package com.bytedance.android.livesdk.livecommerce.network.response;

import X.C2345571Gky;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class PromotionCategory implements Serializable {
    public static final C2345571Gky Companion = new C2345571Gky();
    public transient boolean a;

    @SerializedName("disable_append")
    public boolean disableAppend;

    @SerializedName("enhance_type")
    public int enhanceType;

    @SerializedName("image")
    public PromotionCategoryImage image;
    public boolean needReload;

    @SerializedName("promotion_ids")
    public List<String> promotionIds;
    public boolean selected;
    public int viewType;

    @SerializedName("id")
    public String id = "";

    @SerializedName("name")
    public String name = "";

    @SerializedName("type")
    public String categoryType = "";

    @SerializedName("unique_index")
    public String uniqueIndex = "";
    public boolean hasPromotions = true;
    public int tabRow = -1;
    public int nativeIndex = -1;

    public final String getCategoryType() {
        return this.categoryType;
    }

    public final boolean getDisableAppend() {
        return this.disableAppend;
    }

    public final int getEnhanceType() {
        return this.enhanceType;
    }

    public final boolean getHasPromotions() {
        return this.hasPromotions;
    }

    public final String getId() {
        return this.id;
    }

    public final PromotionCategoryImage getImage() {
        return this.image;
    }

    public final String getName() {
        return this.name;
    }

    public final int getNativeIndex() {
        return this.nativeIndex;
    }

    public final boolean getNeedReload() {
        return this.needReload;
    }

    public final List<String> getPromotionIds() {
        return this.promotionIds;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final int getTabRow() {
        return this.tabRow;
    }

    public int getType() {
        return this.viewType;
    }

    public final String getUniqueIndex() {
        return this.uniqueIndex;
    }

    public final int getViewType() {
        return this.viewType;
    }

    public final boolean isResorted() {
        return this.a;
    }

    public final String getTypeString() {
        int i = this.viewType;
        if (i != 0) {
            if (i != 1) {
                return "";
            }
            return "more";
        }
        return "normal_tab";
    }

    public final boolean isAllTab() {
        if (!Intrinsics.areEqual(this.id, "0") && !Intrinsics.areEqual(this.uniqueIndex, "")) {
            return false;
        }
        return true;
    }

    public final void setDisableAppend(boolean z) {
        this.disableAppend = z;
    }

    public final void setEnhanceType(int i) {
        this.enhanceType = i;
    }

    public final void setHasPromotions(boolean z) {
        this.hasPromotions = z;
    }

    public final void setImage(PromotionCategoryImage promotionCategoryImage) {
        this.image = promotionCategoryImage;
    }

    public final void setNativeIndex(int i) {
        this.nativeIndex = i;
    }

    public final void setNeedReload(boolean z) {
        this.needReload = z;
    }

    public final void setPromotionIds(List<String> list) {
        this.promotionIds = list;
    }

    public final void setResorted(boolean z) {
        this.a = z;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setTabRow(int i) {
        this.tabRow = i;
    }

    public final void setViewType(int i) {
        this.viewType = i;
    }

    public final void setCategoryType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.categoryType = str;
    }

    public final void setId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.id = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setUniqueIndex(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.uniqueIndex = str;
    }
}
