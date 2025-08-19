package com.bytedance.android.shopping.store.mall.follows;

import com.bytedance.android.ec.model.api.CommerceBaseResponse;
import com.bytedance.android.shopping.store.moments.dto.HybridListDTO;
import com.bytedance.android.shopping.store.moments.dto.ItemDTO;
import com.bytedance.android.shopping.store.moments.dto.SectionDTO;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* loaded from: classes7.dex */
public final class FollowStoreResponse extends CommerceBaseResponse {

    @SerializedName("biz_config")
    public Map<String, ? extends Object> bizConfig;

    @SerializedName("cursor")
    public long cursor;

    @SerializedName("has_more")
    public boolean hasMore;

    @SerializedName("hybrid_list")
    public HybridListDTO hybridList;
    public boolean initFetch;
    public boolean isCache;
    public boolean isFeCache;
    public boolean isFirstFrame;

    @SerializedName("log_extra")
    public Map<String, String> logExtra;

    @SerializedName("no_follow_feed_toast")
    public String noFollowFeedToast;

    @SerializedName("pass_through_params")
    public Map<String, String> passThroughParams;
    public boolean requestAfterCache;

    public final Map<String, Object> getBizConfig() {
        return this.bizConfig;
    }

    public final long getCursor() {
        return this.cursor;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final HybridListDTO getHybridList() {
        return this.hybridList;
    }

    public final boolean getInitFetch() {
        return this.initFetch;
    }

    public final Map<String, String> getLogExtra() {
        return this.logExtra;
    }

    public final String getNoFollowFeedToast() {
        return this.noFollowFeedToast;
    }

    public final Map<String, String> getPassThroughParams() {
        return this.passThroughParams;
    }

    public final boolean getRequestAfterCache() {
        return this.requestAfterCache;
    }

    public final boolean isCache() {
        return this.isCache;
    }

    public final boolean isFeCache() {
        return this.isFeCache;
    }

    public final boolean isFirstFrame() {
        return this.isFirstFrame;
    }

    public final boolean isListEmpty() {
        List<SectionDTO> sections;
        SectionDTO sectionDTO;
        ArrayList<ItemDTO> items;
        HybridListDTO hybridListDTO = this.hybridList;
        if (hybridListDTO != null && (sections = hybridListDTO.getSections()) != null && (!sections.isEmpty()) && (sectionDTO = sections.get(0)) != null && (items = sectionDTO.getItems()) != null && !items.isEmpty()) {
            return false;
        }
        return true;
    }

    public final void setBizConfig(Map<String, ? extends Object> map) {
        this.bizConfig = map;
    }

    public final void setCache(boolean z) {
        this.isCache = z;
    }

    public final void setCursor(long j) {
        this.cursor = j;
    }

    public final void setFeCache(boolean z) {
        this.isFeCache = z;
    }

    public final void setFirstFrame(boolean z) {
        this.isFirstFrame = z;
    }

    public final void setHasMore(boolean z) {
        this.hasMore = z;
    }

    public final void setHybridList(HybridListDTO hybridListDTO) {
        this.hybridList = hybridListDTO;
    }

    public final void setInitFetch(boolean z) {
        this.initFetch = z;
    }

    public final void setLogExtra(Map<String, String> map) {
        this.logExtra = map;
    }

    public final void setNoFollowFeedToast(String str) {
        this.noFollowFeedToast = str;
    }

    public final void setPassThroughParams(Map<String, String> map) {
        this.passThroughParams = map;
    }

    public final void setRequestAfterCache(boolean z) {
        this.requestAfterCache = z;
    }
}
