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
public final class MemoryInfoMsg extends Message<MemoryInfoMsg, Builder> {
    public static final ProtoAdapter<MemoryInfoMsg> ADAPTER = new ProtoAdapter_MemoryInfoMsg();
    public static final long serialVersionUID = 0;

    @SerializedName("gc_records")
    @WireField(adapter = "com.bytedance.scalpel.protos.GCRecord#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<GCRecord> gcRecords;

    @SerializedName("leaked_classes")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public List<String> leakedClasses;

    @SerializedName("used_rate")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer usedRate;

    @SerializedName("used_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REQUIRED, tag = 2)
    public Long usedSize;

    public static final class ProtoAdapter_MemoryInfoMsg extends ProtoAdapter<MemoryInfoMsg> {
        public ProtoAdapter_MemoryInfoMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, MemoryInfoMsg.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MemoryInfoMsg decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MemoryInfoMsg memoryInfoMsg) {
            return ProtoAdapter.UINT32.encodedSizeWithTag(1, memoryInfoMsg.usedRate) + ProtoAdapter.UINT64.encodedSizeWithTag(2, memoryInfoMsg.usedSize) + GCRecord.ADAPTER.asRepeated().encodedSizeWithTag(3, memoryInfoMsg.gcRecords) + ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(4, memoryInfoMsg.leakedClasses) + memoryInfoMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MemoryInfoMsg memoryInfoMsg) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 1, memoryInfoMsg.usedRate);
            ProtoAdapter.UINT64.encodeWithTag(protoWriter, 2, memoryInfoMsg.usedSize);
            GCRecord.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, memoryInfoMsg.gcRecords);
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 4, memoryInfoMsg.leakedClasses);
            protoWriter.writeBytes(memoryInfoMsg.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MemoryInfoMsg, Builder> {
        public List<GCRecord> gc_records = Internal.newMutableList();
        public List<String> leaked_classes = Internal.newMutableList();
        public Integer used_rate;
        public Long used_size;

        @Override // com.squareup.wire.Message.Builder
        public MemoryInfoMsg build() {
            Integer num = this.used_rate;
            if (num != null && this.used_size != null) {
                return new MemoryInfoMsg(this.used_rate, this.used_size, this.gc_records, this.leaked_classes, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "used_rate", this.used_size, "used_size");
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.used_rate = this.usedRate;
        builder.used_size = this.usedSize;
        builder.gc_records = Internal.copyOf("gcRecords", this.gcRecords);
        builder.leaked_classes = Internal.copyOf("leakedClasses", this.leakedClasses);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public MemoryInfoMsg(Integer num, Long l, List<GCRecord> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.usedRate = num;
        this.usedSize = l;
        this.gcRecords = Internal.immutableCopyOf("gcRecords", list);
        this.leakedClasses = Internal.immutableCopyOf("leakedClasses", list2);
    }
}
