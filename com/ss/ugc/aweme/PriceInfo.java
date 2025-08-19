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
public final class PriceInfo extends Message<PriceInfo, Builder> {
    public static final ProtoAdapter<PriceInfo> ADAPTER = new ProtoAdapter_PriceInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("currency_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public int currencyType;

    @SerializedName("interval_price")
    @WireField(adapter = "com.ss.ugc.aweme.IntervalPrice#ADAPTER", tag = 3)
    public IntervalPrice intervalPrice;

    @SerializedName("single_price")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#DOUBLE", tag = 2)
    public double singlePrice;

    public static final class ProtoAdapter_PriceInfo extends ProtoAdapter<PriceInfo> {
        public ProtoAdapter_PriceInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, PriceInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PriceInfo priceInfo) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, Integer.valueOf(priceInfo.currencyType)) + ProtoAdapter.DOUBLE.encodedSizeWithTag(2, Double.valueOf(priceInfo.singlePrice)) + IntervalPrice.ADAPTER.encodedSizeWithTag(3, priceInfo.intervalPrice) + priceInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PriceInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.interval_price(IntervalPrice.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.single_price(ProtoAdapter.DOUBLE.decode(protoReader));
                        }
                    } else {
                        builder.currency_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PriceInfo priceInfo) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, Integer.valueOf(priceInfo.currencyType));
            ProtoAdapter.DOUBLE.encodeWithTag(protoWriter, 2, Double.valueOf(priceInfo.singlePrice));
            IntervalPrice.ADAPTER.encodeWithTag(protoWriter, 3, priceInfo.intervalPrice);
            protoWriter.writeBytes(priceInfo.unknownFields());
        }
    }

    public PriceInfo() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<PriceInfo, Builder> {
        public int currency_type;
        public IntervalPrice interval_price;
        public double single_price;

        @Override // com.squareup.wire.Message.Builder
        public PriceInfo build() {
            return new PriceInfo(Integer.valueOf(this.currency_type), Double.valueOf(this.single_price), this.interval_price, buildUnknownFields());
        }

        public Builder interval_price(IntervalPrice intervalPrice) {
            this.interval_price = intervalPrice;
            return this;
        }

        public Builder currency_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.currency_type = num.intValue();
            return this;
        }

        public Builder single_price(Double d) {
            if (d == null) {
                return this;
            }
            this.single_price = d.doubleValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.currency_type = this.currencyType;
        builder.single_price = this.singlePrice;
        builder.interval_price = this.intervalPrice;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.currencyType), Double.valueOf(this.singlePrice), this.intervalPrice);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", currency_type=");
        sb.append(this.currencyType);
        sb.append(", single_price=");
        sb.append(this.singlePrice);
        if (this.intervalPrice != null) {
            sb.append(", interval_price=");
            sb.append(this.intervalPrice);
        }
        sb.replace(0, 2, "PriceInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof PriceInfo)) {
            return false;
        }
        PriceInfo priceInfo = (PriceInfo) obj;
        if (unknownFields().equals(priceInfo.unknownFields()) && Internal.equals(Integer.valueOf(this.currencyType), Integer.valueOf(priceInfo.currencyType)) && Internal.equals(Double.valueOf(this.singlePrice), Double.valueOf(priceInfo.singlePrice)) && Internal.equals(this.intervalPrice, priceInfo.intervalPrice)) {
            return true;
        }
        return false;
    }

    public PriceInfo(Integer num, Double d, IntervalPrice intervalPrice) {
        this(num, d, intervalPrice, ByteString.EMPTY);
    }

    public PriceInfo(Integer num, Double d, IntervalPrice intervalPrice, ByteString byteString) {
        super(ADAPTER, byteString);
        this.currencyType = num.intValue();
        this.singlePrice = d.doubleValue();
        this.intervalPrice = intervalPrice;
    }
}
