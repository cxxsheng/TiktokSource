package com.bytedance.android.shopping.api.mall.model;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.android.ec.hybrid.list.entity.dto.ECHybridListDTO;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HomePageBffDTO {

    @SerializedName("background")
    public final BackgroundWrapper background;

    @SerializedName("biz_info")
    public BffBizInfo bizInfo;

    @SerializedName("dynamic_params")
    public Map<String, ? extends Object> dynamicParams;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final HomepageExtra extra;

    @SerializedName("feed")
    public final ECHybridListDTO feed;
    public volatile transient ECHybridListVO feedVO;

    @SerializedName("mall_category_tab_area_info")
    public final MallCategoryTabAreaInfo mallCategoryTabAreaInfo;

    @SerializedName("pendant")
    public final PendantWrapper pendantWrapper;

    @SerializedName("popup")
    public final SingleCardData popup;

    @SerializedName("top_bar")
    public final SingleCardData topBar;

    public final HomePageBffDTO copy(ECHybridListDTO eCHybridListDTO, ECHybridListVO eCHybridListVO, SingleCardData singleCardData, SingleCardData singleCardData2, BffBizInfo bffBizInfo, Map<String, ? extends Object> map, BackgroundWrapper backgroundWrapper, MallCategoryTabAreaInfo mallCategoryTabAreaInfo, PendantWrapper pendantWrapper, HomepageExtra homepageExtra) {
        return new HomePageBffDTO(eCHybridListDTO, eCHybridListVO, singleCardData, singleCardData2, bffBizInfo, map, backgroundWrapper, mallCategoryTabAreaInfo, pendantWrapper, homepageExtra);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomePageBffDTO)) {
            return false;
        }
        HomePageBffDTO homePageBffDTO = (HomePageBffDTO) obj;
        return Intrinsics.areEqual(this.feed, homePageBffDTO.feed) && Intrinsics.areEqual(this.feedVO, homePageBffDTO.feedVO) && Intrinsics.areEqual(this.popup, homePageBffDTO.popup) && Intrinsics.areEqual(this.topBar, homePageBffDTO.topBar) && Intrinsics.areEqual(this.bizInfo, homePageBffDTO.bizInfo) && Intrinsics.areEqual(this.dynamicParams, homePageBffDTO.dynamicParams) && Intrinsics.areEqual(this.background, homePageBffDTO.background) && Intrinsics.areEqual(this.mallCategoryTabAreaInfo, homePageBffDTO.mallCategoryTabAreaInfo) && Intrinsics.areEqual(this.pendantWrapper, homePageBffDTO.pendantWrapper) && Intrinsics.areEqual(this.extra, homePageBffDTO.extra);
    }

    public int hashCode() {
        ECHybridListDTO eCHybridListDTO = this.feed;
        int iHashCode = (((eCHybridListDTO == null ? 0 : eCHybridListDTO.hashCode()) * 31) + (this.feedVO == null ? 0 : this.feedVO.hashCode())) * 31;
        SingleCardData singleCardData = this.popup;
        int iHashCode2 = (iHashCode + (singleCardData == null ? 0 : singleCardData.hashCode())) * 31;
        SingleCardData singleCardData2 = this.topBar;
        int iHashCode3 = (iHashCode2 + (singleCardData2 == null ? 0 : singleCardData2.hashCode())) * 31;
        BffBizInfo bffBizInfo = this.bizInfo;
        int iHashCode4 = (iHashCode3 + (bffBizInfo == null ? 0 : bffBizInfo.hashCode())) * 31;
        Map<String, ? extends Object> map = this.dynamicParams;
        int iHashCode5 = (iHashCode4 + (map == null ? 0 : map.hashCode())) * 31;
        BackgroundWrapper backgroundWrapper = this.background;
        int iHashCode6 = (iHashCode5 + (backgroundWrapper == null ? 0 : backgroundWrapper.hashCode())) * 31;
        MallCategoryTabAreaInfo mallCategoryTabAreaInfo = this.mallCategoryTabAreaInfo;
        int iHashCode7 = (iHashCode6 + (mallCategoryTabAreaInfo == null ? 0 : mallCategoryTabAreaInfo.hashCode())) * 31;
        PendantWrapper pendantWrapper = this.pendantWrapper;
        int iHashCode8 = (iHashCode7 + (pendantWrapper == null ? 0 : pendantWrapper.hashCode())) * 31;
        HomepageExtra homepageExtra = this.extra;
        return iHashCode8 + (homepageExtra != null ? homepageExtra.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HomePageBffDTO(feed=");
        sb.append(this.feed);
        sb.append(", feedVO=");
        sb.append(this.feedVO);
        sb.append(", popup=");
        sb.append(this.popup);
        sb.append(", topBar=");
        sb.append(this.topBar);
        sb.append(", bizInfo=");
        sb.append(this.bizInfo);
        sb.append(", dynamicParams=");
        sb.append(this.dynamicParams);
        sb.append(", background=");
        sb.append(this.background);
        sb.append(", mallCategoryTabAreaInfo=");
        sb.append(this.mallCategoryTabAreaInfo);
        sb.append(", pendantWrapper=");
        sb.append(this.pendantWrapper);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BackgroundWrapper getBackground() {
        return this.background;
    }

    public final BffBizInfo getBizInfo() {
        return this.bizInfo;
    }

    public final Map<String, Object> getDynamicParams() {
        return this.dynamicParams;
    }

    public final HomepageExtra getExtra() {
        return this.extra;
    }

    public final ECHybridListDTO getFeed() {
        return this.feed;
    }

    public final ECHybridListVO getFeedVO() {
        return this.feedVO;
    }

    public final MallCategoryTabAreaInfo getMallCategoryTabAreaInfo() {
        return this.mallCategoryTabAreaInfo;
    }

    public final PendantWrapper getPendantWrapper() {
        return this.pendantWrapper;
    }

    public final SingleCardData getPopup() {
        return this.popup;
    }

    public final SingleCardData getTopBar() {
        return this.topBar;
    }

    public HomePageBffDTO() {
        this(null, null, null, null, null, null, null, null, null, null);
    }

    public final void setBizInfo(BffBizInfo bffBizInfo) {
        this.bizInfo = bffBizInfo;
    }

    public final void setDynamicParams(Map<String, ? extends Object> map) {
        this.dynamicParams = map;
    }

    public final void setFeedVO(ECHybridListVO eCHybridListVO) {
        this.feedVO = eCHybridListVO;
    }

    public HomePageBffDTO(ECHybridListDTO eCHybridListDTO, ECHybridListVO eCHybridListVO, SingleCardData singleCardData, SingleCardData singleCardData2, BffBizInfo bffBizInfo, Map<String, ? extends Object> map, BackgroundWrapper backgroundWrapper, MallCategoryTabAreaInfo mallCategoryTabAreaInfo, PendantWrapper pendantWrapper, HomepageExtra homepageExtra) {
        this.feed = eCHybridListDTO;
        this.feedVO = eCHybridListVO;
        this.popup = singleCardData;
        this.topBar = singleCardData2;
        this.bizInfo = bffBizInfo;
        this.dynamicParams = map;
        this.background = backgroundWrapper;
        this.mallCategoryTabAreaInfo = mallCategoryTabAreaInfo;
        this.pendantWrapper = pendantWrapper;
        this.extra = homepageExtra;
    }
}
