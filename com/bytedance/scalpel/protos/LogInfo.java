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
public final class LogInfo extends Message<LogInfo, Builder> {
    public static final ProtoAdapter<LogInfo> ADAPTER = new ProtoAdapter_LogInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("from_record")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 5)
    public Integer fromRecord;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String key;

    @SerializedName("log")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public String log;

    @SerializedName("log_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 6)
    public Integer logType;

    @SerializedName("part_index")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 2)
    public Integer partIndex;

    @SerializedName("part_size")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 4)
    public Integer partSize;

    public static final class ProtoAdapter_LogInfo extends ProtoAdapter<LogInfo> {
        public ProtoAdapter_LogInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, LogInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public LogInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(LogInfo logInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, logInfo.key);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.UINT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, logInfo.partIndex) + protoAdapter.encodedSizeWithTag(3, logInfo.log) + protoAdapter2.encodedSizeWithTag(4, logInfo.partSize) + protoAdapter2.encodedSizeWithTag(5, logInfo.fromRecord) + protoAdapter2.encodedSizeWithTag(6, logInfo.logType) + logInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, LogInfo logInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, logInfo.key);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.UINT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, logInfo.partIndex);
            protoAdapter.encodeWithTag(protoWriter, 3, logInfo.log);
            protoAdapter2.encodeWithTag(protoWriter, 4, logInfo.partSize);
            protoAdapter2.encodeWithTag(protoWriter, 5, logInfo.fromRecord);
            protoAdapter2.encodeWithTag(protoWriter, 6, logInfo.logType);
            protoWriter.writeBytes(logInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.part_index = this.partIndex;
        builder.log = this.log;
        builder.part_size = this.partSize;
        builder.from_record = this.fromRecord;
        builder.log_type = this.logType;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<LogInfo, Builder> {
        public Integer from_record;
        public String key;
        public String log;
        public Integer log_type;
        public Integer part_index;
        public Integer part_size;

        @Override // com.squareup.wire.Message.Builder
        public LogInfo build() {
            String str = this.key;
            if (str != null && this.part_index != null && this.log != null && this.part_size != null && this.from_record != null && this.log_type != null) {
                return new LogInfo(this.key, this.part_index, this.log, this.part_size, this.from_record, this.log_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "key", this.part_index, "part_index", this.log, "log", this.part_size, "part_size", this.from_record, "from_record", this.log_type, "log_type");
        }
    }

    public LogInfo(String str, Integer num, String str2, Integer num2, Integer num3, Integer num4, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.partIndex = num;
        this.log = str2;
        this.partSize = num2;
        this.fromRecord = num3;
        this.logType = num4;
    }
}
