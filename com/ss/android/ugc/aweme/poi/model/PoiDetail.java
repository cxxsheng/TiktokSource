package com.ss.android.ugc.aweme.poi.model;

import X.AnonymousClass1614;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.bytedance.locallife.model.poi.resp.PoiServerAbmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed;
import com.ss.android.ugc.aweme.poi.model.feed.PoiKeyUserRateInfoStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiServiceEntryStruct;
import com.ss.android.ugc.aweme.poi.model.feed.PoiTextTagRateStruct;
import com.ss.android.ugc.aweme.utils.StringJsonAdapterFactory;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes38.dex */
public class PoiDetail extends BaseFlowFeed implements Serializable {

    @SerializedName("ab_map")
    public PoiServerAbmap abMap;

    @SerializedName("actual_source_type")
    public int actualSourceType;

    @SerializedName("aoi_border")
    public String aoiBorder;

    @SerializedName("around_hot_poi_count")
    public int aroundHotPoiCount;

    @SerializedName("body_in_container_offset")
    public PoiDistanceModel bodyInContainerOffset;

    @SerializedName("detail_bottom_drawer")
    public PoiDetailBottomDrawer bottomDrawer;

    @SerializedName("collect_text_config")
    @JsonAdapter(StringJsonAdapterFactory.class)
    public CollectTextConfig collectTextConfig;

    @SerializedName("share_conversation_list")
    public List<PoiConversationInfo> conversationInfos;

    @SerializedName("coupon_share_setting")
    public PoiDetailCouponShareSetting couponShareSetting;

    @SerializedName("display_style")
    public int displayStyle;

    @SerializedName("dito_data")
    public Object ditoData;
    public long duration;

    @SerializedName("dynamic")
    public List<Object> dynamicList;

    @SerializedName("enable_fling")
    public Boolean enableFling;

    @SerializedName("enable_over_scroll")
    public Boolean enableOverScroll;

    @SerializedName("expand_offset")
    public PoiDistanceModel expandOffset;

    @SerializedName("fast_close_coefficient")
    public Float fastCloseCoefficient;
    public int feedType;

    @SerializedName("footprint_map_schema")
    public String footprintMapSchema;

    @SerializedName("has_mp_spu")
    public boolean hasMpSpu;

    @SerializedName("is_intention_page")
    public int isIntentionPage;

    @SerializedName("is_local")
    public boolean isLocal;

    @SerializedName("lynx_common_data")
    public String lynxCommonData;

    @SerializedName("detail_api_duration")
    public PoiDetailApiDuration mPoiDetailApiDuration;

    @SerializedName("max_unfold_offset")
    public PoiDistanceModel maxUnfoldOffset;

    @SerializedName("must_close_to_half")
    public Boolean mustCloseToHalf;

    @SerializedName("poi_industry_skin_config")
    public HashMap<String, JsonObject> pageSkinStyle;
    public PoiQRDetailStruct poiActivityResponse;

    @SerializedName("poi_aweme_tab")
    public List<PoiAwemeTab> poiAwemeTabs;

    @SerializedName("poi_claimer")
    public PoiClaimer poiClaimer;

    @SerializedName("commodity")
    public PoiCommodity poiCommodity;

    @SerializedName("poi_distance_bury")
    public long poiDistanceBury = -1;

    @SerializedName("poi_ext")
    public PoiExtension poiExtension;

    @SerializedName("highlight_videos")
    public PoiHighLightVideo poiHighLightVideo;

    @SerializedName("key_user_rate_info")
    public PoiKeyUserRateInfoStruct poiKeyUserRateInfoStruct;

    @SerializedName("icon_service_list")
    public List<Object> poiMultiServices;

    @SerializedName("poi_owner")
    public PoiOwner poiOwner;

    @SerializedName("poi_page_info")
    public PoiPageInfo poiPageInfo;

    @SerializedName("poi_report_info")
    public PoiReportInfo poiReportInfo;

    @SerializedName("auto_open_service")
    public PoiServiceEntryStruct poiServiceEntryStruct;

    @SerializedName("poi_info")
    public PoiStruct poiStruct;

    @SerializedName("text_tag_rate_info")
    public PoiTextTagRateStruct poiTextTagRateStruct;

