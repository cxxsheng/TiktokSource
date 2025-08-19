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
public final class MarketingInfo extends Message<MarketingInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("apply_coupon")
    @WireField(adapter = "com.ss.ugc.aweme.ApplyCouponStruct#ADAPTER", tag = 4)
    public ApplyCouponStruct applyCoupon;

    @SerializedName("limit_free")
    @WireField(adapter = "com.ss.ugc.aweme.LimitFreeStruct#ADAPTER", tag = 1)
    public LimitFreeStruct limitFree;

    @SerializedName("marketing_hint")
    @WireField(adapter = "com.ss.ugc.aweme.MarketingHint#ADAPTER", tag = 2)
    public MarketingHint marketingHint;

    @SerializedName("marketing_tag")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 3)
    public List<String> marketingTag;
    public static final Parcelable.Creator<MarketingInfo> CREATOR = new C445510HSg(MarketingInfo.class);
    public static final ProtoAdapter<MarketingInfo> ADAPTER = new ProtoAdapter_MarketingInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.limitFree, i);
        parcel.writeParcelable(this.marketingHint, i);
        parcel.writeStringList(this.marketingTag);
        parcel.writeParcelable(this.applyCoupon, i);
    }

    public static final class ProtoAdapter_MarketingInfo extends ProtoAdapter<MarketingInfo> {
        public ProtoAdapter_MarketingInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MarketingInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarketingInfo marketingInfo) {
            return LimitFreeStruct.ADAPTER.encodedSizeWithTag(1, marketingInfo.limitFree) + MarketingHint.ADAPTER.encodedSizeWithTag(2, marketingInfo.marketingHint) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(3, marketingInfo.marketingTag) + ApplyCouponStruct.ADAPTER.encodedSizeWithTag(4, marketingInfo.applyCoupon) + marketingInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarketingInfo decode(ProtoReader protoReader) {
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
                                    builder.apply_coupon(ApplyCouponStruct.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.marketing_tag.add(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.marketing_hint(MarketingHint.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.limit_free(LimitFreeStruct.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarketingInfo marketingInfo) {
            LimitFreeStruct.ADAPTER.encodeWithTag(protoWriter, 1, marketingInfo.limitFree);
            MarketingHint.ADAPTER.encodeWithTag(protoWriter, 2, marketingInfo.marketingHint);
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 3, marketingInfo.marketingTag);
            ApplyCouponStruct.ADAPTER.encodeWithTag(protoWriter, 4, marketingInfo.applyCoupon);
            protoWriter.writeBytes(marketingInfo.unknownFields());
        }
    }

    public MarketingInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MarketingInfo, Builder> {
        public ApplyCouponStruct apply_coupon;
        public LimitFreeStruct limit_free;
        public MarketingHint marketing_hint;
        public List<String> marketing_tag = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public MarketingInfo build() {
            return new MarketingInfo(this.limit_free, this.marketing_hint, this.marketing_tag, this.apply_coupon, buildUnknownFields());
        }

        public Builder apply_coupon(ApplyCouponStruct applyCouponStruct) {
            this.apply_coupon = applyCouponStruct;
            return this;
        }

        public Builder limit_free(LimitFreeStruct limitFreeStruct) {
            this.limit_free = limitFreeStruct;
            return this;
        }

        public Builder marketing_hint(MarketingHint marketingHint) {
            this.marketing_hint = marketingHint;
            return this;
        }

        public Builder marketing_tag(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.marketing_tag = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.limitFree, this.marketingHint, this.marketingTag, this.applyCoupon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.limit_free = this.limitFree;
        builder.marketing_hint = this.marketingHint;
        builder.marketing_tag = Internal.copyOf("marketingTag", this.marketingTag);
        builder.apply_coupon = this.applyCoupon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.limitFree != null) {
            sb.append(", limit_free=");
            sb.append(this.limitFree);
        }
        if (this.marketingHint != null) {
            sb.append(", marketing_hint=");
            sb.append(this.marketingHint);
        }
        List<String> list = this.marketingTag;
        if (list != null && !list.isEmpty()) {
            sb.append(", marketing_tag=");
            sb.append(this.marketingTag);
        }
        if (this.applyCoupon != null) {
            sb.append(", apply_coupon=");
            sb.append(this.applyCoupon);
        }
        sb.replace(0, 2, "MarketingInfo{");
        sb.append('}');
        return sb.toString();
    }

    public MarketingInfo(Parcel parcel) {
        super(parcel);
        this.limitFree = (LimitFreeStruct) parcel.readParcelable(LimitFreeStruct.class.getClassLoader());
        this.marketingHint = (MarketingHint) parcel.readParcelable(MarketingHint.class.getClassLoader());
        this.marketingTag = parcel.createStringArrayList();
        this.applyCoupon = (ApplyCouponStruct) parcel.readParcelable(ApplyCouponStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarketingInfo)) {
            return false;
        }
        MarketingInfo marketingInfo = (MarketingInfo) obj;
        if (unknownFields().equals(marketingInfo.unknownFields()) && Internal.equals(this.limitFree, marketingInfo.limitFree) && Internal.equals(this.marketingHint, marketingInfo.marketingHint) && Internal.equals(this.marketingTag, marketingInfo.marketingTag) && Internal.equals(this.applyCoupon, marketingInfo.applyCoupon)) {
            return true;
        }
        return false;
    }

    public MarketingInfo(LimitFreeStruct limitFreeStruct, MarketingHint marketingHint, List<String> list, ApplyCouponStruct applyCouponStruct) {
        this(limitFreeStruct, marketingHint, list, applyCouponStruct, ByteString.EMPTY);
    }

    public MarketingInfo(LimitFreeStruct limitFreeStruct, MarketingHint marketingHint, List<String> list, ApplyCouponStruct applyCouponStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.limitFree = limitFreeStruct;
        this.marketingHint = marketingHint;
        this.marketingTag = Internal.immutableCopyOf("marketingTag", list);
        this.applyCoupon = applyCouponStruct;
    }
}
