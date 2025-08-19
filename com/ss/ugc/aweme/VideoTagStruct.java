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
public final class VideoTagStruct extends Message<VideoTagStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("level")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int level;

    @SerializedName("tag_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long tagId;

    @SerializedName("tag_name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String tagName;
    public static final Parcelable.Creator<VideoTagStruct> CREATOR = new C445510HSg(VideoTagStruct.class);
    public static final ProtoAdapter<VideoTagStruct> ADAPTER = new ProtoAdapter_VideoTagStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.tagId);
        parcel.writeString(this.tagName);
        parcel.writeInt(this.level);
    }

    public static final class ProtoAdapter_VideoTagStruct extends ProtoAdapter<VideoTagStruct> {
        public ProtoAdapter_VideoTagStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoTagStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoTagStruct videoTagStruct) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(videoTagStruct.tagId)) + ProtoAdapter.STRING.encodedSizeWithTag(2, videoTagStruct.tagName) + ProtoAdapter.INT32.encodedSizeWithTag(3, Integer.valueOf(videoTagStruct.level)) + videoTagStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoTagStruct decode(ProtoReader protoReader) {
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
                                builder.level(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.tag_name(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.tag_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoTagStruct videoTagStruct) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(videoTagStruct.tagId));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, videoTagStruct.tagName);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, Integer.valueOf(videoTagStruct.level));
            protoWriter.writeBytes(videoTagStruct.unknownFields());
        }
    }

    public VideoTagStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoTagStruct, Builder> {
        public int level;
        public long tag_id;
        public String tag_name;

        @Override // com.squareup.wire.Message.Builder
        public VideoTagStruct build() {
            return new VideoTagStruct(Long.valueOf(this.tag_id), this.tag_name, Integer.valueOf(this.level), buildUnknownFields());
        }

        public Builder tag_name(String str) {
            this.tag_name = str;
            return this;
        }

        public Builder level(Integer num) {
            if (num == null) {
                return this;
            }
            this.level = num.intValue();
            return this;
        }

        public Builder tag_id(Long l) {
            if (l == null) {
                return this;
            }
            this.tag_id = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = this.tagId;
        builder.tag_name = this.tagName;
        builder.level = this.level;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.tagId), this.tagName, Integer.valueOf(this.level));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_id=");
        sb.append(this.tagId);
        if (this.tagName != null) {
            sb.append(", tag_name=");
            sb.append(this.tagName);
        }
        sb.append(", level=");
        sb.append(this.level);
        sb.replace(0, 2, "VideoTagStruct{");
        sb.append('}');
        return sb.toString();
    }

    public VideoTagStruct(Parcel parcel) {
        super(parcel);
        this.tagId = parcel.readLong();
        this.tagName = parcel.readString();
        this.level = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoTagStruct)) {
            return false;
        }
        VideoTagStruct videoTagStruct = (VideoTagStruct) obj;
        if (unknownFields().equals(videoTagStruct.unknownFields()) && Internal.equals(Long.valueOf(this.tagId), Long.valueOf(videoTagStruct.tagId)) && Internal.equals(this.tagName, videoTagStruct.tagName) && Internal.equals(Integer.valueOf(this.level), Integer.valueOf(videoTagStruct.level))) {
            return true;
        }
        return false;
    }

    public VideoTagStruct(Long l, String str, Integer num) {
        this(l, str, num, ByteString.EMPTY);
    }

    public VideoTagStruct(Long l, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tagId = l.longValue();
        this.tagName = str;
        this.level = num.intValue();
    }
}
