package com.bytedance.scalpel.protos;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class TrafficInfo extends Message<TrafficInfo, Builder> {
    public static final ProtoAdapter<TrafficInfo> ADAPTER = new ProtoAdapter_TrafficInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("traffic_msg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String trafficMsg;

    @SerializedName("traffic_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public Long trafficSize;

    public static final class ProtoAdapter_TrafficInfo extends ProtoAdapter<TrafficInfo> {
        public ProtoAdapter_TrafficInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, TrafficInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TrafficInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TrafficInfo trafficInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, trafficInfo.trafficMsg) + ProtoAdapter.INT64.encodedSizeWithTag(2, trafficInfo.trafficSize) + trafficInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, TrafficInfo trafficInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, trafficInfo.trafficMsg);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, trafficInfo.trafficSize);
            protoWriter.writeBytes(trafficInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.traffic_msg = this.trafficMsg;
        builder.traffic_size = this.trafficSize;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<TrafficInfo, Builder> {
        public String traffic_msg;
        public Long traffic_size;

        @Override // com.squareup.wire.Message.Builder
        public TrafficInfo build() {
            String str = this.traffic_msg;
            if (str != null) {
                return new TrafficInfo(this.traffic_msg, this.traffic_size, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "traffic_msg");
        }
    }

    public TrafficInfo(String str, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.trafficMsg = str;
        this.trafficSize = l;
    }
}
