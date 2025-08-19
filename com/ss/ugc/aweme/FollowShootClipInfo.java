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
public final class FollowShootClipInfo extends Message<FollowShootClipInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("clip_from_platform")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long clipFromPlatform;

    @SerializedName("clip_from_user")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long clipFromUser;

    @SerializedName("clip_video_all")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long clipVideoAll;

    @SerializedName("origin_clip_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long originClipId;
    public static final Parcelable.Creator<FollowShootClipInfo> CREATOR = new C445510HSg(FollowShootClipInfo.class);
    public static final ProtoAdapter<FollowShootClipInfo> ADAPTER = new ProtoAdapter_FollowShootClipInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.clipVideoAll);
        parcel.writeLong(this.clipFromPlatform);
        parcel.writeLong(this.clipFromUser);
        parcel.writeLong(this.originClipId);
    }

    public static final class ProtoAdapter_FollowShootClipInfo extends ProtoAdapter<FollowShootClipInfo> {
        public ProtoAdapter_FollowShootClipInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, FollowShootClipInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(FollowShootClipInfo followShootClipInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(followShootClipInfo.clipVideoAll)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(followShootClipInfo.clipFromPlatform)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(followShootClipInfo.clipFromUser)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(followShootClipInfo.originClipId)) + followShootClipInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public FollowShootClipInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.origin_clip_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.clip_from_user(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.clip_from_platform(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.clip_video_all(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, FollowShootClipInfo followShootClipInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(followShootClipInfo.clipVideoAll));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(followShootClipInfo.clipFromPlatform));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(followShootClipInfo.clipFromUser));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(followShootClipInfo.originClipId));
            protoWriter.writeBytes(followShootClipInfo.unknownFields());
        }
    }

    public FollowShootClipInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.clip_video_all = this.clipVideoAll;
        builder.clip_from_platform = this.clipFromPlatform;
        builder.clip_from_user = this.clipFromUser;
        builder.origin_clip_id = this.originClipId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<FollowShootClipInfo, Builder> {
        public long clip_from_platform;
        public long clip_from_user;
        public long clip_video_all;
        public long origin_clip_id;

        @Override // com.squareup.wire.Message.Builder
        public FollowShootClipInfo build() {
            return new FollowShootClipInfo(Long.valueOf(this.clip_video_all), Long.valueOf(this.clip_from_platform), Long.valueOf(this.clip_from_user), Long.valueOf(this.origin_clip_id), buildUnknownFields());
        }

        public Builder clip_from_platform(Long l) {
            if (l == null) {
                return this;
            }
            this.clip_from_platform = l.longValue();
            return this;
        }

        public Builder clip_from_user(Long l) {
            if (l == null) {
                return this;
            }
            this.clip_from_user = l.longValue();
            return this;
        }

        public Builder clip_video_all(Long l) {
            if (l == null) {
                return this;
            }
            this.clip_video_all = l.longValue();
            return this;
        }

        public Builder origin_clip_id(Long l) {
            if (l == null) {
                return this;
            }
            this.origin_clip_id = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.clipVideoAll), Long.valueOf(this.clipFromPlatform), Long.valueOf(this.clipFromUser), Long.valueOf(this.originClipId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", clip_video_all=");
        sb.append(this.clipVideoAll);
        sb.append(", clip_from_platform=");
        sb.append(this.clipFromPlatform);
        sb.append(", clip_from_user=");
        sb.append(this.clipFromUser);
        sb.append(", origin_clip_id=");
        sb.append(this.originClipId);
        sb.replace(0, 2, "FollowShootClipInfo{");
        sb.append('}');
        return sb.toString();
    }

    public FollowShootClipInfo(Parcel parcel) {
        super(parcel);
        this.clipVideoAll = parcel.readLong();
        this.clipFromPlatform = parcel.readLong();
        this.clipFromUser = parcel.readLong();
        this.originClipId = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof FollowShootClipInfo)) {
            return false;
        }
        FollowShootClipInfo followShootClipInfo = (FollowShootClipInfo) obj;
        if (unknownFields().equals(followShootClipInfo.unknownFields()) && Internal.equals(Long.valueOf(this.clipVideoAll), Long.valueOf(followShootClipInfo.clipVideoAll)) && Internal.equals(Long.valueOf(this.clipFromPlatform), Long.valueOf(followShootClipInfo.clipFromPlatform)) && Internal.equals(Long.valueOf(this.clipFromUser), Long.valueOf(followShootClipInfo.clipFromUser)) && Internal.equals(Long.valueOf(this.originClipId), Long.valueOf(followShootClipInfo.originClipId))) {
            return true;
        }
        return false;
    }

    public FollowShootClipInfo(Long l, Long l2, Long l3, Long l4) {
        this(l, l2, l3, l4, ByteString.EMPTY);
    }

    public FollowShootClipInfo(Long l, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.clipVideoAll = l.longValue();
        this.clipFromPlatform = l2.longValue();
        this.clipFromUser = l3.longValue();
        this.originClipId = l4.longValue();
    }
}
