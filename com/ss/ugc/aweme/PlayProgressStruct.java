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
public final class PlayProgressStruct extends Message<PlayProgressStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("last_modified_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long lastModifiedTime;

    @SerializedName("play_progress")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long playProgress;

    @SerializedName("progress_guild_bar")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public String progressGuildBar;

    @SerializedName("watch_times")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public int watchTimes;
    public static final Parcelable.Creator<PlayProgressStruct> CREATOR = new C445510HSg(PlayProgressStruct.class);
    public static final ProtoAdapter<PlayProgressStruct> ADAPTER = new ProtoAdapter_PlayProgressStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.playProgress);
        parcel.writeLong(this.lastModifiedTime);
        parcel.writeString(this.progressGuildBar);
        parcel.writeInt(this.watchTimes);
    }

    public static final class ProtoAdapter_PlayProgressStruct extends ProtoAdapter<PlayProgressStruct> {
        public ProtoAdapter_PlayProgressStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, PlayProgressStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PlayProgressStruct playProgressStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(playProgressStruct.playProgress)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(playProgressStruct.lastModifiedTime)) + ProtoAdapter.STRING.encodedSizeWithTag(3, playProgressStruct.progressGuildBar) + ProtoAdapter.INT32.encodedSizeWithTag(4, Integer.valueOf(playProgressStruct.watchTimes)) + playProgressStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PlayProgressStruct decode(ProtoReader protoReader) {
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
                                    builder.watch_times(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.progress_guild_bar(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.last_modified_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.play_progress(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PlayProgressStruct playProgressStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(playProgressStruct.playProgress));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(playProgressStruct.lastModifiedTime));
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, playProgressStruct.progressGuildBar);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, Integer.valueOf(playProgressStruct.watchTimes));
            protoWriter.writeBytes(playProgressStruct.unknownFields());
        }
    }

    public PlayProgressStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PlayProgressStruct, Builder> {
        public long last_modified_time;
        public long play_progress;
        public String progress_guild_bar;
        public int watch_times;

        @Override // com.squareup.wire.Message.Builder
        public PlayProgressStruct build() {
            return new PlayProgressStruct(Long.valueOf(this.play_progress), Long.valueOf(this.last_modified_time), this.progress_guild_bar, Integer.valueOf(this.watch_times), buildUnknownFields());
        }

        public Builder progress_guild_bar(String str) {
            this.progress_guild_bar = str;
            return this;
        }

        public Builder last_modified_time(Long l) {
            if (l == null) {
                return this;
            }
            this.last_modified_time = l.longValue();
            return this;
        }

        public Builder play_progress(Long l) {
            if (l == null) {
                return this;
            }
            this.play_progress = l.longValue();
            return this;
        }

        public Builder watch_times(Integer num) {
            if (num == null) {
                return this;
            }
            this.watch_times = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_progress = this.playProgress;
        builder.last_modified_time = this.lastModifiedTime;
        builder.progress_guild_bar = this.progressGuildBar;
        builder.watch_times = this.watchTimes;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.playProgress), Long.valueOf(this.lastModifiedTime), this.progressGuildBar, Integer.valueOf(this.watchTimes));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", play_progress=");
        sb.append(this.playProgress);
        sb.append(", last_modified_time=");
        sb.append(this.lastModifiedTime);
        if (this.progressGuildBar != null) {
            sb.append(", progress_guild_bar=");
            sb.append(this.progressGuildBar);
        }
        sb.append(", watch_times=");
        sb.append(this.watchTimes);
        sb.replace(0, 2, "PlayProgressStruct{");
        sb.append('}');
        return sb.toString();
    }

    public PlayProgressStruct(Parcel parcel) {
        super(parcel);
        this.playProgress = parcel.readLong();
        this.lastModifiedTime = parcel.readLong();
        this.progressGuildBar = parcel.readString();
        this.watchTimes = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PlayProgressStruct)) {
            return false;
        }
        PlayProgressStruct playProgressStruct = (PlayProgressStruct) obj;
        if (unknownFields().equals(playProgressStruct.unknownFields()) && Internal.equals(Long.valueOf(this.playProgress), Long.valueOf(playProgressStruct.playProgress)) && Internal.equals(Long.valueOf(this.lastModifiedTime), Long.valueOf(playProgressStruct.lastModifiedTime)) && Internal.equals(this.progressGuildBar, playProgressStruct.progressGuildBar) && Internal.equals(Integer.valueOf(this.watchTimes), Integer.valueOf(playProgressStruct.watchTimes))) {
            return true;
        }
        return false;
    }

    public PlayProgressStruct(Long l, Long l2, String str, Integer num) {
        this(l, l2, str, num, ByteString.EMPTY);
    }

    public PlayProgressStruct(Long l, Long l2, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playProgress = l.longValue();
        this.lastModifiedTime = l2.longValue();
        this.progressGuildBar = str;
        this.watchTimes = num.intValue();
    }
}
