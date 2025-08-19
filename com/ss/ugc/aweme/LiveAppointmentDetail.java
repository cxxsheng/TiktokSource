package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LiveAppointmentDetail extends Message<LiveAppointmentDetail, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("appointment_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public long appointmentId;

    @SerializedName("last_start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public long lastStartTime;

    @SerializedName("live_start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public long liveStartTime;

    @SerializedName("status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long status;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public long type;
    public static final Parcelable.Creator<LiveAppointmentDetail> CREATOR = new C445510HSg(LiveAppointmentDetail.class);
    public static final ProtoAdapter<LiveAppointmentDetail> ADAPTER = new ProtoAdapter_LiveAppointmentDetail();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.liveStartTime);
        parcel.writeLong(this.appointmentId);
        parcel.writeLong(this.type);
        parcel.writeLong(this.status);
        parcel.writeLong(this.lastStartTime);
    }

    public static final class ProtoAdapter_LiveAppointmentDetail extends ProtoAdapter<LiveAppointmentDetail> {
        public ProtoAdapter_LiveAppointmentDetail() {
            super(FieldEncoding.LENGTH_DELIMITED, LiveAppointmentDetail.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LiveAppointmentDetail decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.last_start_time(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.status(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.type(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.appointment_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.live_start_time(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LiveAppointmentDetail liveAppointmentDetail) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(liveAppointmentDetail.liveStartTime)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(liveAppointmentDetail.appointmentId)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(liveAppointmentDetail.type)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(liveAppointmentDetail.status)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(liveAppointmentDetail.lastStartTime)) + liveAppointmentDetail.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LiveAppointmentDetail liveAppointmentDetail) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(liveAppointmentDetail.liveStartTime));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(liveAppointmentDetail.appointmentId));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(liveAppointmentDetail.type));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(liveAppointmentDetail.status));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(liveAppointmentDetail.lastStartTime));
            protoWriter.writeBytes(liveAppointmentDetail.unknownFields());
        }
    }

    public LiveAppointmentDetail() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LiveAppointmentDetail, Builder> {
        public long appointment_id;
        public long last_start_time;
        public long live_start_time;
        public long status;
        public long type;

        @Override // com.squareup.wire.Message.Builder
        public LiveAppointmentDetail build() {
            return new LiveAppointmentDetail(Long.valueOf(this.live_start_time), Long.valueOf(this.appointment_id), Long.valueOf(this.type), Long.valueOf(this.status), Long.valueOf(this.last_start_time), buildUnknownFields());
        }

        public Builder appointment_id(Long l) {
            if (l == null) {
                return this;
            }
            this.appointment_id = l.longValue();
            return this;
        }

        public Builder last_start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.last_start_time = l.longValue();
            return this;
        }

        public Builder live_start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.live_start_time = l.longValue();
            return this;
        }

        public Builder status(Long l) {
            if (l == null) {
                return this;
            }
            this.status = l.longValue();
            return this;
        }

        public Builder type(Long l) {
            if (l == null) {
                return this;
            }
            this.type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.live_start_time = this.liveStartTime;
        builder.appointment_id = this.appointmentId;
        builder.type = this.type;
        builder.status = this.status;
        builder.last_start_time = this.lastStartTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.liveStartTime), Long.valueOf(this.appointmentId), Long.valueOf(this.type), Long.valueOf(this.status), Long.valueOf(this.lastStartTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", live_start_time=");
        sb.append(this.liveStartTime);
        sb.append(", appointment_id=");
        sb.append(this.appointmentId);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", status=");
        sb.append(this.status);
        sb.append(", last_start_time=");
        sb.append(this.lastStartTime);
        sb.replace(0, 2, "LiveAppointmentDetail{");
        sb.append('}');
        return sb.toString();
    }

    public LiveAppointmentDetail(Parcel parcel) {
        super(parcel);
        this.liveStartTime = parcel.readLong();
        this.appointmentId = parcel.readLong();
        this.type = parcel.readLong();
        this.status = parcel.readLong();
        this.lastStartTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LiveAppointmentDetail)) {
            return false;
        }
        LiveAppointmentDetail liveAppointmentDetail = (LiveAppointmentDetail) obj;
        if (unknownFields().equals(liveAppointmentDetail.unknownFields()) && Internal.equals(Long.valueOf(this.liveStartTime), Long.valueOf(liveAppointmentDetail.liveStartTime)) && Internal.equals(Long.valueOf(this.appointmentId), Long.valueOf(liveAppointmentDetail.appointmentId)) && Internal.equals(Long.valueOf(this.type), Long.valueOf(liveAppointmentDetail.type)) && Internal.equals(Long.valueOf(this.status), Long.valueOf(liveAppointmentDetail.status)) && Internal.equals(Long.valueOf(this.lastStartTime), Long.valueOf(liveAppointmentDetail.lastStartTime))) {
            return true;
        }
        return false;
    }

    public LiveAppointmentDetail(Long l, Long l2, Long l3, Long l4, Long l5) {
        this(l, l2, l3, l4, l5, ByteString.EMPTY);
    }

    public LiveAppointmentDetail(Long l, Long l2, Long l3, Long l4, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.liveStartTime = l.longValue();
        this.appointmentId = l2.longValue();
        this.type = l3.longValue();
        this.status = l4.longValue();
        this.lastStartTime = l5.longValue();
    }
}
