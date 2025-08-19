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
public final class ImageAlbumMusicInfo extends Message<ImageAlbumMusicInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("begin_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int beginTime;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int endTime;

    @SerializedName("volume")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int volume;
    public static final Parcelable.Creator<ImageAlbumMusicInfo> CREATOR = new C445510HSg(ImageAlbumMusicInfo.class);
    public static final ProtoAdapter<ImageAlbumMusicInfo> ADAPTER = new ProtoAdapter_ImageAlbumMusicInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.beginTime);
        parcel.writeInt(this.endTime);
        parcel.writeInt(this.volume);
    }

    public static final class ProtoAdapter_ImageAlbumMusicInfo extends ProtoAdapter<ImageAlbumMusicInfo> {
        public ProtoAdapter_ImageAlbumMusicInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ImageAlbumMusicInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ImageAlbumMusicInfo imageAlbumMusicInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(imageAlbumMusicInfo.beginTime)) + protoAdapter.encodedSizeWithTag(2, Integer.valueOf(imageAlbumMusicInfo.endTime)) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(imageAlbumMusicInfo.volume)) + imageAlbumMusicInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ImageAlbumMusicInfo decode(ProtoReader protoReader) {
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
                                builder.volume(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.end_time(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.begin_time(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ImageAlbumMusicInfo imageAlbumMusicInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(imageAlbumMusicInfo.beginTime));
            protoAdapter.encodeWithTag(protoWriter, 2, Integer.valueOf(imageAlbumMusicInfo.endTime));
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(imageAlbumMusicInfo.volume));
            protoWriter.writeBytes(imageAlbumMusicInfo.unknownFields());
        }
    }

    public ImageAlbumMusicInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ImageAlbumMusicInfo, Builder> {
        public int begin_time;
        public int end_time;
        public int volume;

        @Override // com.squareup.wire.Message.Builder
        public ImageAlbumMusicInfo build() {
            return new ImageAlbumMusicInfo(Integer.valueOf(this.begin_time), Integer.valueOf(this.end_time), Integer.valueOf(this.volume), buildUnknownFields());
        }

        public Builder begin_time(Integer num) {
            if (num == null) {
                return this;
            }
            this.begin_time = num.intValue();
            return this;
        }

        public Builder end_time(Integer num) {
            if (num == null) {
                return this;
            }
            this.end_time = num.intValue();
            return this;
        }

        public Builder volume(Integer num) {
            if (num == null) {
                return this;
            }
            this.volume = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.begin_time = this.beginTime;
        builder.end_time = this.endTime;
        builder.volume = this.volume;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.beginTime), Integer.valueOf(this.endTime), Integer.valueOf(this.volume));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", begin_time=");
        sb.append(this.beginTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        sb.append(", volume=");
        sb.append(this.volume);
        sb.replace(0, 2, "ImageAlbumMusicInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ImageAlbumMusicInfo(Parcel parcel) {
        super(parcel);
        this.beginTime = parcel.readInt();
        this.endTime = parcel.readInt();
        this.volume = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ImageAlbumMusicInfo)) {
            return false;
        }
        ImageAlbumMusicInfo imageAlbumMusicInfo = (ImageAlbumMusicInfo) obj;
        if (unknownFields().equals(imageAlbumMusicInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.beginTime), Integer.valueOf(imageAlbumMusicInfo.beginTime)) && Internal.equals(Integer.valueOf(this.endTime), Integer.valueOf(imageAlbumMusicInfo.endTime)) && Internal.equals(Integer.valueOf(this.volume), Integer.valueOf(imageAlbumMusicInfo.volume))) {
            return true;
        }
        return false;
    }

    public ImageAlbumMusicInfo(Integer num, Integer num2, Integer num3) {
        this(num, num2, num3, ByteString.EMPTY);
    }

    public ImageAlbumMusicInfo(Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.beginTime = num.intValue();
        this.endTime = num2.intValue();
        this.volume = num3.intValue();
    }
}
