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
public final class FeedOriginGidInfo extends Message<FeedOriginGidInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("fuse_tag1")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public int fuseTag1;

    @SerializedName("fuse_tag2")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int fuseTag2;

    @SerializedName("fuse_tag3")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public int fuseTag3;

    @SerializedName("is_local_life_video")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int isLocalLifeVideo;

    @SerializedName("poi_backend_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String poiBackendType;

    @SerializedName("promotion_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long promotionType;
    public static final Parcelable.Creator<FeedOriginGidInfo> CREATOR = new C445510HSg(FeedOriginGidInfo.class);
    public static final ProtoAdapter<FeedOriginGidInfo> ADAPTER = new ProtoAdapter_FeedOriginGidInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeInt(this.isLocalLifeVideo);
        parcel.writeString(this.poiBackendType);
        parcel.writeInt(this.fuseTag1);
        parcel.writeInt(this.fuseTag2);
        parcel.writeInt(this.fuseTag3);
        parcel.writeLong(this.promotionType);
    }

    public static final class ProtoAdapter_FeedOriginGidInfo extends ProtoAdapter<FeedOriginGidInfo> {
        public ProtoAdapter_FeedOriginGidInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FeedOriginGidInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FeedOriginGidInfo feedOriginGidInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, Integer.valueOf(feedOriginGidInfo.isLocalLifeVideo)) + ProtoAdapter.STRING.encodedSizeWithTag(2, feedOriginGidInfo.poiBackendType) + protoAdapter.encodedSizeWithTag(3, Integer.valueOf(feedOriginGidInfo.fuseTag1)) + protoAdapter.encodedSizeWithTag(4, Integer.valueOf(feedOriginGidInfo.fuseTag2)) + protoAdapter.encodedSizeWithTag(5, Integer.valueOf(feedOriginGidInfo.fuseTag3)) + ProtoAdapter.INT64.encodedSizeWithTag(6, Long.valueOf(feedOriginGidInfo.promotionType)) + feedOriginGidInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FeedOriginGidInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.is_local_life_video(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 2:
                            builder.poi_backend_type(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 3:
                            builder.fuse_tag1(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.fuse_tag2(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.fuse_tag3(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.promotion_type(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, FeedOriginGidInfo feedOriginGidInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, Integer.valueOf(feedOriginGidInfo.isLocalLifeVideo));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, feedOriginGidInfo.poiBackendType);
            protoAdapter.encodeWithTag(protoWriter, 3, Integer.valueOf(feedOriginGidInfo.fuseTag1));
            protoAdapter.encodeWithTag(protoWriter, 4, Integer.valueOf(feedOriginGidInfo.fuseTag2));
            protoAdapter.encodeWithTag(protoWriter, 5, Integer.valueOf(feedOriginGidInfo.fuseTag3));
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 6, Long.valueOf(feedOriginGidInfo.promotionType));
            protoWriter.writeBytes(feedOriginGidInfo.unknownFields());
        }
    }

    public FeedOriginGidInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<FeedOriginGidInfo, Builder> {
        public int fuse_tag1;
        public int fuse_tag2;
        public int fuse_tag3;
        public int is_local_life_video;
        public String poi_backend_type;
        public long promotion_type;

        @Override // com.squareup.wire.Message.Builder
        public FeedOriginGidInfo build() {
            return new FeedOriginGidInfo(Integer.valueOf(this.is_local_life_video), this.poi_backend_type, Integer.valueOf(this.fuse_tag1), Integer.valueOf(this.fuse_tag2), Integer.valueOf(this.fuse_tag3), Long.valueOf(this.promotion_type), buildUnknownFields());
        }

        public Builder poi_backend_type(String str) {
            this.poi_backend_type = str;
            return this;
        }

        public Builder fuse_tag1(Integer num) {
            if (num == null) {
                return this;
            }
            this.fuse_tag1 = num.intValue();
            return this;
        }

        public Builder fuse_tag2(Integer num) {
            if (num == null) {
                return this;
            }
            this.fuse_tag2 = num.intValue();
            return this;
        }

        public Builder fuse_tag3(Integer num) {
            if (num == null) {
                return this;
            }
            this.fuse_tag3 = num.intValue();
            return this;
        }

        public Builder is_local_life_video(Integer num) {
            if (num == null) {
                return this;
            }
            this.is_local_life_video = num.intValue();
            return this;
        }

        public Builder promotion_type(Long l) {
            if (l == null) {
                return this;
            }
            this.promotion_type = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_local_life_video = this.isLocalLifeVideo;
        builder.poi_backend_type = this.poiBackendType;
        builder.fuse_tag1 = this.fuseTag1;
        builder.fuse_tag2 = this.fuseTag2;
        builder.fuse_tag3 = this.fuseTag3;
        builder.promotion_type = this.promotionType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.isLocalLifeVideo), this.poiBackendType, Integer.valueOf(this.fuseTag1), Integer.valueOf(this.fuseTag2), Integer.valueOf(this.fuseTag3), Long.valueOf(this.promotionType));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_local_life_video=");
        sb.append(this.isLocalLifeVideo);
        if (this.poiBackendType != null) {
            sb.append(", poi_backend_type=");
            sb.append(this.poiBackendType);
        }
        sb.append(", fuse_tag1=");
        sb.append(this.fuseTag1);
        sb.append(", fuse_tag2=");
        sb.append(this.fuseTag2);
        sb.append(", fuse_tag3=");
        sb.append(this.fuseTag3);
        sb.append(", promotion_type=");
        sb.append(this.promotionType);
        sb.replace(0, 2, "FeedOriginGidInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FeedOriginGidInfo(Parcel parcel) {
        super(parcel);
        this.isLocalLifeVideo = parcel.readInt();
        this.poiBackendType = parcel.readString();
        this.fuseTag1 = parcel.readInt();
        this.fuseTag2 = parcel.readInt();
        this.fuseTag3 = parcel.readInt();
        this.promotionType = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FeedOriginGidInfo)) {
            return false;
        }
        FeedOriginGidInfo feedOriginGidInfo = (FeedOriginGidInfo) obj;
        if (unknownFields().equals(feedOriginGidInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.isLocalLifeVideo), Integer.valueOf(feedOriginGidInfo.isLocalLifeVideo)) && Internal.equals(this.poiBackendType, feedOriginGidInfo.poiBackendType) && Internal.equals(Integer.valueOf(this.fuseTag1), Integer.valueOf(feedOriginGidInfo.fuseTag1)) && Internal.equals(Integer.valueOf(this.fuseTag2), Integer.valueOf(feedOriginGidInfo.fuseTag2)) && Internal.equals(Integer.valueOf(this.fuseTag3), Integer.valueOf(feedOriginGidInfo.fuseTag3)) && Internal.equals(Long.valueOf(this.promotionType), Long.valueOf(feedOriginGidInfo.promotionType))) {
            return true;
        }
        return false;
    }

    public FeedOriginGidInfo(Integer num, String str, Integer num2, Integer num3, Integer num4, Long l) {
        this(num, str, num2, num3, num4, l, ByteString.EMPTY);
    }

    public FeedOriginGidInfo(Integer num, String str, Integer num2, Integer num3, Integer num4, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.isLocalLifeVideo = num.intValue();
        this.poiBackendType = str;
        this.fuseTag1 = num2.intValue();
        this.fuseTag2 = num3.intValue();
        this.fuseTag3 = num4.intValue();
        this.promotionType = l.longValue();
    }
}
