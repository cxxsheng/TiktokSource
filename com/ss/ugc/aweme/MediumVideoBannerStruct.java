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
public final class MediumVideoBannerStruct extends Message<MediumVideoBannerStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("conf_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String confId;

    @SerializedName("conf_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String confSource;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.ugc.aweme.BannerCardCover#ADAPTER", tag = 13)
    public BannerCardCover cover;

    @SerializedName("desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public String desc;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long endTime;

    @SerializedName("horizontal_cover")
    @WireField(adapter = "com.ss.ugc.aweme.BannerCardCover#ADAPTER", tag = 14)
    public BannerCardCover horizontalCover;

    @SerializedName("landing_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String landingSchema;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String name;

    @SerializedName("relative_order")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 16)
    public long relativeOrder;

    @SerializedName("show_activity_tags")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public int showActivityTags;

    @SerializedName("show_strategy")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public int showStrategy;

    @SerializedName("spot_key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String spotKey;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long startTime;

    @SerializedName("stuff_detail")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String stuffDetail;

    @SerializedName("token")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String token;

    @SerializedName("vertical_cover")
    @WireField(adapter = "com.ss.ugc.aweme.BannerCardCover#ADAPTER", tag = 15)
    public BannerCardCover verticalCover;
    public static final Parcelable.Creator<MediumVideoBannerStruct> CREATOR = new C445510HSg(MediumVideoBannerStruct.class);
    public static final ProtoAdapter<MediumVideoBannerStruct> ADAPTER = new ProtoAdapter_MediumVideoBannerStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.confId);
        parcel.writeString(this.spotKey);
        parcel.writeString(this.name);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
        parcel.writeString(this.stuffDetail);
        parcel.writeString(this.confSource);
        parcel.writeString(this.token);
        parcel.writeString(this.desc);
        parcel.writeString(this.landingSchema);
        parcel.writeInt(this.showActivityTags);
        parcel.writeInt(this.showStrategy);
        parcel.writeParcelable(this.cover, i);
        parcel.writeParcelable(this.horizontalCover, i);
        parcel.writeParcelable(this.verticalCover, i);
        parcel.writeLong(this.relativeOrder);
    }

    public static final class ProtoAdapter_MediumVideoBannerStruct extends ProtoAdapter<MediumVideoBannerStruct> {
        public ProtoAdapter_MediumVideoBannerStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, MediumVideoBannerStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MediumVideoBannerStruct mediumVideoBannerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, mediumVideoBannerStruct.confId) + protoAdapter.encodedSizeWithTag(2, mediumVideoBannerStruct.spotKey) + protoAdapter.encodedSizeWithTag(3, mediumVideoBannerStruct.name);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(4, Long.valueOf(mediumVideoBannerStruct.startTime)) + protoAdapter2.encodedSizeWithTag(5, Long.valueOf(mediumVideoBannerStruct.endTime)) + protoAdapter.encodedSizeWithTag(6, mediumVideoBannerStruct.stuffDetail) + protoAdapter.encodedSizeWithTag(7, mediumVideoBannerStruct.confSource) + protoAdapter.encodedSizeWithTag(8, mediumVideoBannerStruct.token) + protoAdapter.encodedSizeWithTag(9, mediumVideoBannerStruct.desc) + protoAdapter.encodedSizeWithTag(10, mediumVideoBannerStruct.landingSchema);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(11, Integer.valueOf(mediumVideoBannerStruct.showActivityTags)) + protoAdapter3.encodedSizeWithTag(12, Integer.valueOf(mediumVideoBannerStruct.showStrategy));
            ProtoAdapter<BannerCardCover> protoAdapter4 = BannerCardCover.ADAPTER;
            return iEncodedSizeWithTag3 + protoAdapter4.encodedSizeWithTag(13, mediumVideoBannerStruct.cover) + protoAdapter4.encodedSizeWithTag(14, mediumVideoBannerStruct.horizontalCover) + protoAdapter4.encodedSizeWithTag(15, mediumVideoBannerStruct.verticalCover) + protoAdapter2.encodedSizeWithTag(16, Long.valueOf(mediumVideoBannerStruct.relativeOrder)) + mediumVideoBannerStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MediumVideoBannerStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conf_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.spot_key(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.stuff_detail(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.conf_source(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.token(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 10:
                            builder.landing_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.show_activity_tags(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.show_strategy(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 13:
                            builder.cover(BannerCardCover.ADAPTER.decode(protoReader));
                            break;
                        case 14:
                            builder.horizontal_cover(BannerCardCover.ADAPTER.decode(protoReader));
                            break;
                        case 15:
                            builder.vertical_cover(BannerCardCover.ADAPTER.decode(protoReader));
                            break;
                        case 16:
                            builder.relative_order(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MediumVideoBannerStruct mediumVideoBannerStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, mediumVideoBannerStruct.confId);
            protoAdapter.encodeWithTag(protoWriter, 2, mediumVideoBannerStruct.spotKey);
            protoAdapter.encodeWithTag(protoWriter, 3, mediumVideoBannerStruct.name);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 4, Long.valueOf(mediumVideoBannerStruct.startTime));
            protoAdapter2.encodeWithTag(protoWriter, 5, Long.valueOf(mediumVideoBannerStruct.endTime));
            protoAdapter.encodeWithTag(protoWriter, 6, mediumVideoBannerStruct.stuffDetail);
            protoAdapter.encodeWithTag(protoWriter, 7, mediumVideoBannerStruct.confSource);
            protoAdapter.encodeWithTag(protoWriter, 8, mediumVideoBannerStruct.token);
            protoAdapter.encodeWithTag(protoWriter, 9, mediumVideoBannerStruct.desc);
            protoAdapter.encodeWithTag(protoWriter, 10, mediumVideoBannerStruct.landingSchema);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 11, Integer.valueOf(mediumVideoBannerStruct.showActivityTags));
            protoAdapter3.encodeWithTag(protoWriter, 12, Integer.valueOf(mediumVideoBannerStruct.showStrategy));
            ProtoAdapter<BannerCardCover> protoAdapter4 = BannerCardCover.ADAPTER;
            protoAdapter4.encodeWithTag(protoWriter, 13, mediumVideoBannerStruct.cover);
            protoAdapter4.encodeWithTag(protoWriter, 14, mediumVideoBannerStruct.horizontalCover);
            protoAdapter4.encodeWithTag(protoWriter, 15, mediumVideoBannerStruct.verticalCover);
            protoAdapter2.encodeWithTag(protoWriter, 16, Long.valueOf(mediumVideoBannerStruct.relativeOrder));
            protoWriter.writeBytes(mediumVideoBannerStruct.unknownFields());
        }
    }

    public MediumVideoBannerStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MediumVideoBannerStruct, Builder> {
        public String conf_id;
        public String conf_source;
        public BannerCardCover cover;
        public String desc;
        public long end_time;
        public BannerCardCover horizontal_cover;
        public String landing_schema;
        public String name;
        public long relative_order;
        public int show_activity_tags;
        public int show_strategy;
        public String spot_key;
        public long start_time;
        public String stuff_detail;
        public String token;
        public BannerCardCover vertical_cover;

        @Override // com.squareup.wire.Message.Builder
        public MediumVideoBannerStruct build() {
            return new MediumVideoBannerStruct(this, buildUnknownFields());
        }

        public Builder conf_id(String str) {
            this.conf_id = str;
            return this;
        }

        public Builder conf_source(String str) {
            this.conf_source = str;
            return this;
        }

        public Builder cover(BannerCardCover bannerCardCover) {
            this.cover = bannerCardCover;
            return this;
        }

        public Builder desc(String str) {
            this.desc = str;
            return this;
        }

        public Builder horizontal_cover(BannerCardCover bannerCardCover) {
            this.horizontal_cover = bannerCardCover;
            return this;
        }

        public Builder landing_schema(String str) {
            this.landing_schema = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder spot_key(String str) {
            this.spot_key = str;
            return this;
        }

        public Builder stuff_detail(String str) {
            this.stuff_detail = str;
            return this;
        }

        public Builder token(String str) {
            this.token = str;
            return this;
        }

        public Builder vertical_cover(BannerCardCover bannerCardCover) {
            this.vertical_cover = bannerCardCover;
            return this;
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder relative_order(Long l) {
            if (l == null) {
                return this;
            }
            this.relative_order = l.longValue();
            return this;
        }

        public Builder show_activity_tags(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_activity_tags = num.intValue();
            return this;
        }

        public Builder show_strategy(Integer num) {
            if (num == null) {
                return this;
            }
            this.show_strategy = num.intValue();
            return this;
        }

        public Builder start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conf_id = this.confId;
        builder.spot_key = this.spotKey;
        builder.name = this.name;
        builder.start_time = this.startTime;
        builder.end_time = this.endTime;
        builder.stuff_detail = this.stuffDetail;
        builder.conf_source = this.confSource;
        builder.token = this.token;
        builder.desc = this.desc;
        builder.landing_schema = this.landingSchema;
        builder.show_activity_tags = this.showActivityTags;
        builder.show_strategy = this.showStrategy;
        builder.cover = this.cover;
        builder.horizontal_cover = this.horizontalCover;
        builder.vertical_cover = this.verticalCover;
        builder.relative_order = this.relativeOrder;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.confId, this.spotKey, this.name, Long.valueOf(this.startTime), Long.valueOf(this.endTime), this.stuffDetail, this.confSource, this.token, this.desc, this.landingSchema, Integer.valueOf(this.showActivityTags), Integer.valueOf(this.showStrategy), this.cover, this.horizontalCover, this.verticalCover, Long.valueOf(this.relativeOrder));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.confId != null) {
            sb.append(", conf_id=");
            sb.append(this.confId);
        }
        if (this.spotKey != null) {
            sb.append(", spot_key=");
            sb.append(this.spotKey);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        sb.append(", start_time=");
        sb.append(this.startTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        if (this.stuffDetail != null) {
            sb.append(", stuff_detail=");
            sb.append(this.stuffDetail);
        }
        if (this.confSource != null) {
            sb.append(", conf_source=");
            sb.append(this.confSource);
        }
        if (this.token != null) {
            sb.append(", token=");
            sb.append(this.token);
        }
        if (this.desc != null) {
            sb.append(", desc=");
            sb.append(this.desc);
        }
        if (this.landingSchema != null) {
            sb.append(", landing_schema=");
            sb.append(this.landingSchema);
        }
        sb.append(", show_activity_tags=");
        sb.append(this.showActivityTags);
        sb.append(", show_strategy=");
        sb.append(this.showStrategy);
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        if (this.horizontalCover != null) {
            sb.append(", horizontal_cover=");
            sb.append(this.horizontalCover);
        }
        if (this.verticalCover != null) {
            sb.append(", vertical_cover=");
            sb.append(this.verticalCover);
        }
        sb.append(", relative_order=");
        sb.append(this.relativeOrder);
        sb.replace(0, 2, "MediumVideoBannerStruct{");
        sb.append('}');
        return sb.toString();
    }

    public MediumVideoBannerStruct(Parcel parcel) {
        super(parcel);
        this.confId = parcel.readString();
        this.spotKey = parcel.readString();
        this.name = parcel.readString();
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
        this.stuffDetail = parcel.readString();
        this.confSource = parcel.readString();
        this.token = parcel.readString();
        this.desc = parcel.readString();
        this.landingSchema = parcel.readString();
        this.showActivityTags = parcel.readInt();
        this.showStrategy = parcel.readInt();
        this.cover = (BannerCardCover) parcel.readParcelable(BannerCardCover.class.getClassLoader());
        this.horizontalCover = (BannerCardCover) parcel.readParcelable(BannerCardCover.class.getClassLoader());
        this.verticalCover = (BannerCardCover) parcel.readParcelable(BannerCardCover.class.getClassLoader());
        this.relativeOrder = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MediumVideoBannerStruct)) {
            return false;
        }
        MediumVideoBannerStruct mediumVideoBannerStruct = (MediumVideoBannerStruct) obj;
        if (unknownFields().equals(mediumVideoBannerStruct.unknownFields()) && Internal.equals(this.confId, mediumVideoBannerStruct.confId) && Internal.equals(this.spotKey, mediumVideoBannerStruct.spotKey) && Internal.equals(this.name, mediumVideoBannerStruct.name) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(mediumVideoBannerStruct.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(mediumVideoBannerStruct.endTime)) && Internal.equals(this.stuffDetail, mediumVideoBannerStruct.stuffDetail) && Internal.equals(this.confSource, mediumVideoBannerStruct.confSource) && Internal.equals(this.token, mediumVideoBannerStruct.token) && Internal.equals(this.desc, mediumVideoBannerStruct.desc) && Internal.equals(this.landingSchema, mediumVideoBannerStruct.landingSchema) && Internal.equals(Integer.valueOf(this.showActivityTags), Integer.valueOf(mediumVideoBannerStruct.showActivityTags)) && Internal.equals(Integer.valueOf(this.showStrategy), Integer.valueOf(mediumVideoBannerStruct.showStrategy)) && Internal.equals(this.cover, mediumVideoBannerStruct.cover) && Internal.equals(this.horizontalCover, mediumVideoBannerStruct.horizontalCover) && Internal.equals(this.verticalCover, mediumVideoBannerStruct.verticalCover) && Internal.equals(Long.valueOf(this.relativeOrder), Long.valueOf(mediumVideoBannerStruct.relativeOrder))) {
            return true;
        }
        return false;
    }

    public MediumVideoBannerStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.confId = builder.conf_id;
        this.spotKey = builder.spot_key;
        this.name = builder.name;
        this.startTime = builder.start_time;
        this.endTime = builder.end_time;
        this.stuffDetail = builder.stuff_detail;
        this.confSource = builder.conf_source;
        this.token = builder.token;
        this.desc = builder.desc;
        this.landingSchema = builder.landing_schema;
        this.showActivityTags = builder.show_activity_tags;
        this.showStrategy = builder.show_strategy;
        this.cover = builder.cover;
        this.horizontalCover = builder.horizontal_cover;
        this.verticalCover = builder.vertical_cover;
        this.relativeOrder = builder.relative_order;
    }
}
