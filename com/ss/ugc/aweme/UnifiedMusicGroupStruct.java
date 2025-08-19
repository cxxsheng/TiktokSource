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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class UnifiedMusicGroupStruct extends Message<UnifiedMusicGroupStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("author")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String author;

    @SerializedName("major_ug_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 8)
    public long majorUgId;

    @SerializedName("medium_cover_url")
    @WireField(adapter = "com.ss.android.ugc.aweme.base.model.UrlModel#ADAPTER", tag = 4)
    public UrlModel mediumCoverUrl;

    @SerializedName("minor_ug_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 9)
    public long minorUgId;

    @SerializedName("music_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public long musicId;

    @SerializedName("song_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long songId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String title;

    @SerializedName("ug_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long ugId;

    @SerializedName("use_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long useCount;
    public static final Parcelable.Creator<UnifiedMusicGroupStruct> CREATOR = new C445510HSg(UnifiedMusicGroupStruct.class);
    public static final ProtoAdapter<UnifiedMusicGroupStruct> ADAPTER = new ProtoAdapter_UnifiedMusicGroupStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.songId);
        parcel.writeString(this.title);
        parcel.writeString(this.author);
        parcel.writeParcelable(this.mediumCoverUrl, i);
        parcel.writeLong(this.ugId);
        parcel.writeLong(this.useCount);
        parcel.writeLong(this.musicId);
        parcel.writeLong(this.majorUgId);
        parcel.writeLong(this.minorUgId);
    }

    public static final class ProtoAdapter_UnifiedMusicGroupStruct extends ProtoAdapter<UnifiedMusicGroupStruct> {
        public ProtoAdapter_UnifiedMusicGroupStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, UnifiedMusicGroupStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, Long.valueOf(unifiedMusicGroupStruct.songId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, unifiedMusicGroupStruct.title) + protoAdapter2.encodedSizeWithTag(3, unifiedMusicGroupStruct.author) + UrlModel.ADAPTER.encodedSizeWithTag(4, unifiedMusicGroupStruct.mediumCoverUrl) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(unifiedMusicGroupStruct.ugId)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(unifiedMusicGroupStruct.useCount)) + protoAdapter.encodedSizeWithTag(7, Long.valueOf(unifiedMusicGroupStruct.musicId)) + protoAdapter.encodedSizeWithTag(8, Long.valueOf(unifiedMusicGroupStruct.majorUgId)) + protoAdapter.encodedSizeWithTag(9, Long.valueOf(unifiedMusicGroupStruct.minorUgId)) + unifiedMusicGroupStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UnifiedMusicGroupStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.song_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.author(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.medium_cover_url(UrlModel.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.ug_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.use_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.music_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.major_ug_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 9:
                            builder.minor_ug_id(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UnifiedMusicGroupStruct unifiedMusicGroupStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(unifiedMusicGroupStruct.songId));
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, unifiedMusicGroupStruct.title);
            protoAdapter2.encodeWithTag(protoWriter, 3, unifiedMusicGroupStruct.author);
            UrlModel.ADAPTER.encodeWithTag(protoWriter, 4, unifiedMusicGroupStruct.mediumCoverUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(unifiedMusicGroupStruct.ugId));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(unifiedMusicGroupStruct.useCount));
            protoAdapter.encodeWithTag(protoWriter, 7, Long.valueOf(unifiedMusicGroupStruct.musicId));
            protoAdapter.encodeWithTag(protoWriter, 8, Long.valueOf(unifiedMusicGroupStruct.majorUgId));
            protoAdapter.encodeWithTag(protoWriter, 9, Long.valueOf(unifiedMusicGroupStruct.minorUgId));
            protoWriter.writeBytes(unifiedMusicGroupStruct.unknownFields());
        }
    }

    public UnifiedMusicGroupStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<UnifiedMusicGroupStruct, Builder> {
        public String author;
        public long major_ug_id;
        public UrlModel medium_cover_url;
        public long minor_ug_id;
        public long music_id;
        public long song_id;
        public String title;
        public long ug_id;
        public long use_count;

        @Override // com.squareup.wire.Message.Builder
        public UnifiedMusicGroupStruct build() {
            return new UnifiedMusicGroupStruct(Long.valueOf(this.song_id), this.title, this.author, this.medium_cover_url, Long.valueOf(this.ug_id), Long.valueOf(this.use_count), Long.valueOf(this.music_id), Long.valueOf(this.major_ug_id), Long.valueOf(this.minor_ug_id), buildUnknownFields());
        }

        public Builder author(String str) {
            this.author = str;
            return this;
        }

        public Builder medium_cover_url(UrlModel urlModel) {
            this.medium_cover_url = urlModel;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder major_ug_id(Long l) {
            if (l == null) {
                return this;
            }
            this.major_ug_id = l.longValue();
            return this;
        }

        public Builder minor_ug_id(Long l) {
            if (l == null) {
                return this;
            }
            this.minor_ug_id = l.longValue();
            return this;
        }

        public Builder music_id(Long l) {
            if (l == null) {
                return this;
            }
            this.music_id = l.longValue();
            return this;
        }

        public Builder song_id(Long l) {
            if (l == null) {
                return this;
            }
            this.song_id = l.longValue();
            return this;
        }

        public Builder ug_id(Long l) {
            if (l == null) {
                return this;
            }
            this.ug_id = l.longValue();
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
        builder.song_id = this.songId;
        builder.title = this.title;
        builder.author = this.author;
        builder.medium_cover_url = this.mediumCoverUrl;
        builder.ug_id = this.ugId;
        builder.use_count = this.useCount;
        builder.music_id = this.musicId;
        builder.major_ug_id = this.majorUgId;
        builder.minor_ug_id = this.minorUgId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.songId), this.title, this.author, this.mediumCoverUrl, Long.valueOf(this.ugId), Long.valueOf(this.useCount), Long.valueOf(this.musicId), Long.valueOf(this.majorUgId), Long.valueOf(this.minorUgId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", song_id=");
        sb.append(this.songId);
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        if (this.author != null) {
            sb.append(", author=");
            sb.append(this.author);
        }
        if (this.mediumCoverUrl != null) {
            sb.append(", medium_cover_url=");
            sb.append(this.mediumCoverUrl);
        }
        sb.append(", ug_id=");
        sb.append(this.ugId);
        sb.append(", use_count=");
        sb.append(this.useCount);
        sb.append(", music_id=");
        sb.append(this.musicId);
        sb.append(", major_ug_id=");
        sb.append(this.majorUgId);
        sb.append(", minor_ug_id=");
        sb.append(this.minorUgId);
        sb.replace(0, 2, "UnifiedMusicGroupStruct{");
        sb.append('}');
        return sb.toString();
    }

    public UnifiedMusicGroupStruct(Parcel parcel) {
        super(parcel);
        this.songId = parcel.readLong();
        this.title = parcel.readString();
        this.author = parcel.readString();
        this.mediumCoverUrl = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.ugId = parcel.readLong();
        this.useCount = parcel.readLong();
        this.musicId = parcel.readLong();
        this.majorUgId = parcel.readLong();
        this.minorUgId = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UnifiedMusicGroupStruct)) {
            return false;
        }
        UnifiedMusicGroupStruct unifiedMusicGroupStruct = (UnifiedMusicGroupStruct) obj;
        if (unknownFields().equals(unifiedMusicGroupStruct.unknownFields()) && Internal.equals(Long.valueOf(this.songId), Long.valueOf(unifiedMusicGroupStruct.songId)) && Internal.equals(this.title, unifiedMusicGroupStruct.title) && Internal.equals(this.author, unifiedMusicGroupStruct.author) && Internal.equals(this.mediumCoverUrl, unifiedMusicGroupStruct.mediumCoverUrl) && Internal.equals(Long.valueOf(this.ugId), Long.valueOf(unifiedMusicGroupStruct.ugId)) && Internal.equals(Long.valueOf(this.useCount), Long.valueOf(unifiedMusicGroupStruct.useCount)) && Internal.equals(Long.valueOf(this.musicId), Long.valueOf(unifiedMusicGroupStruct.musicId)) && Internal.equals(Long.valueOf(this.majorUgId), Long.valueOf(unifiedMusicGroupStruct.majorUgId)) && Internal.equals(Long.valueOf(this.minorUgId), Long.valueOf(unifiedMusicGroupStruct.minorUgId))) {
            return true;
        }
        return false;
    }

    public UnifiedMusicGroupStruct(Long l, String str, String str2, UrlModel urlModel, Long l2, Long l3, Long l4, Long l5, Long l6) {
        this(l, str, str2, urlModel, l2, l3, l4, l5, l6, ByteString.EMPTY);
    }

    public UnifiedMusicGroupStruct(Long l, String str, String str2, UrlModel urlModel, Long l2, Long l3, Long l4, Long l5, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.songId = l.longValue();
        this.title = str;
        this.author = str2;
        this.mediumCoverUrl = urlModel;
        this.ugId = l2.longValue();
        this.useCount = l3.longValue();
        this.musicId = l4.longValue();
        this.majorUgId = l5.longValue();
        this.minorUgId = l6.longValue();
    }
}
