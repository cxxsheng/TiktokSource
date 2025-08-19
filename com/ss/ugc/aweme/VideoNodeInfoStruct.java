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
public final class VideoNodeInfoStruct extends Message<VideoNodeInfoStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("high_light")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long highLight;

    @SerializedName("play_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int playType;
    public static final Parcelable.Creator<VideoNodeInfoStruct> CREATOR = new C445510HSg(VideoNodeInfoStruct.class);
    public static final ProtoAdapter<VideoNodeInfoStruct> ADAPTER = new ProtoAdapter_VideoNodeInfoStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.playType);
        parcel.writeLong(this.highLight);
    }

    public static final class ProtoAdapter_VideoNodeInfoStruct extends ProtoAdapter<VideoNodeInfoStruct> {
        public ProtoAdapter_VideoNodeInfoStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoNodeInfoStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoNodeInfoStruct videoNodeInfoStruct) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(videoNodeInfoStruct.playType)) + ProtoAdapter.INT64.encodedSizeWithTag(2, Long.valueOf(videoNodeInfoStruct.highLight)) + videoNodeInfoStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoNodeInfoStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.high_light(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.play_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoNodeInfoStruct videoNodeInfoStruct) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(videoNodeInfoStruct.playType));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, Long.valueOf(videoNodeInfoStruct.highLight));
            protoWriter.writeBytes(videoNodeInfoStruct.unknownFields());
        }
    }

    public VideoNodeInfoStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoNodeInfoStruct, Builder> {
        public long high_light;
        public int play_type;

        @Override // com.squareup.wire.Message.Builder
        public VideoNodeInfoStruct build() {
            return new VideoNodeInfoStruct(Integer.valueOf(this.play_type), Long.valueOf(this.high_light), buildUnknownFields());
        }

        public Builder high_light(Long l) {
            if (l == null) {
                return this;
            }
            this.high_light = l.longValue();
            return this;
        }

        public Builder play_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.play_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_type = this.playType;
        builder.high_light = this.highLight;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.playType), Long.valueOf(this.highLight));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", play_type=");
        sb.append(this.playType);
        sb.append(", high_light=");
        sb.append(this.highLight);
        sb.replace(0, 2, "VideoNodeInfoStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VideoNodeInfoStruct(Parcel parcel) {
        super(parcel);
        this.playType = parcel.readInt();
        this.highLight = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoNodeInfoStruct)) {
            return false;
        }
        VideoNodeInfoStruct videoNodeInfoStruct = (VideoNodeInfoStruct) obj;
        if (unknownFields().equals(videoNodeInfoStruct.unknownFields()) && Internal.equals(Integer.valueOf(this.playType), Integer.valueOf(videoNodeInfoStruct.playType)) && Internal.equals(Long.valueOf(this.highLight), Long.valueOf(videoNodeInfoStruct.highLight))) {
            return true;
        }
        return false;
    }

    public VideoNodeInfoStruct(Integer num, Long l) {
        this(num, l, ByteString.EMPTY);
    }

    public VideoNodeInfoStruct(Integer num, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playType = num.intValue();
        this.highLight = l.longValue();
    }
}
