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
public final class ReCreationMatchedWatchedInfo extends Message<ReCreationMatchedWatchedInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("watched_episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long watchedEpisode;

    @SerializedName("watched_item")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long watchedItem;

    @SerializedName("watched_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long watchedProgress;

    @SerializedName("watched_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long watchedTime;
    public static final Parcelable.Creator<ReCreationMatchedWatchedInfo> CREATOR = new C445510HSg(ReCreationMatchedWatchedInfo.class);
    public static final ProtoAdapter<ReCreationMatchedWatchedInfo> ADAPTER = new ProtoAdapter_ReCreationMatchedWatchedInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.watchedEpisode);
        parcel.writeLong(this.watchedItem);
        parcel.writeLong(this.watchedTime);
        parcel.writeLong(this.watchedProgress);
    }

    public static final class ProtoAdapter_ReCreationMatchedWatchedInfo extends ProtoAdapter<ReCreationMatchedWatchedInfo> {
        public ProtoAdapter_ReCreationMatchedWatchedInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReCreationMatchedWatchedInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReCreationMatchedWatchedInfo reCreationMatchedWatchedInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(reCreationMatchedWatchedInfo.watchedEpisode)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(reCreationMatchedWatchedInfo.watchedItem)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(reCreationMatchedWatchedInfo.watchedTime)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(reCreationMatchedWatchedInfo.watchedProgress)) + reCreationMatchedWatchedInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReCreationMatchedWatchedInfo decode(ProtoReader protoReader) {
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
                                    builder.watched_progress(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.watched_time(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.watched_item(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.watched_episode(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReCreationMatchedWatchedInfo reCreationMatchedWatchedInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(reCreationMatchedWatchedInfo.watchedEpisode));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(reCreationMatchedWatchedInfo.watchedItem));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(reCreationMatchedWatchedInfo.watchedTime));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(reCreationMatchedWatchedInfo.watchedProgress));
            protoWriter.writeBytes(reCreationMatchedWatchedInfo.unknownFields());
        }
    }

    public ReCreationMatchedWatchedInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.watched_episode = this.watchedEpisode;
        builder.watched_item = this.watchedItem;
        builder.watched_time = this.watchedTime;
        builder.watched_progress = this.watchedProgress;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ReCreationMatchedWatchedInfo, Builder> {
        public long watched_episode;
        public long watched_item;
        public long watched_progress;
        public long watched_time;

        @Override // com.squareup.wire.Message.Builder
        public ReCreationMatchedWatchedInfo build() {
            return new ReCreationMatchedWatchedInfo(Long.valueOf(this.watched_episode), Long.valueOf(this.watched_item), Long.valueOf(this.watched_time), Long.valueOf(this.watched_progress), buildUnknownFields());
        }

        public Builder watched_episode(Long l) {
            if (l == null) {
                return this;
            }
            this.watched_episode = l.longValue();
            return this;
        }

        public Builder watched_item(Long l) {
            if (l == null) {
                return this;
            }
            this.watched_item = l.longValue();
            return this;
        }

        public Builder watched_progress(Long l) {
            if (l == null) {
                return this;
            }
            this.watched_progress = l.longValue();
            return this;
        }

        public Builder watched_time(Long l) {
            if (l == null) {
                return this;
            }
            this.watched_time = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.watchedEpisode), Long.valueOf(this.watchedItem), Long.valueOf(this.watchedTime), Long.valueOf(this.watchedProgress));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", watched_episode=");
        sb.append(this.watchedEpisode);
        sb.append(", watched_item=");
        sb.append(this.watchedItem);
        sb.append(", watched_time=");
        sb.append(this.watchedTime);
        sb.append(", watched_progress=");
        sb.append(this.watchedProgress);
        sb.replace(0, 2, "ReCreationMatchedWatchedInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ReCreationMatchedWatchedInfo(Parcel parcel) {
        super(parcel);
        this.watchedEpisode = parcel.readLong();
        this.watchedItem = parcel.readLong();
        this.watchedTime = parcel.readLong();
        this.watchedProgress = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReCreationMatchedWatchedInfo)) {
            return false;
        }
        ReCreationMatchedWatchedInfo reCreationMatchedWatchedInfo = (ReCreationMatchedWatchedInfo) obj;
        if (unknownFields().equals(reCreationMatchedWatchedInfo.unknownFields()) && Internal.equals(Long.valueOf(this.watchedEpisode), Long.valueOf(reCreationMatchedWatchedInfo.watchedEpisode)) && Internal.equals(Long.valueOf(this.watchedItem), Long.valueOf(reCreationMatchedWatchedInfo.watchedItem)) && Internal.equals(Long.valueOf(this.watchedTime), Long.valueOf(reCreationMatchedWatchedInfo.watchedTime)) && Internal.equals(Long.valueOf(this.watchedProgress), Long.valueOf(reCreationMatchedWatchedInfo.watchedProgress))) {
            return true;
        }
        return false;
    }

    public ReCreationMatchedWatchedInfo(Long l, Long l2, Long l3, Long l4) {
        this(l, l2, l3, l4, ByteString.EMPTY);
    }

    public ReCreationMatchedWatchedInfo(Long l, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.watchedEpisode = l.longValue();
        this.watchedItem = l2.longValue();
        this.watchedTime = l3.longValue();
        this.watchedProgress = l4.longValue();
    }
}
