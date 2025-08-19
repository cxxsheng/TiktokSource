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

/* loaded from: classes37.dex */
public final class SelectEpisodeButtonStruct extends Message<SelectEpisodeButtonStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("album_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String albumId;

    @SerializedName("aweme_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String awemeId;

    @SerializedName("button_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public int buttonType;

    @SerializedName("episode_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String episodeId;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String extra;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String title;

    @SerializedName("title_prefix")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String titlePrefix;
    public static final Parcelable.Creator<SelectEpisodeButtonStruct> CREATOR = new C445510HSg(SelectEpisodeButtonStruct.class);
    public static final ProtoAdapter<SelectEpisodeButtonStruct> ADAPTER = new ProtoAdapter_SelectEpisodeButtonStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.awemeId);
        parcel.writeString(this.titlePrefix);
        parcel.writeString(this.title);
        parcel.writeInt(this.buttonType);
        parcel.writeString(this.albumId);
        parcel.writeString(this.episodeId);
        parcel.writeString(this.extra);
    }

    public static final class ProtoAdapter_SelectEpisodeButtonStruct extends ProtoAdapter<SelectEpisodeButtonStruct> {
        public ProtoAdapter_SelectEpisodeButtonStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SelectEpisodeButtonStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SelectEpisodeButtonStruct selectEpisodeButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, selectEpisodeButtonStruct.awemeId) + protoAdapter.encodedSizeWithTag(2, selectEpisodeButtonStruct.titlePrefix) + protoAdapter.encodedSizeWithTag(3, selectEpisodeButtonStruct.title) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(selectEpisodeButtonStruct.buttonType)) + protoAdapter.encodedSizeWithTag(5, selectEpisodeButtonStruct.albumId) + protoAdapter.encodedSizeWithTag(6, selectEpisodeButtonStruct.episodeId) + protoAdapter.encodedSizeWithTag(7, selectEpisodeButtonStruct.extra) + selectEpisodeButtonStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SelectEpisodeButtonStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.aweme_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.title_prefix(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.title(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.button_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.album_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.episode_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.extra(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SelectEpisodeButtonStruct selectEpisodeButtonStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, selectEpisodeButtonStruct.awemeId);
            protoAdapter.encodeWithTag(protoWriter, 2, selectEpisodeButtonStruct.titlePrefix);
            protoAdapter.encodeWithTag(protoWriter, 3, selectEpisodeButtonStruct.title);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(selectEpisodeButtonStruct.buttonType));
            protoAdapter.encodeWithTag(protoWriter, 5, selectEpisodeButtonStruct.albumId);
            protoAdapter.encodeWithTag(protoWriter, 6, selectEpisodeButtonStruct.episodeId);
            protoAdapter.encodeWithTag(protoWriter, 7, selectEpisodeButtonStruct.extra);
            protoWriter.writeBytes(selectEpisodeButtonStruct.unknownFields());
        }
    }

    public SelectEpisodeButtonStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SelectEpisodeButtonStruct, Builder> {
        public String album_id;
        public String aweme_id;
        public int button_type;
        public String episode_id;
        public String extra;
        public String title;
        public String title_prefix;

        @Override // com.squareup.wire.Message.Builder
        public SelectEpisodeButtonStruct build() {
            return new SelectEpisodeButtonStruct(this.aweme_id, this.title_prefix, this.title, Integer.valueOf(this.button_type), this.album_id, this.episode_id, this.extra, buildUnknownFields());
        }

        public Builder album_id(String str) {
            this.album_id = str;
            return this;
        }

        public Builder aweme_id(String str) {
            this.aweme_id = str;
            return this;
        }

        public Builder episode_id(String str) {
            this.episode_id = str;
            return this;
        }

        public Builder extra(String str) {
            this.extra = str;
            return this;
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder title_prefix(String str) {
            this.title_prefix = str;
            return this;
        }

        public Builder button_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.button_type = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.awemeId, this.titlePrefix, this.title, Integer.valueOf(this.buttonType), this.albumId, this.episodeId, this.extra);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.aweme_id = this.awemeId;
        builder.title_prefix = this.titlePrefix;
        builder.title = this.title;
        builder.button_type = this.buttonType;
        builder.album_id = this.albumId;
        builder.episode_id = this.episodeId;
        builder.extra = this.extra;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.awemeId != null) {
            sb.append(", aweme_id=");
            sb.append(this.awemeId);
        }
        if (this.titlePrefix != null) {
            sb.append(", title_prefix=");
            sb.append(this.titlePrefix);
        }
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", button_type=");
        sb.append(this.buttonType);
        if (this.albumId != null) {
            sb.append(", album_id=");
            sb.append(this.albumId);
        }
        if (this.episodeId != null) {
            sb.append(", episode_id=");
            sb.append(this.episodeId);
        }
        if (this.extra != null) {
            sb.append(", extra=");
            sb.append(this.extra);
        }
        sb.replace(0, 2, "SelectEpisodeButtonStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SelectEpisodeButtonStruct(Parcel parcel) {
        super(parcel);
        this.awemeId = parcel.readString();
        this.titlePrefix = parcel.readString();
        this.title = parcel.readString();
        this.buttonType = parcel.readInt();
        this.albumId = parcel.readString();
        this.episodeId = parcel.readString();
        this.extra = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SelectEpisodeButtonStruct)) {
            return false;
        }
        SelectEpisodeButtonStruct selectEpisodeButtonStruct = (SelectEpisodeButtonStruct) obj;
        if (unknownFields().equals(selectEpisodeButtonStruct.unknownFields()) && Internal.equals(this.awemeId, selectEpisodeButtonStruct.awemeId) && Internal.equals(this.titlePrefix, selectEpisodeButtonStruct.titlePrefix) && Internal.equals(this.title, selectEpisodeButtonStruct.title) && Internal.equals(Integer.valueOf(this.buttonType), Integer.valueOf(selectEpisodeButtonStruct.buttonType)) && Internal.equals(this.albumId, selectEpisodeButtonStruct.albumId) && Internal.equals(this.episodeId, selectEpisodeButtonStruct.episodeId) && Internal.equals(this.extra, selectEpisodeButtonStruct.extra)) {
            return true;
        }
        return false;
    }

    public SelectEpisodeButtonStruct(String str, String str2, String str3, Integer num, String str4, String str5, String str6) {
        this(str, str2, str3, num, str4, str5, str6, ByteString.EMPTY);
    }

    public SelectEpisodeButtonStruct(String str, String str2, String str3, Integer num, String str4, String str5, String str6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.awemeId = str;
        this.titlePrefix = str2;
        this.title = str3;
        this.buttonType = num.intValue();
        this.albumId = str4;
        this.episodeId = str5;
        this.extra = str6;
    }
}
