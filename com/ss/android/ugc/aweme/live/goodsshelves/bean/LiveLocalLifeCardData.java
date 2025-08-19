package com.ss.android.ugc.aweme.live.goodsshelves.bean;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseChannelSale;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseFlashSale;
import com.ss.android.ugc.aweme.live.model.GroupPurchaseMinusSale;
import com.ss.android.ugc.aweme.live.model.Lottery;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class LiveLocalLifeCardData implements Serializable, Cloneable {

    @SerializedName("actual_amount")
    public String actualAmount;

    @SerializedName(Constants.PHONE_BRAND)
    public Brand brand;

    @SerializedName("brand_label")
    public BrandLabel brandLabel;

    @SerializedName("cai_jing_coupon")
    public Map<String, ? extends Object> caiJingInfo;

    @SerializedName("source")
    public String cardTitle;

    @SerializedName("card_type_name")
    public String cardTypeName;

    @SerializedName("channel_sale")
    public GroupPurchaseChannelSale channelSale;

    @SerializedName("consumption_times")
    public int consumptionTimes;

    @SerializedName("discount")
    public String discount;

    @SerializedName("display_control")
    public DisplayControl displayControl;

    @SerializedName("draw_ticket_params")
    public DrawTicketParamsInfo drawTicketParamsInfo;

    @SerializedName("execution_plan")
    public ExecutionPlan executionPlan;

    @SerializedName("flash_sale")
    public GroupPurchaseFlashSale flashSale;

    @SerializedName("groupon_id")
    public String grouponId;

    @SerializedName("image_info")
    public List<LiveLocalLifeImageInfo> imageInfos;

    @SerializedName("image_tag_url")
    public String imageTagUrl;

    @SerializedName("lottery")
    public Lottery lottery;

    @SerializedName("member_info")
    public MemberInfo memberInfo;

    @SerializedName("account_id")
    public Long merchantAccountId;

    @SerializedName("minus_sale")
    public GroupPurchaseMinusSale minusSale;

    @SerializedName("need_refresh")
    public boolean needRefresh;

    @SerializedName("origin_amount")
    public String originAmount;

    @SerializedName("poi")
    public PoiInfo poi;

    @SerializedName("product_bizline")
    public int productBizline;

    @SerializedName("product_type")
    public int productType;

    @SerializedName("right_list")
    public List<String> rightList;

    @SerializedName("sale_point")
    public String salePoint;

    @SerializedName("sold_count")
    public String soldCount;

    @SerializedName("sold_end_time")
    public Long soldEndTime;

    @SerializedName("sold_start_time")
    public Long soldStartTime;

    @SerializedName("stock")
    public Long stock;

    @SerializedName("ticket")
    public List<TicketInfo> tickets;

    public final String getActualAmount() {
        return this.actualAmount;
    }

    public final Brand getBrand() {
        return this.brand;
    }

    public final BrandLabel getBrandLabel() {
        return this.brandLabel;
    }

    public final Map<String, Object> getCaiJingInfo() {
        return this.caiJingInfo;
    }

    public final String getCardTitle() {
        return this.cardTitle;
    }

    public final String getCardTypeName() {
        return this.cardTypeName;
    }

    public final GroupPurchaseChannelSale getChannelSale() {
        return this.channelSale;
    }

    public final int getConsumptionTimes() {
        return this.consumptionTimes;
    }

    public final String getDiscount() {
        return this.discount;
    }

    public final DisplayControl getDisplayControl() {
        return this.displayControl;
    }

    public final DrawTicketParamsInfo getDrawTicketParamsInfo() {
        return this.drawTicketParamsInfo;
    }

    public final ExecutionPlan getExecutionPlan() {
        return this.executionPlan;
    }

    public final GroupPurchaseFlashSale getFlashSale() {
        return this.flashSale;
    }

    public final String getGrouponId() {
        return this.grouponId;
    }

    public final List<LiveLocalLifeImageInfo> getImageInfos() {
        return this.imageInfos;
    }

    public final String getImageTagUrl() {
        return this.imageTagUrl;
    }

    public final Lottery getLottery() {
        return this.lottery;
    }

    public final MemberInfo getMemberInfo() {
        return this.memberInfo;
    }

    public final Long getMerchantAccountId() {
        return this.merchantAccountId;
    }

    public final GroupPurchaseMinusSale getMinusSale() {
        return this.minusSale;
    }

    public final boolean getNeedRefresh() {
        return this.needRefresh;
    }

    public final String getOriginAmount() {
        return this.originAmount;
    }

    public final PoiInfo getPoi() {
        return this.poi;
    }

    public final int getProductBizline() {
        return this.productBizline;
    }

    public final int getProductType() {
        return this.productType;
    }

    public final List<String> getRightList() {
        return this.rightList;
    }

    public final String getSalePoint() {
        return this.salePoint;
    }

    public final String getSoldCount() {
        return this.soldCount;
    }

    public final Long getSoldEndTime() {
        return this.soldEndTime;
    }

    public final Long getSoldStartTime() {
        return this.soldStartTime;
    }

    public final Long getStock() {
        return this.stock;
    }

    public final List<TicketInfo> getTickets() {
        return this.tickets;
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public LiveLocalLifeCardData m936clone() throws CloneNotSupportedException {
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveLocalLifeCardData");
        return (LiveLocalLifeCardData) objClone;
    }

    public final void setActualAmount(String str) {
        this.actualAmount = str;
    }

    public final void setBrand(Brand brand) {
        this.brand = brand;
    }

    public final void setBrandLabel(BrandLabel brandLabel) {
        this.brandLabel = brandLabel;
    }

    public final void setCaiJingInfo(Map<String, ? extends Object> map) {
        this.caiJingInfo = map;
    }

    public final void setCardTitle(String str) {
        this.cardTitle = str;
    }

    public final void setCardTypeName(String str) {
        this.cardTypeName = str;
    }

    public final void setChannelSale(GroupPurchaseChannelSale groupPurchaseChannelSale) {
        this.channelSale = groupPurchaseChannelSale;
    }

    public final void setConsumptionTimes(int i) {
        this.consumptionTimes = i;
    }

    public final void setDiscount(String str) {
        this.discount = str;
    }

    public final void setDisplayControl(DisplayControl displayControl) {
        this.displayControl = displayControl;
    }

    public final void setDrawTicketParamsInfo(DrawTicketParamsInfo drawTicketParamsInfo) {
        this.drawTicketParamsInfo = drawTicketParamsInfo;
    }

    public final void setExecutionPlan(ExecutionPlan executionPlan) {
        this.executionPlan = executionPlan;
    }

    public final void setFlashSale(GroupPurchaseFlashSale groupPurchaseFlashSale) {
        this.flashSale = groupPurchaseFlashSale;
    }

    public final void setGrouponId(String str) {
        this.grouponId = str;
    }

    public final void setImageInfos(List<LiveLocalLifeImageInfo> list) {
        this.imageInfos = list;
    }

    public final void setImageTagUrl(String str) {
        this.imageTagUrl = str;
    }

    public final void setLottery(Lottery lottery) {
        this.lottery = lottery;
    }

    public final void setMemberInfo(MemberInfo memberInfo) {
        this.memberInfo = memberInfo;
    }

    public final void setMerchantAccountId(Long l) {
        this.merchantAccountId = l;
    }

    public final void setMinusSale(GroupPurchaseMinusSale groupPurchaseMinusSale) {
        this.minusSale = groupPurchaseMinusSale;
    }

    public final void setNeedRefresh(boolean z) {
        this.needRefresh = z;
    }

    public final void setOriginAmount(String str) {
        this.originAmount = str;
    }

    public final void setPoi(PoiInfo poiInfo) {
        this.poi = poiInfo;
    }

    public final void setProductBizline(int i) {
        this.productBizline = i;
    }

    public final void setProductType(int i) {
        this.productType = i;
    }

    public final void setRightList(List<String> list) {
        this.rightList = list;
    }

    public final void setSalePoint(String str) {
        this.salePoint = str;
    }

    public final void setSoldCount(String str) {
        this.soldCount = str;
    }

    public final void setSoldEndTime(Long l) {
        this.soldEndTime = l;
    }

    public final void setSoldStartTime(Long l) {
        this.soldStartTime = l;
    }

    public final void setStock(Long l) {
        this.stock = l;
    }

    public final void setTickets(List<TicketInfo> list) {
        this.tickets = list;
    }
}
