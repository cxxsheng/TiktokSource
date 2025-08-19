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
public final class SpecialImageStruct extends Message<SpecialImageStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("desc_info")
    @WireField(adapter = "com.ss.ugc.aweme.ImageDescInfo#ADAPTER", tag = 1)
    public ImageDescInfo descInfo;

    @SerializedName("detail_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String detailSchema;

    @SerializedName("extra_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String extraInfo;

    @SerializedName("image_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int imageType;

    @SerializedName("life_card_trans_image_info")
    @WireField(adapter = "com.ss.ugc.aweme.LifeCardTransImageInfoStruct#ADAPTER", tag = 8)
    public LifeCardTransImageInfoStruct lifeCardTransImageInfo;

    @SerializedName("life_evaluation_info")
    @WireField(adapter = "com.ss.ugc.aweme.LifeEvaluationImageInfo#ADAPTER", tag = 5)
    public LifeEvaluationImageInfo lifeEvaluationInfo;

    @SerializedName("product_comment")
    @WireField(adapter = "com.ss.ugc.aweme.ProductCommentImageInfo#ADAPTER", tag = 7)
    public ProductCommentImageInfo productComment;

    @SerializedName("product_info")
    @WireField(adapter = "com.ss.ugc.aweme.ProductImagePriceInfo#ADAPTER", tag = 2)
    public ProductImagePriceInfo productInfo;
    public static final Parcelable.Creator<SpecialImageStruct> CREATOR = new C445510HSg(SpecialImageStruct.class);
    public static final ProtoAdapter<SpecialImageStruct> ADAPTER = new ProtoAdapter_SpecialImageStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.descInfo, i);
        parcel.writeParcelable(this.productInfo, i);
        parcel.writeString(this.detailSchema);
        parcel.writeInt(this.imageType);
        parcel.writeParcelable(this.lifeEvaluationInfo, i);
        parcel.writeString(this.extraInfo);
        parcel.writeParcelable(this.productComment, i);
        parcel.writeParcelable(this.lifeCardTransImageInfo, i);
    }

    public static final class ProtoAdapter_SpecialImageStruct extends ProtoAdapter<SpecialImageStruct> {
        public ProtoAdapter_SpecialImageStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SpecialImageStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SpecialImageStruct specialImageStruct) {
            int iEncodedSizeWithTag = ImageDescInfo.ADAPTER.encodedSizeWithTag(1, specialImageStruct.descInfo) + ProductImagePriceInfo.ADAPTER.encodedSizeWithTag(2, specialImageStruct.productInfo);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, specialImageStruct.detailSchema) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(specialImageStruct.imageType)) + LifeEvaluationImageInfo.ADAPTER.encodedSizeWithTag(5, specialImageStruct.lifeEvaluationInfo) + protoAdapter.encodedSizeWithTag(6, specialImageStruct.extraInfo) + ProductCommentImageInfo.ADAPTER.encodedSizeWithTag(7, specialImageStruct.productComment) + LifeCardTransImageInfoStruct.ADAPTER.encodedSizeWithTag(8, specialImageStruct.lifeCardTransImageInfo) + specialImageStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SpecialImageStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.desc_info(ImageDescInfo.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.product_info(ProductImagePriceInfo.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.detail_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.image_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.life_evaluation_info(LifeEvaluationImageInfo.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.product_comment(ProductCommentImageInfo.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.life_card_trans_image_info(LifeCardTransImageInfoStruct.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SpecialImageStruct specialImageStruct) {
            ImageDescInfo.ADAPTER.encodeWithTag(protoWriter, 1, specialImageStruct.descInfo);
            ProductImagePriceInfo.ADAPTER.encodeWithTag(protoWriter, 2, specialImageStruct.productInfo);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 3, specialImageStruct.detailSchema);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(specialImageStruct.imageType));
            LifeEvaluationImageInfo.ADAPTER.encodeWithTag(protoWriter, 5, specialImageStruct.lifeEvaluationInfo);
            protoAdapter.encodeWithTag(protoWriter, 6, specialImageStruct.extraInfo);
            ProductCommentImageInfo.ADAPTER.encodeWithTag(protoWriter, 7, specialImageStruct.productComment);
            LifeCardTransImageInfoStruct.ADAPTER.encodeWithTag(protoWriter, 8, specialImageStruct.lifeCardTransImageInfo);
            protoWriter.writeBytes(specialImageStruct.unknownFields());
        }
    }

    public SpecialImageStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SpecialImageStruct, Builder> {
        public ImageDescInfo desc_info;
        public String detail_schema;
        public String extra_info;
        public int image_type;
        public LifeCardTransImageInfoStruct life_card_trans_image_info;
        public LifeEvaluationImageInfo life_evaluation_info;
        public ProductCommentImageInfo product_comment;
        public ProductImagePriceInfo product_info;

        @Override // com.squareup.wire.Message.Builder
        public SpecialImageStruct build() {
            return new SpecialImageStruct(this.desc_info, this.product_info, this.detail_schema, Integer.valueOf(this.image_type), this.life_evaluation_info, this.extra_info, this.product_comment, this.life_card_trans_image_info, buildUnknownFields());
        }

        public Builder desc_info(ImageDescInfo imageDescInfo) {
            this.desc_info = imageDescInfo;
            return this;
        }

        public Builder detail_schema(String str) {
            this.detail_schema = str;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder life_card_trans_image_info(LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct) {
            this.life_card_trans_image_info = lifeCardTransImageInfoStruct;
            return this;
        }

        public Builder life_evaluation_info(LifeEvaluationImageInfo lifeEvaluationImageInfo) {
            this.life_evaluation_info = lifeEvaluationImageInfo;
            return this;
        }

        public Builder product_comment(ProductCommentImageInfo productCommentImageInfo) {
            this.product_comment = productCommentImageInfo;
            return this;
        }

        public Builder product_info(ProductImagePriceInfo productImagePriceInfo) {
            this.product_info = productImagePriceInfo;
            return this;
        }

        public Builder image_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.image_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.desc_info = this.descInfo;
        builder.product_info = this.productInfo;
        builder.detail_schema = this.detailSchema;
        builder.image_type = this.imageType;
        builder.life_evaluation_info = this.lifeEvaluationInfo;
        builder.extra_info = this.extraInfo;
        builder.product_comment = this.productComment;
        builder.life_card_trans_image_info = this.lifeCardTransImageInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.descInfo, this.productInfo, this.detailSchema, Integer.valueOf(this.imageType), this.lifeEvaluationInfo, this.extraInfo, this.productComment, this.lifeCardTransImageInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.descInfo != null) {
            sb.append(", desc_info=");
            sb.append(this.descInfo);
        }
        if (this.productInfo != null) {
            sb.append(", product_info=");
            sb.append(this.productInfo);
        }
        if (this.detailSchema != null) {
            sb.append(", detail_schema=");
            sb.append(this.detailSchema);
        }
        sb.append(", image_type=");
        sb.append(this.imageType);
        if (this.lifeEvaluationInfo != null) {
            sb.append(", life_evaluation_info=");
            sb.append(this.lifeEvaluationInfo);
        }
        if (this.extraInfo != null) {
            sb.append(", extra_info=");
            sb.append(this.extraInfo);
        }
        if (this.productComment != null) {
            sb.append(", product_comment=");
            sb.append(this.productComment);
        }
        if (this.lifeCardTransImageInfo != null) {
            sb.append(", life_card_trans_image_info=");
            sb.append(this.lifeCardTransImageInfo);
        }
        sb.replace(0, 2, "SpecialImageStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SpecialImageStruct(Parcel parcel) {
        super(parcel);
        this.descInfo = (ImageDescInfo) parcel.readParcelable(ImageDescInfo.class.getClassLoader());
        this.productInfo = (ProductImagePriceInfo) parcel.readParcelable(ProductImagePriceInfo.class.getClassLoader());
        this.detailSchema = parcel.readString();
        this.imageType = parcel.readInt();
        this.lifeEvaluationInfo = (LifeEvaluationImageInfo) parcel.readParcelable(LifeEvaluationImageInfo.class.getClassLoader());
        this.extraInfo = parcel.readString();
        this.productComment = (ProductCommentImageInfo) parcel.readParcelable(ProductCommentImageInfo.class.getClassLoader());
        this.lifeCardTransImageInfo = (LifeCardTransImageInfoStruct) parcel.readParcelable(LifeCardTransImageInfoStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SpecialImageStruct)) {
            return false;
        }
        SpecialImageStruct specialImageStruct = (SpecialImageStruct) obj;
        if (unknownFields().equals(specialImageStruct.unknownFields()) && Internal.equals(this.descInfo, specialImageStruct.descInfo) && Internal.equals(this.productInfo, specialImageStruct.productInfo) && Internal.equals(this.detailSchema, specialImageStruct.detailSchema) && Internal.equals(Integer.valueOf(this.imageType), Integer.valueOf(specialImageStruct.imageType)) && Internal.equals(this.lifeEvaluationInfo, specialImageStruct.lifeEvaluationInfo) && Internal.equals(this.extraInfo, specialImageStruct.extraInfo) && Internal.equals(this.productComment, specialImageStruct.productComment) && Internal.equals(this.lifeCardTransImageInfo, specialImageStruct.lifeCardTransImageInfo)) {
            return true;
        }
        return false;
    }

    public SpecialImageStruct(ImageDescInfo imageDescInfo, ProductImagePriceInfo productImagePriceInfo, String str, Integer num, LifeEvaluationImageInfo lifeEvaluationImageInfo, String str2, ProductCommentImageInfo productCommentImageInfo, LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct) {
        this(imageDescInfo, productImagePriceInfo, str, num, lifeEvaluationImageInfo, str2, productCommentImageInfo, lifeCardTransImageInfoStruct, ByteString.EMPTY);
    }

    public SpecialImageStruct(ImageDescInfo imageDescInfo, ProductImagePriceInfo productImagePriceInfo, String str, Integer num, LifeEvaluationImageInfo lifeEvaluationImageInfo, String str2, ProductCommentImageInfo productCommentImageInfo, LifeCardTransImageInfoStruct lifeCardTransImageInfoStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.descInfo = imageDescInfo;
        this.productInfo = productImagePriceInfo;
        this.detailSchema = str;
        this.imageType = num.intValue();
        this.lifeEvaluationInfo = lifeEvaluationImageInfo;
        this.extraInfo = str2;
        this.productComment = productCommentImageInfo;
        this.lifeCardTransImageInfo = lifeCardTransImageInfoStruct;
    }
}
