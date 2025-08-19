package com.ss.android.ugc.aweme.search.vision;

import X.C1197700hAD;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes20.dex */
public final class ScanPageParams implements Serializable {
    public static final C1197700hAD Companion = new C1197700hAD();

    @SerializedName("enter_from_second")
    public String enterFromSecond;

    @SerializedName("is_search_button")
    public String isSearchButton;

    @SerializedName("middleInfoExtra")
    public String middleInfoExtra;

    @SerializedName("photo_search_previous_page")
    public String photoSearchPreviousPage;

    @SerializedName("search_channel")
    public String searchChannel;

    @SerializedName("search_entrance")
    public String searchEntrance;

    @SerializedName("search_entrance_style")
    public String searchEntranceStyle;

    @SerializedName("search_type")
    public String searchType;

    @SerializedName("shop_id")
    public String shopId;

    public final String getEnterFromSecond() {
        return this.enterFromSecond;
    }

    public final String getMiddleInfoExtra() {
        return this.middleInfoExtra;
    }

    public final String getPhotoSearchPreviousPage() {
        return this.photoSearchPreviousPage;
    }

    public final String getSearchChannel() {
        return this.searchChannel;
    }

    public final String getSearchEntrance() {
        return this.searchEntrance;
    }

    public final String getSearchEntranceStyle() {
        return this.searchEntranceStyle;
    }

    public final String getSearchType() {
        return this.searchType;
    }

    public final String getShopId() {
        return this.shopId;
    }

    public final String isSearchButton() {
        return this.isSearchButton;
    }

    public final void setEnterFromSecond(String str) {
        this.enterFromSecond = str;
    }

    public final void setMiddleInfoExtra(String str) {
        this.middleInfoExtra = str;
    }

    public final void setPhotoSearchPreviousPage(String str) {
        this.photoSearchPreviousPage = str;
    }

    public final void setSearchButton(String str) {
        this.isSearchButton = str;
    }

    public final void setSearchChannel(String str) {
        this.searchChannel = str;
    }

    public final void setSearchEntrance(String str) {
        this.searchEntrance = str;
    }

    public final void setSearchEntranceStyle(String str) {
        this.searchEntranceStyle = str;
    }

    public final void setSearchType(String str) {
        this.searchType = str;
    }

    public final void setShopId(String str) {
        this.shopId = str;
    }
}
