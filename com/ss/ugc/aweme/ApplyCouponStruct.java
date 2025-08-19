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
public final class ApplyCouponStruct extends Message<ApplyCouponStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("can_apply_coupon")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean canApplyCoupon;
    public static final Parcelable.Creator<ApplyCouponStruct> CREATOR = new C445510HSg(ApplyCouponStruct.class);
    public static final ProtoAdapter<ApplyCouponStruct> ADAPTER = new ProtoAdapter_ApplyCouponStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.canApplyCoupon ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_ApplyCouponStruct extends ProtoAdapter<ApplyCouponStruct> {
        public ProtoAdapter_ApplyCouponStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ApplyCouponStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ApplyCouponStruct applyCouponStruct) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(applyCouponStruct.canApplyCoupon)) + applyCouponStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ApplyCouponStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.can_apply_coupon(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ApplyCouponStruct applyCouponStruct) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(applyCouponStruct.canApplyCoupon));
            protoWriter.writeBytes(applyCouponStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ApplyCouponStruct, Builder> {
        public boolean can_apply_coupon;

        @Override // com.squareup.wire.Message.Builder
        public ApplyCouponStruct build() {
            return new ApplyCouponStruct(Boolean.valueOf(this.can_apply_coupon), buildUnknownFields());
        }

        public Builder can_apply_coupon(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.can_apply_coupon = bool.booleanValue();
            return this;
        }
    }

    public ApplyCouponStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.canApplyCoupon));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.can_apply_coupon = this.canApplyCoupon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", can_apply_coupon=");
        sb.append(this.canApplyCoupon);
        sb.replace(0, 2, "ApplyCouponStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ApplyCouponStruct(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public ApplyCouponStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.canApplyCoupon = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ApplyCouponStruct)) {
            return false;
        }
        ApplyCouponStruct applyCouponStruct = (ApplyCouponStruct) obj;
        if (unknownFields().equals(applyCouponStruct.unknownFields()) && Internal.equals(Boolean.valueOf(this.canApplyCoupon), Boolean.valueOf(applyCouponStruct.canApplyCoupon))) {
            return true;
        }
        return false;
    }

    public ApplyCouponStruct(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.canApplyCoupon = bool.booleanValue();
    }
}
