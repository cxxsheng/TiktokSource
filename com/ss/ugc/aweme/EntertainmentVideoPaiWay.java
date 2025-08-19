package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class EntertainmentVideoPaiWay extends Message<EntertainmentVideoPaiWay, Builder> {
    public static final ProtoAdapter<EntertainmentVideoPaiWay> ADAPTER = new ProtoAdapter_EntertainmentVideoPaiWay();
    public static final long serialVersionUID = 0;

    @SerializedName("paid_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public int paidType;

    @SerializedName("paid_ways")
    @WireField(adapter = "com.ss.ugc.aweme.EntertainmentPaidWayInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<EntertainmentPaidWayInfo> paidWays;

    public static final class ProtoAdapter_EntertainmentVideoPaiWay extends ProtoAdapter<EntertainmentVideoPaiWay> {
        public ProtoAdapter_EntertainmentVideoPaiWay() {
            super(FieldEncoding.LENGTH_DELIMITED, EntertainmentVideoPaiWay.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EntertainmentVideoPaiWay entertainmentVideoPaiWay) {
            return ProtoAdapter.INT32.encodedSizeWithTag(2, Integer.valueOf(entertainmentVideoPaiWay.paidType)) + EntertainmentPaidWayInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, entertainmentVideoPaiWay.paidWays) + entertainmentVideoPaiWay.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EntertainmentVideoPaiWay decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 2) {
                        if (iNextTag != 3) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.paid_ways.add(EntertainmentPaidWayInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.paid_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EntertainmentVideoPaiWay entertainmentVideoPaiWay) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, Integer.valueOf(entertainmentVideoPaiWay.paidType));
            EntertainmentPaidWayInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, entertainmentVideoPaiWay.paidWays);
            protoWriter.writeBytes(entertainmentVideoPaiWay.unknownFields());
        }
    }

    public EntertainmentVideoPaiWay() {
        super(ADAPTER, ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<EntertainmentVideoPaiWay, Builder> {
        public int paid_type;
        public List<EntertainmentPaidWayInfo> paid_ways = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public EntertainmentVideoPaiWay build() {
            return new EntertainmentVideoPaiWay(Integer.valueOf(this.paid_type), this.paid_ways, buildUnknownFields());
        }

        public Builder paid_ways(List<EntertainmentPaidWayInfo> list) {
            Internal.checkElementsNotNull(list);
            this.paid_ways = list;
            return this;
        }

        public Builder paid_type(Integer num) {
            if (num == null) {
                return this;
            }
            this.paid_type = num.intValue();
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.paid_type = this.paidType;
        builder.paid_ways = Internal.copyOf("paidWays", this.paidWays);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(Integer.valueOf(this.paidType), this.paidWays);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", paid_type=");
        sb.append(this.paidType);
        List<EntertainmentPaidWayInfo> list = this.paidWays;
        if (list != null && !list.isEmpty()) {
            sb.append(", paid_ways=");
            sb.append(this.paidWays);
        }
        sb.replace(0, 2, "EntertainmentVideoPaiWay{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof EntertainmentVideoPaiWay)) {
            return false;
        }
        EntertainmentVideoPaiWay entertainmentVideoPaiWay = (EntertainmentVideoPaiWay) obj;
        if (unknownFields().equals(entertainmentVideoPaiWay.unknownFields()) && Internal.equals(Integer.valueOf(this.paidType), Integer.valueOf(entertainmentVideoPaiWay.paidType)) && Internal.equals(this.paidWays, entertainmentVideoPaiWay.paidWays)) {
            return true;
        }
        return false;
    }

    public EntertainmentVideoPaiWay(Integer num, List<EntertainmentPaidWayInfo> list) {
        this(num, list, ByteString.EMPTY);
    }

    public EntertainmentVideoPaiWay(Integer num, List<EntertainmentPaidWayInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.paidType = num.intValue();
        this.paidWays = Internal.immutableCopyOf("paidWays", list);
    }
}
