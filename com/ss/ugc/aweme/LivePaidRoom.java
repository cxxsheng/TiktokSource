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
import okio.ByteString;

/* loaded from: classes37.dex */
public final class LivePaidRoom extends Message<LivePaidRoom, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("delivery")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public Integer delivery;

    @SerializedName("paid_live_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public Integer paidLiveType;

    @SerializedName("ticket_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public Long ticketId;

    @SerializedName("view_right")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public Integer viewRight;
    public static final Parcelable.Creator<LivePaidRoom> CREATOR = new C445510HSg(LivePaidRoom.class);
    public static final ProtoAdapter<LivePaidRoom> ADAPTER = new ProtoAdapter_LivePaidRoom();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        if (this.paidLiveType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.paidLiveType.intValue());
        }
        if (this.viewRight == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.viewRight.intValue());
        }
        if (this.delivery == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.delivery.intValue());
        }
        if (this.ticketId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.ticketId.longValue());
        }
    }

    public static final class ProtoAdapter_LivePaidRoom extends ProtoAdapter<LivePaidRoom> {
        public ProtoAdapter_LivePaidRoom() {
            super(FieldEncoding.LENGTH_DELIMITED, LivePaidRoom.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LivePaidRoom livePaidRoom) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, livePaidRoom.paidLiveType) + protoAdapter.encodedSizeWithTag(2, livePaidRoom.viewRight) + protoAdapter.encodedSizeWithTag(3, livePaidRoom.delivery) + ProtoAdapter.INT64.encodedSizeWithTag(4, livePaidRoom.ticketId) + livePaidRoom.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LivePaidRoom decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.ticket_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.delivery(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.view_right(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.paid_live_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LivePaidRoom livePaidRoom) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, livePaidRoom.paidLiveType);
            protoAdapter.encodeWithTag(protoWriter, 2, livePaidRoom.viewRight);
            protoAdapter.encodeWithTag(protoWriter, 3, livePaidRoom.delivery);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, livePaidRoom.ticketId);
            protoWriter.writeBytes(livePaidRoom.unknownFields());
        }
    }

    public LivePaidRoom() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LivePaidRoom, Builder> {
        public Integer delivery;
        public Integer paid_live_type;
        public Long ticket_id;
        public Integer view_right;

        @Override // com.squareup.wire.Message.Builder
        public LivePaidRoom build() {
            return new LivePaidRoom(this.paid_live_type, this.view_right, this.delivery, this.ticket_id, buildUnknownFields());
        }

        public Builder delivery(Integer num) {
            this.delivery = num;
            return this;
        }

        public Builder paid_live_type(Integer num) {
            this.paid_live_type = num;
            return this;
        }

        public Builder ticket_id(Long l) {
            this.ticket_id = l;
            return this;
        }

        public Builder view_right(Integer num) {
            this.view_right = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.paid_live_type = this.paidLiveType;
        builder.view_right = this.viewRight;
        builder.delivery = this.delivery;
        builder.ticket_id = this.ticketId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            Integer num = this.paidLiveType;
            int iHashCode5 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num2 = this.viewRight;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num3 = this.delivery;
            if (num3 != null) {
                iHashCode3 = num3.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l = this.ticketId;
            if (l != null) {
                iHashCode5 = l.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.paidLiveType != null) {
            sb.append(", paid_live_type=");
            sb.append(this.paidLiveType);
        }
        if (this.viewRight != null) {
            sb.append(", view_right=");
            sb.append(this.viewRight);
        }
        if (this.delivery != null) {
            sb.append(", delivery=");
            sb.append(this.delivery);
        }
        if (this.ticketId != null) {
            sb.append(", ticket_id=");
            sb.append(this.ticketId);
        }
        sb.replace(0, 2, "LivePaidRoom{");
        sb.append('}');
        return sb.toString();
    }

    public LivePaidRoom(Parcel parcel) {
        super(parcel);
        if (parcel.readByte() == 0) {
            this.paidLiveType = null;
        } else {
            this.paidLiveType = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.viewRight = null;
        } else {
            this.viewRight = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.delivery = null;
        } else {
            this.delivery = Integer.valueOf(parcel.readInt());
        }
        if (parcel.readByte() == 0) {
            this.ticketId = null;
        } else {
            this.ticketId = Long.valueOf(parcel.readLong());
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LivePaidRoom)) {
            return false;
        }
        LivePaidRoom livePaidRoom = (LivePaidRoom) obj;
        if (unknownFields().equals(livePaidRoom.unknownFields()) && Internal.equals(this.paidLiveType, livePaidRoom.paidLiveType) && Internal.equals(this.viewRight, livePaidRoom.viewRight) && Internal.equals(this.delivery, livePaidRoom.delivery) && Internal.equals(this.ticketId, livePaidRoom.ticketId)) {
            return true;
        }
        return false;
    }

    public LivePaidRoom(Integer num, Integer num2, Integer num3, Long l) {
        this(num, num2, num3, l, ByteString.EMPTY);
    }

    public LivePaidRoom(Integer num, Integer num2, Integer num3, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.paidLiveType = num;
        this.viewRight = num2;
        this.delivery = num3;
        this.ticketId = l;
    }
}
