package com.bytedance.scalpel.protos;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class PerfDataRequest extends Message<PerfDataRequest, Builder> {
    public static final ProtoAdapter<PerfDataRequest> ADAPTER = new ProtoAdapter_PerfDataRequest();
    public static final long serialVersionUID = 0;

    @SerializedName("build_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", tag = 2)
    public Long buildTime;

    @SerializedName("datas")
    @WireField(adapter = "com.bytedance.scalpel.protos.PerfData#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public List<PerfData> datas;

    public static final class ProtoAdapter_PerfDataRequest extends ProtoAdapter<PerfDataRequest> {
        public ProtoAdapter_PerfDataRequest() {
            super(FieldEncoding.LENGTH_DELIMITED, PerfDataRequest.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PerfDataRequest decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PerfDataRequest perfDataRequest) {
            return PerfData.ADAPTER.asRepeated().encodedSizeWithTag(1, perfDataRequest.datas) + ProtoAdapter.UINT64.encodedSizeWithTag(2, perfDataRequest.buildTime) + perfDataRequest.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PerfDataRequest perfDataRequest) {
            PerfData.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, perfDataRequest.datas);
            ProtoAdapter.UINT64.encodeWithTag(protoWriter, 2, perfDataRequest.buildTime);
            protoWriter.writeBytes(perfDataRequest.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<PerfDataRequest, Builder> {
        public Long build_time;
        public List<PerfData> datas = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public PerfDataRequest build() {
            return new PerfDataRequest(this.datas, this.build_time, buildUnknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.datas = Internal.copyOf("datas", this.datas);
        builder.build_time = this.buildTime;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public PerfDataRequest(List<PerfData> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.datas = Internal.immutableCopyOf("datas", list);
        this.buildTime = l;
    }
}
