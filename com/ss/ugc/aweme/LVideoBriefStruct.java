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
public final class LVideoBriefStruct extends Message<LVideoBriefStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("album_info")
    @WireField(adapter = "com.ss.ugc.aweme.AlbumInfoStruct#ADAPTER", tag = 1)
    public AlbumInfoStruct albumInfo;

    @SerializedName("author_role_title")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public String authorRoleTitle;

    @SerializedName("config")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoPreviewConfig#ADAPTER", tag = 5)
    public LVideoPreviewConfig config;

    @SerializedName("container_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public int containerType;

    @SerializedName("cursor")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long cursor;

    @SerializedName("episode_info")
    @WireField(adapter = "com.ss.ugc.aweme.EpisodeInfoStructNew#ADAPTER", tag = 2)
    public EpisodeInfoStructNew episodeInfo;

    @SerializedName("high_light_info")
    @WireField(adapter = "com.ss.ugc.aweme.LVideoHighLight#ADAPTER", tag = 4)
    public LVideoHighLight highLightInfo;

    @SerializedName("is_recommend")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 9)
    public boolean isRecommend;

    @SerializedName("xigua_guide")
    @WireField(adapter = "com.ss.ugc.aweme.XiguaGuide#ADAPTER", tag = 3)
    public XiguaGuide xiguaGuide;
    public static final Parcelable.Creator<LVideoBriefStruct> CREATOR = new C445510HSg(LVideoBriefStruct.class);
    public static final ProtoAdapter<LVideoBriefStruct> ADAPTER = new ProtoAdapter_LVideoBriefStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.albumInfo, i);
        parcel.writeParcelable(this.episodeInfo, i);
        parcel.writeParcelable(this.xiguaGuide, i);
        parcel.writeParcelable(this.highLightInfo, i);
        parcel.writeParcelable(this.config, i);
        parcel.writeInt(this.containerType);
        parcel.writeLong(this.cursor);
        parcel.writeString(this.authorRoleTitle);
        parcel.writeByte(this.isRecommend ? (byte) 1 : (byte) 0);
    }

    public static final class ProtoAdapter_LVideoBriefStruct extends ProtoAdapter<LVideoBriefStruct> {
        public ProtoAdapter_LVideoBriefStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, LVideoBriefStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LVideoBriefStruct lVideoBriefStruct) {
            return AlbumInfoStruct.ADAPTER.encodedSizeWithTag(1, lVideoBriefStruct.albumInfo) + EpisodeInfoStructNew.ADAPTER.encodedSizeWithTag(2, lVideoBriefStruct.episodeInfo) + XiguaGuide.ADAPTER.encodedSizeWithTag(3, lVideoBriefStruct.xiguaGuide) + LVideoHighLight.ADAPTER.encodedSizeWithTag(4, lVideoBriefStruct.highLightInfo) + LVideoPreviewConfig.ADAPTER.encodedSizeWithTag(5, lVideoBriefStruct.config) + ProtoAdapter.INT32.encodedSizeWithTag(6, Integer.valueOf(lVideoBriefStruct.containerType)) + ProtoAdapter.INT64.encodedSizeWithTag(7, Long.valueOf(lVideoBriefStruct.cursor)) + ProtoAdapter.STRING.encodedSizeWithTag(8, lVideoBriefStruct.authorRoleTitle) + ProtoAdapter.BOOL.encodedSizeWithTag(9, Boolean.valueOf(lVideoBriefStruct.isRecommend)) + lVideoBriefStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LVideoBriefStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.album_info(AlbumInfoStruct.ADAPTER.decode(protoReader));
                            break;
                        case 2:
                            builder.episode_info(EpisodeInfoStructNew.ADAPTER.decode(protoReader));
                            break;
                        case 3:
                            builder.xigua_guide(XiguaGuide.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.high_light_info(LVideoHighLight.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.config(LVideoPreviewConfig.ADAPTER.decode(protoReader));
                            break;
                        case 6:
                            builder.container_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.author_role_title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.is_recommend(ProtoAdapter.BOOL.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, LVideoBriefStruct lVideoBriefStruct) {
            AlbumInfoStruct.ADAPTER.encodeWithTag(protoWriter, 1, lVideoBriefStruct.albumInfo);
            EpisodeInfoStructNew.ADAPTER.encodeWithTag(protoWriter, 2, lVideoBriefStruct.episodeInfo);
            XiguaGuide.ADAPTER.encodeWithTag(protoWriter, 3, lVideoBriefStruct.xiguaGuide);
            LVideoHighLight.ADAPTER.encodeWithTag(protoWriter, 4, lVideoBriefStruct.highLightInfo);
            LVideoPreviewConfig.ADAPTER.encodeWithTag(protoWriter, 5, lVideoBriefStruct.config);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, Integer.valueOf(lVideoBriefStruct.containerType));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 7, Long.valueOf(lVideoBriefStruct.cursor));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 8, lVideoBriefStruct.authorRoleTitle);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 9, Boolean.valueOf(lVideoBriefStruct.isRecommend));
            protoWriter.writeBytes(lVideoBriefStruct.unknownFields());
        }
    }

    public LVideoBriefStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<LVideoBriefStruct, Builder> {
        public AlbumInfoStruct album_info;
        public String author_role_title;
        public LVideoPreviewConfig config;
        public int container_type;
        public long cursor;
        public EpisodeInfoStructNew episode_info;
        public LVideoHighLight high_light_info;
        public boolean is_recommend;
        public XiguaGuide xigua_guide;

        @Override // com.squareup.wire.Message.Builder
        public LVideoBriefStruct build() {
            return new LVideoBriefStruct(this.album_info, this.episode_info, this.xigua_guide, this.high_light_info, this.config, Integer.valueOf(this.container_type), Long.valueOf(this.cursor), this.author_role_title, Boolean.valueOf(this.is_recommend), buildUnknownFields());
        }

        public Builder album_info(AlbumInfoStruct albumInfoStruct) {
            this.album_info = albumInfoStruct;
            return this;
        }

        public Builder author_role_title(String str) {
            this.author_role_title = str;
            return this;
        }

        public Builder config(LVideoPreviewConfig lVideoPreviewConfig) {
            this.config = lVideoPreviewConfig;
            return this;
        }

        public Builder episode_info(EpisodeInfoStructNew episodeInfoStructNew) {
            this.episode_info = episodeInfoStructNew;
            return this;
        }

        public Builder high_light_info(LVideoHighLight lVideoHighLight) {
            this.high_light_info = lVideoHighLight;
            return this;
        }

        public Builder xigua_guide(XiguaGuide xiguaGuide) {
            this.xigua_guide = xiguaGuide;
            return this;
        }

        public Builder container_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.container_type = num.intValue();
            return this;
        }

        public Builder cursor(Long l) {
            if (l == null) {
                return this;
            }
            this.cursor = l.longValue();
            return this;
        }

        public Builder is_recommend(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.is_recommend = bool.booleanValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.album_info = this.albumInfo;
        builder.episode_info = this.episodeInfo;
        builder.xigua_guide = this.xiguaGuide;
        builder.high_light_info = this.highLightInfo;
        builder.config = this.config;
        builder.container_type = this.containerType;
        builder.cursor = this.cursor;
        builder.author_role_title = this.authorRoleTitle;
        builder.is_recommend = this.isRecommend;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.albumInfo, this.episodeInfo, this.xiguaGuide, this.highLightInfo, this.config, Integer.valueOf(this.containerType), Long.valueOf(this.cursor), this.authorRoleTitle, Boolean.valueOf(this.isRecommend));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.albumInfo != null) {
            sb.append(", album_info=");
            sb.append(this.albumInfo);
        }
        if (this.episodeInfo != null) {
            sb.append(", episode_info=");
            sb.append(this.episodeInfo);
        }
        if (this.xiguaGuide != null) {
            sb.append(", xigua_guide=");
            sb.append(this.xiguaGuide);
        }
        if (this.highLightInfo != null) {
            sb.append(", high_light_info=");
            sb.append(this.highLightInfo);
        }
        if (this.config != null) {
            sb.append(", config=");
            sb.append(this.config);
        }
        sb.append(", container_type=");
        sb.append(this.containerType);
        sb.append(", cursor=");
        sb.append(this.cursor);
        if (this.authorRoleTitle != null) {
            sb.append(", author_role_title=");
            sb.append(this.authorRoleTitle);
        }
        sb.append(", is_recommend=");
        sb.append(this.isRecommend);
        sb.replace(0, 2, "LVideoBriefStruct{");
        sb.append('}');
        return sb.toString();
    }

    public LVideoBriefStruct(Parcel parcel) {
        boolean z;
        super(parcel);
        this.albumInfo = (AlbumInfoStruct) parcel.readParcelable(AlbumInfoStruct.class.getClassLoader());
        this.episodeInfo = (EpisodeInfoStructNew) parcel.readParcelable(EpisodeInfoStructNew.class.getClassLoader());
        this.xiguaGuide = (XiguaGuide) parcel.readParcelable(XiguaGuide.class.getClassLoader());
        this.highLightInfo = (LVideoHighLight) parcel.readParcelable(LVideoHighLight.class.getClassLoader());
        this.config = (LVideoPreviewConfig) parcel.readParcelable(LVideoPreviewConfig.class.getClassLoader());
        this.containerType = parcel.readInt();
        this.cursor = parcel.readLong();
        this.authorRoleTitle = parcel.readString();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isRecommend = z;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof LVideoBriefStruct)) {
            return false;
        }
        LVideoBriefStruct lVideoBriefStruct = (LVideoBriefStruct) obj;
        if (unknownFields().equals(lVideoBriefStruct.unknownFields()) && Internal.equals(this.albumInfo, lVideoBriefStruct.albumInfo) && Internal.equals(this.episodeInfo, lVideoBriefStruct.episodeInfo) && Internal.equals(this.xiguaGuide, lVideoBriefStruct.xiguaGuide) && Internal.equals(this.highLightInfo, lVideoBriefStruct.highLightInfo) && Internal.equals(this.config, lVideoBriefStruct.config) && Internal.equals(Integer.valueOf(this.containerType), Integer.valueOf(lVideoBriefStruct.containerType)) && Internal.equals(Long.valueOf(this.cursor), Long.valueOf(lVideoBriefStruct.cursor)) && Internal.equals(this.authorRoleTitle, lVideoBriefStruct.authorRoleTitle) && Internal.equals(Boolean.valueOf(this.isRecommend), Boolean.valueOf(lVideoBriefStruct.isRecommend))) {
            return true;
        }
        return false;
    }

    public LVideoBriefStruct(AlbumInfoStruct albumInfoStruct, EpisodeInfoStructNew episodeInfoStructNew, XiguaGuide xiguaGuide, LVideoHighLight lVideoHighLight, LVideoPreviewConfig lVideoPreviewConfig, Integer num, Long l, String str, Boolean bool) {
        this(albumInfoStruct, episodeInfoStructNew, xiguaGuide, lVideoHighLight, lVideoPreviewConfig, num, l, str, bool, ByteString.EMPTY);
    }

    public LVideoBriefStruct(AlbumInfoStruct albumInfoStruct, EpisodeInfoStructNew episodeInfoStructNew, XiguaGuide xiguaGuide, LVideoHighLight lVideoHighLight, LVideoPreviewConfig lVideoPreviewConfig, Integer num, Long l, String str, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.albumInfo = albumInfoStruct;
        this.episodeInfo = episodeInfoStructNew;
        this.xiguaGuide = xiguaGuide;
        this.highLightInfo = lVideoHighLight;
        this.config = lVideoPreviewConfig;
        this.containerType = num.intValue();
        this.cursor = l.longValue();
        this.authorRoleTitle = str;
        this.isRecommend = bool.booleanValue();
    }
}
