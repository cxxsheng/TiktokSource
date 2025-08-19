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
public final class VideoGameDataChannelConfigStruct extends Message<VideoGameDataChannelConfigStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("game_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String gameId;

    @SerializedName("gum_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String gumId;

    @SerializedName("video_stay_limit")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long videoStayLimit;
    public static final Parcelable.Creator<VideoGameDataChannelConfigStruct> CREATOR = new C445510HSg(VideoGameDataChannelConfigStruct.class);
    public static final ProtoAdapter<VideoGameDataChannelConfigStruct> ADAPTER = new ProtoAdapter_VideoGameDataChannelConfigStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.gumId);
        parcel.writeString(this.gameId);
        parcel.writeLong(this.videoStayLimit);
    }

    public static final class ProtoAdapter_VideoGameDataChannelConfigStruct extends ProtoAdapter<VideoGameDataChannelConfigStruct> {
        public ProtoAdapter_VideoGameDataChannelConfigStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoGameDataChannelConfigStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, videoGameDataChannelConfigStruct.gumId) + protoAdapter.encodedSizeWithTag(2, videoGameDataChannelConfigStruct.gameId) + ProtoAdapter.INT64.encodedSizeWithTag(3, Long.valueOf(videoGameDataChannelConfigStruct.videoStayLimit)) + videoGameDataChannelConfigStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoGameDataChannelConfigStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.video_stay_limit(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.game_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.gum_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, videoGameDataChannelConfigStruct.gumId);
            protoAdapter.encodeWithTag(protoWriter, 2, videoGameDataChannelConfigStruct.gameId);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, Long.valueOf(videoGameDataChannelConfigStruct.videoStayLimit));
            protoWriter.writeBytes(videoGameDataChannelConfigStruct.unknownFields());
        }
    }

    public VideoGameDataChannelConfigStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoGameDataChannelConfigStruct, Builder> {
        public String game_id;
        public String gum_id;
        public long video_stay_limit;

        @Override // com.squareup.wire.Message.Builder
        public VideoGameDataChannelConfigStruct build() {
            return new VideoGameDataChannelConfigStruct(this.gum_id, this.game_id, Long.valueOf(this.video_stay_limit), buildUnknownFields());
        }

        public Builder game_id(String str) {
            this.game_id = str;
            return this;
        }

        public Builder gum_id(String str) {
            this.gum_id = str;
            return this;
        }

        public Builder video_stay_limit(Long l) {
            if (l == null) {
                return this;
            }
            this.video_stay_limit = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.gum_id = this.gumId;
        builder.game_id = this.gameId;
        builder.video_stay_limit = this.videoStayLimit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.gumId, this.gameId, Long.valueOf(this.videoStayLimit));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.gumId != null) {
            sb.append(", gum_id=");
            sb.append(this.gumId);
        }
        if (this.gameId != null) {
            sb.append(", game_id=");
            sb.append(this.gameId);
        }
        sb.append(", video_stay_limit=");
        sb.append(this.videoStayLimit);
        sb.replace(0, 2, "VideoGameDataChannelConfigStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VideoGameDataChannelConfigStruct(Parcel parcel) {
        super(parcel);
        this.gumId = parcel.readString();
        this.gameId = parcel.readString();
        this.videoStayLimit = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoGameDataChannelConfigStruct)) {
            return false;
        }
        VideoGameDataChannelConfigStruct videoGameDataChannelConfigStruct = (VideoGameDataChannelConfigStruct) obj;
        if (unknownFields().equals(videoGameDataChannelConfigStruct.unknownFields()) && Internal.equals(this.gumId, videoGameDataChannelConfigStruct.gumId) && Internal.equals(this.gameId, videoGameDataChannelConfigStruct.gameId) && Internal.equals(Long.valueOf(this.videoStayLimit), Long.valueOf(videoGameDataChannelConfigStruct.videoStayLimit))) {
            return true;
        }
        return false;
    }

    public VideoGameDataChannelConfigStruct(String str, String str2, Long l) {
        this(str, str2, l, ByteString.EMPTY);
    }

    public VideoGameDataChannelConfigStruct(String str, String str2, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.gumId = str;
        this.gameId = str2;
        this.videoStayLimit = l.longValue();
    }
}
