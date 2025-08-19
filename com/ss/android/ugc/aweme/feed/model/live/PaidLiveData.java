package com.ss.android.ugc.aweme.feed.model.live;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes51.dex */
public final class PaidLiveData implements Serializable, Parcelable {
    public static final Parcelable.Creator<PaidLiveData> CREATOR = new C445510HSg(PaidLiveData.class);
    public static final Companion Companion = new Companion();

    @SerializedName("delivery")
    public long delivery;

    @SerializedName("duration")
    public long duration;

    @SerializedName("need_delivery_notice")
    public boolean needDeliveryNotice;

    @SerializedName("pay_ab_type")
    public int paidABType;

    @SerializedName("paid_type")
    public long paidType;

    @SerializedName("ticket_session")
    public TicketData ticketData;

    @SerializedName("view_right")
    public long viewRight;

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.paidType);
        parcel.writeLong(this.viewRight);
        parcel.writeLong(this.duration);
        parcel.writeParcelable(this.ticketData, i);
        parcel.writeLong(this.delivery);
        parcel.writeInt(this.paidABType);
        parcel.writeByte(this.needDeliveryNotice ? (byte) 1 : (byte) 0);
    }

    public final long getDelivery() {
        return this.delivery;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final boolean getNeedDeliveryNotice() {
        return this.needDeliveryNotice;
    }

    public final int getPaidABType() {
        return this.paidABType;
    }

    public final long getPaidType() {
        return this.paidType;
    }

    public final TicketData getTicketData() {
        return this.ticketData;
    }

    public final long getViewRight() {
        return this.viewRight;
    }

    public PaidLiveData() {
        this.needDeliveryNotice = true;
    }

    public final void setDelivery(long j) {
        this.delivery = j;
    }

    public final void setDuration(long j) {
        this.duration = j;
    }

    public final void setNeedDeliveryNotice(boolean z) {
        this.needDeliveryNotice = z;
    }

    public final void setPaidABType(int i) {
        this.paidABType = i;
    }

    public final void setPaidType(long j) {
        this.paidType = j;
    }

    public final void setTicketData(TicketData ticketData) {
        this.ticketData = ticketData;
    }

    public final void setViewRight(long j) {
        this.viewRight = j;
    }

    public PaidLiveData(Parcel parcel) {
        this.needDeliveryNotice = true;
        this.paidType = parcel.readLong();
        this.viewRight = parcel.readLong();
        this.duration = parcel.readLong();
        this.ticketData = (TicketData) parcel.readParcelable(TicketData.class.getClassLoader());
        this.delivery = parcel.readLong();
        this.paidABType = parcel.readInt();
        this.needDeliveryNotice = parcel.readByte() != 0;
    }
}
