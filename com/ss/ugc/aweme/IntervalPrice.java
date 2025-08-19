package com.ss.ugc.aweme;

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
public final class IntervalPrice extends Message<IntervalPrice, Builder> {
    public static final ProtoAdapter<IntervalPrice> ADAPTER = new ProtoAdapter_IntervalPrice();
    public static final long serialVersionUID = 0;

    @SerializedName("high_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public double highPrice;

    @SerializedName("low_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 1)
    public double lowPrice;

    public static final class ProtoAdapter_IntervalPrice extends ProtoAdapter<IntervalPrice> {
        public ProtoAdapter_IntervalPrice() {
            super(FieldEncoding.LENGTH_DELIMITED, IntervalPrice.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IntervalPrice intervalPrice) {
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            return protoAdapter.encodedSizeWithTag(1, Double.valueOf(intervalPrice.lowPrice)) + protoAdapter.encodedSizeWithTag(2, Double.valueOf(intervalPrice.highPrice)) + intervalPrice.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IntervalPrice decode(ProtoReader protoReader) {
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
                            builder.high_price(ProtoAdapter.DOUBLE.decode(protoReader));
                        }
                    } else {
                        builder.low_price(ProtoAdapter.DOUBLE.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IntervalPrice intervalPrice) {
            ProtoAdapter<Double> protoAdapter = ProtoAdapter.DOUBLE;
            protoAdapter.encodeWithTag(protoWriter, 1, Double.valueOf(intervalPrice.lowPrice));
            protoAdapter.encodeWithTag(protoWriter, 2, Double.valueOf(intervalPrice.highPrice));
            protoWriter.writeBytes(intervalPrice.unknownFields());
        }
    }

    public IntervalPrice() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<IntervalPrice, Builder> {
        public double high_price;
        public double low_price;

        @Override // com.squareup.wire.Message.Builder
        public IntervalPrice build() {
            return new IntervalPrice(Double.valueOf(this.low_price), Double.valueOf(this.high_price), buildUnknownFields());
        }

        public Builder high_price(Double d) {
            if (d == null) {
                return this;
            }
            this.high_price = d.doubleValue();
            return this;
        }

        public Builder low_price(Double d) {
            if (d == null) {
                return this;
            }
            this.low_price = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.low_price = this.lowPrice;
        builder.high_price = this.highPrice;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Double.valueOf(this.lowPrice), Double.valueOf(this.highPrice));
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", low_price=");
        sb.append(this.lowPrice);
        sb.append(", high_price=");
        sb.append(this.highPrice);
        sb.replace(0, 2, "IntervalPrice{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IntervalPrice)) {
            return false;
        }
        IntervalPrice intervalPrice = (IntervalPrice) obj;
        if (unknownFields().equals(intervalPrice.unknownFields()) && Internal.equals(Double.valueOf(this.lowPrice), Double.valueOf(intervalPrice.lowPrice)) && Internal.equals(Double.valueOf(this.highPrice), Double.valueOf(intervalPrice.highPrice))) {
            return true;
        }
        return false;
    }

    public IntervalPrice(Double d, Double d2) {
        this(d, d2, ByteString.EMPTY);
    }

    public IntervalPrice(Double d, Double d2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.lowPrice = d.doubleValue();
        this.highPrice = d2.doubleValue();
    }
}
