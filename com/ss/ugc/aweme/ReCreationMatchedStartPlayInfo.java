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
public final class ReCreationMatchedStartPlayInfo extends Message<ReCreationMatchedStartPlayInfo, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("play_episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long playEpisode;

    @SerializedName("play_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long playProgress;
    public static final Parcelable.Creator<ReCreationMatchedStartPlayInfo> CREATOR = new C445510HSg(ReCreationMatchedStartPlayInfo.class);
    public static final ProtoAdapter<ReCreationMatchedStartPlayInfo> ADAPTER = new ProtoAdapter_ReCreationMatchedStartPlayInfo();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.playEpisode);
        parcel.writeLong(this.playProgress);
    }

    public static final class ProtoAdapter_ReCreationMatchedStartPlayInfo extends ProtoAdapter<ReCreationMatchedStartPlayInfo> {
        public ProtoAdapter_ReCreationMatchedStartPlayInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ReCreationMatchedStartPlayInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReCreationMatchedStartPlayInfo reCreationMatchedStartPlayInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(reCreationMatchedStartPlayInfo.playEpisode)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(reCreationMatchedStartPlayInfo.playProgress)) + reCreationMatchedStartPlayInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReCreationMatchedStartPlayInfo decode(ProtoReader protoReader) {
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
                            builder.play_progress(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.play_episode(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReCreationMatchedStartPlayInfo reCreationMatchedStartPlayInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(reCreationMatchedStartPlayInfo.playEpisode));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(reCreationMatchedStartPlayInfo.playProgress));
            protoWriter.writeBytes(reCreationMatchedStartPlayInfo.unknownFields());
        }
    }

    public ReCreationMatchedStartPlayInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ReCreationMatchedStartPlayInfo, Builder> {
        public long play_episode;
        public long play_progress;

        @Override // com.squareup.wire.Message.Builder
        public ReCreationMatchedStartPlayInfo build() {
            return new ReCreationMatchedStartPlayInfo(Long.valueOf(this.play_episode), Long.valueOf(this.play_progress), buildUnknownFields());
        }

        public Builder play_episode(Long l) {
            if (l == null) {
                return this;
            }
            this.play_episode = l.longValue();
            return this;
        }

        public Builder play_progress(Long l) {
            if (l == null) {
                return this;
            }
            this.play_progress = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_episode = this.playEpisode;
        builder.play_progress = this.playProgress;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.playEpisode), Long.valueOf(this.playProgress));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", play_episode=");
        sb.append(this.playEpisode);
        sb.append(", play_progress=");
        sb.append(this.playProgress);
        sb.replace(0, 2, "ReCreationMatchedStartPlayInfo{");
        sb.append('}');
        return sb.toString();
    }

    public ReCreationMatchedStartPlayInfo(Parcel parcel) {
        super(parcel);
        this.playEpisode = parcel.readLong();
        this.playProgress = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReCreationMatchedStartPlayInfo)) {
            return false;
        }
        ReCreationMatchedStartPlayInfo reCreationMatchedStartPlayInfo = (ReCreationMatchedStartPlayInfo) obj;
        if (unknownFields().equals(reCreationMatchedStartPlayInfo.unknownFields()) && Internal.equals(Long.valueOf(this.playEpisode), Long.valueOf(reCreationMatchedStartPlayInfo.playEpisode)) && Internal.equals(Long.valueOf(this.playProgress), Long.valueOf(reCreationMatchedStartPlayInfo.playProgress))) {
            return true;
        }
        return false;
    }

    public ReCreationMatchedStartPlayInfo(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public ReCreationMatchedStartPlayInfo(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playEpisode = l.longValue();
        this.playProgress = l2.longValue();
    }
}
