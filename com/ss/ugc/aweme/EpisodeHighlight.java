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
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EpisodeHighlight extends Message<EpisodeHighlight, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("end_time_millis")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long endTimeMillis;

    @SerializedName("highlight_episode_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long highlightEpisodeId;

    @SerializedName("highlight_item_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long highlightItemId;

    @SerializedName("start_time_millis")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long startTimeMillis;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public String title;
    public static final Parcelable.Creator<EpisodeHighlight> CREATOR = new C445510HSg(EpisodeHighlight.class);
    public static final ProtoAdapter<EpisodeHighlight> ADAPTER = new ProtoAdapter_EpisodeHighlight();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeString(this.title);
        parcel.writeLong(this.startTimeMillis);
        parcel.writeLong(this.endTimeMillis);
        parcel.writeLong(this.highlightEpisodeId);
        parcel.writeLong(this.highlightItemId);
    }

    public static final class ProtoAdapter_EpisodeHighlight extends ProtoAdapter<EpisodeHighlight> {
        public ProtoAdapter_EpisodeHighlight() {
            super(FieldEncoding.LENGTH_DELIMITED, EpisodeHighlight.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EpisodeHighlight decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.highlight_item_id(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.highlight_episode_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.end_time_millis(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.start_time_millis(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.title(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EpisodeHighlight episodeHighlight) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, episodeHighlight.title);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, Long.valueOf(episodeHighlight.startTimeMillis)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(episodeHighlight.endTimeMillis)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(episodeHighlight.highlightEpisodeId)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(episodeHighlight.highlightItemId)) + episodeHighlight.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EpisodeHighlight episodeHighlight) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, episodeHighlight.title);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(episodeHighlight.startTimeMillis));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(episodeHighlight.endTimeMillis));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(episodeHighlight.highlightEpisodeId));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(episodeHighlight.highlightItemId));
            protoWriter.writeBytes(episodeHighlight.unknownFields());
        }
    }

    public EpisodeHighlight() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EpisodeHighlight, Builder> {
        public long end_time_millis;
        public long highlight_episode_id;
        public long highlight_item_id;
        public long start_time_millis;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public EpisodeHighlight build() {
            return new EpisodeHighlight(this.title, Long.valueOf(this.start_time_millis), Long.valueOf(this.end_time_millis), Long.valueOf(this.highlight_episode_id), Long.valueOf(this.highlight_item_id), buildUnknownFields());
        }

        public Builder title(String str) {
            this.title = str;
            return this;
        }

        public Builder end_time_millis(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time_millis = l.longValue();
            return this;
        }

        public Builder highlight_episode_id(Long l) {
            if (l == null) {
                return this;
            }
            this.highlight_episode_id = l.longValue();
            return this;
        }

        public Builder highlight_item_id(Long l) {
            if (l == null) {
                return this;
            }
            this.highlight_item_id = l.longValue();
            return this;
        }

        public Builder start_time_millis(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time_millis = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.title, Long.valueOf(this.startTimeMillis), Long.valueOf(this.endTimeMillis), Long.valueOf(this.highlightEpisodeId), Long.valueOf(this.highlightItemId));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.start_time_millis = this.startTimeMillis;
        builder.end_time_millis = this.endTimeMillis;
        builder.highlight_episode_id = this.highlightEpisodeId;
        builder.highlight_item_id = this.highlightItemId;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.title != null) {
            sb.append(", title=");
            sb.append(this.title);
        }
        sb.append(", start_time_millis=");
        sb.append(this.startTimeMillis);
        sb.append(", end_time_millis=");
        sb.append(this.endTimeMillis);
        sb.append(", highlight_episode_id=");
        sb.append(this.highlightEpisodeId);
        sb.append(", highlight_item_id=");
        sb.append(this.highlightItemId);
        sb.replace(0, 2, "EpisodeHighlight{");
        sb.append('}');
        return sb.toString();
    }

    public EpisodeHighlight(Parcel parcel) {
        super(parcel);
        this.title = parcel.readString();
        this.startTimeMillis = parcel.readLong();
        this.endTimeMillis = parcel.readLong();
        this.highlightEpisodeId = parcel.readLong();
        this.highlightItemId = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EpisodeHighlight)) {
            return false;
        }
        EpisodeHighlight episodeHighlight = (EpisodeHighlight) obj;
        if (unknownFields().equals(episodeHighlight.unknownFields()) && Internal.equals(this.title, episodeHighlight.title) && Internal.equals(Long.valueOf(this.startTimeMillis), Long.valueOf(episodeHighlight.startTimeMillis)) && Internal.equals(Long.valueOf(this.endTimeMillis), Long.valueOf(episodeHighlight.endTimeMillis)) && Internal.equals(Long.valueOf(this.highlightEpisodeId), Long.valueOf(episodeHighlight.highlightEpisodeId)) && Internal.equals(Long.valueOf(this.highlightItemId), Long.valueOf(episodeHighlight.highlightItemId))) {
            return true;
        }
        return false;
    }

    public EpisodeHighlight(String str, Long l, Long l2, Long l3, Long l4) {
        this(str, l, l2, l3, l4, ByteString.EMPTY);
    }

    public EpisodeHighlight(String str, Long l, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.startTimeMillis = l.longValue();
        this.endTimeMillis = l2.longValue();
        this.highlightEpisodeId = l3.longValue();
        this.highlightItemId = l4.longValue();
    }
}
