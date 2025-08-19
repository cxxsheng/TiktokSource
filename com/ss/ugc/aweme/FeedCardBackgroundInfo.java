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
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class FeedCardBackgroundInfo extends Message<FeedCardBackgroundInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("bg_color")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public String bgColor;

    @SerializedName("bg_music_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String bgMusicUrl;

    @SerializedName("bg_picture_extra_urls")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public List<String> bgPictureExtraUrls;

    @SerializedName("bg_picture_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String bgPictureUrl;

    @SerializedName("bg_video")
    @WireField(adapter = "com.ss.ugc.aweme.FeedCardBackgroundVideoInfo#ADAPTER", tag = 3)
    public FeedCardBackgroundVideoInfo bgVideo;

    @SerializedName("need_show")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public boolean needShow;

    @SerializedName("type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String type;
    public static final Parcelable.Creator<FeedCardBackgroundInfo> CREATOR = new C445510HSg(FeedCardBackgroundInfo.class);
    public static final ProtoAdapter<FeedCardBackgroundInfo> ADAPTER = new ProtoAdapter_FeedCardBackgroundInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeByte(this.needShow ? (byte) 1 : (byte) 0);
        parcel.writeString(this.type);
        parcel.writeParcelable(this.bgVideo, i);
        parcel.writeString(this.bgPictureUrl);
        parcel.writeString(this.bgMusicUrl);
        parcel.writeStringList(this.bgPictureExtraUrls);
        parcel.writeString(this.bgColor);
    }

    public static final class ProtoAdapter_FeedCardBackgroundInfo extends ProtoAdapter<FeedCardBackgroundInfo> {
        public ProtoAdapter_FeedCardBackgroundInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardBackgroundInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardBackgroundInfo feedCardBackgroundInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.BOOL.encodedSizeWithTag(1, Boolean.valueOf(feedCardBackgroundInfo.needShow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, feedCardBackgroundInfo.type) + FeedCardBackgroundVideoInfo.ADAPTER.encodedSizeWithTag(3, feedCardBackgroundInfo.bgVideo) + protoAdapter.encodedSizeWithTag(4, feedCardBackgroundInfo.bgPictureUrl) + protoAdapter.encodedSizeWithTag(5, feedCardBackgroundInfo.bgMusicUrl) + protoAdapter.asRepeated().encodedSizeWithTag(6, feedCardBackgroundInfo.bgPictureExtraUrls) + protoAdapter.encodedSizeWithTag(7, feedCardBackgroundInfo.bgColor) + feedCardBackgroundInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardBackgroundInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.need_show(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 2:
                            builder.type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.bg_video(FeedCardBackgroundVideoInfo.ADAPTER.decode(protoReader));
                            break;
                        case 4:
                            builder.bg_picture_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.bg_music_url(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.bg_picture_extra_urls.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.bg_color(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedCardBackgroundInfo feedCardBackgroundInfo) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, Boolean.valueOf(feedCardBackgroundInfo.needShow));
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, feedCardBackgroundInfo.type);
            FeedCardBackgroundVideoInfo.ADAPTER.encodeWithTag(protoWriter, 3, feedCardBackgroundInfo.bgVideo);
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardBackgroundInfo.bgPictureUrl);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardBackgroundInfo.bgMusicUrl);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, feedCardBackgroundInfo.bgPictureExtraUrls);
            protoAdapter.encodeWithTag(protoWriter, 7, feedCardBackgroundInfo.bgColor);
            protoWriter.writeBytes(feedCardBackgroundInfo.unknownFields());
        }
    }

    public FeedCardBackgroundInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardBackgroundInfo, Builder> {
        public String bg_color;
        public String bg_music_url;
        public List<String> bg_picture_extra_urls = Internal.newMutableList();
        public String bg_picture_url;
        public FeedCardBackgroundVideoInfo bg_video;
        public boolean need_show;
        public String type;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardBackgroundInfo build() {
            return new FeedCardBackgroundInfo(Boolean.valueOf(this.need_show), this.type, this.bg_video, this.bg_picture_url, this.bg_music_url, this.bg_picture_extra_urls, this.bg_color, buildUnknownFields());
        }

        public Builder bg_color(String str) {
            this.bg_color = str;
            return this;
        }

        public Builder bg_music_url(String str) {
            this.bg_music_url = str;
            return this;
        }

        public Builder bg_picture_url(String str) {
            this.bg_picture_url = str;
            return this;
        }

        public Builder bg_video(FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo) {
            this.bg_video = feedCardBackgroundVideoInfo;
            return this;
        }

        public Builder type(String str) {
            this.type = str;
            return this;
        }

        public Builder bg_picture_extra_urls(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.bg_picture_extra_urls = list;
            return this;
        }

        public Builder need_show(Boolean bool) {
            if (bool == null) {
                return this;
            }
            this.need_show = bool.booleanValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Boolean.valueOf(this.needShow), this.type, this.bgVideo, this.bgPictureUrl, this.bgMusicUrl, this.bgPictureExtraUrls, this.bgColor);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.need_show = this.needShow;
        builder.type = this.type;
        builder.bg_video = this.bgVideo;
        builder.bg_picture_url = this.bgPictureUrl;
        builder.bg_music_url = this.bgMusicUrl;
        builder.bg_picture_extra_urls = Internal.copyOf("bgPictureExtraUrls", this.bgPictureExtraUrls);
        builder.bg_color = this.bgColor;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", need_show=");
        sb.append(this.needShow);
        if (this.type != null) {
            sb.append(", type=");
            sb.append(this.type);
        }
        if (this.bgVideo != null) {
            sb.append(", bg_video=");
            sb.append(this.bgVideo);
        }
        if (this.bgPictureUrl != null) {
            sb.append(", bg_picture_url=");
            sb.append(this.bgPictureUrl);
        }
        if (this.bgMusicUrl != null) {
            sb.append(", bg_music_url=");
            sb.append(this.bgMusicUrl);
        }
        List<String> list = this.bgPictureExtraUrls;
        if (list != null && !list.isEmpty()) {
            sb.append(", bg_picture_extra_urls=");
            sb.append(this.bgPictureExtraUrls);
        }
        if (this.bgColor != null) {
            sb.append(", bg_color=");
            sb.append(this.bgColor);
        }
        sb.replace(0, 2, "FeedCardBackgroundInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardBackgroundInfo(Parcel parcel) {
        boolean z;
        super(parcel);
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.needShow = z;
        this.type = parcel.readString();
        this.bgVideo = (FeedCardBackgroundVideoInfo) parcel.readParcelable(FeedCardBackgroundVideoInfo.class.getClassLoader());
        this.bgPictureUrl = parcel.readString();
        this.bgMusicUrl = parcel.readString();
        this.bgPictureExtraUrls = parcel.createStringArrayList();
        this.bgColor = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardBackgroundInfo)) {
            return false;
        }
        FeedCardBackgroundInfo feedCardBackgroundInfo = (FeedCardBackgroundInfo) obj;
        if (unknownFields().equals(feedCardBackgroundInfo.unknownFields()) && Internal.equals(Boolean.valueOf(this.needShow), Boolean.valueOf(feedCardBackgroundInfo.needShow)) && Internal.equals(this.type, feedCardBackgroundInfo.type) && Internal.equals(this.bgVideo, feedCardBackgroundInfo.bgVideo) && Internal.equals(this.bgPictureUrl, feedCardBackgroundInfo.bgPictureUrl) && Internal.equals(this.bgMusicUrl, feedCardBackgroundInfo.bgMusicUrl) && Internal.equals(this.bgPictureExtraUrls, feedCardBackgroundInfo.bgPictureExtraUrls) && Internal.equals(this.bgColor, feedCardBackgroundInfo.bgColor)) {
            return true;
        }
        return false;
    }

    public FeedCardBackgroundInfo(Boolean bool, String str, FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo, String str2, String str3, List<String> list, String str4) {
        this(bool, str, feedCardBackgroundVideoInfo, str2, str3, list, str4, ByteString.EMPTY);
    }

    public FeedCardBackgroundInfo(Boolean bool, String str, FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo, String str2, String str3, List<String> list, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.needShow = bool.booleanValue();
        this.type = str;
        this.bgVideo = feedCardBackgroundVideoInfo;
        this.bgPictureUrl = str2;
        this.bgMusicUrl = str3;
        this.bgPictureExtraUrls = Internal.immutableCopyOf("bgPictureExtraUrls", list);
        this.bgColor = str4;
    }
}
