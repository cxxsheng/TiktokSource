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
public final class PoiDouDiscountRankInfoStruct extends Message<PoiDouDiscountRankInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("category_icon")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 3)
    public UrlModel categoryIcon;

    @SerializedName("category_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String categoryName;

    @SerializedName("item_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int itemCount;

    @SerializedName("rank_code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String rankCode;

    @SerializedName("rank_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String rankName;

    @SerializedName("vv_total")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long vvTotal;
    public static final Parcelable.Creator<PoiDouDiscountRankInfoStruct> CREATOR = new C445510HSg(PoiDouDiscountRankInfoStruct.class);
    public static final ProtoAdapter<PoiDouDiscountRankInfoStruct> ADAPTER = new ProtoAdapter_PoiDouDiscountRankInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.rankCode);
        parcel.writeString(this.rankName);
        parcel.writeParcelable(this.categoryIcon, i);
        parcel.writeString(this.categoryName);
        parcel.writeInt(this.itemCount);
        parcel.writeLong(this.vvTotal);
    }

    public static final class ProtoAdapter_PoiDouDiscountRankInfoStruct extends ProtoAdapter<PoiDouDiscountRankInfoStruct> {
        public ProtoAdapter_PoiDouDiscountRankInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PoiDouDiscountRankInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PoiDouDiscountRankInfoStruct poiDouDiscountRankInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, poiDouDiscountRankInfoStruct.rankCode) + protoAdapter.encodedSizeWithTag(2, poiDouDiscountRankInfoStruct.rankName) + UrlModel.ADAPTER.encodedSizeWithTag(3, poiDouDiscountRankInfoStruct.categoryIcon) + protoAdapter.encodedSizeWithTag(4, poiDouDiscountRankInfoStruct.categoryName) + ProtoAdapter.INT32.encodedSizeWithTag(5, Integer.valueOf(poiDouDiscountRankInfoStruct.itemCount)) + ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(poiDouDiscountRankInfoStruct.vvTotal)) + poiDouDiscountRankInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PoiDouDiscountRankInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.rank_code(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.rank_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.category_icon(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.category_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.item_count(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.vv_total(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, PoiDouDiscountRankInfoStruct poiDouDiscountRankInfoStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, poiDouDiscountRankInfoStruct.rankCode);
            protoAdapter.encodeWithTag(protoWriter, 2, poiDouDiscountRankInfoStruct.rankName);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 3, poiDouDiscountRankInfoStruct.categoryIcon);
            protoAdapter.encodeWithTag(protoWriter, 4, poiDouDiscountRankInfoStruct.categoryName);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, Integer.valueOf(poiDouDiscountRankInfoStruct.itemCount));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(poiDouDiscountRankInfoStruct.vvTotal));
            protoWriter.writeBytes(poiDouDiscountRankInfoStruct.unknownFields());
        }
    }

    public PoiDouDiscountRankInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PoiDouDiscountRankInfoStruct, Builder> {
        public UrlModel category_icon;
        public String category_name;
        public int item_count;
        public String rank_code;
        public String rank_name;
        public long vv_total;

        @Override // com.squareup.wire.Message.Builder
        public PoiDouDiscountRankInfoStruct build() {
            return new PoiDouDiscountRankInfoStruct(this.rank_code, this.rank_name, this.category_icon, this.category_name, Integer.valueOf(this.item_count), Long.valueOf(this.vv_total), buildUnknownFields());
        }

        public Builder category_icon(UrlModel urlModel) {
            this.category_icon = urlModel;
            return this;
        }

        public Builder category_name(String str) {
            this.category_name = str;
            return this;
        }

        public Builder rank_code(String str) {
            this.rank_code = str;
            return this;
        }

        public Builder rank_name(String str) {
            this.rank_name = str;
            return this;
        }

        public Builder item_count(Integer num) {
            if (num == null) {
                return this;
            }
            this.item_count = num.intValue();
            return this;
        }

        public Builder vv_total(Long l) {
            if (l == null) {
                return this;
            }
            this.vv_total = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.rankCode, this.rankName, this.categoryIcon, this.categoryName, Integer.valueOf(this.itemCount), Long.valueOf(this.vvTotal));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.rank_code = this.rankCode;
        builder.rank_name = this.rankName;
        builder.category_icon = this.categoryIcon;
        builder.category_name = this.categoryName;
        builder.item_count = this.itemCount;
        builder.vv_total = this.vvTotal;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.rankCode != null) {
            sb.append(", rank_code=");
            sb.append(this.rankCode);
        }
        if (this.rankName != null) {
            sb.append(", rank_name=");
            sb.append(this.rankName);
        }
        if (this.categoryIcon != null) {
            sb.append(", category_icon=");
            sb.append(this.categoryIcon);
        }
        if (this.categoryName != null) {
            sb.append(", category_name=");
            sb.append(this.categoryName);
        }
        sb.append(", item_count=");
        sb.append(this.itemCount);
        sb.append(", vv_total=");
        sb.append(this.vvTotal);
        sb.replace(0, 2, "PoiDouDiscountRankInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PoiDouDiscountRankInfoStruct(Parcel parcel) {
        super(parcel);
        this.rankCode = parcel.readString();
        this.rankName = parcel.readString();
        this.categoryIcon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.categoryName = parcel.readString();
        this.itemCount = parcel.readInt();
        this.vvTotal = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PoiDouDiscountRankInfoStruct)) {
            return false;
        }
        PoiDouDiscountRankInfoStruct poiDouDiscountRankInfoStruct = (PoiDouDiscountRankInfoStruct) obj;
        if (unknownFields().equals(poiDouDiscountRankInfoStruct.unknownFields()) && Internal.equals(this.rankCode, poiDouDiscountRankInfoStruct.rankCode) && Internal.equals(this.rankName, poiDouDiscountRankInfoStruct.rankName) && Internal.equals(this.categoryIcon, poiDouDiscountRankInfoStruct.categoryIcon) && Internal.equals(this.categoryName, poiDouDiscountRankInfoStruct.categoryName) && Internal.equals(Integer.valueOf(this.itemCount), Integer.valueOf(poiDouDiscountRankInfoStruct.itemCount)) && Internal.equals(Long.valueOf(this.vvTotal), Long.valueOf(poiDouDiscountRankInfoStruct.vvTotal))) {
            return true;
        }
        return false;
    }

    public PoiDouDiscountRankInfoStruct(String str, String str2, UrlModel urlModel, String str3, Integer num, Long l) {
        this(str, str2, urlModel, str3, num, l, ByteString.EMPTY);
    }

    public PoiDouDiscountRankInfoStruct(String str, String str2, UrlModel urlModel, String str3, Integer num, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.rankCode = str;
        this.rankName = str2;
        this.categoryIcon = urlModel;
        this.categoryName = str3;
        this.itemCount = num.intValue();
        this.vvTotal = l.longValue();
    }
}
