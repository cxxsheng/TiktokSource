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
public final class ProductTagInteractionStickerStruct extends Message<ProductTagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("product_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String productId;

    @SerializedName("schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String schema;
    public static final Parcelable.Creator<ProductTagInteractionStickerStruct> CREATOR = new C445510HSg(ProductTagInteractionStickerStruct.class);
    public static final ProtoAdapter<ProductTagInteractionStickerStruct> ADAPTER = new ProtoAdapter_ProductTagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.productId);
        parcel.writeString(this.schema);
    }

    public static final class ProtoAdapter_ProductTagInteractionStickerStruct extends ProtoAdapter<ProductTagInteractionStickerStruct> {
        public ProtoAdapter_ProductTagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, ProductTagInteractionStickerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProductTagInteractionStickerStruct productTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, productTagInteractionStickerStruct.productId) + protoAdapter.encodedSizeWithTag(2, productTagInteractionStickerStruct.schema) + productTagInteractionStickerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProductTagInteractionStickerStruct decode(ProtoReader protoReader) {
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
                            builder.schema(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.product_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ProductTagInteractionStickerStruct productTagInteractionStickerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, productTagInteractionStickerStruct.productId);
            protoAdapter.encodeWithTag(protoWriter, 2, productTagInteractionStickerStruct.schema);
            protoWriter.writeBytes(productTagInteractionStickerStruct.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ProductTagInteractionStickerStruct, Builder> {
        public String product_id;
        public String schema;

        @Override // com.squareup.wire.Message.Builder
        public ProductTagInteractionStickerStruct build() {
            return new ProductTagInteractionStickerStruct(this.product_id, this.schema, buildUnknownFields());
        }

        public Builder product_id(String str) {
            this.product_id = str;
            return this;
        }

        public Builder schema(String str) {
            this.schema = str;
            return this;
        }
    }

    public ProductTagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product_id = this.productId;
        builder.schema = this.schema;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.productId, this.schema);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.productId != null) {
            sb.append(", product_id=");
            sb.append(this.productId);
        }
        if (this.schema != null) {
            sb.append(", schema=");
            sb.append(this.schema);
        }
        sb.replace(0, 2, "ProductTagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public ProductTagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.productId = parcel.readString();
        this.schema = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductTagInteractionStickerStruct)) {
            return false;
        }
        ProductTagInteractionStickerStruct productTagInteractionStickerStruct = (ProductTagInteractionStickerStruct) obj;
        if (unknownFields().equals(productTagInteractionStickerStruct.unknownFields()) && Internal.equals(this.productId, productTagInteractionStickerStruct.productId) && Internal.equals(this.schema, productTagInteractionStickerStruct.schema)) {
            return true;
        }
        return false;
    }

    public ProductTagInteractionStickerStruct(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public ProductTagInteractionStickerStruct(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.productId = str;
        this.schema = str2;
    }
}
