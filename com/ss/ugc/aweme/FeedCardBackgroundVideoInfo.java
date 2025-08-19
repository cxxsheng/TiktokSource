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

/* loaded from: classes37.dex */
public final class FeedCardBackgroundVideoInfo extends Message<FeedCardBackgroundVideoInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("default_pic_url")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public String defaultPicUrl;

    @SerializedName("height")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int height;

    @SerializedName("poster")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public String poster;

    @SerializedName("src")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String src;

    @SerializedName("video_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String videoId;

    @SerializedName("width")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int width;
    public static final Parcelable.Creator<FeedCardBackgroundVideoInfo> CREATOR = new C445510HSg(FeedCardBackgroundVideoInfo.class);
    public static final ProtoAdapter<FeedCardBackgroundVideoInfo> ADAPTER = new ProtoAdapter_FeedCardBackgroundVideoInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.src);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeString(this.videoId);
        parcel.writeString(this.poster);
        parcel.writeString(this.defaultPicUrl);
    }

    public static final class ProtoAdapter_FeedCardBackgroundVideoInfo extends ProtoAdapter<FeedCardBackgroundVideoInfo> {
        public ProtoAdapter_FeedCardBackgroundVideoInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedCardBackgroundVideoInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, feedCardBackgroundVideoInfo.src);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, Integer.valueOf(feedCardBackgroundVideoInfo.height)) + protoAdapter2.encodedSizeWithTag(3, Integer.valueOf(feedCardBackgroundVideoInfo.width)) + protoAdapter.encodedSizeWithTag(4, feedCardBackgroundVideoInfo.videoId) + protoAdapter.encodedSizeWithTag(5, feedCardBackgroundVideoInfo.poster) + protoAdapter.encodedSizeWithTag(6, feedCardBackgroundVideoInfo.defaultPicUrl) + feedCardBackgroundVideoInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedCardBackgroundVideoInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.src(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.height(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.width(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.video_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.poster(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 6:
                            builder.default_pic_url(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, feedCardBackgroundVideoInfo.src);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, Integer.valueOf(feedCardBackgroundVideoInfo.height));
            protoAdapter2.encodeWithTag(protoWriter, 3, Integer.valueOf(feedCardBackgroundVideoInfo.width));
            protoAdapter.encodeWithTag(protoWriter, 4, feedCardBackgroundVideoInfo.videoId);
            protoAdapter.encodeWithTag(protoWriter, 5, feedCardBackgroundVideoInfo.poster);
            protoAdapter.encodeWithTag(protoWriter, 6, feedCardBackgroundVideoInfo.defaultPicUrl);
            protoWriter.writeBytes(feedCardBackgroundVideoInfo.unknownFields());
        }
    }

    public FeedCardBackgroundVideoInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedCardBackgroundVideoInfo, Builder> {
        public String default_pic_url;
        public int height;
        public String poster;
        public String src;
        public String video_id;
        public int width;

        @Override // com.squareup.wire.Message.Builder
        public FeedCardBackgroundVideoInfo build() {
            return new FeedCardBackgroundVideoInfo(this.src, Integer.valueOf(this.height), Integer.valueOf(this.width), this.video_id, this.poster, this.default_pic_url, buildUnknownFields());
        }

        public Builder default_pic_url(String str) {
            this.default_pic_url = str;
            return this;
        }

        public Builder poster(String str) {
            this.poster = str;
            return this;
        }

        public Builder src(String str) {
            this.src = str;
            return this;
        }

        public Builder video_id(String str) {
            this.video_id = str;
            return this;
        }

        public Builder height(Integer num) {
            if (num == null) {
                return this;
            }
            this.height = num.intValue();
            return this;
        }

        public Builder width(Integer num) {
            if (num == null) {
                return this;
            }
            this.width = num.intValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.src, Integer.valueOf(this.height), Integer.valueOf(this.width), this.videoId, this.poster, this.defaultPicUrl);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.src = this.src;
        builder.height = this.height;
        builder.width = this.width;
        builder.video_id = this.videoId;
        builder.poster = this.poster;
        builder.default_pic_url = this.defaultPicUrl;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.src != null) {
            sb.append(", src=");
            sb.append(this.src);
        }
        sb.append(", height=");
        sb.append(this.height);
        sb.append(", width=");
        sb.append(this.width);
        if (this.videoId != null) {
            sb.append(", video_id=");
            sb.append(this.videoId);
        }
        if (this.poster != null) {
            sb.append(", poster=");
            sb.append(this.poster);
        }
        if (this.defaultPicUrl != null) {
            sb.append(", default_pic_url=");
            sb.append(this.defaultPicUrl);
        }
        sb.replace(0, 2, "FeedCardBackgroundVideoInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedCardBackgroundVideoInfo(Parcel parcel) {
        super(parcel);
        this.src = parcel.readString();
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.videoId = parcel.readString();
        this.poster = parcel.readString();
        this.defaultPicUrl = parcel.readString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedCardBackgroundVideoInfo)) {
            return false;
        }
        FeedCardBackgroundVideoInfo feedCardBackgroundVideoInfo = (FeedCardBackgroundVideoInfo) obj;
        if (unknownFields().equals(feedCardBackgroundVideoInfo.unknownFields()) && Internal.equals(this.src, feedCardBackgroundVideoInfo.src) && Internal.equals(Integer.valueOf(this.height), Integer.valueOf(feedCardBackgroundVideoInfo.height)) && Internal.equals(Integer.valueOf(this.width), Integer.valueOf(feedCardBackgroundVideoInfo.width)) && Internal.equals(this.videoId, feedCardBackgroundVideoInfo.videoId) && Internal.equals(this.poster, feedCardBackgroundVideoInfo.poster) && Internal.equals(this.defaultPicUrl, feedCardBackgroundVideoInfo.defaultPicUrl)) {
            return true;
        }
        return false;
    }

    public FeedCardBackgroundVideoInfo(String str, Integer num, Integer num2, String str2, String str3, String str4) {
        this(str, num, num2, str2, str3, str4, ByteString.EMPTY);
    }

    public FeedCardBackgroundVideoInfo(String str, Integer num, Integer num2, String str2, String str3, String str4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.src = str;
        this.height = num.intValue();
        this.width = num2.intValue();
        this.videoId = str2;
        this.poster = str3;
        this.defaultPicUrl = str4;
    }
}
