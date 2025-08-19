package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import java.util.Map;

/* loaded from: classes51.dex */
public final class TicketData implements Serializable, Parcelable {
    public static final Parcelable.Creator<TicketData> CREATOR = new C445510HSg(TicketData.class);

    @SerializedName("ticket_explanation_card_jump_url")
    public String cardJumpUrl;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("ticket_panel_jump_url")
    public String jumpUrl;

    @SerializedName("ticket_anchor_id")
    public Long ownerId;

    @SerializedName("paid_conversion_jump_url")
    public String paidConversionJumpUrl;

    @SerializedName("price")
    public String price;

    @SerializedName("price_info")
    public Map<Long, PaidLivePriceInfoV2> priceMap;

    @SerializedName("release_time")
    public String releaseTime;

    @SerializedName("status")
    public Integer status;

    @SerializedName("tags")
    public List<String> tags;

    @SerializedName("ticket_category")
    public int ticketCategory;

    @SerializedName("ticket_panel_six_jump_url")
    public String ticketPanelJumpUrlV2;

    @SerializedName("ticket_panel_nine_jump_url")
    public String ticketPanelJumpUrlV3;

    @SerializedName("ticket_session_id")
    public long ticketSessionId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.title);
        parcel.writeLong(this.ticketSessionId);
        parcel.writeString(this.price);
        parcel.writeString(this.releaseTime);
        parcel.writeString(this.jumpUrl);
        parcel.writeString(this.ticketPanelJumpUrlV2);
        parcel.writeString(this.ticketPanelJumpUrlV3);
        parcel.writeString(this.cardJumpUrl);
        parcel.writeStringList(this.tags);
        parcel.writeParcelable(this.cover, i);
        parcel.writeMap(this.priceMap);
        if (this.ownerId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.ownerId.longValue());
        }
        if (this.status == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.status.intValue());
        }
        parcel.writeString(this.paidConversionJumpUrl);
        parcel.writeInt(this.ticketCategory);
    }

    public final String getCardJumpUrl() {
        return this.cardJumpUrl;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getJumpUrl() {
        return this.jumpUrl;
    }

    public final Long getOwnerId() {
        return this.ownerId;
    }

    public final String getPaidConversionJumpUrl() {
        return this.paidConversionJumpUrl;
    }

    public final String getPrice() {
        return this.price;
    }

    public final Map<Long, PaidLivePriceInfoV2> getPriceMap() {
        return this.priceMap;
    }

    public final String getReleaseTime() {
        return this.releaseTime;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final int getTicketCategory() {
        return this.ticketCategory;
    }

    public final String getTicketPanelJumpUrlV2() {
        return this.ticketPanelJumpUrlV2;
    }

    public final String getTicketPanelJumpUrlV3() {
        return this.ticketPanelJumpUrlV3;
    }

    public final long getTicketSessionId() {
        return this.ticketSessionId;
    }

    public final String getTitle() {
        return this.title;
    }

    public TicketData() {
        this.ownerId = 0L;
        this.status = 0;
    }

    public final void setCardJumpUrl(String str) {
        this.cardJumpUrl = str;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setJumpUrl(String str) {
        this.jumpUrl = str;
    }

    public final void setOwnerId(Long l) {
        this.ownerId = l;
    }

    public final void setPaidConversionJumpUrl(String str) {
        this.paidConversionJumpUrl = str;
    }

    public final void setPrice(String str) {
        this.price = str;
    }

    public final void setPriceMap(Map<Long, PaidLivePriceInfoV2> map) {
        this.priceMap = map;
    }

    public final void setReleaseTime(String str) {
        this.releaseTime = str;
    }

    public final void setStatus(Integer num) {
        this.status = num;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTicketCategory(int i) {
        this.ticketCategory = i;
    }

    public final void setTicketPanelJumpUrlV2(String str) {
        this.ticketPanelJumpUrlV2 = str;
    }

    public final void setTicketPanelJumpUrlV3(String str) {
        this.ticketPanelJumpUrlV3 = str;
    }

    public final void setTicketSessionId(long j) {
        this.ticketSessionId = j;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public TicketData(Parcel parcel) {
        this.ownerId = 0L;
        this.status = 0;
        this.title = parcel.readString();
        this.ticketSessionId = parcel.readLong();
        this.price = parcel.readString();
        this.releaseTime = parcel.readString();
        this.jumpUrl = parcel.readString();
        this.ticketPanelJumpUrlV2 = parcel.readString();
        this.ticketPanelJumpUrlV3 = parcel.readString();
        this.cardJumpUrl = parcel.readString();
        this.tags = parcel.createStringArrayList();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.priceMap = parcel.readHashMap(TicketData.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.ownerId = null;
        } else {
            this.ownerId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.status = null;
        } else {
            this.status = Integer.valueOf(parcel.readInt());
        }
        this.paidConversionJumpUrl = parcel.readString();
        this.ticketCategory = parcel.readInt();
    }
}
