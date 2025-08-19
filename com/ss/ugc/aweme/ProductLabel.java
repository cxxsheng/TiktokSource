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
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ProductLabel extends Message<ProductLabel, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("attitude_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel attitudeIcon;

    @SerializedName("comment_prefix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String commentPrefix;

    @SerializedName("product_attitude")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String productAttitude;

    @SerializedName("product_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String productName;
    public static final Parcelable.Creator<ProductLabel> CREATOR = new C445510HSg(ProductLabel.class);
    public static final ProtoAdapter<ProductLabel> ADAPTER = new ProtoAdapter_ProductLabel();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.commentPrefix);
        parcel.writeString(this.productName);
        parcel.writeString(this.productAttitude);
        parcel.writeParcelable(this.attitudeIcon, i);
    }

    public static final class ProtoAdapter_ProductLabel extends ProtoAdapter<ProductLabel> {
        public ProtoAdapter_ProductLabel() {
            super(FieldEncoding.LENGTH_DELIMITED, ProductLabel.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProductLabel productLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, productLabel.commentPrefix) + protoAdapter.encodedSizeWithTag(2, productLabel.productName) + protoAdapter.encodedSizeWithTag(3, productLabel.productAttitude) + UrlModel.ADAPTER.encodedSizeWithTag(4, productLabel.attitudeIcon) + productLabel.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProductLabel decode(ProtoReader protoReader) {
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
                                    builder.attitude_icon(UrlModel.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.product_attitude(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.product_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.comment_prefix(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProductLabel productLabel) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, productLabel.commentPrefix);
            protoAdapter.encodeWithTag(protoWriter, 2, productLabel.productName);
            protoAdapter.encodeWithTag(protoWriter, 3, productLabel.productAttitude);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, productLabel.attitudeIcon);
            protoWriter.writeBytes(productLabel.unknownFields());
        }
    }

    public ProductLabel() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ProductLabel, Builder> {
        public UrlModel attitude_icon;
        public String comment_prefix;
        public String product_attitude;
        public String product_name;

        @Override // com.squareup.wire.Message.Builder
        public ProductLabel build() {
            return new ProductLabel(this.comment_prefix, this.product_name, this.product_attitude, this.attitude_icon, buildUnknownFields());
        }

        public Builder attitude_icon(UrlModel urlModel) {
            this.attitude_icon = urlModel;
            return this;
        }

        public Builder comment_prefix(String str) {
            this.comment_prefix = str;
            return this;
        }

        public Builder product_attitude(String str) {
            this.product_attitude = str;
            return this;
        }

        public Builder product_name(String str) {
            this.product_name = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.comment_prefix = this.commentPrefix;
        builder.product_name = this.productName;
        builder.product_attitude = this.productAttitude;
        builder.attitude_icon = this.attitudeIcon;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.commentPrefix, this.productName, this.productAttitude, this.attitudeIcon);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.commentPrefix != null) {
            sb.append(", comment_prefix=");
            sb.append(this.commentPrefix);
        }
        if (this.productName != null) {
            sb.append(", product_name=");
            sb.append(this.productName);
        }
        if (this.productAttitude != null) {
            sb.append(", product_attitude=");
            sb.append(this.productAttitude);
        }
        if (this.attitudeIcon != null) {
            sb.append(", attitude_icon=");
            sb.append(this.attitudeIcon);
        }
        sb.replace(0, 2, "ProductLabel{");
        sb.append('}');
        return sb.toString();
    }

    public ProductLabel(Parcel parcel) {
        super(parcel);
        this.commentPrefix = parcel.readString();
        this.productName = parcel.readString();
        this.productAttitude = parcel.readString();
        this.attitudeIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductLabel)) {
            return false;
        }
        ProductLabel productLabel = (ProductLabel) obj;
        if (unknownFields().equals(productLabel.unknownFields()) && Internal.equals(this.commentPrefix, productLabel.commentPrefix) && Internal.equals(this.productName, productLabel.productName) && Internal.equals(this.productAttitude, productLabel.productAttitude) && Internal.equals(this.attitudeIcon, productLabel.attitudeIcon)) {
            return true;
        }
        return false;
    }

    public ProductLabel(String str, String str2, String str3, UrlModel urlModel) {
        this(str, str2, str3, urlModel, ByteString.EMPTY);
    }

    public ProductLabel(String str, String str2, String str3, UrlModel urlModel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.commentPrefix = str;
        this.productName = str2;
        this.productAttitude = str3;
        this.attitudeIcon = urlModel;
    }
}
