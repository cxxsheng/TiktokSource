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
public final class HighValueArea extends Message<HighValueArea, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("x_max")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public long xMax;

    @SerializedName("x_min")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public long xMin;

    @SerializedName("y_max")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public long yMax;

    @SerializedName("y_min")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public long yMin;
    public static final Parcelable.Creator<HighValueArea> CREATOR = new C445510HSg(HighValueArea.class);
    public static final ProtoAdapter<HighValueArea> ADAPTER = new ProtoAdapter_HighValueArea();

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.squareup.wire.Message, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeLong(this.xMin);
        parcel.writeLong(this.xMax);
        parcel.writeLong(this.yMin);
        parcel.writeLong(this.yMax);
    }

    public static final class ProtoAdapter_HighValueArea extends ProtoAdapter<HighValueArea> {
        public ProtoAdapter_HighValueArea() {
            super(FieldEncoding.LENGTH_DELIMITED, HighValueArea.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HighValueArea highValueArea) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, Long.valueOf(highValueArea.xMin)) + protoAdapter.encodedSizeWithTag(2, Long.valueOf(highValueArea.xMax)) + protoAdapter.encodedSizeWithTag(3, Long.valueOf(highValueArea.yMin)) + protoAdapter.encodedSizeWithTag(4, Long.valueOf(highValueArea.yMax)) + highValueArea.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HighValueArea decode(ProtoReader protoReader) {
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
                                    builder.y_max(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.y_min(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.x_max(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.x_min(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HighValueArea highValueArea) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, Long.valueOf(highValueArea.xMin));
            protoAdapter.encodeWithTag(protoWriter, 2, Long.valueOf(highValueArea.xMax));
            protoAdapter.encodeWithTag(protoWriter, 3, Long.valueOf(highValueArea.yMin));
            protoAdapter.encodeWithTag(protoWriter, 4, Long.valueOf(highValueArea.yMax));
            protoWriter.writeBytes(highValueArea.unknownFields());
        }
    }

    public HighValueArea() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.x_min = this.xMin;
        builder.x_max = this.xMax;
        builder.y_min = this.yMin;
        builder.y_max = this.yMax;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<HighValueArea, Builder> {
        public long x_max;
        public long x_min;
        public long y_max;
        public long y_min;

        @Override // com.squareup.wire.Message.Builder
        public HighValueArea build() {
            return new HighValueArea(Long.valueOf(this.x_min), Long.valueOf(this.x_max), Long.valueOf(this.y_min), Long.valueOf(this.y_max), buildUnknownFields());
        }

        public Builder x_max(Long l) {
            if (l == null) {
                return this;
            }
            this.x_max = l.longValue();
            return this;
        }

        public Builder x_min(Long l) {
            if (l == null) {
                return this;
            }
            this.x_min = l.longValue();
            return this;
        }

        public Builder y_max(Long l) {
            if (l == null) {
                return this;
            }
            this.y_max = l.longValue();
            return this;
        }

        public Builder y_min(Long l) {
            if (l == null) {
                return this;
            }
            this.y_min = l.longValue();
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Long.valueOf(this.xMin), Long.valueOf(this.xMax), Long.valueOf(this.yMin), Long.valueOf(this.yMax));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", x_min=");
        sb.append(this.xMin);
        sb.append(", x_max=");
        sb.append(this.xMax);
        sb.append(", y_min=");
        sb.append(this.yMin);
        sb.append(", y_max=");
        sb.append(this.yMax);
        sb.replace(0, 2, "HighValueArea{");
        sb.append('}');
        return sb.toString();
    }

    public HighValueArea(Parcel parcel) {
        super(parcel);
        this.xMin = parcel.readLong();
        this.xMax = parcel.readLong();
        this.yMin = parcel.readLong();
        this.yMax = parcel.readLong();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HighValueArea)) {
            return false;
        }
        HighValueArea highValueArea = (HighValueArea) obj;
        if (unknownFields().equals(highValueArea.unknownFields()) && Internal.equals(Long.valueOf(this.xMin), Long.valueOf(highValueArea.xMin)) && Internal.equals(Long.valueOf(this.xMax), Long.valueOf(highValueArea.xMax)) && Internal.equals(Long.valueOf(this.yMin), Long.valueOf(highValueArea.yMin)) && Internal.equals(Long.valueOf(this.yMax), Long.valueOf(highValueArea.yMax))) {
            return true;
        }
        return false;
    }

    public HighValueArea(Long l, Long l2, Long l3, Long l4) {
        this(l, l2, l3, l4, ByteString.EMPTY);
    }

    public HighValueArea(Long l, Long l2, Long l3, Long l4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.xMin = l.longValue();
        this.xMax = l2.longValue();
        this.yMin = l3.longValue();
        this.yMax = l4.longValue();
    }
}
