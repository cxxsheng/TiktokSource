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
public final class GpuInfo extends Message<GpuInfo, Builder> {
    public static final ProtoAdapter<GpuInfo> ADAPTER = new ProtoAdapter_GpuInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("gpu_rate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer gpuRate;

    @SerializedName("time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public Long time;

    public static final class ProtoAdapter_GpuInfo extends ProtoAdapter<GpuInfo> {
        public ProtoAdapter_GpuInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, GpuInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GpuInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GpuInfo gpuInfo) {
            return ProtoAdapter.UINT32.encodedSizeWithTag(1, gpuInfo.gpuRate) + ProtoAdapter.UINT64.encodedSizeWithTag(2, gpuInfo.time) + gpuInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GpuInfo gpuInfo) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 1, gpuInfo.gpuRate);
            ProtoAdapter.UINT64.encodeWithTag(protoWriter, 2, gpuInfo.time);
            protoWriter.writeBytes(gpuInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.gpu_rate = this.gpuRate;
        builder.time = this.time;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GpuInfo, Builder> {
        public Integer gpu_rate;
        public Long time;

        @Override // com.squareup.wire.Message.Builder
        public GpuInfo build() {
            Integer num = this.gpu_rate;
            if (num != null) {
                return new GpuInfo(this.gpu_rate, this.time, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "gpu_rate");
        }
    }

    public GpuInfo(Integer num, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.gpuRate = num;
        this.time = l;
    }
}
