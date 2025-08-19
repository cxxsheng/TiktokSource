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
public final class SuctionBottomFrequency extends Message<SuctionBottomFrequency, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int count;

    @SerializedName("duration")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long duration;
    public static final Parcelable.Creator<SuctionBottomFrequency> CREATOR = new C445510HSg(SuctionBottomFrequency.class);
    public static final ProtoAdapter<SuctionBottomFrequency> ADAPTER = new ProtoAdapter_SuctionBottomFrequency();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.duration);
        parcel.writeInt(this.count);
    }

    public static final class ProtoAdapter_SuctionBottomFrequency extends ProtoAdapter<SuctionBottomFrequency> {
        public ProtoAdapter_SuctionBottomFrequency() {
            super(FieldEncoding.LENGTH_DELIMITED, SuctionBottomFrequency.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SuctionBottomFrequency suctionBottomFrequency) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, Long.valueOf(suctionBottomFrequency.duration)) + ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(suctionBottomFrequency.count)) + suctionBottomFrequency.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SuctionBottomFrequency decode(ProtoReader protoReader) {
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
                            builder.count(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.duration(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SuctionBottomFrequency suctionBottomFrequency) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, Long.valueOf(suctionBottomFrequency.duration));
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(suctionBottomFrequency.count));
            protoWriter.writeBytes(suctionBottomFrequency.unknownFields());
        }
    }

    public SuctionBottomFrequency() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<SuctionBottomFrequency, Builder> {
        public int count;
        public long duration;

        @Override // com.squareup.wire.Message.Builder
        public SuctionBottomFrequency build() {
            return new SuctionBottomFrequency(Long.valueOf(this.duration), Integer.valueOf(this.count), buildUnknownFields());
        }

        public Builder count(Integer num) {
            if (num == null) {
                return this;
            }
            this.count = num.intValue();
            return this;
        }

        public Builder duration(Long l) {
            if (l == null) {
                return this;
            }
            this.duration = l.longValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.duration = this.duration;
        builder.count = this.count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.duration), Integer.valueOf(this.count));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", count=");
        sb.append(this.count);
        sb.replace(0, 2, "SuctionBottomFrequency{");
        sb.append('}');
        return sb.toString();
    }

    public SuctionBottomFrequency(Parcel parcel) {
        super(parcel);
        this.duration = parcel.readLong();
        this.count = parcel.readInt();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SuctionBottomFrequency)) {
            return false;
        }
        SuctionBottomFrequency suctionBottomFrequency = (SuctionBottomFrequency) obj;
        if (unknownFields().equals(suctionBottomFrequency.unknownFields()) && Internal.equals(Long.valueOf(this.duration), Long.valueOf(suctionBottomFrequency.duration)) && Internal.equals(Integer.valueOf(this.count), Integer.valueOf(suctionBottomFrequency.count))) {
            return true;
        }
        return false;
    }

    public SuctionBottomFrequency(Long l, Integer num) {
        this(l, num, ByteString.EMPTY);
    }

    public SuctionBottomFrequency(Long l, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.duration = l.longValue();
        this.count = num.intValue();
    }
}
