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
public final class SeriesItemLimitFree extends Message<SeriesItemLimitFree, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("end_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long endTime;

    @SerializedName("start_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long startTime;
    public static final Parcelable.Creator<SeriesItemLimitFree> CREATOR = new C445510HSg(SeriesItemLimitFree.class);
    public static final ProtoAdapter<SeriesItemLimitFree> ADAPTER = new ProtoAdapter_SeriesItemLimitFree();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.startTime);
        parcel.writeLong(this.endTime);
    }

    public static final class ProtoAdapter_SeriesItemLimitFree extends ProtoAdapter<SeriesItemLimitFree> {
        public ProtoAdapter_SeriesItemLimitFree() {
            super(FieldEncoding.LENGTH_DELIMITED, SeriesItemLimitFree.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SeriesItemLimitFree seriesItemLimitFree) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(seriesItemLimitFree.startTime)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(seriesItemLimitFree.endTime)) + seriesItemLimitFree.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SeriesItemLimitFree decode(ProtoReader protoReader) {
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
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SeriesItemLimitFree seriesItemLimitFree) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(seriesItemLimitFree.startTime));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(seriesItemLimitFree.endTime));
            protoWriter.writeBytes(seriesItemLimitFree.unknownFields());
        }
    }

    public SeriesItemLimitFree() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SeriesItemLimitFree, Builder> {
        public long end_time;
        public long start_time;

        @Override // com.squareup.wire.Message.Builder
        public SeriesItemLimitFree build() {
            return new SeriesItemLimitFree(Long.valueOf(this.start_time), Long.valueOf(this.end_time), buildUnknownFields());
        }

        public Builder end_time(Long l) {
            if (l == null) {
                return this;
            }
            this.end_time = l.longValue();
            return this;
        }

        public Builder start_time(Long l) {
            if (l == null) {
                return this;
            }
            this.start_time = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.start_time = this.startTime;
        builder.end_time = this.endTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.startTime), Long.valueOf(this.endTime));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", start_time=");
        sb.append(this.startTime);
        sb.append(", end_time=");
        sb.append(this.endTime);
        sb.replace(0, 2, "SeriesItemLimitFree{");
        sb.append('}');
        return sb.toString();
    }

    public SeriesItemLimitFree(Parcel parcel) {
        super(parcel);
        this.startTime = parcel.readLong();
        this.endTime = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SeriesItemLimitFree)) {
            return false;
        }
        SeriesItemLimitFree seriesItemLimitFree = (SeriesItemLimitFree) obj;
        if (unknownFields().equals(seriesItemLimitFree.unknownFields()) && Internal.equals(Long.valueOf(this.startTime), Long.valueOf(seriesItemLimitFree.startTime)) && Internal.equals(Long.valueOf(this.endTime), Long.valueOf(seriesItemLimitFree.endTime))) {
            return true;
        }
        return false;
    }

    public SeriesItemLimitFree(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public SeriesItemLimitFree(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.startTime = l.longValue();
        this.endTime = l2.longValue();
    }
}
