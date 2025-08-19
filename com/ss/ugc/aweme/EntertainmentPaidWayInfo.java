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
public final class EntertainmentPaidWayInfo extends Message<EntertainmentPaidWayInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("enable_use_new_ent_data")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public boolean enableUseNewEntData;

    @SerializedName("paid_way")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int paidWay;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int type;
    public static final Parcelable.Creator<EntertainmentPaidWayInfo> CREATOR = new C445510HSg(EntertainmentPaidWayInfo.class);
    public static final ProtoAdapter<EntertainmentPaidWayInfo> ADAPTER = new ProtoAdapter_EntertainmentPaidWayInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.paidWay);
        parcel.writeInt(this.type);
        parcel.writeByte(this.enableUseNewEntData ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_EntertainmentPaidWayInfo extends ProtoAdapter<EntertainmentPaidWayInfo> {
        public ProtoAdapter_EntertainmentPaidWayInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentPaidWayInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentPaidWayInfo entertainmentPaidWayInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(entertainmentPaidWayInfo.paidWay)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(entertainmentPaidWayInfo.type)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(entertainmentPaidWayInfo.enableUseNewEntData)) + entertainmentPaidWayInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentPaidWayInfo decode(ProtoReader protoReader) {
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
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.paid_way(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentPaidWayInfo entertainmentPaidWayInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(entertainmentPaidWayInfo.paidWay));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(entertainmentPaidWayInfo.type));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(entertainmentPaidWayInfo.enableUseNewEntData));
            protoWriter.writeBytes(entertainmentPaidWayInfo.unknownFields());
        }
    }

    public EntertainmentPaidWayInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentPaidWayInfo, Builder> {
        public boolean enable_use_new_ent_data;
        public int paid_way;
        public int type;

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentPaidWayInfo build() {
            return new EntertainmentPaidWayInfo(Integer.valueOf(this.paid_way), Integer.valueOf(this.type), Boolean.valueOf(this.enable_use_new_ent_data), buildUnknownFields());
        }

        public Builder enable_use_new_ent_data(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable_use_new_ent_data = bool.booleanValue();
            return this;
        }

        public Builder paid_way(Integer num) {
            if (num == null) {
                return this;
            }
            this.paid_way = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.paid_way = this.paidWay;
        builder.type = this.type;
        builder.enable_use_new_ent_data = this.enableUseNewEntData;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.paidWay), Integer.valueOf(this.type), Boolean.valueOf(this.enableUseNewEntData));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", paid_way=");
        sb.append(this.paidWay);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", enable_use_new_ent_data=");
        sb.append(this.enableUseNewEntData);
        sb.replace(0, 2, "EntertainmentPaidWayInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EntertainmentPaidWayInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.paidWay = parcel.readInt();
        this.type = parcel.readInt();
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
        if (!(obj instanceof EntertainmentPaidWayInfo)) {
            return false;
        }
        EntertainmentPaidWayInfo entertainmentPaidWayInfo = (EntertainmentPaidWayInfo) obj;
        if (unknownFields().equals(entertainmentPaidWayInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.paidWay), Integer.valueOf(entertainmentPaidWayInfo.paidWay)) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(entertainmentPaidWayInfo.type)) && Internal.equals(Boolean.valueOf(this.enableUseNewEntData), Boolean.valueOf(entertainmentPaidWayInfo.enableUseNewEntData))) {
            return true;
        }
        return false;
    }

    public EntertainmentPaidWayInfo(Integer num, Integer num2, Boolean bool) {
        this(num, num2, bool, ByteString.EMPTY);
    }

    public EntertainmentPaidWayInfo(Integer num, Integer num2, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.paidWay = num.intValue();
        this.type = num2.intValue();
        this.enableUseNewEntData = bool.booleanValue();
    }
}