    @SerializedName("product_info")
    public PoiProductInfo productInfo;

    @SerializedName("rate_digg_hint")
    public RateDiggHint rateDiggHint;

    @SerializedName("recommend_item_id")
    public String recommendItemId;

    @SerializedName("scroll_offset_to_unfold")
    public Integer scrollOffsetToUnfold;

    @SerializedName("share_enhance_param")
    public PoiShareEnhanceParam shareEnhanceParam;

    @SerializedName("slow_close_percent")
    public Float slowClosePercent;

    @SerializedName("store_guide_info")
    public PoiStoreGuideInfo storeGuideInfo;

    @SerializedName("icon_service_prompt")
    public String supplierTag;

    @SerializedName("top_offset")
    public PoiDistanceModel topOffset;

    public String getAoiBorder() {
        return this.aoiBorder;
    }

    public PoiDistanceModel getBodyInContainerOffset() {
        return this.bodyInContainerOffset;
    }

    public long getDuration() {
        return this.duration;
    }

    public Boolean getEnableFling() {
        return this.enableFling;
    }

    public Boolean getEnableOverScroll() {
        return this.enableOverScroll;
    }

    public PoiDistanceModel getExpandOffset() {
        return this.expandOffset;
    }

    public Float getFastCloseCoefficient() {
        return this.fastCloseCoefficient;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public int getFeedType() {
        return this.feedType;
    }

    public String getLynxCommonData() {
        return this.lynxCommonData;
    }

    public PoiDistanceModel getMaxUnfoldOffset() {
        return this.maxUnfoldOffset;
    }

    public Boolean getMustCloseToHalf() {
        return this.mustCloseToHalf;
    }

    public HashMap<String, JsonObject> getPageSkinStyle() {
        return this.pageSkinStyle;
    }

    public PoiQRDetailStruct getPoiActivityResponse() {
        return this.poiActivityResponse;
    }

    public PoiPageInfo getPoiPageInfo() {
        return this.poiPageInfo;
    }

    public PoiReportInfo getPoiReportInfo() {
        return this.poiReportInfo;
    }

    public PoiStruct getPoiStruct() {
        return this.poiStruct;
    }

    public RateDiggHint getRateDiggHint() {
        return this.rateDiggHint;
    }

    public Integer getScrollOffsetToUnfold() {
        return this.scrollOffsetToUnfold;
    }

    public Float getSlowClosePercent() {
        return this.slowClosePercent;
    }

    public PoiStoreGuideInfo getStoreGuideInfo() {
        return this.storeGuideInfo;
    }

    public PoiDistanceModel getTopOffset() {
        return this.topOffset;
    }

    public boolean isLocal() {
        return this.isLocal;
    }

    public String getAddress() {
        Address address;
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null && (address = poiStruct.address) != null) {
            return address.simpleAddr;
        }
        return null;
    }

