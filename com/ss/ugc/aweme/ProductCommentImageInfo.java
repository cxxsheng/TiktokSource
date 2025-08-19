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
public final class ProductCommentImageInfo extends Message<ProductCommentImageInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("comment_attitude")
    @WireField(adapter = "com.ss.ugc.aweme.CommentAttitude#ADAPTER", tag = 1)
    public CommentAttitude commentAttitude;

    @SerializedName("product_label")
    @WireField(adapter = "com.ss.ugc.aweme.ProductLabel#ADAPTER", tag = 2)
    public ProductLabel productLabel;
    public static final Parcelable.Creator<ProductCommentImageInfo> CREATOR = new C445510HSg(ProductCommentImageInfo.class);
    public static final ProtoAdapter<ProductCommentImageInfo> ADAPTER = new ProtoAdapter_ProductCommentImageInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.commentAttitude, i);
        parcel.writeParcelable(this.productLabel, i);
    }

    public static final class ProtoAdapter_ProductCommentImageInfo extends ProtoAdapter<ProductCommentImageInfo> {
        public ProtoAdapter_ProductCommentImageInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ProductCommentImageInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProductCommentImageInfo productCommentImageInfo) {
            return CommentAttitude.ADAPTER.encodedSizeWithTag(1, productCommentImageInfo.commentAttitude) + ProductLabel.ADAPTER.encodedSizeWithTag(2, productCommentImageInfo.productLabel) + productCommentImageInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProductCommentImageInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.product_label(ProductLabel.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.comment_attitude(CommentAttitude.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProductCommentImageInfo productCommentImageInfo) {
            CommentAttitude.ADAPTER.encodeWithTag(protoWriter, 1, productCommentImageInfo.commentAttitude);
            ProductLabel.ADAPTER.encodeWithTag(protoWriter, 2, productCommentImageInfo.productLabel);
            protoWriter.writeBytes(productCommentImageInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProductCommentImageInfo, Builder> {
        public CommentAttitude comment_attitude;
        public ProductLabel product_label;

        @Override // com.squareup.wire.Message.Builder
        public ProductCommentImageInfo build() {
            return new ProductCommentImageInfo(this.comment_attitude, this.product_label, buildUnknownFields());
        }

        public Builder comment_attitude(CommentAttitude commentAttitude) {
            this.comment_attitude = commentAttitude;
            return this;
        }

        public Builder product_label(ProductLabel productLabel) {
            this.product_label = productLabel;
            return this;
        }
    }

    public ProductCommentImageInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.comment_attitude = this.commentAttitude;
        builder.product_label = this.productLabel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.commentAttitude, this.productLabel);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.commentAttitude != null) {
            sb.append(", comment_attitude=");
            sb.append(this.commentAttitude);
        }
        if (this.productLabel != null) {
            sb.append(", product_label=");
            sb.append(this.productLabel);
        }
        sb.replace(0, 2, "ProductCommentImageInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ProductCommentImageInfo(Parcel parcel) {
        super(parcel);
        this.commentAttitude = (CommentAttitude) parcel.readParcelable(CommentAttitude.class.getClassLoader());
        this.productLabel = (ProductLabel) parcel.readParcelable(ProductLabel.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductCommentImageInfo)) {
            return false;
        }
        ProductCommentImageInfo productCommentImageInfo = (ProductCommentImageInfo) obj;
        if (unknownFields().equals(productCommentImageInfo.unknownFields()) && Internal.equals(this.commentAttitude, productCommentImageInfo.commentAttitude) && Internal.equals(this.productLabel, productCommentImageInfo.productLabel)) {
            return true;
        }
        return false;
    }

    public ProductCommentImageInfo(CommentAttitude commentAttitude, ProductLabel productLabel) {
        this(commentAttitude, productLabel, ByteString.EMPTY);
    }

    public ProductCommentImageInfo(CommentAttitude commentAttitude, ProductLabel productLabel, ByteString byteString) {
        super(ADAPTER, byteString);
        this.commentAttitude = commentAttitude;
        this.productLabel = productLabel;
    }
}
