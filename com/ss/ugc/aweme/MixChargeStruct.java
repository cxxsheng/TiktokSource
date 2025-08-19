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
public final class MixChargeStruct extends Message<MixChargeStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("buy_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String buySchema;

    @SerializedName("charge_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int chargeCount;

    @SerializedName("charge_episodes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 12)
    public List<Long> chargeEpisodes;

    @SerializedName("charge_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int chargeType;

    @SerializedName("has_paid")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean hasPaid;

    @SerializedName("paid_episodes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 11)
    public List<Long> paidEpisodes;

    @SerializedName("promise_update_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public long promiseUpdateTime;

    @SerializedName("sell_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int sellType;

    @SerializedName("unpaid_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int unpaidCount;

    @SerializedName("use_demotion")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean useDemotion;
    public static final Parcelable.Creator<MixChargeStruct> CREATOR = new C445510HSg(MixChargeStruct.class);
    public static final ProtoAdapter<MixChargeStruct> ADAPTER = new ProtoAdapter_MixChargeStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.chargeType);
        parcel.writeByte(this.hasPaid ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.chargeCount);
        parcel.writeInt(this.sellType);
        parcel.writeInt(this.unpaidCount);
        parcel.writeByte(this.useDemotion ? (byte) 1 : (byte) 0);
        parcel.writeString(this.buySchema);
        parcel.writeLong(this.promiseUpdateTime);
        parcel.writeList(this.paidEpisodes);
        parcel.writeList(this.chargeEpisodes);
    }

    public static final class ProtoAdapter_MixChargeStruct extends ProtoAdapter<MixChargeStruct> {
        public ProtoAdapter_MixChargeStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MixChargeStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MixChargeStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.charge_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.has_paid(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.charge_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.sell_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.unpaid_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.use_demotion(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.buy_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                        case 9:
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                        case 10:
                            builder.promise_update_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.paid_episodes.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.charge_episodes.add(ProtoAdapter.INT64.decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MixChargeStruct mixChargeStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(mixChargeStruct.chargeType));
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Boolean.valueOf(mixChargeStruct.hasPaid)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(mixChargeStruct.chargeCount)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(mixChargeStruct.sellType)) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(mixChargeStruct.unpaidCount)) + protoAdapter2.encodedSizeWithTag(6, Boolean.valueOf(mixChargeStruct.useDemotion)) + ProtoAdapter.STRING.encodedSizeWithTag(7, mixChargeStruct.buySchema);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(10, Long.valueOf(mixChargeStruct.promiseUpdateTime)) + protoAdapter3.asRepeated().encodedSizeWithTag(11, mixChargeStruct.paidEpisodes) + protoAdapter3.asRepeated().encodedSizeWithTag(12, mixChargeStruct.chargeEpisodes) + mixChargeStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MixChargeStruct mixChargeStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(mixChargeStruct.chargeType));
            ProtoAdapter<Boolean> protoAdapter2 = ProtoAdapter.BOOL;
            protoAdapter2.encodeWithTag(protoWriter, 2, Boolean.valueOf(mixChargeStruct.hasPaid));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(mixChargeStruct.chargeCount));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(mixChargeStruct.sellType));
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(mixChargeStruct.unpaidCount));
            protoAdapter2.encodeWithTag(protoWriter, 6, Boolean.valueOf(mixChargeStruct.useDemotion));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 7, mixChargeStruct.buySchema);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 10, Long.valueOf(mixChargeStruct.promiseUpdateTime));
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 11, mixChargeStruct.paidEpisodes);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 12, mixChargeStruct.chargeEpisodes);
            protoWriter.writeBytes(mixChargeStruct.unknownFields());
        }
    }

    public MixChargeStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MixChargeStruct, Builder> {
        public String buy_schema;
        public int charge_count;
        public int charge_type;
        public boolean has_paid;
        public long promise_update_time;
        public int sell_type;
        public int unpaid_count;
        public boolean use_demotion;
        public List<Long> paid_episodes = Internal.newMutableList();
        public List<Long> charge_episodes = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MixChargeStruct build() {
            return new MixChargeStruct(Integer.valueOf(this.charge_type), Boolean.valueOf(this.has_paid), Integer.valueOf(this.charge_count), Integer.valueOf(this.sell_type), Integer.valueOf(this.unpaid_count), Boolean.valueOf(this.use_demotion), this.buy_schema, Long.valueOf(this.promise_update_time), this.paid_episodes, this.charge_episodes, buildUnknownFields());
        }

        public Builder buy_schema(String str) {
            this.buy_schema = str;
            return this;
        }

        public Builder charge_episodes(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.charge_episodes = list;
            return this;
        }

        public Builder paid_episodes(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.paid_episodes = list;
            return this;
        }

        public Builder charge_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.charge_count = num.intValue();
            return this;
        }

        public Builder charge_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.charge_type = num.intValue();
            return this;
        }

        public Builder has_paid(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.has_paid = bool.booleanValue();
            return this;
        }

        public Builder promise_update_time(Long l) {
            if (l == null) {
                return this;
            }
            this.promise_update_time = l.longValue();
            return this;
        }

        public Builder sell_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.sell_type = num.intValue();
            return this;
        }

        public Builder unpaid_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.unpaid_count = num.intValue();
            return this;
        }

        public Builder use_demotion(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.use_demotion = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.chargeType), Boolean.valueOf(this.hasPaid), Integer.valueOf(this.chargeCount), Integer.valueOf(this.sellType), Integer.valueOf(this.unpaidCount), Boolean.valueOf(this.useDemotion), this.buySchema, Long.valueOf(this.promiseUpdateTime), this.paidEpisodes, this.chargeEpisodes);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.charge_type = this.chargeType;
        builder.has_paid = this.hasPaid;
        builder.charge_count = this.chargeCount;
        builder.sell_type = this.sellType;
        builder.unpaid_count = this.unpaidCount;
        builder.use_demotion = this.useDemotion;
        builder.buy_schema = this.buySchema;
        builder.promise_update_time = this.promiseUpdateTime;
        builder.paid_episodes = Internal.copyOf("paidEpisodes", this.paidEpisodes);
        builder.charge_episodes = Internal.copyOf("chargeEpisodes", this.chargeEpisodes);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", charge_type=");
        sb.append(this.chargeType);
        sb.append(", has_paid=");
        sb.append(this.hasPaid);
        sb.append(", charge_count=");
        sb.append(this.chargeCount);
        sb.append(", sell_type=");
        sb.append(this.sellType);
        sb.append(", unpaid_count=");
        sb.append(this.unpaidCount);
        sb.append(", use_demotion=");
        sb.append(this.useDemotion);
        if (this.buySchema != null) {
            sb.append(", buy_schema=");
            sb.append(this.buySchema);
        }
        sb.append(", promise_update_time=");
        sb.append(this.promiseUpdateTime);
        List<Long> list = this.paidEpisodes;
        if (list != null && !list.isEmpty()) {
            sb.append(", paid_episodes=");
            sb.append(this.paidEpisodes);
        }
        List<Long> list2 = this.chargeEpisodes;
        if (list2 != null && !list2.isEmpty()) {
            sb.append(", charge_episodes=");
            sb.append(this.chargeEpisodes);
        }
        sb.replace(0, 2, "MixChargeStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MixChargeStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.chargeType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasPaid = z;
        this.chargeCount = parcel.readInt();
        this.sellType = parcel.readInt();
        this.unpaidCount = parcel.readInt();
        this.useDemotion = parcel.readByte() != 0;
        this.buySchema = parcel.readString();
        this.promiseUpdateTime = parcel.readLong();
        this.paidEpisodes = parcel.readArrayList(MixChargeStruct.class.getClassLoader());
        this.chargeEpisodes = parcel.readArrayList(MixChargeStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MixChargeStruct)) {
            return false;
        }
        MixChargeStruct mixChargeStruct = (MixChargeStruct) obj;
        if (unknownFields().equals(mixChargeStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.chargeType), Integer.valueOf(mixChargeStruct.chargeType)) && Internal.equals(Boolean.valueOf(this.hasPaid), Boolean.valueOf(mixChargeStruct.hasPaid)) && Internal.equals(Integer.valueOf(this.chargeCount), Integer.valueOf(mixChargeStruct.chargeCount)) && Internal.equals(Integer.valueOf(this.sellType), Integer.valueOf(mixChargeStruct.sellType)) && Internal.equals(Integer.valueOf(this.unpaidCount), Integer.valueOf(mixChargeStruct.unpaidCount)) && Internal.equals(Boolean.valueOf(this.useDemotion), Boolean.valueOf(mixChargeStruct.useDemotion)) && Internal.equals(this.buySchema, mixChargeStruct.buySchema) && Internal.equals(Long.valueOf(this.promiseUpdateTime), Long.valueOf(mixChargeStruct.promiseUpdateTime)) && Internal.equals(this.paidEpisodes, mixChargeStruct.paidEpisodes) && Internal.equals(this.chargeEpisodes, mixChargeStruct.chargeEpisodes)) {
            return true;
        }
        return false;
    }

    public MixChargeStruct(Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Boolean bool2, String str, Long l, List<Long> list, List<Long> list2) {
        this(num, bool, num2, num3, num4, bool2, str, l, list, list2, ByteString.EMPTY);
    }

    public MixChargeStruct(Integer num, Boolean bool, Integer num2, Integer num3, Integer num4, Boolean bool2, String str, Long l, List<Long> list, List<Long> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.chargeType = num.intValue();
        this.hasPaid = bool.booleanValue();
        this.chargeCount = num2.intValue();
        this.sellType = num3.intValue();
        this.unpaidCount = num4.intValue();
        this.useDemotion = bool2.booleanValue();
        this.buySchema = str;
        this.promiseUpdateTime = l.longValue();
        this.paidEpisodes = Internal.immutableCopyOf("paidEpisodes", list);
        this.chargeEpisodes = Internal.immutableCopyOf("chargeEpisodes", list2);
    }
}
