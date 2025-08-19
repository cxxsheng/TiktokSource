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
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class BitrateMetaStruct extends Message<BitrateMetaStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bitrate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 11)
    public long bitrate;

    @SerializedName("codec_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 12)
    public String codecType;

    @SerializedName("definition")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String definition;

    @SerializedName("encoded_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String encodedType;

    @SerializedName("file_hash")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 16)
    public String fileHash;

    @SerializedName("file_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 15)
    public String fileId;

    @SerializedName("format")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String format;

    @SerializedName("fps")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 14)
    public long fps;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public long height;

    @SerializedName("logo_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String logoType;

    @SerializedName("media_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String mediaType;

    @SerializedName("quality")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String quality;

    @SerializedName("quality_desc")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String qualityDesc;

    @SerializedName("size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 13)
    public long size;

    @SerializedName("sub_info")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = MotionEventCompat.AXIS_LTRIGGER)
    public String subInfo;

    @SerializedName("url_list")
    @WireField(adapter = "com.ss.ugc.aweme.BitrateUrlStruct#ADAPTER", tag = 1)
    public BitrateUrlStruct urlList;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public long width;
    public static final Parcelable.Creator<BitrateMetaStruct> CREATOR = new C445510HSg(BitrateMetaStruct.class);
    public static final ProtoAdapter<BitrateMetaStruct> ADAPTER = new ProtoAdapter_BitrateMetaStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.urlList, i);
        parcel.writeString(this.encodedType);
        parcel.writeString(this.mediaType);
        parcel.writeString(this.logoType);
        parcel.writeString(this.definition);
        parcel.writeString(this.quality);
        parcel.writeString(this.qualityDesc);
        parcel.writeString(this.format);
        parcel.writeLong(this.width);
        parcel.writeLong(this.height);
        parcel.writeLong(this.bitrate);
        parcel.writeString(this.codecType);
        parcel.writeLong(this.size);
        parcel.writeLong(this.fps);
        parcel.writeString(this.fileId);
        parcel.writeString(this.fileHash);
        parcel.writeString(this.subInfo);
    }

    public static final class ProtoAdapter_BitrateMetaStruct extends ProtoAdapter<BitrateMetaStruct> {
        public ProtoAdapter_BitrateMetaStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, BitrateMetaStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BitrateMetaStruct bitrateMetaStruct) {
            int iEncodedSizeWithTag = BitrateUrlStruct.ADAPTER.encodedSizeWithTag(1, bitrateMetaStruct.urlList);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, bitrateMetaStruct.encodedType) + protoAdapter.encodedSizeWithTag(3, bitrateMetaStruct.mediaType) + protoAdapter.encodedSizeWithTag(4, bitrateMetaStruct.logoType) + protoAdapter.encodedSizeWithTag(5, bitrateMetaStruct.definition) + protoAdapter.encodedSizeWithTag(6, bitrateMetaStruct.quality) + protoAdapter.encodedSizeWithTag(7, bitrateMetaStruct.qualityDesc) + protoAdapter.encodedSizeWithTag(8, bitrateMetaStruct.format);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(9, Long.valueOf(bitrateMetaStruct.width)) + protoAdapter2.encodedSizeWithTag(10, Long.valueOf(bitrateMetaStruct.height)) + protoAdapter2.encodedSizeWithTag(11, Long.valueOf(bitrateMetaStruct.bitrate)) + protoAdapter.encodedSizeWithTag(12, bitrateMetaStruct.codecType) + protoAdapter2.encodedSizeWithTag(13, Long.valueOf(bitrateMetaStruct.size)) + protoAdapter2.encodedSizeWithTag(14, Long.valueOf(bitrateMetaStruct.fps)) + protoAdapter.encodedSizeWithTag(15, bitrateMetaStruct.fileId) + protoAdapter.encodedSizeWithTag(16, bitrateMetaStruct.fileHash) + protoAdapter.encodedSizeWithTag(17, bitrateMetaStruct.subInfo) + bitrateMetaStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BitrateMetaStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.url_list(BitrateUrlStruct.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.encoded_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.media_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.logo_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.definition(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.quality(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.quality_desc(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.format(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.width(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 10:
                            builder.height(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 11:
                            builder.bitrate(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 12:
                            builder.codec_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 13:
                            builder.size(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 14:
                            builder.fps(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 15:
                            builder.file_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 16:
                            builder.file_hash(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                            builder.sub_info(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BitrateMetaStruct bitrateMetaStruct) {
            BitrateUrlStruct.ADAPTER.encodeWithTag(protoWriter, 1, bitrateMetaStruct.urlList);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, bitrateMetaStruct.encodedType);
            protoAdapter.encodeWithTag(protoWriter, 3, bitrateMetaStruct.mediaType);
            protoAdapter.encodeWithTag(protoWriter, 4, bitrateMetaStruct.logoType);
            protoAdapter.encodeWithTag(protoWriter, 5, bitrateMetaStruct.definition);
            protoAdapter.encodeWithTag(protoWriter, 6, bitrateMetaStruct.quality);
            protoAdapter.encodeWithTag(protoWriter, 7, bitrateMetaStruct.qualityDesc);
            protoAdapter.encodeWithTag(protoWriter, 8, bitrateMetaStruct.format);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 9, Long.valueOf(bitrateMetaStruct.width));
            protoAdapter2.encodeWithTag(protoWriter, 10, Long.valueOf(bitrateMetaStruct.height));
            protoAdapter2.encodeWithTag(protoWriter, 11, Long.valueOf(bitrateMetaStruct.bitrate));
            protoAdapter.encodeWithTag(protoWriter, 12, bitrateMetaStruct.codecType);
            protoAdapter2.encodeWithTag(protoWriter, 13, Long.valueOf(bitrateMetaStruct.size));
            protoAdapter2.encodeWithTag(protoWriter, 14, Long.valueOf(bitrateMetaStruct.fps));
            protoAdapter.encodeWithTag(protoWriter, 15, bitrateMetaStruct.fileId);
            protoAdapter.encodeWithTag(protoWriter, 16, bitrateMetaStruct.fileHash);
            protoAdapter.encodeWithTag(protoWriter, 17, bitrateMetaStruct.subInfo);
            protoWriter.writeBytes(bitrateMetaStruct.unknownFields());
        }
    }

    public BitrateMetaStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BitrateMetaStruct, Builder> {
        public long bitrate;
        public String codec_type;
        public String definition;
        public String encoded_type;
        public String file_hash;
        public String file_id;
        public String format;
        public long fps;
        public long height;
        public String logo_type;
        public String media_type;
        public String quality;
        public String quality_desc;
        public long size;
        public String sub_info;
        public BitrateUrlStruct url_list;
        public long width;

        @Override // com.squareup.wire.Message.Builder
        public BitrateMetaStruct build() {
            return new BitrateMetaStruct(this, buildUnknownFields());
        }

        public Builder codec_type(String str) {
            this.codec_type = str;
            return this;
        }

        public Builder definition(String str) {
            this.definition = str;
            return this;
        }

        public Builder encoded_type(String str) {
            this.encoded_type = str;
            return this;
        }

        public Builder file_hash(String str) {
            this.file_hash = str;
            return this;
        }

        public Builder file_id(String str) {
            this.file_id = str;
            return this;
        }

        public Builder format(String str) {
            this.format = str;
            return this;
        }

        public Builder logo_type(String str) {
            this.logo_type = str;
            return this;
        }

        public Builder media_type(String str) {
            this.media_type = str;
            return this;
        }

        public Builder quality(String str) {
            this.quality = str;
            return this;
        }

        public Builder quality_desc(String str) {
            this.quality_desc = str;
            return this;
        }

        public Builder sub_info(String str) {
            this.sub_info = str;
            return this;
        }

        public Builder url_list(BitrateUrlStruct bitrateUrlStruct) {
            this.url_list = bitrateUrlStruct;
            return this;
        }

        public Builder bitrate(Long l) {
            if (l == null) {
                return this;
            }
            this.bitrate = l.longValue();
            return this;
        }

        public Builder fps(Long l) {
            if (l == null) {
                return this;
            }
            this.fps = l.longValue();
            return this;
        }

        public Builder height(Long l) {
            if (l == null) {
                return this;
            }
            this.height = l.longValue();
            return this;
        }

        public Builder size(Long l) {
            if (l == null) {
                return this;
            }
            this.size = l.longValue();
            return this;
        }

        public Builder width(Long l) {
            if (l == null) {
                return this;
            }
            this.width = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.url_list = this.urlList;
        builder.encoded_type = this.encodedType;
        builder.media_type = this.mediaType;
        builder.logo_type = this.logoType;
        builder.definition = this.definition;
        builder.quality = this.quality;
        builder.quality_desc = this.qualityDesc;
        builder.format = this.format;
        builder.width = this.width;
        builder.height = this.height;
        builder.bitrate = this.bitrate;
        builder.codec_type = this.codecType;
        builder.size = this.size;
        builder.fps = this.fps;
        builder.file_id = this.fileId;
        builder.file_hash = this.fileHash;
        builder.sub_info = this.subInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.urlList, this.encodedType, this.mediaType, this.logoType, this.definition, this.quality, this.qualityDesc, this.format, Long.valueOf(this.width), Long.valueOf(this.height), Long.valueOf(this.bitrate), this.codecType, Long.valueOf(this.size), Long.valueOf(this.fps), this.fileId, this.fileHash, this.subInfo);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.urlList != null) {
            sb.append(", url_list=");
            sb.append(this.urlList);
        }
        if (this.encodedType != null) {
            sb.append(", encoded_type=");
            sb.append(this.encodedType);
        }
        if (this.mediaType != null) {
            sb.append(", media_type=");
            sb.append(this.mediaType);
        }
        if (this.logoType != null) {
            sb.append(", logo_type=");
            sb.append(this.logoType);
        }
        if (this.definition != null) {
            sb.append(", definition=");
            sb.append(this.definition);
        }
        if (this.quality != null) {
            sb.append(", quality=");
            sb.append(this.quality);
        }
        if (this.qualityDesc != null) {
            sb.append(", quality_desc=");
            sb.append(this.qualityDesc);
        }
        if (this.format != null) {
            sb.append(", format=");
            sb.append(this.format);
        }
        sb.append(", width=");
        sb.append(this.width);
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", bitrate=");
        sb.append(this.bitrate);
        if (this.codecType != null) {
            sb.append(", codec_type=");
            sb.append(this.codecType);
        }
        sb.append(", size=");
        sb.append(this.size);
        sb.append(", fps=");
        sb.append(this.fps);
        if (this.fileId != null) {
            sb.append(", file_id=");
            sb.append(this.fileId);
        }
        if (this.fileHash != null) {
            sb.append(", file_hash=");
            sb.append(this.fileHash);
        }
        if (this.subInfo != null) {
            sb.append(", sub_info=");
            sb.append(this.subInfo);
        }
        sb.replace(0, 2, "BitrateMetaStruct{");
        sb.append('}');
        return sb.toString();
    }

    public BitrateMetaStruct(Parcel parcel) {
        super(parcel);
        this.urlList = (BitrateUrlStruct) parcel.readParcelable(BitrateUrlStruct.class.getClassLoader());
        this.encodedType = parcel.readString();
        this.mediaType = parcel.readString();
        this.logoType = parcel.readString();
        this.definition = parcel.readString();
        this.quality = parcel.readString();
        this.qualityDesc = parcel.readString();
        this.format = parcel.readString();
        this.width = parcel.readLong();
        this.height = parcel.readLong();
        this.bitrate = parcel.readLong();
        this.codecType = parcel.readString();
        this.size = parcel.readLong();
        this.fps = parcel.readLong();
        this.fileId = parcel.readString();
        this.fileHash = parcel.readString();
        this.subInfo = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BitrateMetaStruct)) {
            return false;
        }
        BitrateMetaStruct bitrateMetaStruct = (BitrateMetaStruct) obj;
        if (unknownFields().equals(bitrateMetaStruct.unknownFields()) && Internal.equals(this.urlList, bitrateMetaStruct.urlList) && Internal.equals(this.encodedType, bitrateMetaStruct.encodedType) && Internal.equals(this.mediaType, bitrateMetaStruct.mediaType) && Internal.equals(this.logoType, bitrateMetaStruct.logoType) && Internal.equals(this.definition, bitrateMetaStruct.definition) && Internal.equals(this.quality, bitrateMetaStruct.quality) && Internal.equals(this.qualityDesc, bitrateMetaStruct.qualityDesc) && Internal.equals(this.format, bitrateMetaStruct.format) && Internal.equals(Long.valueOf(this.width), Long.valueOf(bitrateMetaStruct.width)) && Internal.equals(Long.valueOf(this.height), Long.valueOf(bitrateMetaStruct.height)) && Internal.equals(Long.valueOf(this.bitrate), Long.valueOf(bitrateMetaStruct.bitrate)) && Internal.equals(this.codecType, bitrateMetaStruct.codecType) && Internal.equals(Long.valueOf(this.size), Long.valueOf(bitrateMetaStruct.size)) && Internal.equals(Long.valueOf(this.fps), Long.valueOf(bitrateMetaStruct.fps)) && Internal.equals(this.fileId, bitrateMetaStruct.fileId) && Internal.equals(this.fileHash, bitrateMetaStruct.fileHash) && Internal.equals(this.subInfo, bitrateMetaStruct.subInfo)) {
            return true;
        }
        return false;
    }

    public BitrateMetaStruct(Builder builder, ByteString byteString) {
        super(ADAPTER, byteString);
        this.urlList = builder.url_list;
        this.encodedType = builder.encoded_type;
        this.mediaType = builder.media_type;
        this.logoType = builder.logo_type;
        this.definition = builder.definition;
        this.quality = builder.quality;
        this.qualityDesc = builder.quality_desc;
        this.format = builder.format;
        this.width = builder.width;
        this.height = builder.height;
        this.bitrate = builder.bitrate;
        this.codecType = builder.codec_type;
        this.size = builder.size;
        this.fps = builder.fps;
        this.fileId = builder.file_id;
        this.fileHash = builder.file_hash;
        this.subInfo = builder.sub_info;
    }
}
