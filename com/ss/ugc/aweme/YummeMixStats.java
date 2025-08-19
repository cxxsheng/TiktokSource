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
public final class YummeMixStats extends Message<YummeMixStats, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("collect_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long collectCount;

    @SerializedName("curr_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long currIndex;

    @SerializedName("play_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long playCount;

    @SerializedName("total")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long total;
    public static final Parcelable.Creator<YummeMixStats> CREATOR = new C445510HSg(YummeMixStats.class);
    public static final ProtoAdapter<YummeMixStats> ADAPTER = new ProtoAdapter_YummeMixStats();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.playCount);
        parcel.writeLong(this.collectCount);
        parcel.writeLong(this.currIndex);
        parcel.writeLong(this.total);
    }

    public static final class ProtoAdapter_YummeMixStats extends ProtoAdapter<YummeMixStats> {
        public ProtoAdapter_YummeMixStats() {
            super(FieldEncoding.LENGTH_DELIMITED, YummeMixStats.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(YummeMixStats yummeMixStats) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(yummeMixStats.playCount)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(yummeMixStats.collectCount)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(yummeMixStats.currIndex)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(yummeMixStats.total)) + yummeMixStats.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public YummeMixStats decode(ProtoReader protoReader) {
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
                                    builder.total(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.curr_index(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.collect_count(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.play_count(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, YummeMixStats yummeMixStats) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(yummeMixStats.playCount));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(yummeMixStats.collectCount));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(yummeMixStats.currIndex));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(yummeMixStats.total));
            protoWriter.writeBytes(yummeMixStats.unknownFields());
        }
    }

    public YummeMixStats() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.play_count = this.playCount;
        builder.collect_count = this.collectCount;
        builder.curr_index = this.currIndex;
        builder.total = this.total;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<YummeMixStats, Builder> {
        public long collect_count;
        public long curr_index;
        public long play_count;
        public long total;

        @Override // com.squareup.wire.Message.Builder
        public YummeMixStats build() {
            return new YummeMixStats(Long.valueOf(this.play_count), Long.valueOf(this.collect_count), Long.valueOf(this.curr_index), Long.valueOf(this.total), buildUnknownFields());
        }

        public Builder collect_count(Long l) {
            if (l == null) {
                return this;
            }
            this.collect_count = l.longValue();
            return this;
        }

        public Builder curr_index(Long l) {
            if (l == null) {
                return this;
            }
            this.curr_index = l.longValue();
            return this;
        }

        public Builder play_count(Long l) {
            if (l == null) {
                return this;
            }
            this.play_count = l.longValue();
            return this;
        }

        public Builder total(Long l) {
            if (l == null) {
                return this;
            }
            this.total = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.playCount), Long.valueOf(this.collectCount), Long.valueOf(this.currIndex), Long.valueOf(this.total));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", play_count=");
        sb.append(this.playCount);
        sb.append(", collect_count=");
        sb.append(this.collectCount);
        sb.append(", curr_index=");
        sb.append(this.currIndex);
        sb.append(", total=");
        sb.append(this.total);
        sb.replace(0, 2, "YummeMixStats{");
        sb.append('}');
        return sb.toString();
    }

    public YummeMixStats(Parcel parcel) {
        super(parcel);
        this.playCount = parcel.readLong();
        this.collectCount = parcel.readLong();
        this.currIndex = parcel.readLong();
        this.total = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof YummeMixStats)) {
            return false;
        }
        YummeMixStats yummeMixStats = (YummeMixStats) obj;
        if (unknownFields().equals(yummeMixStats.unknownFields()) && Internal.equals(Long.valueOf(this.playCount), Long.valueOf(yummeMixStats.playCount)) && Internal.equals(Long.valueOf(this.collectCount), Long.valueOf(yummeMixStats.collectCount)) && Internal.equals(Long.valueOf(this.currIndex), Long.valueOf(yummeMixStats.currIndex)) && Internal.equals(Long.valueOf(this.total), Long.valueOf(yummeMixStats.total))) {
            return true;
        }
        return false;
    }

    public YummeMixStats(Long l, Long l2, Long l3, Long l4) {
        this(l, l2, l3, l4, ByteString.EMPTY);
    }

    public YummeMixStats(Long l, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.playCount = l.longValue();
        this.collectCount = l2.longValue();
        this.currIndex = l3.longValue();
        this.total = l4.longValue();
    }
}
