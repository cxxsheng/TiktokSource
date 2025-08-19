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

/* loaded from: classes40.dex */
public final class SeriesStatsStruct extends Message<SeriesStatsStruct, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("collect_vv")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long collectVv;

    @SerializedName("current_episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long currentEpisode;

    @SerializedName("last_added_item_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public long lastAddedItemTime;

    @SerializedName("play_vv")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long playVv;

    @SerializedName("total_episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public long totalEpisode;

    @SerializedName("updated_to_episode")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long updatedToEpisode;
    public static final Parcelable.Creator<SeriesStatsStruct> CREATOR = new C445510HSg(SeriesStatsStruct.class);
    public static final ProtoAdapter<SeriesStatsStruct> ADAPTER = new ProtoAdapter_SeriesStatsStruct();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.playVv);
        parcel.writeLong(this.collectVv);
        parcel.writeLong(this.currentEpisode);
        parcel.writeLong(this.updatedToEpisode);
        parcel.writeLong(this.totalEpisode);
        parcel.writeLong(this.lastAddedItemTime);
    }

    public static final class ProtoAdapter_SeriesStatsStruct extends ProtoAdapter<SeriesStatsStruct> {
        public ProtoAdapter_SeriesStatsStruct() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesStatsStruct.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesStatsStruct seriesStatsStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(seriesStatsStruct.playVv)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(seriesStatsStruct.collectVv)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(seriesStatsStruct.currentEpisode)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(seriesStatsStruct.updatedToEpisode)) + protoAdapter.encodedSizeWithTag(5, Long.valueOf(seriesStatsStruct.totalEpisode)) + protoAdapter.encodedSizeWithTag(6, Long.valueOf(seriesStatsStruct.lastAddedItemTime)) + seriesStatsStruct.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesStatsStruct decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.play_vv(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.collect_vv(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.current_episode(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.updated_to_episode(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.total_episode(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.last_added_item_time(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, SeriesStatsStruct seriesStatsStruct) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(seriesStatsStruct.playVv));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(seriesStatsStruct.collectVv));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(seriesStatsStruct.currentEpisode));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(seriesStatsStruct.updatedToEpisode));
            protoAdapter.encodeWithTag(protoWriter, 5, Long.valueOf(seriesStatsStruct.totalEpisode));
            protoAdapter.encodeWithTag(protoWriter, 6, Long.valueOf(seriesStatsStruct.lastAddedItemTime));
            protoWriter.writeBytes(seriesStatsStruct.unknownFields());
        }
    }

    public SeriesStatsStruct() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesStatsStruct, Builder> {
        public long collect_vv;
        public long current_episode;
        public long last_added_item_time;
        public long play_vv;
        public long total_episode;
        public long updated_to_episode;

        @Override // com.squareup.wire.Message.Builder
        public SeriesStatsStruct build() {
            return new SeriesStatsStruct(Long.valueOf(this.play_vv), Long.valueOf(this.collect_vv), Long.valueOf(this.current_episode), Long.valueOf(this.updated_to_episode), Long.valueOf(this.total_episode), Long.valueOf(this.last_added_item_time), buildUnknownFields());
        }

        public Builder collect_vv(Long l) {
            if (l == null) {
                return this;
            }
            this.collect_vv = l.longValue();
            return this;
        }

        public Builder current_episode(Long l) {
            if (l == null) {
                return this;
            }
            this.current_episode = l.longValue();
            return this;
        }

        public Builder last_added_item_time(Long l) {
            if (l == null) {
                return this;
            }
            this.last_added_item_time = l.longValue();
            return this;
        }

        public Builder play_vv(Long l) {
            if (l == null) {
                return this;
            }
            this.play_vv = l.longValue();
            return this;
        }

        public Builder total_episode(Long l) {
            if (l == null) {
                return this;
            }
            this.total_episode = l.longValue();
            return this;
        }

        public Builder updated_to_episode(Long l) {
            if (l == null) {
                return this;
            }
            this.updated_to_episode = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_vv = this.playVv;
        builder.collect_vv = this.collectVv;
        builder.current_episode = this.currentEpisode;
        builder.updated_to_episode = this.updatedToEpisode;
        builder.total_episode = this.totalEpisode;
        builder.last_added_item_time = this.lastAddedItemTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.playVv), Long.valueOf(this.collectVv), Long.valueOf(this.currentEpisode), Long.valueOf(this.updatedToEpisode), Long.valueOf(this.totalEpisode), Long.valueOf(this.lastAddedItemTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", play_vv=");
        sb.append(this.playVv);
        sb.append(", collect_vv=");
        sb.append(this.collectVv);
        sb.append(", current_episode=");
        sb.append(this.currentEpisode);
        sb.append(", updated_to_episode=");
        sb.append(this.updatedToEpisode);
        sb.append(", total_episode=");
        sb.append(this.totalEpisode);
        sb.append(", last_added_item_time=");
        sb.append(this.lastAddedItemTime);
        sb.replace(0, 2, "SeriesStatsStruct{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesStatsStruct(Parcel parcel) {
        super(parcel);
        this.playVv = parcel.readLong();
        this.collectVv = parcel.readLong();
        this.currentEpisode = parcel.readLong();
        this.updatedToEpisode = parcel.readLong();
        this.totalEpisode = parcel.readLong();
        this.lastAddedItemTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesStatsStruct)) {
            return false;
        }
        SeriesStatsStruct seriesStatsStruct = (SeriesStatsStruct) obj;
        if (unknownFields().equals(seriesStatsStruct.unknownFields()) && Internal.equals(Long.valueOf(this.playVv), Long.valueOf(seriesStatsStruct.playVv)) && Internal.equals(Long.valueOf(this.collectVv), Long.valueOf(seriesStatsStruct.collectVv)) && Internal.equals(Long.valueOf(this.currentEpisode), Long.valueOf(seriesStatsStruct.currentEpisode)) && Internal.equals(Long.valueOf(this.updatedToEpisode), Long.valueOf(seriesStatsStruct.updatedToEpisode)) && Internal.equals(Long.valueOf(this.totalEpisode), Long.valueOf(seriesStatsStruct.totalEpisode)) && Internal.equals(Long.valueOf(this.lastAddedItemTime), Long.valueOf(seriesStatsStruct.lastAddedItemTime))) {
            return true;
        }
        return false;
    }

    public SeriesStatsStruct(Long l, Long l2, Long l3, Long l4, Long l5, Long l6) {
        this(l, l2, l3, l4, l5, l6, ByteString.EMPTY);
    }

    public SeriesStatsStruct(Long l, Long l2, Long l3, Long l4, Long l5, Long l6, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playVv = l.longValue();
        this.collectVv = l2.longValue();
        this.currentEpisode = l3.longValue();
        this.updatedToEpisode = l4.longValue();
        this.totalEpisode = l5.longValue();
        this.lastAddedItemTime = l6.longValue();
    }
}
