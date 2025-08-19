package com.ss.android.ugc.aweme.emoji.store.model.response;

import X.C1741380vJ7;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXEmojiResponse;
import com.ss.android.ugc.aweme.emoji.clonex.model.CloneXMultiEmojiResponse;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.Resources;
import com.ss.android.ugc.aweme.emoji.emojichoose.model.SpecialResources;
import com.ss.android.ugc.aweme.emoji.model.EmojiResourcesResponse;
import com.ss.android.ugc.aweme.emoji.serialrecommend.SerialRecommendEmojiResponse;
import com.ss.android.ugc.aweme.emoji.store.model.RecommendResources;
import com.ss.android.ugc.aweme.emoji.store.store.search.model.EmojiSearchHotWordResponse;
import com.ss.android.ugc.aweme.emoji.xemoji.model.XEmojiResponse;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import java.util.List;

/* loaded from: classes29.dex */
public final class ResourcesListAggregationResponse extends BaseResponse {

    @SerializedName("banner")
    public StoreBannerResponse bannerData;
    public transient Long convShortId;

    @SerializedName("custom_sticker_page_list")
    public EmojiResourcesResponse customEmojiData;

    @SerializedName("error_scenes")
    public List<String> errorScenes;

    @SerializedName("emoticon_data")
    public C1741380vJ7 gifEmojis;

    @SerializedName("interactive_resources")
    public Resources interActiveResource;

    @SerializedName("log_pb")
    public LogPbBean logPb;

    @SerializedName("avatar_dual_emoji_list")
    public CloneXMultiEmojiResponse multiCloneXSelfEmojiData;

    @SerializedName("recommend_resources")
    public RecommendResources recommendResources;

    @SerializedName("avatar_emoji_list")
    public CloneXEmojiResponse selfCloneXSelfEmojiData;

    @SerializedName("stickers")
    public EmojiResourcesResponse selfData;

    @SerializedName("recommend_series_resources")
    public SerialRecommendEmojiResponse serialRecommendResponse;

    @SerializedName("special_resources")
    public SpecialResources specialResource;

    @SerializedName("store_resources")
    public List<? extends Resources> storeList;

    @SerializedName("hot_keywords")
    public EmojiSearchHotWordResponse storeSearchHotWords;

    @SerializedName("xmoji_list")
    public XEmojiResponse xemojiData;

    public final StoreBannerResponse getBannerData() {
        return this.bannerData;
    }

    public final Long getConvShortId() {
        return this.convShortId;
    }

    public final EmojiResourcesResponse getCustomEmojiData() {
        return this.customEmojiData;
    }

    public final List<String> getErrorScenes() {
        return this.errorScenes;
    }

    public final C1741380vJ7 getGifEmojis() {
        return this.gifEmojis;
    }

    public final Resources getInterActiveResource() {
        return this.interActiveResource;
    }

    public final LogPbBean getLogPb() {
        return this.logPb;
    }

    public final CloneXMultiEmojiResponse getMultiCloneXSelfEmojiData() {
        return this.multiCloneXSelfEmojiData;
    }

    public final RecommendResources getRecommendResources() {
        return this.recommendResources;
    }

    public final CloneXEmojiResponse getSelfCloneXSelfEmojiData() {
        return this.selfCloneXSelfEmojiData;
    }

    public final EmojiResourcesResponse getSelfData() {
        return this.selfData;
    }

    public final SerialRecommendEmojiResponse getSerialRecommendResponse() {
        return this.serialRecommendResponse;
    }

    public final SpecialResources getSpecialResource() {
        return this.specialResource;
    }

    public final List<Resources> getStoreList() {
        return this.storeList;
    }

    public final EmojiSearchHotWordResponse getStoreSearchHotWords() {
        return this.storeSearchHotWords;
    }

    public final XEmojiResponse getXemojiData() {
        return this.xemojiData;
    }

    public final void setBannerData(StoreBannerResponse storeBannerResponse) {
        this.bannerData = storeBannerResponse;
    }

    public final void setConvShortId(Long l) {
        this.convShortId = l;
    }

    public final void setCustomEmojiData(EmojiResourcesResponse emojiResourcesResponse) {
        this.customEmojiData = emojiResourcesResponse;
    }

    public final void setErrorScenes(List<String> list) {
        this.errorScenes = list;
    }

    public final void setGifEmojis(C1741380vJ7 c1741380vJ7) {
        this.gifEmojis = c1741380vJ7;
    }

    public final void setInterActiveResource(Resources resources) {
        this.interActiveResource = resources;
    }

    public final void setLogPb(LogPbBean logPbBean) {
        this.logPb = logPbBean;
    }

    public final void setMultiCloneXSelfEmojiData(CloneXMultiEmojiResponse cloneXMultiEmojiResponse) {
        this.multiCloneXSelfEmojiData = cloneXMultiEmojiResponse;
    }

    public final void setRecommendResources(RecommendResources recommendResources) {
        this.recommendResources = recommendResources;
    }

    public final void setSelfCloneXSelfEmojiData(CloneXEmojiResponse cloneXEmojiResponse) {
        this.selfCloneXSelfEmojiData = cloneXEmojiResponse;
    }

    public final void setSelfData(EmojiResourcesResponse emojiResourcesResponse) {
        this.selfData = emojiResourcesResponse;
    }

    public final void setSerialRecommendResponse(SerialRecommendEmojiResponse serialRecommendEmojiResponse) {
        this.serialRecommendResponse = serialRecommendEmojiResponse;
    }

    public final void setSpecialResource(SpecialResources specialResources) {
        this.specialResource = specialResources;
    }

    public final void setStoreList(List<? extends Resources> list) {
        this.storeList = list;
    }

    public final void setStoreSearchHotWords(EmojiSearchHotWordResponse emojiSearchHotWordResponse) {
        this.storeSearchHotWords = emojiSearchHotWordResponse;
    }

    public final void setXemojiData(XEmojiResponse xEmojiResponse) {
        this.xemojiData = xEmojiResponse;
    }
}
