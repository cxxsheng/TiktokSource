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
public final class GcCountInfo extends Message<GcCountInfo, Builder> {
    public static final ProtoAdapter<GcCountInfo> ADAPTER = new ProtoAdapter_GcCountInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("block_gc_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer blockGcCount;

    @SerializedName("block_gc_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REQUIRED, tag = 2)
    public Long blockGcTime;

    @SerializedName("normal_gc_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 3)
    public Integer normalGcCount;

    @SerializedName("normal_gc_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REQUIRED, tag = 4)
    public Long normalGcTime;

    public static final class ProtoAdapter_GcCountInfo extends ProtoAdapter<GcCountInfo> {
        public ProtoAdapter_GcCountInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, GcCountInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GcCountInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GcCountInfo gcCountInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, gcCountInfo.blockGcCount);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.UINT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, gcCountInfo.blockGcTime) + protoAdapter.encodedSizeWithTag(3, gcCountInfo.normalGcCount) + protoAdapter2.encodedSizeWithTag(4, gcCountInfo.normalGcTime) + gcCountInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GcCountInfo gcCountInfo) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            protoAdapter.encodeWithTag(protoWriter, 1, gcCountInfo.blockGcCount);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.UINT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, gcCountInfo.blockGcTime);
            protoAdapter.encodeWithTag(protoWriter, 3, gcCountInfo.normalGcCount);
            protoAdapter2.encodeWithTag(protoWriter, 4, gcCountInfo.normalGcTime);
            protoWriter.writeBytes(gcCountInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.block_gc_count = this.blockGcCount;
        builder.block_gc_time = this.blockGcTime;
        builder.normal_gc_count = this.normalGcCount;
        builder.normal_gc_time = this.normalGcTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GcCountInfo, Builder> {
        public Integer block_gc_count;
        public Long block_gc_time;
        public Integer normal_gc_count;
        public Long normal_gc_time;

        @Override // com.squareup.wire.Message.Builder
        public GcCountInfo build() {
            Integer num = this.block_gc_count;
            if (num != null && this.block_gc_time != null && this.normal_gc_count != null && this.normal_gc_time != null) {
                return new GcCountInfo(this.block_gc_count, this.block_gc_time, this.normal_gc_count, this.normal_gc_time, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "block_gc_count", this.block_gc_time, "block_gc_time", this.normal_gc_count, "normal_gc_count", this.normal_gc_time, "normal_gc_time");
        }
    }

    public GcCountInfo(Integer num, Long l, Integer num2, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.blockGcCount = num;
        this.blockGcTime = l;
        this.normalGcCount = num2;
        this.normalGcTime = l2;
    }
}
