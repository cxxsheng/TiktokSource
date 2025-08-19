package com.bytedance.android.livesdk.livecommerce.promotionlist.model;

import X.C0OIQ;
import X.C0OJ8;
import X.C0OJB;
import X.C2345101GkD;
import X.C2345201GkN;
import com.bytedance.android.ec.model.response.ECBlockTagsDTO;
import com.bytedance.android.ec.model.response.ECRitTag;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEnhancedSearchEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionEntry;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionHeaderLayoutControl;
import com.bytedance.android.livesdk.livecommerce.network.response.ECPromotionSingleEntry;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class LivePromotionPageHeaderData implements Serializable {

    @SerializedName("anchor_tags")
    public final Map<String, List<ECRitTag>> anchorTags;

    @SerializedName("author_reputation")
    public final C0OIQ authorReputation;

    @SerializedName("author_shop_info")
    public final C0OJ8 authorShopInfo;

    @SerializedName("background_color")
    public String backgroundColor;

    @SerializedName("block_tags")
    public final Map<String, ECBlockTagsDTO> blockTags;

    @SerializedName("callback")
    public final String callback;

    @SerializedName("enhanced_search_entry")
    public final ECPromotionEnhancedSearchEntry enhanceSearchEntry;

    @SerializedName("enter_merge_shop")
    public final int enterMergeShop;

    @SerializedName("entries")
    public final List<ECPromotionEntry> entries;

    @SerializedName("layout_control")
    public final ECPromotionHeaderLayoutControl layoutControl;

    @SerializedName("list_banner")
    public C2345101GkD listBanner;

    @SerializedName("promotion_background")
    public final C2345201GkN promotionBackground;

    @SerializedName("search_schema")
    public final String searchSchema;

    @SerializedName("single_entry")
    public final ECPromotionSingleEntry singleEntry;

    @SerializedName("author_shop_window_info")
    public final C0OJB storeEntranceInfo;

    public final Map<String, List<ECRitTag>> getAnchorTags() {
        return this.anchorTags;
    }

    public final C0OIQ getAuthorReputation() {
        return this.authorReputation;
    }

    public final C0OJ8 getAuthorShopInfo() {
        return this.authorShopInfo;
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final Map<String, ECBlockTagsDTO> getBlockTags() {
        return this.blockTags;
    }

    public final String getCallback() {
        return this.callback;
    }

    public final ECPromotionEnhancedSearchEntry getEnhanceSearchEntry() {
        return this.enhanceSearchEntry;
    }

    public final int getEnterMergeShop() {
        return this.enterMergeShop;
    }

    public final List<ECPromotionEntry> getEntries() {
        return this.entries;
    }

    public final ECPromotionHeaderLayoutControl getLayoutControl() {
        return this.layoutControl;
    }

    public final C2345101GkD getListBanner() {
        return this.listBanner;
    }

    public final C2345201GkN getPromotionBackground() {
        return this.promotionBackground;
    }

    public final String getSearchSchema() {
        return this.searchSchema;
    }

    public final ECPromotionSingleEntry getSingleEntry() {
        return this.singleEntry;
    }

    public final C0OJB getStoreEntranceInfo() {
        return this.storeEntranceInfo;
    }

    public final void setBackgroundColor(String str) {
        this.backgroundColor = str;
    }

    public final void setListBanner(C2345101GkD c2345101GkD) {
        this.listBanner = c2345101GkD;
    }
}
