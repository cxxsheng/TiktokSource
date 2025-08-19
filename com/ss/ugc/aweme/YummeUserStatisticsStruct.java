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
public final class YummeUserStatisticsStruct extends Message<YummeUserStatisticsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("follower_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long followerCount;

    @SerializedName("following_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long followingCount;

    @SerializedName("max_follower_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long maxFollowerCount;

    @SerializedName("private_aweme_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long privateAwemeCount;

    @SerializedName("video_digg_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long videoDiggCount;

    @SerializedName("video_publish_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long videoPublishCount;
    public static final Parcelable.Creator<YummeUserStatisticsStruct> CREATOR = new C445510HSg(YummeUserStatisticsStruct.class);
    public static final ProtoAdapter<YummeUserStatisticsStruct> ADAPTER = new ProtoAdapter_YummeUserStatisticsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.videoPublishCount);
        parcel.writeLong(this.videoDiggCount);
        parcel.writeLong(this.followerCount);
        parcel.writeLong(this.followingCount);
        parcel.writeLong(this.privateAwemeCount);
        parcel.writeLong(this.maxFollowerCount);
    }

    public static final class ProtoAdapter_YummeUserStatisticsStruct extends ProtoAdapter<YummeUserStatisticsStruct> {
        public ProtoAdapter_YummeUserStatisticsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeUserStatisticsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeUserStatisticsStruct yummeUserStatisticsStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(yummeUserStatisticsStruct.videoPublishCount)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(yummeUserStatisticsStruct.videoDiggCount)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(yummeUserStatisticsStruct.followerCount)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(yummeUserStatisticsStruct.followingCount)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(yummeUserStatisticsStruct.privateAwemeCount)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(yummeUserStatisticsStruct.maxFollowerCount)) + yummeUserStatisticsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeUserStatisticsStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.video_publish_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.video_digg_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.follower_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.following_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.private_aweme_count(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.max_follower_count(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, YummeUserStatisticsStruct yummeUserStatisticsStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(yummeUserStatisticsStruct.videoPublishCount));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(yummeUserStatisticsStruct.videoDiggCount));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(yummeUserStatisticsStruct.followerCount));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(yummeUserStatisticsStruct.followingCount));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(yummeUserStatisticsStruct.privateAwemeCount));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(yummeUserStatisticsStruct.maxFollowerCount));
            protoWriter.writeBytes(yummeUserStatisticsStruct.unknownFields());
        }
    }

    public YummeUserStatisticsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<YummeUserStatisticsStruct, Builder> {
        public long follower_count;
        public long following_count;
        public long max_follower_count;
        public long private_aweme_count;
        public long video_digg_count;
        public long video_publish_count;

        @Override // com.squareup.wire.Message.Builder
        public YummeUserStatisticsStruct build() {
            return new YummeUserStatisticsStruct(Long.valueOf(this.video_publish_count), Long.valueOf(this.video_digg_count), Long.valueOf(this.follower_count), Long.valueOf(this.following_count), Long.valueOf(this.private_aweme_count), Long.valueOf(this.max_follower_count), buildUnknownFields());
        }

        public Builder follower_count(Long l) {
            if (l == null) {
                return this;
            }
            this.follower_count = l.longValue();
            return this;
        }

        public Builder following_count(Long l) {
            if (l == null) {
                return this;
            }
            this.following_count = l.longValue();
            return this;
        }

        public Builder max_follower_count(Long l) {
            if (l == null) {
                return this;
            }
            this.max_follower_count = l.longValue();
            return this;
        }

        public Builder private_aweme_count(Long l) {
            if (l == null) {
                return this;
            }
            this.private_aweme_count = l.longValue();
            return this;
        }

        public Builder video_digg_count(Long l) {
            if (l == null) {
                return this;
            }
            this.video_digg_count = l.longValue();
            return this;
        }

        public Builder video_publish_count(Long l) {
            if (l == null) {
                return this;
            }
            this.video_publish_count = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.video_publish_count = this.videoPublishCount;
        builder.video_digg_count = this.videoDiggCount;
        builder.follower_count = this.followerCount;
        builder.following_count = this.followingCount;
        builder.private_aweme_count = this.privateAwemeCount;
        builder.max_follower_count = this.maxFollowerCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.videoPublishCount), Long.valueOf(this.videoDiggCount), Long.valueOf(this.followerCount), Long.valueOf(this.followingCount), Long.valueOf(this.privateAwemeCount), Long.valueOf(this.maxFollowerCount));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", video_publish_count=");
        sb.append(this.videoPublishCount);
        sb.append(", video_digg_count=");
        sb.append(this.videoDiggCount);
        sb.append(", follower_count=");
        sb.append(this.followerCount);
        sb.append(", following_count=");
        sb.append(this.followingCount);
        sb.append(", private_aweme_count=");
        sb.append(this.privateAwemeCount);
        sb.append(", max_follower_count=");
        sb.append(this.maxFollowerCount);
        sb.replace(0, 2, "YummeUserStatisticsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public YummeUserStatisticsStruct(Parcel parcel) {
        super(parcel);
        this.videoPublishCount = parcel.readLong();
        this.videoDiggCount = parcel.readLong();
        this.followerCount = parcel.readLong();
        this.followingCount = parcel.readLong();
        this.privateAwemeCount = parcel.readLong();
        this.maxFollowerCount = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeUserStatisticsStruct)) {
            return false;
        }
        YummeUserStatisticsStruct yummeUserStatisticsStruct = (YummeUserStatisticsStruct) obj;
        if (unknownFields().equals(yummeUserStatisticsStruct.unknownFields()) && Internal.equals(Long.valueOf(this.videoPublishCount), Long.valueOf(yummeUserStatisticsStruct.videoPublishCount)) && Internal.equals(Long.valueOf(this.videoDiggCount), Long.valueOf(yummeUserStatisticsStruct.videoDiggCount)) && Internal.equals(Long.valueOf(this.followerCount), Long.valueOf(yummeUserStatisticsStruct.followerCount)) && Internal.equals(Long.valueOf(this.followingCount), Long.valueOf(yummeUserStatisticsStruct.followingCount)) && Internal.equals(Long.valueOf(this.privateAwemeCount), Long.valueOf(yummeUserStatisticsStruct.privateAwemeCount)) && Internal.equals(Long.valueOf(this.maxFollowerCount), Long.valueOf(yummeUserStatisticsStruct.maxFollowerCount))) {
            return true;
        }
        return false;
    }

    public YummeUserStatisticsStruct(Long l, Long l2, Long l3, Long l4, Long l5, Long l6) {
        this(l, l2, l3, l4, l5, l6, ByteString.EMPTY);
    }

    public YummeUserStatisticsStruct(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.videoPublishCount = l.longValue();
        this.videoDiggCount = l2.longValue();
        this.followerCount = l3.longValue();
        this.followingCount = l4.longValue();
        this.privateAwemeCount = l5.longValue();
        this.maxFollowerCount = l6.longValue();
    }
}
