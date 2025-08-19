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
public final class FeedCardSubscribePopupConfig extends Message<FeedCardSubscribePopupConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("iconUrl")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String iconurl;

    @SerializedName("id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String id;

    @SerializedName("maintitle")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String maintitle;

    @SerializedName("subtitle")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String subtitle;

    @SerializedName("thumbnail")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardSubscribePopupThumbnailConfig#ADAPTER", tag = 5)
    public FeedCardSubscribePopupThumbnailConfig thumbnail;
    public static final Parcelable.Creator<FeedCardSubscribePopupConfig> CREATOR = new C445510HSg(FeedCardSubscribePopupConfig.class);
    public static final ProtoAdapter<FeedCardSubscribePopupConfig> ADAPTER = new ProtoAdapter_FeedCardSubscribePopupConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.id);
        parcel.writeString(this.iconurl);
        parcel.writeString(this.maintitle);
        parcel.writeString(this.subtitle);
        parcel.writeParcelable(this.thumbnail, i);
    }

    public static final class ProtoAdapter_FeedCardSubscribePopupConfig extends ProtoAdapter<FeedCardSubscribePopupConfig> {
        public ProtoAdapter_FeedCardSubscribePopupConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardSubscribePopupConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardSubscribePopupConfig feedCardSubscribePopupConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, feedCardSubscribePopupConfig.id) + protoAdapter.encodedSizeWithTag(2, feedCardSubscribePopupConfig.iconurl) + protoAdapter.encodedSizeWithTag(3, feedCardSubscribePopupConfig.maintitle) + protoAdapter.encodedSizeWithTag(4, feedCardSubscribePopupConfig.subtitle) + FeedCardSubscribePopupThumbnailConfig.ADAPTER.encodedSizeWithTag(5, feedCardSubscribePopupConfig.thumbnail) + feedCardSubscribePopupConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardSubscribePopupConfig decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.thumbnail(FeedCardSubscribePopupThumbnailConfig.ADAPTER.decode(protoReader));
                                    }
                                } else {
                                    builder.subtitle(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.maintitle(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.iconUrl(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FeedCardSubscribePopupConfig feedCardSubscribePopupConfig) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardSubscribePopupConfig.id);
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardSubscribePopupConfig.iconurl);
            protoAdapter.encodeWithTag(protoWriter, 3, feedCardSubscribePopupConfig.maintitle);
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardSubscribePopupConfig.subtitle);
            FeedCardSubscribePopupThumbnailConfig.ADAPTER.encodeWithTag(protoWriter, 5, feedCardSubscribePopupConfig.thumbnail);
            protoWriter.writeBytes(feedCardSubscribePopupConfig.unknownFields());
        }
    }

    public FeedCardSubscribePopupConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardSubscribePopupConfig, Builder> {
        public String iconUrl;
        public String id;
        public String maintitle;
        public String subtitle;
        public FeedCardSubscribePopupThumbnailConfig thumbnail;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardSubscribePopupConfig build() {
            return new FeedCardSubscribePopupConfig(this.id, this.iconUrl, this.maintitle, this.subtitle, this.thumbnail, buildUnknownFields());
        }

        public Builder iconUrl(String str) {
            this.iconUrl = str;
            return this;
        }

        public Builder id(String str) {
            this.id = str;
            return this;
        }

        public Builder maintitle(String str) {
            this.maintitle = str;
            return this;
        }

        public Builder subtitle(String str) {
            this.subtitle = str;
            return this;
        }

        public Builder thumbnail(FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig) {
            this.thumbnail = feedCardSubscribePopupThumbnailConfig;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.id, this.iconurl, this.maintitle, this.subtitle, this.thumbnail);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.id = this.id;
        builder.iconUrl = this.iconurl;
        builder.maintitle = this.maintitle;
        builder.subtitle = this.subtitle;
        builder.thumbnail = this.thumbnail;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.id != null) {
            sb.append(", id=");
            sb.append(this.id);
        }
        if (this.iconurl != null) {
            sb.append(", iconUrl=");
            sb.append(this.iconurl);
        }
        if (this.maintitle != null) {
            sb.append(", maintitle=");
            sb.append(this.maintitle);
        }
        if (this.subtitle != null) {
            sb.append(", subtitle=");
            sb.append(this.subtitle);
        }
        if (this.thumbnail != null) {
            sb.append(", thumbnail=");
            sb.append(this.thumbnail);
        }
        sb.replace(0, 2, "FeedCardSubscribePopupConfig{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardSubscribePopupConfig(Parcel parcel) {
        super(parcel);
        this.id = parcel.readString();
        this.iconurl = parcel.readString();
        this.maintitle = parcel.readString();
        this.subtitle = parcel.readString();
        this.thumbnail = (FeedCardSubscribePopupThumbnailConfig) parcel.readParcelable(FeedCardSubscribePopupThumbnailConfig.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardSubscribePopupConfig)) {
            return false;
        }
        FeedCardSubscribePopupConfig feedCardSubscribePopupConfig = (FeedCardSubscribePopupConfig) obj;
        if (unknownFields().equals(feedCardSubscribePopupConfig.unknownFields()) && Internal.equals(this.id, feedCardSubscribePopupConfig.id) && Internal.equals(this.iconurl, feedCardSubscribePopupConfig.iconurl) && Internal.equals(this.maintitle, feedCardSubscribePopupConfig.maintitle) && Internal.equals(this.subtitle, feedCardSubscribePopupConfig.subtitle) && Internal.equals(this.thumbnail, feedCardSubscribePopupConfig.thumbnail)) {
            return true;
        }
        return false;
    }

    public FeedCardSubscribePopupConfig(String str, String str2, String str3, String str4, FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig) {
        this(str, str2, str3, str4, feedCardSubscribePopupThumbnailConfig, ByteString.EMPTY);
    }

    public FeedCardSubscribePopupConfig(String str, String str2, String str3, String str4, FeedCardSubscribePopupThumbnailConfig feedCardSubscribePopupThumbnailConfig, ByteString byteString) {
        super(ADAPTER, byteString);
        this.id = str;
        this.iconurl = str2;
        this.maintitle = str3;
        this.subtitle = str4;
        this.thumbnail = feedCardSubscribePopupThumbnailConfig;
    }
}
