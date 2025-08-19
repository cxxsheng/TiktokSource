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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class MvInfo extends Message<MvInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("enable_alienation")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 8)
    public boolean enableAlienation;

    @SerializedName("features")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 10)
    public List<String> features;

    @SerializedName("icon_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 2)
    public UrlModel iconUrl;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("is_image_template")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public boolean isImageTemplate;

    @SerializedName("loki_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String lokiId;

    @SerializedName("mv_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int mvType;

    @SerializedName("mv_upload_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public int mvUploadType;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String name;

    @SerializedName("provider")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 9)
    public int provider;
    public static final Parcelable.Creator<MvInfo> CREATOR = new C445510HSg(MvInfo.class);
    public static final ProtoAdapter<MvInfo> ADAPTER = new ProtoAdapter_MvInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeParcelable(this.iconUrl, i);
        parcel.writeInt(this.mvType);
        parcel.writeString(this.name);
        parcel.writeString(this.lokiId);
        parcel.writeByte(this.isImageTemplate ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.mvUploadType);
        parcel.writeByte(this.enableAlienation ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.provider);
        parcel.writeStringList(this.features);
    }

    public static final class ProtoAdapter_MvInfo extends ProtoAdapter<MvInfo> {
        public ProtoAdapter_MvInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MvInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MvInfo mvInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, mvInfo.id) + UrlModel.ADAPTER.encodedSizeWithTag(2, mvInfo.iconUrl);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(mvInfo.mvType)) + protoAdapter.encodedSizeWithTag(4, mvInfo.name) + protoAdapter.encodedSizeWithTag(5, mvInfo.lokiId);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(6, Boolean.valueOf(mvInfo.isImageTemplate)) + protoAdapter2.encodedSizeWithTag(7, Integer.valueOf(mvInfo.mvUploadType)) + protoAdapter3.encodedSizeWithTag(8, Boolean.valueOf(mvInfo.enableAlienation)) + protoAdapter2.encodedSizeWithTag(9, Integer.valueOf(mvInfo.provider)) + protoAdapter.asRepeated().encodedSizeWithTag(10, mvInfo.features) + mvInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MvInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.icon_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.mv_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.name(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.loki_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.is_image_template(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.mv_upload_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.enable_alienation(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 9:
                            builder.provider(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 10:
                            builder.features.add(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MvInfo mvInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, mvInfo.id);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 2, mvInfo.iconUrl);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(mvInfo.mvType));
            protoAdapter.encodeWithTag(protoWriter, 4, mvInfo.name);
            protoAdapter.encodeWithTag(protoWriter, 5, mvInfo.lokiId);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 6, Boolean.valueOf(mvInfo.isImageTemplate));
            protoAdapter2.encodeWithTag(protoWriter, 7, Integer.valueOf(mvInfo.mvUploadType));
            protoAdapter3.encodeWithTag(protoWriter, 8, Boolean.valueOf(mvInfo.enableAlienation));
            protoAdapter2.encodeWithTag(protoWriter, 9, Integer.valueOf(mvInfo.provider));
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 10, mvInfo.features);
            protoWriter.writeBytes(mvInfo.unknownFields());
        }
    }

    public MvInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MvInfo, Builder> {
        public boolean enable_alienation;
        public List<String> features = Internal.newMutableList();
        public UrlModel icon_url;
        public String id;
        public boolean is_image_template;
        public String loki_id;
        public int mv_type;
        public int mv_upload_type;
        public String name;
        public int provider;

        @Override // com.squareup.wire.Message.Builder
        public MvInfo build() {
            return new MvInfo(this.id, this.icon_url, Integer.valueOf(this.mv_type), this.name, this.loki_id, Boolean.valueOf(this.is_image_template), Integer.valueOf(this.mv_upload_type), Boolean.valueOf(this.enable_alienation), Integer.valueOf(this.provider), this.features, buildUnknownFields());
        }

        public Builder icon_url(UrlModel urlModel) {
            this.icon_url = urlModel;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder loki_id(String str) {
            this.loki_id = str;
            return this;
        }

        public Builder name(String str) {
            this.name = str;
            return this;
        }

        public Builder features(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.features = list;
            return this;
        }

        public Builder enable_alienation(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.enable_alienation = bool.booleanValue();
            return this;
        }

        public Builder is_image_template(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_image_template = bool.booleanValue();
            return this;
        }

        public Builder mv_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.mv_type = num.intValue();
            return this;
        }

        public Builder mv_upload_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.mv_upload_type = num.intValue();
            return this;
        }

        public Builder provider(Integer num) {
            if (num == null) {
                return this;
            }
            this.provider = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.icon_url = this.iconUrl;
        builder.mv_type = this.mvType;
        builder.name = this.name;
        builder.loki_id = this.lokiId;
        builder.is_image_template = this.isImageTemplate;
        builder.mv_upload_type = this.mvUploadType;
        builder.enable_alienation = this.enableAlienation;
        builder.provider = this.provider;
        builder.features = Internal.copyOf("features", this.features);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.iconUrl, Integer.valueOf(this.mvType), this.name, this.lokiId, Boolean.valueOf(this.isImageTemplate), Integer.valueOf(this.mvUploadType), Boolean.valueOf(this.enableAlienation), Integer.valueOf(this.provider), this.features);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.iconUrl != null) {
            sb.append(", icon_url=");
            sb.append(this.iconUrl);
        }
        sb.append(", mv_type=");
        sb.append(this.mvType);
        if (this.name != null) {
            sb.append(", name=");
            sb.append(this.name);
        }
        if (this.lokiId != null) {
            sb.append(", loki_id=");
            sb.append(this.lokiId);
        }
        sb.append(", is_image_template=");
        sb.append(this.isImageTemplate);
        sb.append(", mv_upload_type=");
        sb.append(this.mvUploadType);
        sb.append(", enable_alienation=");
        sb.append(this.enableAlienation);
        sb.append(", provider=");
        sb.append(this.provider);
        List<String> list = this.features;
        if (list != null && !list.isEmpty()) {
            sb.append(", features=");
            sb.append(this.features);
        }
        sb.replace(0, 2, "MvInfo{");
        sb.append('}');
        return sb.toString();
    }

    public MvInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        this.id = parcel.readString();
        this.iconUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.mvType = parcel.readInt();
        this.name = parcel.readString();
        this.lokiId = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isImageTemplate = z;
        this.mvUploadType = parcel.readInt();
        this.enableAlienation = parcel.readByte() != 0;
        this.provider = parcel.readInt();
        this.features = parcel.createStringArrayList();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MvInfo)) {
            return false;
        }
        MvInfo mvInfo = (MvInfo) obj;
        if (unknownFields().equals(mvInfo.unknownFields()) && Internal.equals(this.id, mvInfo.id) && Internal.equals(this.iconUrl, mvInfo.iconUrl) && Internal.equals(Integer.valueOf(this.mvType), Integer.valueOf(mvInfo.mvType)) && Internal.equals(this.name, mvInfo.name) && Internal.equals(this.lokiId, mvInfo.lokiId) && Internal.equals(Boolean.valueOf(this.isImageTemplate), Boolean.valueOf(mvInfo.isImageTemplate)) && Internal.equals(Integer.valueOf(this.mvUploadType), Integer.valueOf(mvInfo.mvUploadType)) && Internal.equals(Boolean.valueOf(this.enableAlienation), Boolean.valueOf(mvInfo.enableAlienation)) && Internal.equals(Integer.valueOf(this.provider), Integer.valueOf(mvInfo.provider)) && Internal.equals(this.features, mvInfo.features)) {
            return true;
        }
        return false;
    }

    public MvInfo(String str, UrlModel urlModel, Integer num, String str2, String str3, Boolean bool, Integer num2, Boolean bool2, Integer num3, List<String> list) {
        this(str, urlModel, num, str2, str3, bool, num2, bool2, num3, list, ByteString.EMPTY);
    }

    public MvInfo(String str, UrlModel urlModel, Integer num, String str2, String str3, Boolean bool, Integer num2, Boolean bool2, Integer num3, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.iconUrl = urlModel;
        this.mvType = num.intValue();
        this.name = str2;
        this.lokiId = str3;
        this.isImageTemplate = bool.booleanValue();
        this.mvUploadType = num2.intValue();
        this.enableAlienation = bool2.booleanValue();
        this.provider = num3.intValue();
        this.features = Internal.immutableCopyOf("features", list);
    }
}
