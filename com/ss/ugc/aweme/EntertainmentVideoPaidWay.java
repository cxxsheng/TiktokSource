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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EntertainmentVideoPaidWay extends Message<EntertainmentVideoPaidWay, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("enable_use_new_ent_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean enableUseNewEntData;

    @SerializedName("paid_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int paidType;

    @SerializedName("paid_ways")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentPaidWayInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<EntertainmentPaidWayInfo> paidWays;
    public static final Parcelable.Creator<EntertainmentVideoPaidWay> CREATOR = new C445510HSg(EntertainmentVideoPaidWay.class);
    public static final ProtoAdapter<EntertainmentVideoPaidWay> ADAPTER = new ProtoAdapter_EntertainmentVideoPaidWay();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeTypedList(this.paidWays);
        parcel.writeInt(this.paidType);
        parcel.writeByte(this.enableUseNewEntData ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_EntertainmentVideoPaidWay extends ProtoAdapter<EntertainmentVideoPaidWay> {
        public ProtoAdapter_EntertainmentVideoPaidWay() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentVideoPaidWay.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentVideoPaidWay entertainmentVideoPaidWay) {
            return EntertainmentPaidWayInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, entertainmentVideoPaidWay.paidWays) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(entertainmentVideoPaidWay.paidType)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(entertainmentVideoPaidWay.enableUseNewEntData)) + entertainmentVideoPaidWay.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentVideoPaidWay decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.enable_use_new_ent_data(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.paid_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.paid_ways.add(EntertainmentPaidWayInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentVideoPaidWay entertainmentVideoPaidWay) {
            EntertainmentPaidWayInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, entertainmentVideoPaidWay.paidWays);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(entertainmentVideoPaidWay.paidType));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(entertainmentVideoPaidWay.enableUseNewEntData));
            protoWriter.writeBytes(entertainmentVideoPaidWay.unknownFields());
        }
    }

    public EntertainmentVideoPaidWay() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentVideoPaidWay, Builder> {
        public boolean enable_use_new_ent_data;
        public int paid_type;
        public List<EntertainmentPaidWayInfo> paid_ways = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentVideoPaidWay build() {
            return new EntertainmentVideoPaidWay(this.paid_ways, Integer.valueOf(this.paid_type), Boolean.valueOf(this.enable_use_new_ent_data), buildUnknownFields());
        }

        public Builder paid_ways(List<EntertainmentPaidWayInfo> list) {
            Internal.checkElementsNotNull(list);
            this.paid_ways = list;
            return this;
        }

        public Builder enable_use_new_ent_data(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable_use_new_ent_data = bool.booleanValue();
            return this;
        }

        public Builder paid_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.paid_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.paid_ways = Internal.copyOf("paidWays", this.paidWays);
        builder.paid_type = this.paidType;
        builder.enable_use_new_ent_data = this.enableUseNewEntData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.paidWays, Integer.valueOf(this.paidType), Boolean.valueOf(this.enableUseNewEntData));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<EntertainmentPaidWayInfo> list = this.paidWays;
        if (list != null && !list.isEmpty()) {
            sb.append(", paid_ways=");
            sb.append(this.paidWays);
        }
        sb.append(", paid_type=");
        sb.append(this.paidType);
        sb.append(", enable_use_new_ent_data=");
        sb.append(this.enableUseNewEntData);
        sb.replace(0, 2, "EntertainmentVideoPaidWay{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentVideoPaidWay(Parcel parcel) {
        boolean z;
        super(parcel);
        this.paidWays = parcel.createTypedArrayList(EntertainmentPaidWayInfo.CREATOR);
        this.paidType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableUseNewEntData = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentVideoPaidWay)) {
            return false;
        }
        EntertainmentVideoPaidWay entertainmentVideoPaidWay = (EntertainmentVideoPaidWay) obj;
        if (unknownFields().equals(entertainmentVideoPaidWay.unknownFields()) && Internal.equals(this.paidWays, entertainmentVideoPaidWay.paidWays) && Internal.equals(Integer.valueOf(this.paidType), Integer.valueOf(entertainmentVideoPaidWay.paidType)) && Internal.equals(Boolean.valueOf(this.enableUseNewEntData), Boolean.valueOf(entertainmentVideoPaidWay.enableUseNewEntData))) {
            return true;
        }
        return false;
    }

    public EntertainmentVideoPaidWay(List<EntertainmentPaidWayInfo> list, Integer num, Boolean bool) {
        this(list, num, bool, ByteString.EMPTY);
    }

    public EntertainmentVideoPaidWay(List<EntertainmentPaidWayInfo> list, Integer num, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.paidWays = Internal.immutableCopyOf("paidWays", list);
        this.paidType = num.intValue();
        this.enableUseNewEntData = bool.booleanValue();
    }
}
