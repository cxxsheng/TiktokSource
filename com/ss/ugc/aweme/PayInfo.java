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
public final class PayInfo extends Message<PayInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bottom_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String bottomText;

    @SerializedName("coupon_meta_no")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String couponMetaNo;

    @SerializedName("device_over")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 4)
    public boolean deviceOver;

    @SerializedName("expire_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long expireTime;

    @SerializedName("label_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String labelText;

    @SerializedName("pay_status")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public boolean payStatus;

    @SerializedName("pay_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 1)
    public int payType;

    @SerializedName("price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long price;

    @SerializedName("text_extra")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String textExtra;

    @SerializedName("use_coupon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean useCoupon;
    public static final Parcelable.Creator<PayInfo> CREATOR = new C445510HSg(PayInfo.class);
    public static final ProtoAdapter<PayInfo> ADAPTER = new ProtoAdapter_PayInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.payType);
        parcel.writeByte(this.payStatus ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.expireTime);
        parcel.writeByte(this.deviceOver ? (byte) 1 : (byte) 0);
        parcel.writeLong(this.price);
        parcel.writeString(this.labelText);
        parcel.writeString(this.bottomText);
        parcel.writeString(this.textExtra);
        parcel.writeByte(this.useCoupon ? (byte) 1 : (byte) 0);
        parcel.writeString(this.couponMetaNo);
    }

    public static final class ProtoAdapter_PayInfo extends ProtoAdapter<PayInfo> {
        public ProtoAdapter_PayInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, PayInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PayInfo payInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(payInfo.payType));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Boolean.valueOf(payInfo.payStatus));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, Long.valueOf(payInfo.expireTime)) + protoAdapter.encodedSizeWithTag(4, Boolean.valueOf(payInfo.deviceOver)) + protoAdapter2.encodedSizeWithTag(5, Long.valueOf(payInfo.price));
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(6, payInfo.labelText) + protoAdapter3.encodedSizeWithTag(7, payInfo.bottomText) + protoAdapter3.encodedSizeWithTag(8, payInfo.textExtra) + protoAdapter.encodedSizeWithTag(9, Boolean.valueOf(payInfo.useCoupon)) + protoAdapter3.encodedSizeWithTag(10, payInfo.couponMetaNo) + payInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PayInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.pay_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.pay_status(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 3:
                            builder.expire_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.device_over(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 5:
                            builder.price(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.label_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.bottom_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.text_extra(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.use_coupon(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 10:
                            builder.coupon_meta_no(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PayInfo payInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(payInfo.payType));
            ProtoAdapter<Boolean> protoAdapter = ProtoAdapter.BOOL;
            protoAdapter.encodeWithTag(protoWriter, 2, Boolean.valueOf(payInfo.payStatus));
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, Long.valueOf(payInfo.expireTime));
            protoAdapter.encodeWithTag(protoWriter, 4, Boolean.valueOf(payInfo.deviceOver));
            protoAdapter2.encodeWithTag(protoWriter, 5, Long.valueOf(payInfo.price));
            ProtoAdapter<String> protoAdapter3 = ProtoAdapter.STRING;
            protoAdapter3.encodeWithTag(protoWriter, 6, payInfo.labelText);
            protoAdapter3.encodeWithTag(protoWriter, 7, payInfo.bottomText);
            protoAdapter3.encodeWithTag(protoWriter, 8, payInfo.textExtra);
            protoAdapter.encodeWithTag(protoWriter, 9, Boolean.valueOf(payInfo.useCoupon));
            protoAdapter3.encodeWithTag(protoWriter, 10, payInfo.couponMetaNo);
            protoWriter.writeBytes(payInfo.unknownFields());
        }
    }

    public PayInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PayInfo, Builder> {
        public String bottom_text;
        public String coupon_meta_no;
        public boolean device_over;
        public long expire_time;
        public String label_text;
        public boolean pay_status;
        public int pay_type;
        public long price;
        public String text_extra;
        public boolean use_coupon;

        @Override // com.squareup.wire.Message.Builder
        public PayInfo build() {
            return new PayInfo(Integer.valueOf(this.pay_type), Boolean.valueOf(this.pay_status), Long.valueOf(this.expire_time), Boolean.valueOf(this.device_over), Long.valueOf(this.price), this.label_text, this.bottom_text, this.text_extra, Boolean.valueOf(this.use_coupon), this.coupon_meta_no, buildUnknownFields());
        }

        public Builder bottom_text(String str) {
            this.bottom_text = str;
            return this;
        }

        public Builder coupon_meta_no(String str) {
            this.coupon_meta_no = str;
            return this;
        }

        public Builder label_text(String str) {
            this.label_text = str;
            return this;
        }

        public Builder text_extra(String str) {
            this.text_extra = str;
            return this;
        }

        public Builder device_over(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.device_over = bool.booleanValue();
            return this;
        }

        public Builder expire_time(Long l) {
            if (l == null) {
                return this;
            }
            this.expire_time = l.longValue();
            return this;
        }

        public Builder pay_status(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.pay_status = bool.booleanValue();
            return this;
        }

        public Builder pay_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.pay_type = num.intValue();
            return this;
        }

        public Builder price(Long l) {
            if (l == null) {
                return this;
            }
            this.price = l.longValue();
            return this;
        }

        public Builder use_coupon(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.use_coupon = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.pay_type = this.payType;
        builder.pay_status = this.payStatus;
        builder.expire_time = this.expireTime;
        builder.device_over = this.deviceOver;
        builder.price = this.price;
        builder.label_text = this.labelText;
        builder.bottom_text = this.bottomText;
        builder.text_extra = this.textExtra;
        builder.use_coupon = this.useCoupon;
        builder.coupon_meta_no = this.couponMetaNo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.payType), Boolean.valueOf(this.payStatus), Long.valueOf(this.expireTime), Boolean.valueOf(this.deviceOver), Long.valueOf(this.price), this.labelText, this.bottomText, this.textExtra, Boolean.valueOf(this.useCoupon), this.couponMetaNo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", pay_type=");
        sb.append(this.payType);
        sb.append(", pay_status=");
        sb.append(this.payStatus);
        sb.append(", expire_time=");
        sb.append(this.expireTime);
        sb.append(", device_over=");
        sb.append(this.deviceOver);
        sb.append(", price=");
        sb.append(this.price);
        if (this.labelText != null) {
            sb.append(", label_text=");
            sb.append(this.labelText);
        }
        if (this.bottomText != null) {
            sb.append(", bottom_text=");
            sb.append(this.bottomText);
        }
        if (this.textExtra != null) {
            sb.append(", text_extra=");
            sb.append(this.textExtra);
        }
        sb.append(", use_coupon=");
        sb.append(this.useCoupon);
        if (this.couponMetaNo != null) {
            sb.append(", coupon_meta_no=");
            sb.append(this.couponMetaNo);
        }
        sb.replace(0, 2, "PayInfo{");
        sb.append('}');
        return sb.toString();
    }

    public PayInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        super(parcel);
        this.payType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.payStatus = z;
        this.expireTime = parcel.readLong();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.deviceOver = z2;
        this.price = parcel.readLong();
        this.labelText = parcel.readString();
        this.bottomText = parcel.readString();
        this.textExtra = parcel.readString();
        this.useCoupon = parcel.readByte() != 0;
        this.couponMetaNo = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PayInfo)) {
            return false;
        }
        PayInfo payInfo = (PayInfo) obj;
        if (unknownFields().equals(payInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.payType), Integer.valueOf(payInfo.payType)) && Internal.equals(Boolean.valueOf(this.payStatus), Boolean.valueOf(payInfo.payStatus)) && Internal.equals(Long.valueOf(this.expireTime), Long.valueOf(payInfo.expireTime)) && Internal.equals(Boolean.valueOf(this.deviceOver), Boolean.valueOf(payInfo.deviceOver)) && Internal.equals(Long.valueOf(this.price), Long.valueOf(payInfo.price)) && Internal.equals(this.labelText, payInfo.labelText) && Internal.equals(this.bottomText, payInfo.bottomText) && Internal.equals(this.textExtra, payInfo.textExtra) && Internal.equals(Boolean.valueOf(this.useCoupon), Boolean.valueOf(payInfo.useCoupon)) && Internal.equals(this.couponMetaNo, payInfo.couponMetaNo)) {
            return true;
        }
        return false;
    }

    public PayInfo(Integer num, Boolean bool, Long l, Boolean bool2, Long l2, String str, String str2, String str3, Boolean bool3, String str4) {
        this(num, bool, l, bool2, l2, str, str2, str3, bool3, str4, ByteString.EMPTY);
    }

    public PayInfo(Integer num, Boolean bool, Long l, Boolean bool2, Long l2, String str, String str2, String str3, Boolean bool3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.payType = num.intValue();
        this.payStatus = bool.booleanValue();
        this.expireTime = l.longValue();
        this.deviceOver = bool2.booleanValue();
        this.price = l2.longValue();
        this.labelText = str;
        this.bottomText = str2;
        this.textExtra = str3;
        this.useCoupon = bool3.booleanValue();
        this.couponMetaNo = str4;
    }
}
