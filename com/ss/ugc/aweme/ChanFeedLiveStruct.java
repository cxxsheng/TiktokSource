package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.utils.LiveStringJsonAdapterFactory;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes16.dex */
public final class ChanFeedLiveStruct implements Serializable, Parcelable {
    public static final long serialVersionUID = 0;

    @SerializedName("appointment_id")
    public long appointmentId;

    @SerializedName("cover")
    public UrlModel cover;

    @SerializedName("has_subscribed")
    public boolean hasSubscribed;

    @SerializedName("is_vs")
    public boolean isVs;

    @SerializedName("live_start_time")
    public long liveStartTime;

    @SerializedName("live_status")
    public long liveStatus;

    @SerializedName("paid_right")
    public long paidRight;

    @SerializedName("paid_type")
    public long paidType;

    @SerializedName("parent_ticket_id")
    public long parentTicketId;

    @SerializedName("replay")
    @JsonAdapter(LiveStringJsonAdapterFactory.class)
    public Episode replay;

    @SerializedName("ticket_id")
    public long ticketId;

    @SerializedName("ticket_schema")
    public String ticketSchema;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_id")
    public long userId;
    public static final Parcelable.Creator<ChanFeedLiveStruct> CREATOR = new C445510HSg(ChanFeedLiveStruct.class);
    public static final ProtoAdapter<ChanFeedLiveStruct> ADAPTER = new ProtobufChanFeedLiveStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeLong(this.liveStatus);
        parcel.writeParcelable(this.replay, i);
        parcel.writeString(this.title);
        parcel.writeLong(this.liveStartTime);
        parcel.writeLong(this.appointmentId);
        parcel.writeLong(this.userId);
        parcel.writeParcelable(this.cover, i);
        parcel.writeLong(this.paidType);
        parcel.writeByte(this.hasSubscribed ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.ticketId);
        parcel.writeString(this.ticketSchema);
        parcel.writeLong(this.paidRight);
        parcel.writeByte(this.isVs ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.parentTicketId);
    }

    public ChanFeedLiveStruct() {
    }

    public ChanFeedLiveStruct(Parcel parcel) {
        boolean z;
        this.liveStatus = parcel.readLong();
        this.replay = (Episode) parcel.readParcelable(Episode.class.getClassLoader());
        this.title = parcel.readString();
        this.liveStartTime = parcel.readLong();
        this.appointmentId = parcel.readLong();
        this.userId = parcel.readLong();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.paidType = parcel.readLong();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasSubscribed = z;
        this.ticketId = parcel.readLong();
        this.ticketSchema = parcel.readString();
        this.paidRight = parcel.readLong();
        this.isVs = parcel.readByte() != 0;
        this.parentTicketId = parcel.readLong();
    }
}
