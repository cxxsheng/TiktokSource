package com.ss.ugc.aweme;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.core.view.MotionEventCompat;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class TrendsMaterial extends Message<TrendsMaterial, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("aweme_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 12)
    public int awemeType;

    @SerializedName("button_schema")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String buttonSchema;

    @SerializedName("button_text")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String buttonText;

    @SerializedName("cover")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 8)
    public UrlModel cover;

    @SerializedName("duet_from_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long duetFromId;

    @SerializedName("extra_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String extraInfo;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String id;

    @SerializedName("material_source")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 13)
    public int materialSource;

    @SerializedName("material_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int materialType;

    @SerializedName("mv_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 11)
    public int mvType;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String name;

    @SerializedName("nick_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public String nickName;

    @SerializedName("sub_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_LTRIGGER)
    public String subTitle;

    @SerializedName("template_feature")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 16)
    public List<String> templateFeature;

    @SerializedName("template_provider")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 15)
    public int templateProvider;

    @SerializedName("template_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 14)
    public int templateType;

    @SerializedName("use_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public long useCount;
    public static final Parcelable.Creator<TrendsMaterial> CREATOR = new C445510HSg(TrendsMaterial.class);
    public static final ProtoAdapter<TrendsMaterial> ADAPTER = new ProtoAdapter_TrendsMaterial();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.materialType);
        parcel.writeString(this.id);
        parcel.writeString(this.name);
        parcel.writeString(this.extraInfo);
        parcel.writeLong(this.duetFromId);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.buttonSchema);
        parcel.writeParcelable(this.cover, i);
        parcel.writeLong(this.useCount);
        parcel.writeString(this.nickName);
        parcel.writeInt(this.mvType);
        parcel.writeInt(this.awemeType);
        parcel.writeInt(this.materialSource);
        parcel.writeInt(this.templateType);
        parcel.writeInt(this.templateProvider);
        parcel.writeStringList(this.templateFeature);
        parcel.writeString(this.subTitle);
    }

    public static final class ProtoAdapter_TrendsMaterial extends ProtoAdapter<TrendsMaterial> {
        public ProtoAdapter_TrendsMaterial() {
            super(FieldEncoding.LENGTH_DELIMITED, TrendsMaterial.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TrendsMaterial trendsMaterial) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Integer.valueOf(trendsMaterial.materialType));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, trendsMaterial.id) + protoAdapter2.encodedSizeWithTag(3, trendsMaterial.name) + protoAdapter2.encodedSizeWithTag(4, trendsMaterial.extraInfo);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(5, Long.valueOf(trendsMaterial.duetFromId)) + protoAdapter2.encodedSizeWithTag(6, trendsMaterial.buttonText) + protoAdapter2.encodedSizeWithTag(7, trendsMaterial.buttonSchema) + UrlModel.ADAPTER.encodedSizeWithTag(8, trendsMaterial.cover) + protoAdapter3.encodedSizeWithTag(9, Long.valueOf(trendsMaterial.useCount)) + protoAdapter2.encodedSizeWithTag(10, trendsMaterial.nickName) + protoAdapter.encodedSizeWithTag(11, Integer.valueOf(trendsMaterial.mvType)) + protoAdapter.encodedSizeWithTag(12, Integer.valueOf(trendsMaterial.awemeType)) + protoAdapter.encodedSizeWithTag(13, Integer.valueOf(trendsMaterial.materialSource)) + protoAdapter.encodedSizeWithTag(14, Integer.valueOf(trendsMaterial.templateType)) + protoAdapter.encodedSizeWithTag(15, Integer.valueOf(trendsMaterial.templateProvider)) + protoAdapter2.asRepeated().encodedSizeWithTag(16, trendsMaterial.templateFeature) + protoAdapter2.encodedSizeWithTag(17, trendsMaterial.subTitle) + trendsMaterial.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TrendsMaterial decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.material_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.duet_from_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.button_text(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.button_schema(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.cover(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 9:
                            builder.use_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.nick_name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 11:
                            builder.mv_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 12:
                            builder.aweme_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 13:
                            builder.material_source(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 14:
                            builder.template_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 15:
                            builder.template_provider(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 16:
                            builder.template_feature.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.sub_title(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, TrendsMaterial trendsMaterial) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(trendsMaterial.materialType));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, trendsMaterial.id);
            protoAdapter2.encodeWithTag(protoWriter, 3, trendsMaterial.name);
            protoAdapter2.encodeWithTag(protoWriter, 4, trendsMaterial.extraInfo);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 5, Long.valueOf(trendsMaterial.duetFromId));
            protoAdapter2.encodeWithTag(protoWriter, 6, trendsMaterial.buttonText);
            protoAdapter2.encodeWithTag(protoWriter, 7, trendsMaterial.buttonSchema);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 8, trendsMaterial.cover);
            protoAdapter3.encodeWithTag(protoWriter, 9, Long.valueOf(trendsMaterial.useCount));
            protoAdapter2.encodeWithTag(protoWriter, 10, trendsMaterial.nickName);
            protoAdapter.encodeWithTag(protoWriter, 11, Integer.valueOf(trendsMaterial.mvType));
            protoAdapter.encodeWithTag(protoWriter, 12, Integer.valueOf(trendsMaterial.awemeType));
            protoAdapter.encodeWithTag(protoWriter, 13, Integer.valueOf(trendsMaterial.materialSource));
            protoAdapter.encodeWithTag(protoWriter, 14, Integer.valueOf(trendsMaterial.templateType));
            protoAdapter.encodeWithTag(protoWriter, 15, Integer.valueOf(trendsMaterial.templateProvider));
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 16, trendsMaterial.templateFeature);
            protoAdapter2.encodeWithTag(protoWriter, 17, trendsMaterial.subTitle);
            protoWriter.writeBytes(trendsMaterial.unknownFields());
        }
    }

    public TrendsMaterial() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<TrendsMaterial, Builder> {
        public int aweme_type;
        public String button_schema;
        public String button_text;
        public UrlModel cover;
        public long duet_from_id;
        public String extra_info;
        public String id;
        public int material_source;
        public int material_type;
        public int mv_type;
        public String name;
        public String nick_name;
        public String sub_title;
        public List<String> template_feature = Internal.newMutableList();
        public int template_provider;
        public int template_type;
        public long use_count;

        @Override // com.squareup.wire.Message.Builder
        public TrendsMaterial build() {
            return new TrendsMaterial(this, buildUnknownFields());
        }

        public Builder button_schema(String str) {
            this.button_schema = str;
            return this;
        }

        public Builder button_text(String str) {
            this.button_text = str;
            return this;
        }

        public Builder cover(UrlModel urlModel) {
            this.cover = urlModel;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder nick_name(String str) {
            this.nick_name = str;
            return this;
        }

        public Builder sub_title(String str) {
            this.sub_title = str;
            return this;
        }

        public Builder template_feature(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.template_feature = list;
            return this;
        }

        public Builder aweme_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.aweme_type = num.intValue();
            return this;
        }

        public Builder duet_from_id(Long l) {
            if (l == null) {
                return this;
            }
            this.duet_from_id = l.longValue();
            return this;
        }

        public Builder material_source(Integer num) {
            if (num == null) {
                return this;
            }
            this.material_source = num.intValue();
            return this;
        }

        public Builder material_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.material_type = num.intValue();
            return this;
        }

        public Builder mv_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.mv_type = num.intValue();
            return this;
        }

        public Builder template_provider(Integer num) {
            if (num == null) {
                return this;
            }
            this.template_provider = num.intValue();
            return this;
        }

        public Builder template_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.template_type = num.intValue();
            return this;
        }

        public Builder use_count(Long l) {
            if (l == null) {
                return this;
            }
            this.use_count = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.material_type = this.materialType;
        builder.id = this.id;
        builder.name = this.name;
        builder.extra_info = this.extraInfo;
        builder.duet_from_id = this.duetFromId;
        builder.button_text = this.buttonText;
        builder.button_schema = this.buttonSchema;
        builder.cover = this.cover;
        builder.use_count = this.useCount;
        builder.nick_name = this.nickName;
        builder.mv_type = this.mvType;
        builder.aweme_type = this.awemeType;
        builder.material_source = this.materialSource;
        builder.template_type = this.templateType;
        builder.template_provider = this.templateProvider;
        builder.template_feature = Internal.copyOf("templateFeature", this.templateFeature);
        builder.sub_title = this.subTitle;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.materialType), this.id, this.name, this.extraInfo, Long.valueOf(this.duetFromId), this.buttonText, this.buttonSchema, this.cover, Long.valueOf(this.useCount), this.nickName, Integer.valueOf(this.mvType), Integer.valueOf(this.awemeType), Integer.valueOf(this.materialSource), Integer.valueOf(this.templateType), Integer.valueOf(this.templateProvider), this.templateFeature, this.subTitle);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", material_type=");
        sb.append(this.materialType);
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.extraInfo != null) {
            sb.append(", extra_info=");
            sb.append(this.extraInfo);
        }
        sb.append(", duet_from_id=");
        sb.append(this.duetFromId);
        if (this.buttonText != null) {
            sb.append(", button_text=");
            sb.append(this.buttonText);
        }
        if (this.buttonSchema != null) {
            sb.append(", button_schema=");
            sb.append(this.buttonSchema);
        }
        if (this.cover != null) {
            sb.append(", cover=");
            sb.append(this.cover);
        }
        sb.append(", use_count=");
        sb.append(this.useCount);
        if (this.nickName != null) {
            sb.append(", nick_name=");
            sb.append(this.nickName);
        }
        sb.append(", mv_type=");
        sb.append(this.mvType);
        sb.append(", aweme_type=");
        sb.append(this.awemeType);
        sb.append(", material_source=");
        sb.append(this.materialSource);
        sb.append(", template_type=");
        sb.append(this.templateType);
        sb.append(", template_provider=");
        sb.append(this.templateProvider);
        List<String> list = this.templateFeature;
        if (list != null && !list.isEmpty()) {
            sb.append(", template_feature=");
            sb.append(this.templateFeature);
        }
        if (this.subTitle != null) {
            sb.append(", sub_title=");
            sb.append(this.subTitle);
        }
        sb.replace(0, 2, "TrendsMaterial{");
        sb.append('}');
        return sb.toString();
    }

    public TrendsMaterial(Parcel parcel) {
        super(parcel);
        this.materialType = parcel.readInt();
        this.id = parcel.readString();
        this.name = parcel.readString();
        this.extraInfo = parcel.readString();
        this.duetFromId = parcel.readLong();
        this.buttonText = parcel.readString();
        this.buttonSchema = parcel.readString();
        this.cover = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.useCount = parcel.readLong();
        this.nickName = parcel.readString();
        this.mvType = parcel.readInt();
        this.awemeType = parcel.readInt();
        this.materialSource = parcel.readInt();
        this.templateType = parcel.readInt();
        this.templateProvider = parcel.readInt();
        this.templateFeature = parcel.createStringArrayList();
        this.subTitle = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TrendsMaterial)) {
            return false;
        }
        TrendsMaterial trendsMaterial = (TrendsMaterial) obj;
        if (unknownFields().equals(trendsMaterial.unknownFields()) && Internal.equals(Integer.valueOf(this.materialType), Integer.valueOf(trendsMaterial.materialType)) && Internal.equals(this.id, trendsMaterial.id) && Internal.equals(this.name, trendsMaterial.name) && Internal.equals(this.extraInfo, trendsMaterial.extraInfo) && Internal.equals(Long.valueOf(this.duetFromId), Long.valueOf(trendsMaterial.duetFromId)) && Internal.equals(this.buttonText, trendsMaterial.buttonText) && Internal.equals(this.buttonSchema, trendsMaterial.buttonSchema) && Internal.equals(this.cover, trendsMaterial.cover) && Internal.equals(Long.valueOf(this.useCount), Long.valueOf(trendsMaterial.useCount)) && Internal.equals(this.nickName, trendsMaterial.nickName) && Internal.equals(Integer.valueOf(this.mvType), Integer.valueOf(trendsMaterial.mvType)) && Internal.equals(Integer.valueOf(this.awemeType), Integer.valueOf(trendsMaterial.awemeType)) && Internal.equals(Integer.valueOf(this.materialSource), Integer.valueOf(trendsMaterial.materialSource)) && Internal.equals(Integer.valueOf(this.templateType), Integer.valueOf(trendsMaterial.templateType)) && Internal.equals(Integer.valueOf(this.templateProvider), Integer.valueOf(trendsMaterial.templateProvider)) && Internal.equals(this.templateFeature, trendsMaterial.templateFeature) && Internal.equals(this.subTitle, trendsMaterial.subTitle)) {
            return true;
        }
        return false;
    }

    public TrendsMaterial(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.materialType = builder.material_type;
        this.id = builder.id;
        this.name = builder.name;
        this.extraInfo = builder.extra_info;
        this.duetFromId = builder.duet_from_id;
        this.buttonText = builder.button_text;
        this.buttonSchema = builder.button_schema;
        this.cover = builder.cover;
        this.useCount = builder.use_count;
        this.nickName = builder.nick_name;
        this.mvType = builder.mv_type;
        this.awemeType = builder.aweme_type;
        this.materialSource = builder.material_source;
        this.templateType = builder.template_type;
        this.templateProvider = builder.template_provider;
        this.templateFeature = Internal.immutableCopyOf("templateFeature", builder.template_feature);
        this.subTitle = builder.sub_title;
    }
}
