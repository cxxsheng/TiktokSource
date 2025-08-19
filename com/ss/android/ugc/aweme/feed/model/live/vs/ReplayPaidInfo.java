package com.ss.android.ugc.aweme.feed.model.live.vs;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.live.TicketData;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class ReplayPaidInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<ReplayPaidInfo> CREATOR = new C445510HSg(ReplayPaidInfo.class);

    @SerializedName("delivery")
    public int delivery;

    @SerializedName("duration")
    public long freeDuration;

    @SerializedName("paid_type")
    public int paidType;

    @SerializedName("ticket_session")
    public TicketData ticketData;

    @SerializedName("view_right")
    public int viewRight;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.paidType);
        parcel.writeInt(this.viewRight);
        parcel.writeLong(this.freeDuration);
        parcel.writeParcelable(this.ticketData, i);
        parcel.writeInt(this.delivery);
    }

    public ReplayPaidInfo() {
    }

    public final int getDelivery() {
        return this.delivery;
    }

    public final long getFreeDuration() {
        return this.freeDuration;
    }

    public final int getPaidType() {
        return this.paidType;
    }

    public final TicketData getTicketData() {
        return this.ticketData;
    }

    public final int getViewRight() {
        return this.viewRight;
    }

    public final boolean hasViewRight() {
        if (this.viewRight == 1) {
            return true;
        }
        return false;
    }

    public final boolean isDelivery() {
        if (this.delivery == 1) {
            return true;
        }
        return false;
    }

    public final boolean isPaidEpisode() {
        if (this.paidType == 1) {
            return true;
        }
        return false;
    }

    public final boolean needDelivery() {
        if (this.viewRight == 1 && this.delivery == 0) {
            return true;
        }
        return false;
    }

    public final void mockDelivery(boolean z) {
        this.delivery = z ? 1 : 0;
    }

    public final void mockViewRight(boolean z) {
        this.viewRight = z ? 1 : 0;
    }

    public final void setDelivery(int i) {
        this.delivery = i;
    }

    public final void setFreeDuration(long j) {
        this.freeDuration = j;
    }

    public final void setPaidType(int i) {
        this.paidType = i;
    }

    public final void setTicketData(TicketData ticketData) {
        this.ticketData = ticketData;
    }

    public final void setViewRight(int i) {
        this.viewRight = i;
    }

    public ReplayPaidInfo(Parcel parcel) {
        this.paidType = parcel.readInt();
        this.viewRight = parcel.readInt();
        this.freeDuration = parcel.readLong();
        this.ticketData = (TicketData) parcel.readParcelable(TicketData.class.getClassLoader());
        this.delivery = parcel.readInt();
    }
}
