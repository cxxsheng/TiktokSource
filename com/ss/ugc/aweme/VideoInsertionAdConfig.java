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
public final class VideoInsertionAdConfig extends Message<VideoInsertionAdConfig, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("force_view_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long forceViewTime;

    @SerializedName("insert_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 1)
    public List<Long> insertTime;
    public static final Parcelable.Creator<VideoInsertionAdConfig> CREATOR = new C445510HSg(VideoInsertionAdConfig.class);
    public static final ProtoAdapter<VideoInsertionAdConfig> ADAPTER = new ProtoAdapter_VideoInsertionAdConfig();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeList(this.insertTime);
        parcel.writeLong(this.forceViewTime);
    }

    public static final class ProtoAdapter_VideoInsertionAdConfig extends ProtoAdapter<VideoInsertionAdConfig> {
        public ProtoAdapter_VideoInsertionAdConfig() {
            super(FieldEncoding.LENGTH_DELIMITED, VideoInsertionAdConfig.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(VideoInsertionAdConfig videoInsertionAdConfig) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.asRepeated().encodedSizeWithTag(1, videoInsertionAdConfig.insertTime) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(videoInsertionAdConfig.forceViewTime)) + videoInsertionAdConfig.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public VideoInsertionAdConfig decode(ProtoReader protoReader) {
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
                            builder.force_view_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.insert_time.add(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, VideoInsertionAdConfig videoInsertionAdConfig) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, videoInsertionAdConfig.insertTime);
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(videoInsertionAdConfig.forceViewTime));
            protoWriter.writeBytes(videoInsertionAdConfig.unknownFields());
        }
    }

    public VideoInsertionAdConfig() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<VideoInsertionAdConfig, Builder> {
        public long force_view_time;
        public List<Long> insert_time = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public VideoInsertionAdConfig build() {
            return new VideoInsertionAdConfig(this.insert_time, Long.valueOf(this.force_view_time), buildUnknownFields());
        }

        public Builder insert_time(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.insert_time = list;
            return this;
        }

        public Builder force_view_time(Long l) {
            if (l == null) {
                return this;
            }
            this.force_view_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.insert_time = Internal.copyOf("insertTime", this.insertTime);
        builder.force_view_time = this.forceViewTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.insertTime, Long.valueOf(this.forceViewTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        List<Long> list = this.insertTime;
        if (list != null && !list.isEmpty()) {
            sb.append(", insert_time=");
            sb.append(this.insertTime);
        }
        sb.append(", force_view_time=");
        sb.append(this.forceViewTime);
        sb.replace(0, 2, "VideoInsertionAdConfig{");
        sb.append('}');
        return sb.toString();
    }

    public VideoInsertionAdConfig(Parcel parcel) {
        super(parcel);
        this.insertTime = parcel.readArrayList(VideoInsertionAdConfig.class.getClassLoader());
        this.forceViewTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoInsertionAdConfig)) {
            return false;
        }
        VideoInsertionAdConfig videoInsertionAdConfig = (VideoInsertionAdConfig) obj;
        if (unknownFields().equals(videoInsertionAdConfig.unknownFields()) && Internal.equals(this.insertTime, videoInsertionAdConfig.insertTime) && Internal.equals(Long.valueOf(this.forceViewTime), Long.valueOf(videoInsertionAdConfig.forceViewTime))) {
            return true;
        }
        return false;
    }

    public VideoInsertionAdConfig(List<Long> list, Long l) {
        this(list, l, ByteString.EMPTY);
    }

    public VideoInsertionAdConfig(List<Long> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.insertTime = Internal.immutableCopyOf("insertTime", list);
        this.forceViewTime = l.longValue();
    }
}
