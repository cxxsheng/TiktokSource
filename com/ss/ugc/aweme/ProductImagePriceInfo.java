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

/* loaded from: classes49.dex */
public final class ProductImagePriceInfo extends Message<ProductImagePriceInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("anchor_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long anchorType;

    @SerializedName("comment_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long commentCount;

    @SerializedName("commodity_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String commodityId;

    @SerializedName("commodity_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long commodityType;

    @SerializedName("header")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String header;

    @SerializedName("max_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long maxPrice;

    @SerializedName("min_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long minPrice;

    @SerializedName("product_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long productId;

    @SerializedName("sales_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String salesDesc;
    public static final Parcelable.Creator<ProductImagePriceInfo> CREATOR = new C445510HSg(ProductImagePriceInfo.class);
    public static final ProtoAdapter<ProductImagePriceInfo> ADAPTER = new ProtoAdapter_ProductImagePriceInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.productId);
        parcel.writeLong(this.minPrice);
        parcel.writeString(this.header);
        parcel.writeString(this.commodityId);
        parcel.writeLong(this.commodityType);
        parcel.writeLong(this.anchorType);
        parcel.writeLong(this.maxPrice);
        parcel.writeLong(this.commentCount);
        parcel.writeString(this.salesDesc);
    }

    public static final class ProtoAdapter_ProductImagePriceInfo extends ProtoAdapter<ProductImagePriceInfo> {
        public ProtoAdapter_ProductImagePriceInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ProductImagePriceInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ProductImagePriceInfo productImagePriceInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(productImagePriceInfo.productId)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(productImagePriceInfo.minPrice));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, productImagePriceInfo.header) + protoAdapter2.encodedSizeWithTag(4, productImagePriceInfo.commodityId) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(productImagePriceInfo.commodityType)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(productImagePriceInfo.anchorType)) + protoAdapter.encodedSizeWithTag(7, Long.valueOf(productImagePriceInfo.maxPrice)) + protoAdapter.encodedSizeWithTag(8, Long.valueOf(productImagePriceInfo.commentCount)) + protoAdapter2.encodedSizeWithTag(9, productImagePriceInfo.salesDesc) + productImagePriceInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ProductImagePriceInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.product_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.min_price(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.header(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.commodity_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.commodity_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.anchor_type(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.max_price(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.comment_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.sales_desc(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ProductImagePriceInfo productImagePriceInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(productImagePriceInfo.productId));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(productImagePriceInfo.minPrice));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, productImagePriceInfo.header);
            protoAdapter2.encodeWithTag(protoWriter, 4, productImagePriceInfo.commodityId);
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(productImagePriceInfo.commodityType));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(productImagePriceInfo.anchorType));
            protoAdapter.encodeWithTag(protoWriter, 7, Long.valueOf(productImagePriceInfo.maxPrice));
            protoAdapter.encodeWithTag(protoWriter, 8, Long.valueOf(productImagePriceInfo.commentCount));
            protoAdapter2.encodeWithTag(protoWriter, 9, productImagePriceInfo.salesDesc);
            protoWriter.writeBytes(productImagePriceInfo.unknownFields());
        }
    }

    public ProductImagePriceInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ProductImagePriceInfo, Builder> {
        public long anchor_type;
        public long comment_count;
        public String commodity_id;
        public long commodity_type;
        public String header;
        public long max_price;
        public long min_price;
        public long product_id;
        public String sales_desc;

        @Override // com.squareup.wire.Message.Builder
        public ProductImagePriceInfo build() {
            return new ProductImagePriceInfo(Long.valueOf(this.product_id), Long.valueOf(this.min_price), this.header, this.commodity_id, Long.valueOf(this.commodity_type), Long.valueOf(this.anchor_type), Long.valueOf(this.max_price), Long.valueOf(this.comment_count), this.sales_desc, buildUnknownFields());
        }

        public Builder commodity_id(String str) {
            this.commodity_id = str;
            return this;
        }

        public Builder header(String str) {
            this.header = str;
            return this;
        }

        public Builder sales_desc(String str) {
            this.sales_desc = str;
            return this;
        }

        public Builder anchor_type(Long l) {
            if (l == null) {
                return this;
            }
            this.anchor_type = l.longValue();
            return this;
        }

        public Builder comment_count(Long l) {
            if (l == null) {
                return this;
            }
            this.comment_count = l.longValue();
            return this;
        }

        public Builder commodity_type(Long l) {
            if (l == null) {
                return this;
            }
            this.commodity_type = l.longValue();
            return this;
        }

        public Builder max_price(Long l) {
            if (l == null) {
                return this;
            }
            this.max_price = l.longValue();
            return this;
        }

        public Builder min_price(Long l) {
            if (l == null) {
                return this;
            }
            this.min_price = l.longValue();
            return this;
        }

        public Builder product_id(Long l) {
            if (l == null) {
                return this;
            }
            this.product_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.product_id = this.productId;
        builder.min_price = this.minPrice;
        builder.header = this.header;
        builder.commodity_id = this.commodityId;
        builder.commodity_type = this.commodityType;
        builder.anchor_type = this.anchorType;
        builder.max_price = this.maxPrice;
        builder.comment_count = this.commentCount;
        builder.sales_desc = this.salesDesc;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.productId), Long.valueOf(this.minPrice), this.header, this.commodityId, Long.valueOf(this.commodityType), Long.valueOf(this.anchorType), Long.valueOf(this.maxPrice), Long.valueOf(this.commentCount), this.salesDesc);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", product_id=");
        sb.append(this.productId);
        sb.append(", min_price=");
        sb.append(this.minPrice);
        if (this.header != null) {
            sb.append(", header=");
            sb.append(this.header);
        }
        if (this.commodityId != null) {
            sb.append(", commodity_id=");
            sb.append(this.commodityId);
        }
        sb.append(", commodity_type=");
        sb.append(this.commodityType);
        sb.append(", anchor_type=");
        sb.append(this.anchorType);
        sb.append(", max_price=");
        sb.append(this.maxPrice);
        sb.append(", comment_count=");
        sb.append(this.commentCount);
        if (this.salesDesc != null) {
            sb.append(", sales_desc=");
            sb.append(this.salesDesc);
        }
        sb.replace(0, 2, "ProductImagePriceInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ProductImagePriceInfo(Parcel parcel) {
        super(parcel);
        this.productId = parcel.readLong();
        this.minPrice = parcel.readLong();
        this.header = parcel.readString();
        this.commodityId = parcel.readString();
        this.commodityType = parcel.readLong();
        this.anchorType = parcel.readLong();
        this.maxPrice = parcel.readLong();
        this.commentCount = parcel.readLong();
        this.salesDesc = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ProductImagePriceInfo)) {
            return false;
        }
        ProductImagePriceInfo productImagePriceInfo = (ProductImagePriceInfo) obj;
        if (unknownFields().equals(productImagePriceInfo.unknownFields()) && Internal.equals(Long.valueOf(this.productId), Long.valueOf(productImagePriceInfo.productId)) && Internal.equals(Long.valueOf(this.minPrice), Long.valueOf(productImagePriceInfo.minPrice)) && Internal.equals(this.header, productImagePriceInfo.header) && Internal.equals(this.commodityId, productImagePriceInfo.commodityId) && Internal.equals(Long.valueOf(this.commodityType), Long.valueOf(productImagePriceInfo.commodityType)) && Internal.equals(Long.valueOf(this.anchorType), Long.valueOf(productImagePriceInfo.anchorType)) && Internal.equals(Long.valueOf(this.maxPrice), Long.valueOf(productImagePriceInfo.maxPrice)) && Internal.equals(Long.valueOf(this.commentCount), Long.valueOf(productImagePriceInfo.commentCount)) && Internal.equals(this.salesDesc, productImagePriceInfo.salesDesc)) {
            return true;
        }
        return false;
    }

    public ProductImagePriceInfo(Long l, Long l2, String str, String str2, Long l3, Long l4, Long l5, Long l6, String str3) {
        this(l, l2, str, str2, l3, l4, l5, l6, str3, ByteString.EMPTY);
    }

    public ProductImagePriceInfo(Long l, Long l2, String str, String str2, Long l3, Long l4, Long l5, Long l6, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.productId = l.longValue();
        this.minPrice = l2.longValue();
        this.header = str;
        this.commodityId = str2;
        this.commodityType = l3.longValue();
        this.anchorType = l4.longValue();
        this.maxPrice = l5.longValue();
        this.commentCount = l6.longValue();
        this.salesDesc = str3;
    }
}
