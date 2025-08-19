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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ChargeStrategyStruct extends Message<ChargeStrategyStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("discount_threshold")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 5)
    public int discountThreshold;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String extra;

    @SerializedName("has_paid_episodes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int hasPaidEpisodes;

    @SerializedName("is_charge")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int isCharge;

    @SerializedName("minimum_discount")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 7)
    public double minimumDiscount;

    @SerializedName("promise_update_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public long promiseUpdateTime;

    @SerializedName("subscribe_member_free_tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long subscribeMemberFreeTag;

    @SerializedName("support_segment_unlock")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public boolean supportSegmentUnlock;

    @SerializedName("total_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", label = WireField.Label.REQUIRED, tag = 2)
    public double totalPrice;

    @SerializedName("unit_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public int unitPrice;

    @SerializedName("unlock_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 8)
    public int unlockCount;
    public static final Parcelable.Creator<ChargeStrategyStruct> CREATOR = new C445510HSg(ChargeStrategyStruct.class);
    public static final ProtoAdapter<ChargeStrategyStruct> ADAPTER = new ProtoAdapter_ChargeStrategyStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.isCharge);
        parcel.writeDouble(this.totalPrice);
        parcel.writeByte(this.supportSegmentUnlock ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.unitPrice);
        parcel.writeInt(this.discountThreshold);
        parcel.writeInt(this.hasPaidEpisodes);
        parcel.writeDouble(this.minimumDiscount);
        parcel.writeInt(this.unlockCount);
        parcel.writeString(this.extra);
        parcel.writeLong(this.promiseUpdateTime);
        parcel.writeLong(this.subscribeMemberFreeTag);
    }

    public static final class ProtoAdapter_ChargeStrategyStruct extends ProtoAdapter<ChargeStrategyStruct> {
        public ProtoAdapter_ChargeStrategyStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ChargeStrategyStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChargeStrategyStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.is_charge(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.total_price(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 3:
                            builder.support_segment_unlock(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            builder.unit_price(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.discount_threshold(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.has_paid_episodes(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.minimum_discount(ProtoAdapter.DOUBLE.decode(protoReader));
                            break;
                        case 8:
                            builder.unlock_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 9:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.promise_update_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.subscribe_member_free_tag(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChargeStrategyStruct chargeStrategyStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(chargeStrategyStruct.isCharge));
            ProtoAdapter<Double> protoAdapter2 = ProtoAdapter.DOUBLE;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Double.valueOf(chargeStrategyStruct.totalPrice)) + ProtoAdapter.BOOL.encodedSizeWithTag(3, Boolean.valueOf(chargeStrategyStruct.supportSegmentUnlock)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(chargeStrategyStruct.unitPrice)) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(chargeStrategyStruct.discountThreshold)) + protoAdapter.encodedSizeWithTag(6, Integer.valueOf(chargeStrategyStruct.hasPaidEpisodes)) + protoAdapter2.encodedSizeWithTag(7, Double.valueOf(chargeStrategyStruct.minimumDiscount)) + protoAdapter.encodedSizeWithTag(8, Integer.valueOf(chargeStrategyStruct.unlockCount)) + ProtoAdapter.STRING.encodedSizeWithTag(9, chargeStrategyStruct.extra);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(10, Long.valueOf(chargeStrategyStruct.promiseUpdateTime)) + protoAdapter3.encodedSizeWithTag(11, Long.valueOf(chargeStrategyStruct.subscribeMemberFreeTag)) + chargeStrategyStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChargeStrategyStruct chargeStrategyStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(chargeStrategyStruct.isCharge));
            ProtoAdapter<Double> protoAdapter2 = ProtoAdapter.DOUBLE;
            protoAdapter2.encodeWithTag(protoWriter, 2, Double.valueOf(chargeStrategyStruct.totalPrice));
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, Boolean.valueOf(chargeStrategyStruct.supportSegmentUnlock));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(chargeStrategyStruct.unitPrice));
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(chargeStrategyStruct.discountThreshold));
            protoAdapter.encodeWithTag(protoWriter, 6, Integer.valueOf(chargeStrategyStruct.hasPaidEpisodes));
            protoAdapter2.encodeWithTag(protoWriter, 7, Double.valueOf(chargeStrategyStruct.minimumDiscount));
            protoAdapter.encodeWithTag(protoWriter, 8, Integer.valueOf(chargeStrategyStruct.unlockCount));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 9, chargeStrategyStruct.extra);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 10, Long.valueOf(chargeStrategyStruct.promiseUpdateTime));
            protoAdapter3.encodeWithTag(protoWriter, 11, Long.valueOf(chargeStrategyStruct.subscribeMemberFreeTag));
            protoWriter.writeBytes(chargeStrategyStruct.unknownFields());
        }
    }

    public ChargeStrategyStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_charge = this.isCharge;
        builder.total_price = this.totalPrice;
        builder.support_segment_unlock = this.supportSegmentUnlock;
        builder.unit_price = this.unitPrice;
        builder.discount_threshold = this.discountThreshold;
        builder.has_paid_episodes = this.hasPaidEpisodes;
        builder.minimum_discount = this.minimumDiscount;
        builder.unlock_count = this.unlockCount;
        builder.extra = this.extra;
        builder.promise_update_time = this.promiseUpdateTime;
        builder.subscribe_member_free_tag = this.subscribeMemberFreeTag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ChargeStrategyStruct, Builder> {
        public int discount_threshold;
        public String extra;
        public int has_paid_episodes;
        public int is_charge;
        public double minimum_discount;
        public long promise_update_time;
        public long subscribe_member_free_tag;
        public boolean support_segment_unlock;
        public double total_price;
        public int unit_price;
        public int unlock_count;

        @Override // com.squareup.wire.Message.Builder
        public ChargeStrategyStruct build() {
            return new ChargeStrategyStruct(Integer.valueOf(this.is_charge), Double.valueOf(this.total_price), Boolean.valueOf(this.support_segment_unlock), Integer.valueOf(this.unit_price), Integer.valueOf(this.discount_threshold), Integer.valueOf(this.has_paid_episodes), Double.valueOf(this.minimum_discount), Integer.valueOf(this.unlock_count), this.extra, Long.valueOf(this.promise_update_time), Long.valueOf(this.subscribe_member_free_tag), buildUnknownFields());
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder discount_threshold(Integer num) {
            if (num == null) {
                return this;
            }
            this.discount_threshold = num.intValue();
            return this;
        }

        public Builder has_paid_episodes(Integer num) {
            if (num == null) {
                return this;
            }
            this.has_paid_episodes = num.intValue();
            return this;
        }

        public Builder is_charge(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_charge = num.intValue();
            return this;
        }

        public Builder minimum_discount(Double d) {
            if (d == null) {
                return this;
            }
            this.minimum_discount = d.doubleValue();
            return this;
        }

        public Builder promise_update_time(Long l) {
            if (l == null) {
                return this;
            }
            this.promise_update_time = l.longValue();
            return this;
        }

        public Builder subscribe_member_free_tag(Long l) {
            if (l == null) {
                return this;
            }
            this.subscribe_member_free_tag = l.longValue();
            return this;
        }

        public Builder support_segment_unlock(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.support_segment_unlock = bool.booleanValue();
            return this;
        }

        public Builder total_price(Double d) {
            if (d == null) {
                return this;
            }
            this.total_price = d.doubleValue();
            return this;
        }

        public Builder unit_price(Integer num) {
            if (num == null) {
                return this;
            }
            this.unit_price = num.intValue();
            return this;
        }

        public Builder unlock_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.unlock_count = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.isCharge), Double.valueOf(this.totalPrice), Boolean.valueOf(this.supportSegmentUnlock), Integer.valueOf(this.unitPrice), Integer.valueOf(this.discountThreshold), Integer.valueOf(this.hasPaidEpisodes), Double.valueOf(this.minimumDiscount), Integer.valueOf(this.unlockCount), this.extra, Long.valueOf(this.promiseUpdateTime), Long.valueOf(this.subscribeMemberFreeTag));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_charge=");
        sb.append(this.isCharge);
        sb.append(", total_price=");
        sb.append(this.totalPrice);
        sb.append(", support_segment_unlock=");
        sb.append(this.supportSegmentUnlock);
        sb.append(", unit_price=");
        sb.append(this.unitPrice);
        sb.append(", discount_threshold=");
        sb.append(this.discountThreshold);
        sb.append(", has_paid_episodes=");
        sb.append(this.hasPaidEpisodes);
        sb.append(", minimum_discount=");
        sb.append(this.minimumDiscount);
        sb.append(", unlock_count=");
        sb.append(this.unlockCount);
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.append(", promise_update_time=");
        sb.append(this.promiseUpdateTime);
        sb.append(", subscribe_member_free_tag=");
        sb.append(this.subscribeMemberFreeTag);
        sb.replace(0, 2, "ChargeStrategyStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ChargeStrategyStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.isCharge = parcel.readInt();
        this.totalPrice = parcel.readDouble();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.supportSegmentUnlock = z;
        this.unitPrice = parcel.readInt();
        this.discountThreshold = parcel.readInt();
        this.hasPaidEpisodes = parcel.readInt();
        this.minimumDiscount = parcel.readDouble();
        this.unlockCount = parcel.readInt();
        this.extra = parcel.readString();
        this.promiseUpdateTime = parcel.readLong();
        this.subscribeMemberFreeTag = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChargeStrategyStruct)) {
            return false;
        }
        ChargeStrategyStruct chargeStrategyStruct = (ChargeStrategyStruct) obj;
        if (unknownFields().equals(chargeStrategyStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.isCharge), Integer.valueOf(chargeStrategyStruct.isCharge)) && Internal.equals(Double.valueOf(this.totalPrice), Double.valueOf(chargeStrategyStruct.totalPrice)) && Internal.equals(Boolean.valueOf(this.supportSegmentUnlock), Boolean.valueOf(chargeStrategyStruct.supportSegmentUnlock)) && Internal.equals(Integer.valueOf(this.unitPrice), Integer.valueOf(chargeStrategyStruct.unitPrice)) && Internal.equals(Integer.valueOf(this.discountThreshold), Integer.valueOf(chargeStrategyStruct.discountThreshold)) && Internal.equals(Integer.valueOf(this.hasPaidEpisodes), Integer.valueOf(chargeStrategyStruct.hasPaidEpisodes)) && Internal.equals(Double.valueOf(this.minimumDiscount), Double.valueOf(chargeStrategyStruct.minimumDiscount)) && Internal.equals(Integer.valueOf(this.unlockCount), Integer.valueOf(chargeStrategyStruct.unlockCount)) && Internal.equals(this.extra, chargeStrategyStruct.extra) && Internal.equals(Long.valueOf(this.promiseUpdateTime), Long.valueOf(chargeStrategyStruct.promiseUpdateTime)) && Internal.equals(Long.valueOf(this.subscribeMemberFreeTag), Long.valueOf(chargeStrategyStruct.subscribeMemberFreeTag))) {
            return true;
        }
        return false;
    }

    public ChargeStrategyStruct(Integer num, Double d, Boolean bool, Integer num2, Integer num3, Integer num4, Double d2, Integer num5, String str, Long l, Long l2) {
        this(num, d, bool, num2, num3, num4, d2, num5, str, l, l2, ByteString.EMPTY);
    }

    public ChargeStrategyStruct(Integer num, Double d, Boolean bool, Integer num2, Integer num3, Integer num4, Double d2, Integer num5, String str, Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isCharge = num.intValue();
        this.totalPrice = d.doubleValue();
        this.supportSegmentUnlock = bool.booleanValue();
        this.unitPrice = num2.intValue();
        this.discountThreshold = num3.intValue();
        this.hasPaidEpisodes = num4.intValue();
        this.minimumDiscount = d2.doubleValue();
        this.unlockCount = num5.intValue();
        this.extra = str;
        this.promiseUpdateTime = l.longValue();
        this.subscribeMemberFreeTag = l2.longValue();
    }
}