    public String getBackendType() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return null;
        }
        return poiStruct.getBackendTypeCode();
    }

    public String getBookUrl() {
        PoiCommodity poiCommodity = this.poiCommodity;
        if (poiCommodity != null) {
            return poiCommodity.book_url;
        }
        return "";
    }

    public String getCityCode() {
        Address address;
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null && (address = poiStruct.address) != null) {
            return address.cityCode;
        }
        return null;
    }

    public String getCollectCount() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.collectCount;
    }

    public UrlModel getCover() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null) {
            return poiStruct.getCoverMedium();
        }
        return null;
    }

    public String getEnterpriseClaimUrl() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner == null) {
            return "";
        }
        return poiOwner.claimUrl;
    }

    public String getEnterpriseId() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner != null) {
            return poiOwner.id;
        }
        return null;
    }

    public String getEnterpriseSecUid() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner != null) {
            return poiOwner.getUserSecId();
        }
        return null;
    }

    public String getEnterpriseSignature() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner != null) {
            return poiOwner.signature;
        }
        return null;
    }

    public UrlModel getEnterpriseThumb() {
        UrlModel urlModel = new UrlModel();
        urlModel.setUri(this.poiOwner.avatar);
        return urlModel;
    }

    public String getEnterpriseTitle() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner != null) {
            return poiOwner.name;
        }
        return null;
    }

    public String getEnterpriseVerifyReason() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner != null) {
            return poiOwner.enterpriseVerifyReason;
        }
        return null;
    }

    public String getI18nPrice() {
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null) {
            return poiExtension.i18nCost;
        }
        return "";
    }

    public String getLat() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null) {
            return poiStruct.getPoiLatitude();
        }
        return "";
    }

    public String getLng() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null) {
            return poiStruct.getPoiLongitude();
        }
        return "";
    }

    public String getPhone() {
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension == null) {
            return null;
        }
        return poiExtension.telephone;
    }

    public PoiActivityInfo getPoiActivityInfo() {
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null) {
            return poiExtension.poiActivityInfo;
        }
        return null;
    }

    public String getPoiClaimerId() {
        PoiClaimer poiClaimer = this.poiClaimer;
        if (poiClaimer == null) {
            return "";
        }
        return poiClaimer.getClaimerId();
    }

    public String getPoiId() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.getPoiId();
    }

    public String getPoiName() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.getPoiName();
    }

    public String getPoiRank() {
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null) {
            return poiExtension.getRankDesc();
        }
        return null;
    }

    public List<PoiPhoto> getPoiTopPhoto() {
        List<PoiPhoto> list;
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null && (list = poiExtension.photos) != null) {
            return list;
        }
        return null;
    }

    public int getPoiType() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return 1;
        }
        return poiStruct.iconType;
    }

    public String getPopularity() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.popularity;
    }

    public String getSubType() {
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension == null) {
            return "";
        }
        return poiExtension.subType;
    }

    public String getTitle() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null) {
            return poiStruct.getPoiName();
        }
        return "";
    }

    public String getTypeCode() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.typeCode;
    }

    public String getViewCount() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return "";
        }
        return poiStruct.viewCount;
    }

    public boolean hitUIEfficientOpt() {
        PoiServerAbmap poiServerAbmap = this.abMap;
        if (poiServerAbmap == null || 1 != poiServerAbmap.getUiEfficientOpt()) {
            return false;
        }
        return true;
    }

    public boolean isCoiTransactionWeak() {
        int i = this.displayStyle;
        if (i == 1 || i == 2 || i == 3) {
            return true;
        }
        return false;
    }

    public boolean isCollectBubble() {
        PoiShareEnhanceParam poiShareEnhanceParam = this.shareEnhanceParam;
        if (poiShareEnhanceParam == null || poiShareEnhanceParam.getShareEnhanceMethod() != 4) {
            return false;
        }
        return true;
    }

    public boolean isCollected() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct != null && poiStruct.getCollectStatus() == 1) {
            return true;
        }
        return false;
    }

    public boolean isEnterprise() {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner != null && !StringUtils.isEmpty(poiOwner.id)) {
            return true;
        }
        return false;
    }

    public boolean isNoMargin() {
        PoiServerAbmap poiServerAbmap = this.abMap;
        if (poiServerAbmap == null || 1 != poiServerAbmap.getNoMargin()) {
            return false;
        }
        return true;
    }

    public boolean isPoiValid() {
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null && !poiExtension.valid) {
            return false;
        }
        return true;
    }

    public void parseAdRawData() {
        PoiActivityInfo poiActivityInfo;
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null && (poiActivityInfo = poiExtension.poiActivityInfo) != null) {
            poiActivityInfo.parseRawData();
        }
    }

    public boolean canClaim() {
        PoiClaimer poiClaimer = this.poiClaimer;
        if (poiClaimer != null && poiClaimer.getCanClaim() != null) {
            return this.poiClaimer.getCanClaim().booleanValue();
        }
        return false;
    }

    public PoiAddress getPoiAddress() {
        PoiStruct poiStruct = this.poiStruct;
        if (poiStruct == null) {
            return new PoiAddress("");
        }
        return poiStruct.address.toPoiAddress();
    }

    public String getPoiTypeStr() {
        if (this.poiStruct == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.poiStruct.iconType);
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public boolean isPoiOwnerValid() {
        PoiClaimer poiClaimer = this.poiClaimer;
        if (poiClaimer != null && !StringUtils.isEmpty(poiClaimer.getClaimerId())) {
            return true;
        }
        return false;
    }

    public boolean isRecommendShare() {
        List<PoiConversationInfo> list;
        PoiShareEnhanceParam poiShareEnhanceParam = this.shareEnhanceParam;
        if (poiShareEnhanceParam == null || poiShareEnhanceParam.getShareEnhanceMethod() != 3 || (list = this.conversationInfos) == null || list.size() <= 0) {
            return false;
        }
        return true;
    }

    public String getPrice() {
        String strSubstring;
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null) {
            strSubstring = poiExtension.cost;
        } else {
            strSubstring = "";
        }
        if (!StringUtils.isEmpty(strSubstring) && strSubstring.indexOf(".") > 0) {
            strSubstring = strSubstring.substring(0, strSubstring.indexOf("."));
        }
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mo.PoiDetail", "gpri1", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (Integer.parseInt(strSubstring) == 0) {
            return null;
        }
        return strSubstring;
    }

    public int hasTravelTab() {
        List<PoiAwemeTab> list = this.poiAwemeTabs;
        if (list != null) {
            Iterator<PoiAwemeTab> it = list.iterator();
            while (it.hasNext()) {
                if (it.next().getId().longValue() == 104) {
                    return 1;
                }
            }
            return 0;
        }
        return 0;
    }

    public void setBodyInContainerOffset(PoiDistanceModel poiDistanceModel) {
        this.bodyInContainerOffset = poiDistanceModel;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setEnableFling(Boolean bool) {
        this.enableFling = bool;
    }

    public void setEnableOverScroll(Boolean bool) {
        this.enableOverScroll = bool;
    }

    public void setExpandOffset(PoiDistanceModel poiDistanceModel) {
        this.expandOffset = poiDistanceModel;
    }

    public void setFastCloseCoefficient(Float f) {
        this.fastCloseCoefficient = f;
    }

    @Override // com.ss.android.ugc.aweme.newfollow.model.BaseFlowFeed
    public void setFeedType(int i) {
        this.feedType = i;
    }

    public void setMaxUnfoldOffset(PoiDistanceModel poiDistanceModel) {
        this.maxUnfoldOffset = poiDistanceModel;
    }

    public void setMustCloseToHalf(Boolean bool) {
        this.mustCloseToHalf = bool;
    }

    public void setPoiPageInfo(PoiPageInfo poiPageInfo) {
        this.poiPageInfo = poiPageInfo;
    }

    public void setPoiReportInfo(PoiReportInfo poiReportInfo) {
        this.poiReportInfo = poiReportInfo;
    }

    public void setPoiStruct(PoiStruct poiStruct) {
        this.poiStruct = poiStruct;
    }

    public void setRateDiggHint(RateDiggHint rateDiggHint) {
        this.rateDiggHint = rateDiggHint;
    }

    public void setScrollOffsetToUnfold(Integer num) {
        this.scrollOffsetToUnfold = num;
    }

    public void setSlowClosePercent(Float f) {
        this.slowClosePercent = f;
    }

    public void setTopOffset(PoiDistanceModel poiDistanceModel) {
        this.topOffset = poiDistanceModel;
    }

    public void setAwemeRawAds(List<AwemeRawAd> list) {
        PoiActivityInfo poiActivityInfo;
        PoiExtension poiExtension = this.poiExtension;
        if (poiExtension != null && (poiActivityInfo = poiExtension.poiActivityInfo) != null) {
            poiActivityInfo.setAwemeRawAds(list);
        }
    }

    public static PoiDetail mapToPoiDetailFromCommonStruct(AnonymousClass1614 anonymousClass1614) {
        PoiDetail poiDetail = new PoiDetail();
        if (anonymousClass1614 != null) {
            poiDetail.poiStruct = anonymousClass1614.LIZLLL();
            poiDetail.poiExtension = anonymousClass1614.LIZIZ();
            poiDetail.productInfo = anonymousClass1614.LJ();
            poiDetail.poiCommodity = anonymousClass1614.LIZ();
            poiDetail.poiOwner = anonymousClass1614.LIZJ();
        }
        return poiDetail;
    }

    public String getEnterpriseBusinessTime(String[] strArr, String str) {
        PoiOwner poiOwner = this.poiOwner;
        if (poiOwner == null) {
            return "";
        }
        return poiOwner.appendBusinessTime(strArr, str);
    }
}
