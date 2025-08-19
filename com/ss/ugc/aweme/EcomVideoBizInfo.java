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
public final class EcomVideoBizInfo extends Message<EcomVideoBizInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ecom_video_product_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String ecomVideoProductIds;

    @SerializedName("ecom_video_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int ecomVideoType;

    @SerializedName("ecom_window_product_ids")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String ecomWindowProductIds;
    public static final Parcelable.Creator<EcomVideoBizInfo> CREATOR = new C445510HSg(EcomVideoBizInfo.class);
    public static final ProtoAdapter<EcomVideoBizInfo> ADAPTER = new ProtoAdapter_EcomVideoBizInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.ecomVideoType);
        parcel.writeString(this.ecomVideoProductIds);
        parcel.writeString(this.ecomWindowProductIds);
    }

    public static final class ProtoAdapter_EcomVideoBizInfo extends ProtoAdapter<EcomVideoBizInfo> {
        public ProtoAdapter_EcomVideoBizInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, EcomVideoBizInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EcomVideoBizInfo ecomVideoBizInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(ecomVideoBizInfo.ecomVideoType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, ecomVideoBizInfo.ecomVideoProductIds) + protoAdapter.encodedSizeWithTag(3, ecomVideoBizInfo.ecomWindowProductIds) + ecomVideoBizInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EcomVideoBizInfo decode(ProtoReader protoReader) {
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
                                builder.ecom_window_product_ids(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.ecom_video_product_ids(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.ecom_video_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EcomVideoBizInfo ecomVideoBizInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(ecomVideoBizInfo.ecomVideoType));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, ecomVideoBizInfo.ecomVideoProductIds);
            protoAdapter.encodeWithTag(protoWriter, 3, ecomVideoBizInfo.ecomWindowProductIds);
            protoWriter.writeBytes(ecomVideoBizInfo.unknownFields());
        }
    }

    public EcomVideoBizInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EcomVideoBizInfo, Builder> {
        public String ecom_video_product_ids;
        public int ecom_video_type;
        public String ecom_window_product_ids;

        @Override // com.squareup.wire.Message.Builder
        public EcomVideoBizInfo build() {
            return new EcomVideoBizInfo(Integer.valueOf(this.ecom_video_type), this.ecom_video_product_ids, this.ecom_window_product_ids, buildUnknownFields());
        }

        public Builder ecom_video_product_ids(String str) {
            this.ecom_video_product_ids = str;
            return this;
        }

        public Builder ecom_window_product_ids(String str) {
            this.ecom_window_product_ids = str;
            return this;
        }

        public Builder ecom_video_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.ecom_video_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ecom_video_type = this.ecomVideoType;
        builder.ecom_video_product_ids = this.ecomVideoProductIds;
        builder.ecom_window_product_ids = this.ecomWindowProductIds;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.ecomVideoType), this.ecomVideoProductIds, this.ecomWindowProductIds);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", ecom_video_type=");
        sb.append(this.ecomVideoType);
        if (this.ecomVideoProductIds != null) {
            sb.append(", ecom_video_product_ids=");
            sb.append(this.ecomVideoProductIds);
        }
        if (this.ecomWindowProductIds != null) {
            sb.append(", ecom_window_product_ids=");
            sb.append(this.ecomWindowProductIds);
        }
        sb.replace(0, 2, "EcomVideoBizInfo{");
        sb.append('}');
        return sb.toString();
    }

    public EcomVideoBizInfo(Parcel parcel) {
        super(parcel);
        this.ecomVideoType = parcel.readInt();
        this.ecomVideoProductIds = parcel.readString();
        this.ecomWindowProductIds = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EcomVideoBizInfo)) {
            return false;
        }
        EcomVideoBizInfo ecomVideoBizInfo = (EcomVideoBizInfo) obj;
        if (unknownFields().equals(ecomVideoBizInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.ecomVideoType), Integer.valueOf(ecomVideoBizInfo.ecomVideoType)) && Internal.equals(this.ecomVideoProductIds, ecomVideoBizInfo.ecomVideoProductIds) && Internal.equals(this.ecomWindowProductIds, ecomVideoBizInfo.ecomWindowProductIds)) {
            return true;
        }
        return false;
    }

    public EcomVideoBizInfo(Integer num, String str, String str2) {
        this(num, str, str2, ByteString.EMPTY);
    }

    public EcomVideoBizInfo(Integer num, String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ecomVideoType = num.intValue();
        this.ecomVideoProductIds = str;
        this.ecomWindowProductIds = str2;
    }
}
