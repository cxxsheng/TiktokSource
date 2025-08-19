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

/* loaded from: classes49.dex */
public final class TagInteractionStickerStruct extends Message<TagInteractionStickerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("ad_tag")
    @WireField(adapter = "com.ss.ugc.aweme.AdTagInteractionStickerStruct#ADAPTER", tag = 10)
    public AdTagInteractionStickerStruct adTag;

    @SerializedName("brand_tag")
    @WireField(adapter = "com.ss.ugc.aweme.BrandTagInteractionStickerStruct#ADAPTER", tag = 8)
    public BrandTagInteractionStickerStruct brandTag;

    @SerializedName("custom_tag")
    @WireField(adapter = "com.ss.ugc.aweme.CustomTagInteractionStickerStruct#ADAPTER", tag = 4)
    public CustomTagInteractionStickerStruct customTag;

    @SerializedName("life_card_tag")
    @WireField(adapter = "com.ss.ugc.aweme.LifeCardTagInteractionStickerStruct#ADAPTER", tag = 11)
    public LifeCardTagInteractionStickerStruct lifeCardTag;

    @SerializedName("orientation")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int orientation;

    @SerializedName("poi_tag")
    @WireField(adapter = "com.ss.ugc.aweme.PoiTagInteractionStickerStruct#ADAPTER", tag = 6)
    public PoiTagInteractionStickerStruct poiTag;

    @SerializedName("product_tag")
    @WireField(adapter = "com.ss.ugc.aweme.ProductTagInteractionStickerStruct#ADAPTER", tag = 7)
    public ProductTagInteractionStickerStruct productTag;

    @SerializedName("shoot_position_tag")
    @WireField(adapter = "com.ss.ugc.aweme.ShootPositionTagInteractionStickerStruct#ADAPTER", tag = 12)
    public ShootPositionTagInteractionStickerStruct shootPositionTag;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String subTitle;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String title;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int type;

    @SerializedName("user_tag")
    @WireField(adapter = "com.ss.ugc.aweme.UserTagInteractionStickerStruct#ADAPTER", tag = 5)
    public UserTagInteractionStickerStruct userTag;
    public static final Parcelable.Creator<TagInteractionStickerStruct> CREATOR = new C445510HSg(TagInteractionStickerStruct.class);
    public static final ProtoAdapter<TagInteractionStickerStruct> ADAPTER = new ProtoAdapter_TagInteractionStickerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.type);
        parcel.writeInt(this.orientation);
        parcel.writeString(this.title);
        parcel.writeParcelable(this.customTag, i);
        parcel.writeParcelable(this.userTag, i);
        parcel.writeParcelable(this.poiTag, i);
        parcel.writeParcelable(this.productTag, i);
        parcel.writeParcelable(this.brandTag, i);
        parcel.writeString(this.subTitle);
        parcel.writeParcelable(this.adTag, i);
        parcel.writeParcelable(this.lifeCardTag, i);
        parcel.writeParcelable(this.shootPositionTag, i);
    }

    public static final class ProtoAdapter_TagInteractionStickerStruct extends ProtoAdapter<TagInteractionStickerStruct> {
        public ProtoAdapter_TagInteractionStickerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, TagInteractionStickerStruct.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TagInteractionStickerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.orientation(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.custom_tag(CustomTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.user_tag(UserTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.poi_tag(PoiTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 7:
                            builder.product_tag(ProductTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 8:
                            builder.brand_tag(BrandTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.ad_tag(AdTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 11:
                            builder.life_card_tag(LifeCardTagInteractionStickerStruct.ADAPTER.decode(protoReader));
                            break;
                        case 12:
                            builder.shoot_position_tag(ShootPositionTagInteractionStickerStruct.ADAPTER.decode(protoReader));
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
        public int encodedSize(TagInteractionStickerStruct tagInteractionStickerStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(tagInteractionStickerStruct.type)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(tagInteractionStickerStruct.orientation));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, tagInteractionStickerStruct.title) + CustomTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(4, tagInteractionStickerStruct.customTag) + UserTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(5, tagInteractionStickerStruct.userTag) + PoiTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(6, tagInteractionStickerStruct.poiTag) + ProductTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(7, tagInteractionStickerStruct.productTag) + BrandTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(8, tagInteractionStickerStruct.brandTag) + protoAdapter2.encodedSizeWithTag(9, tagInteractionStickerStruct.subTitle) + AdTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(10, tagInteractionStickerStruct.adTag) + LifeCardTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(11, tagInteractionStickerStruct.lifeCardTag) + ShootPositionTagInteractionStickerStruct.ADAPTER.encodedSizeWithTag(12, tagInteractionStickerStruct.shootPositionTag) + tagInteractionStickerStruct.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TagInteractionStickerStruct tagInteractionStickerStruct) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(tagInteractionStickerStruct.type));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(tagInteractionStickerStruct.orientation));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, tagInteractionStickerStruct.title);
            CustomTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 4, tagInteractionStickerStruct.customTag);
            UserTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 5, tagInteractionStickerStruct.userTag);
            PoiTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 6, tagInteractionStickerStruct.poiTag);
            ProductTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 7, tagInteractionStickerStruct.productTag);
            BrandTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 8, tagInteractionStickerStruct.brandTag);
            protoAdapter2.encodeWithTag(protoWriter, 9, tagInteractionStickerStruct.subTitle);
            AdTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 10, tagInteractionStickerStruct.adTag);
            LifeCardTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 11, tagInteractionStickerStruct.lifeCardTag);
            ShootPositionTagInteractionStickerStruct.ADAPTER.encodeWithTag(protoWriter, 12, tagInteractionStickerStruct.shootPositionTag);
            protoWriter.writeBytes(tagInteractionStickerStruct.unknownFields());
        }
    }

    public TagInteractionStickerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TagInteractionStickerStruct, Builder> {
        public AdTagInteractionStickerStruct ad_tag;
        public BrandTagInteractionStickerStruct brand_tag;
        public CustomTagInteractionStickerStruct custom_tag;
        public LifeCardTagInteractionStickerStruct life_card_tag;
        public int orientation;
        public PoiTagInteractionStickerStruct poi_tag;
        public ProductTagInteractionStickerStruct product_tag;
        public ShootPositionTagInteractionStickerStruct shoot_position_tag;
        public String sub_title;
        public String title;
        public int type;
        public UserTagInteractionStickerStruct user_tag;

        @Override // com.squareup.wire.Message.Builder
        public TagInteractionStickerStruct build() {
            return new TagInteractionStickerStruct(Integer.valueOf(this.type), Integer.valueOf(this.orientation), this.title, this.custom_tag, this.user_tag, this.poi_tag, this.product_tag, this.brand_tag, this.sub_title, this.ad_tag, this.life_card_tag, this.shoot_position_tag, buildUnknownFields());
        }

        public Builder ad_tag(AdTagInteractionStickerStruct adTagInteractionStickerStruct) {
            this.ad_tag = adTagInteractionStickerStruct;
            return this;
        }

        public Builder brand_tag(BrandTagInteractionStickerStruct brandTagInteractionStickerStruct) {
            this.brand_tag = brandTagInteractionStickerStruct;
            return this;
        }

        public Builder custom_tag(CustomTagInteractionStickerStruct customTagInteractionStickerStruct) {
            this.custom_tag = customTagInteractionStickerStruct;
            return this;
        }

        public Builder life_card_tag(LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct) {
            this.life_card_tag = lifeCardTagInteractionStickerStruct;
            return this;
        }

        public Builder poi_tag(PoiTagInteractionStickerStruct poiTagInteractionStickerStruct) {
            this.poi_tag = poiTagInteractionStickerStruct;
            return this;
        }

        public Builder product_tag(ProductTagInteractionStickerStruct productTagInteractionStickerStruct) {
            this.product_tag = productTagInteractionStickerStruct;
            return this;
        }

        public Builder shoot_position_tag(ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct) {
            this.shoot_position_tag = shootPositionTagInteractionStickerStruct;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder user_tag(UserTagInteractionStickerStruct userTagInteractionStickerStruct) {
            this.user_tag = userTagInteractionStickerStruct;
            return this;
        }

        public Builder orientation(Integer num) {
            if (num == null) {
                return this;
            }
            this.orientation = num.intValue();
            return this;
        }

        public Builder type(Integer num) {
            if (num == null) {
                return this;
            }
            this.type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.type = this.type;
        builder.orientation = this.orientation;
        builder.title = this.title;
        builder.custom_tag = this.customTag;
        builder.user_tag = this.userTag;
        builder.poi_tag = this.poiTag;
        builder.product_tag = this.productTag;
        builder.brand_tag = this.brandTag;
        builder.sub_title = this.subTitle;
        builder.ad_tag = this.adTag;
        builder.life_card_tag = this.lifeCardTag;
        builder.shoot_position_tag = this.shootPositionTag;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.type), Integer.valueOf(this.orientation), this.title, this.customTag, this.userTag, this.poiTag, this.productTag, this.brandTag, this.subTitle, this.adTag, this.lifeCardTag, this.shootPositionTag);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", orientation=");
        sb.append(this.orientation);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.customTag != null) {
            sb.append(", custom_tag=");
            sb.append(this.customTag);
        }
        if (this.userTag != null) {
            sb.append(", user_tag=");
            sb.append(this.userTag);
        }
        if (this.poiTag != null) {
            sb.append(", poi_tag=");
            sb.append(this.poiTag);
        }
        if (this.productTag != null) {
            sb.append(", product_tag=");
            sb.append(this.productTag);
        }
        if (this.brandTag != null) {
            sb.append(", brand_tag=");
            sb.append(this.brandTag);
        }
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        if (this.adTag != null) {
            sb.append(", ad_tag=");
            sb.append(this.adTag);
        }
        if (this.lifeCardTag != null) {
            sb.append(", life_card_tag=");
            sb.append(this.lifeCardTag);
        }
        if (this.shootPositionTag != null) {
            sb.append(", shoot_position_tag=");
            sb.append(this.shootPositionTag);
        }
        sb.replace(0, 2, "TagInteractionStickerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public TagInteractionStickerStruct(Parcel parcel) {
        super(parcel);
        this.type = parcel.readInt();
        this.orientation = parcel.readInt();
        this.title = parcel.readString();
        this.customTag = (CustomTagInteractionStickerStruct) parcel.readParcelable(CustomTagInteractionStickerStruct.class.getClassLoader());
        this.userTag = (UserTagInteractionStickerStruct) parcel.readParcelable(UserTagInteractionStickerStruct.class.getClassLoader());
        this.poiTag = (PoiTagInteractionStickerStruct) parcel.readParcelable(PoiTagInteractionStickerStruct.class.getClassLoader());
        this.productTag = (ProductTagInteractionStickerStruct) parcel.readParcelable(ProductTagInteractionStickerStruct.class.getClassLoader());
        this.brandTag = (BrandTagInteractionStickerStruct) parcel.readParcelable(BrandTagInteractionStickerStruct.class.getClassLoader());
        this.subTitle = parcel.readString();
        this.adTag = (AdTagInteractionStickerStruct) parcel.readParcelable(AdTagInteractionStickerStruct.class.getClassLoader());
        this.lifeCardTag = (LifeCardTagInteractionStickerStruct) parcel.readParcelable(LifeCardTagInteractionStickerStruct.class.getClassLoader());
        this.shootPositionTag = (ShootPositionTagInteractionStickerStruct) parcel.readParcelable(ShootPositionTagInteractionStickerStruct.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TagInteractionStickerStruct)) {
            return false;
        }
        TagInteractionStickerStruct tagInteractionStickerStruct = (TagInteractionStickerStruct) obj;
        if (unknownFields().equals(tagInteractionStickerStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.type), Integer.valueOf(tagInteractionStickerStruct.type)) && Internal.equals(Integer.valueOf(this.orientation), Integer.valueOf(tagInteractionStickerStruct.orientation)) && Internal.equals(this.title, tagInteractionStickerStruct.title) && Internal.equals(this.customTag, tagInteractionStickerStruct.customTag) && Internal.equals(this.userTag, tagInteractionStickerStruct.userTag) && Internal.equals(this.poiTag, tagInteractionStickerStruct.poiTag) && Internal.equals(this.productTag, tagInteractionStickerStruct.productTag) && Internal.equals(this.brandTag, tagInteractionStickerStruct.brandTag) && Internal.equals(this.subTitle, tagInteractionStickerStruct.subTitle) && Internal.equals(this.adTag, tagInteractionStickerStruct.adTag) && Internal.equals(this.lifeCardTag, tagInteractionStickerStruct.lifeCardTag) && Internal.equals(this.shootPositionTag, tagInteractionStickerStruct.shootPositionTag)) {
            return true;
        }
        return false;
    }

    public TagInteractionStickerStruct(Integer num, Integer num2, String str, CustomTagInteractionStickerStruct customTagInteractionStickerStruct, UserTagInteractionStickerStruct userTagInteractionStickerStruct, PoiTagInteractionStickerStruct poiTagInteractionStickerStruct, ProductTagInteractionStickerStruct productTagInteractionStickerStruct, BrandTagInteractionStickerStruct brandTagInteractionStickerStruct, String str2, AdTagInteractionStickerStruct adTagInteractionStickerStruct, LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct, ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct) {
        this(num, num2, str, customTagInteractionStickerStruct, userTagInteractionStickerStruct, poiTagInteractionStickerStruct, productTagInteractionStickerStruct, brandTagInteractionStickerStruct, str2, adTagInteractionStickerStruct, lifeCardTagInteractionStickerStruct, shootPositionTagInteractionStickerStruct, ByteString.EMPTY);
    }

    public TagInteractionStickerStruct(Integer num, Integer num2, String str, CustomTagInteractionStickerStruct customTagInteractionStickerStruct, UserTagInteractionStickerStruct userTagInteractionStickerStruct, PoiTagInteractionStickerStruct poiTagInteractionStickerStruct, ProductTagInteractionStickerStruct productTagInteractionStickerStruct, BrandTagInteractionStickerStruct brandTagInteractionStickerStruct, String str2, AdTagInteractionStickerStruct adTagInteractionStickerStruct, LifeCardTagInteractionStickerStruct lifeCardTagInteractionStickerStruct, ShootPositionTagInteractionStickerStruct shootPositionTagInteractionStickerStruct, ByteString byteString) {
        super(ADAPTER, byteString);
        this.type = num.intValue();
        this.orientation = num2.intValue();
        this.title = str;
        this.customTag = customTagInteractionStickerStruct;
        this.userTag = userTagInteractionStickerStruct;
        this.poiTag = poiTagInteractionStickerStruct;
        this.productTag = productTagInteractionStickerStruct;
        this.brandTag = brandTagInteractionStickerStruct;
        this.subTitle = str2;
        this.adTag = adTagInteractionStickerStruct;
        this.lifeCardTag = lifeCardTagInteractionStickerStruct;
        this.shootPositionTag = shootPositionTagInteractionStickerStruct;
    }
}
