package com.ss.android.ugc.aweme.publishcheck.publicationexamine;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PublicationExamineConfig extends BaseResponse {

    @SerializedName("allow_shopping")
    public boolean allowShopping;

    @SerializedName("allow_star_atlas")
    public boolean allowStarAtlas;

    @SerializedName("remain_count")
    public int remainCount;

    @SerializedName("show_type")
    public int showType;

    @SerializedName("item_type")
    public int itemType = -1;

    @SerializedName("item_info")
    public String itemInfo = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("subtitle")
    public String subtitle = "";

    @SerializedName("guide_text")
    public String guideText = "";

    @SerializedName("count_over_text")
    public String countOverText = "";

    @SerializedName("network_err_msg")
    public String networkErrMsg = "";

    @SerializedName("private_not_allow_text")
    public String privateNotAllowText = "";

    @SerializedName("shopping_not_allow_text")
    public String shoppingNotAllowText = "";

    @SerializedName("star_atlas_not_allow_text")
    public String starAtlasNotAllowText = "";

    @SerializedName("not_allow_text")
    public String notAllowText = "";

    public final boolean getAllowShopping() {
        return this.allowShopping;
    }

    public final boolean getAllowStarAtlas() {
        return this.allowStarAtlas;
    }

    public final String getCountOverText() {
        return this.countOverText;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public final String getItemInfo() {
        return this.itemInfo;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getNetworkErrMsg() {
        return this.networkErrMsg;
    }

    public final String getNotAllowText() {
        return this.notAllowText;
    }

    public final String getPrivateNotAllowText() {
        return this.privateNotAllowText;
    }

    public final int getRemainCount() {
        return this.remainCount;
    }

    public final String getShoppingNotAllowText() {
        return this.shoppingNotAllowText;
    }

    public final int getShowType() {
        return this.showType;
    }

    public final String getStarAtlasNotAllowText() {
        return this.starAtlasNotAllowText;
    }

    public final String getSubtitle() {
        return this.subtitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setAllowShopping(boolean z) {
        this.allowShopping = z;
    }

    public final void setAllowStarAtlas(boolean z) {
        this.allowStarAtlas = z;
    }

    public final void setItemType(int i) {
        this.itemType = i;
    }

    public final void setRemainCount(int i) {
        this.remainCount = i;
    }

    public final void setShowType(int i) {
        this.showType = i;
    }

    public final void setCountOverText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.countOverText = str;
    }

    public final void setGuideText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.guideText = str;
    }

    public final void setItemInfo(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.itemInfo = str;
    }

    public final void setNetworkErrMsg(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.networkErrMsg = str;
    }

    public final void setNotAllowText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.notAllowText = str;
    }

    public final void setPrivateNotAllowText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.privateNotAllowText = str;
    }

    public final void setShoppingNotAllowText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shoppingNotAllowText = str;
    }

    public final void setStarAtlasNotAllowText(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.starAtlasNotAllowText = str;
    }

    public final void setSubtitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.subtitle = str;
    }

    public final void setTitle(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.title = str;
    }
}
