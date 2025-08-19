package com.bytedance.android.livesdkapi.depend.model.live.pay;

import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.Gson;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@ProtoMessage("webcast.data.TicketData")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class TicketData extends FlexModelBase<ITicketData> implements ITicketData {

    @SerializedName("ticket_anchor_id")
    public long _ownerId;

    @SerializedName("ticket_anchor_open_id")
    public String _ownerOpenId;

    @SerializedName("cover")
    public IImageModel cover;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("final_price_info")
    public PaidLivePriceInfoV2 finalPriceInfo;

    @SerializedName("paid_conversion_jump_url")
    public String paidConversionJumpUrl;

    @SerializedName("parent_ticket_session_id")
    public long parentTicketSessionId;

    @SerializedName("parent_ticket_session_id_str")
    public String parentTicketSessionIdStr;

    @SerializedName("prepay_cashier_jump_url")
    public String prepayCashierJumpUrl;

    @SerializedName("price")
    public String price;

    @SerializedName("price_info")
    public Map<Long, PaidLivePriceInfoV2> priceMap;

    @SerializedName("release_time")
    public String releaseTime;

    @SerializedName("sell_status")
    public int sellStatus;

    @SerializedName("sku_details")
    public List<TicketSkuDetail> skuDetails;

    @SerializedName("status")
    public int status;

    @SerializedName("subscribe_member_mark")
    public SubscribeMemberMark subscribeMemberMark;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("ticket_category")
    public int ticketCategory;

    @SerializedName("last_duration")
    public int ticketExplanationCardLastDuration;

    @SerializedName("ticket_explanation_card_status")
    public int ticketExplanationCardStatus;

    @SerializedName("ticket_explanation_card_jump_url")
    public String ticketExplanationCardUrl;

    @SerializedName("ticket_session_id")
    public long ticketId;

    @SerializedName("ticket_panel_jump_url")
    public String ticketPanelJumpUrl;

    @SerializedName("ticket_panel_six_jump_url")
    public String ticketPanelJumpUrlV2;

    @SerializedName("ticket_panel_nine_jump_url")
    public String ticketPanelJumpUrlV3;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @JsonAdapter(FlexModelJsonAdapter.class)
    /* loaded from: classes34.dex */
    public static class PaidLivePriceInfoV2 extends FlexModelBase<IPaidLivePriceInfoV2> implements IPaidLivePriceInfoV2 {

        @SerializedName("amount")
        public String amount;

        @SerializedName("currency")
        public String currency;

        @SerializedName("pay_type")
        public List<Integer> payTypeList;

        @SerializedName("pos")
        public long unitPosition;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.IPaidLivePriceInfoV2
        public String getAmount() {
            return this.amount;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.IPaidLivePriceInfoV2
        public String getCurrency() {
            return this.currency;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.IPaidLivePriceInfoV2
        public List<Integer> getPayTypeList() {
            return this.payTypeList;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.IPaidLivePriceInfoV2
        public long getUnitPosition() {
            return this.unitPosition;
        }

        public PaidLivePriceInfoV2() {
            super(IPaidLivePriceInfoV2.class);
        }
    }

    @JsonAdapter(FlexModelJsonAdapter.class)
    public static class TicketSkuDetail extends FlexModelBase<ITicketSkuDetail> implements ITicketSkuDetail {

        @SerializedName("closing_sell_time")
        public long closingSellTime;

        @SerializedName("dou_price_info")
        public PaidLivePriceInfoV2 douPriceInfo;

        @SerializedName("price_info")
        public PaidLivePriceInfoV2 priceInfo;

        @SerializedName("sell_status")
        public int sellStatus;

        @SerializedName("sku_id")
        public long skuId;

        @SerializedName("start_sell_time")
        public long startSellTime;

        @SerializedName("ticket_name")
        public String ticketName;

        @SerializedName("ticket_type")
        public int ticketType;

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public long getClosingSellTime() {
            return this.closingSellTime;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public IPaidLivePriceInfoV2 getDouPriceInfo() {
            return this.douPriceInfo;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public IPaidLivePriceInfoV2 getPriceInfo() {
            return this.priceInfo;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public int getSellStatus() {
            return this.sellStatus;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public long getSkuId() {
            return this.skuId;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public long getStartSellTime() {
            return this.startSellTime;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public String getTicketName() {
            return this.ticketName;
        }

        @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketSkuDetail
        public int getTicketType() {
            return this.ticketType;
        }

        public TicketSkuDetail() {
            super(ITicketSkuDetail.class);
        }
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public IImageModel getCover() {
        return this.cover;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getExtra() {
        return this.extra;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public IPaidLivePriceInfoV2 getFinalPriceInfo() {
        return this.finalPriceInfo;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public long getOwnerId() {
        return this._ownerId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getPaidConversionJumpUrl() {
        return this.paidConversionJumpUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public long getParentTicketSessionId() {
        return this.parentTicketSessionId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getParentTicketSessionIdStr() {
        return this.parentTicketSessionIdStr;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getPrepayCashierJumpUrl() {
        return this.prepayCashierJumpUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getPrice() {
        return this.price;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public Map<Long, PaidLivePriceInfoV2> getPriceMap() {
        return this.priceMap;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getReleaseTime() {
        return this.releaseTime;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public int getSellStatus() {
        return this.sellStatus;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public List<TicketSkuDetail> getSkuDetails() {
        return this.skuDetails;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public int getStatus() {
        return this.status;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public List<String> getTags() {
        return this.tags;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public int getTicketCategory() {
        return this.ticketCategory;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public int getTicketExplanationCardLastDuration() {
        return this.ticketExplanationCardLastDuration;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public int getTicketExplanationCardStatus() {
        return this.ticketExplanationCardStatus;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getTicketExplanationCardUrl() {
        return this.ticketExplanationCardUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public long getTicketId() {
        return this.ticketId;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getTicketPanelJumpUrl() {
        return this.ticketPanelJumpUrl;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getTicketPanelJumpUrlV2() {
        return this.ticketPanelJumpUrlV2;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getTicketPanelJumpUrlV3() {
        return this.ticketPanelJumpUrlV3;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getTitle() {
        return this.title;
    }

    public TicketData() {
        super(ITicketData.class);
    }

    public boolean isExplanationCardShowing() {
        if (this.ticketExplanationCardStatus == 1) {
            return true;
        }
        return false;
    }

    public boolean isInStore() {
        if (this.status == 1) {
            return true;
        }
        return false;
    }

    public boolean isSelling() {
        if (this.sellStatus == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getOwnerIdStr() {
        return UserIdCompat.CC.userId(Long.valueOf(this._ownerId), this._ownerOpenId);
    }

    public boolean isOutOfStore() {
        if (this.status == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData
    public String getTicketCategoryLogStr() {
        int i = this.ticketCategory;
        if (i != 5) {
            if (i != 6) {
                return LiveAudienceAvatarConfig.DEFAULT;
            }
            return "single";
        }
        return "pkg";
    }

    public HashMap<String, Object> getExtraMap() {
        String str = this.extra;
        if (str != null && str.length() > 0) {
            try {
                return (HashMap) new Gson().fromJson(this.extra, new TypeToken<HashMap<String, Object>>() { // from class: X.01l5
                }.getType());
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pay1.tic", "gexma", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public void setOwnerIdStr(String str) {
        this._ownerId = UserIdCompat.CC.toAwemeUserId(str);
        this._ownerOpenId = str;
    }

    public Double getExtraDouble(String str) {
        HashMap<String, Object> extraMap = getExtraMap();
        if (extraMap != null && extraMap.containsKey(str)) {
            try {
                if (extraMap.get(str) instanceof Double) {
                    return (Double) extraMap.get(str);
                }
                return null;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv4.dep.mo.l.pay1.tic", "gexdou1", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }
}
