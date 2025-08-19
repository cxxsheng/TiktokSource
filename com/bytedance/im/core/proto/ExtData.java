package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ExtData extends Message<ExtData, Builder> {
    public static final long serialVersionUID = 0;

    @SerializedName("key")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String key;

    @SerializedName("op_type")
    @WireField(adapter = "com.bytedance.im.core.proto.OpType#ADAPTER", label = WireField.Label.REQUIRED, tag = 4)
    public final OpType op_type;

    @SerializedName("value")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String value;

    @SerializedName("version")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long version;
    public static final ProtoAdapter<ExtData> ADAPTER = new ProtoAdapter_ExtData();
    public static final Long DEFAULT_VERSION = 0L;
    public static final OpType DEFAULT_OP_TYPE = OpType.OP_TYPE_SET;

    public static final class ProtoAdapter_ExtData extends ProtoAdapter<ExtData> {
        public ProtoAdapter_ExtData() {
            super(FieldEncoding.LENGTH_DELIMITED, ExtData.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ExtData redact(ExtData extData) {
            Builder builderNewBuilder = extData.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ExtData extData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, extData.key) + protoAdapter.encodedSizeWithTag(2, extData.value) + ProtoAdapter.INT64.encodedSizeWithTag(3, extData.version) + OpType.ADAPTER.encodedSizeWithTag(4, extData.op_type) + extData.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ExtData decode(ProtoReader protoReader) {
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
                                    try {
                                        builder.op_type(OpType.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                        CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.ext50", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                    }
                                }
                            } else {
                                builder.version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.value(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ExtData extData) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, extData.key);
            protoAdapter.encodeWithTag(protoWriter, 2, extData.value);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, extData.version);
            OpType.ADAPTER.encodeWithTag(protoWriter, 4, extData.op_type);
            protoWriter.writeBytes(extData.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.value = this.value;
        builder.version = this.version;
        builder.op_type = this.op_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.key.hashCode()) * 37;
            String str = this.value;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((iHashCode2 + iHashCode) * 37) + this.version.hashCode()) * 37) + this.op_type.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    public static final class Builder extends Message.Builder<ExtData, Builder> {
        public String key;
        public OpType op_type;
        public String value;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public ExtData build() {
            String str = this.key;
            if (str != null && this.version != null && this.op_type != null) {
                return new ExtData(this.key, this.value, this.version, this.op_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "key", this.version, "version", this.op_type, "op_type");
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder op_type(OpType opType) {
            this.op_type = opType;
            return this;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", key=");
        sb.append(this.key);
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        sb.append(", version=");
        sb.append(this.version);
        sb.append(", op_type=");
        sb.append(this.op_type);
        sb.replace(0, 2, "ExtData{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExtData)) {
            return false;
        }
        ExtData extData = (ExtData) obj;
        if (unknownFields().equals(extData.unknownFields()) && this.key.equals(extData.key) && Internal.equals(this.value, extData.value) && this.version.equals(extData.version) && this.op_type.equals(extData.op_type)) {
            return true;
        }
        return false;
    }

    public ExtData(String str, String str2, Long l, OpType opType) {
        this(str, str2, l, opType, ByteString.EMPTY);
    }

    public ExtData(String str, String str2, Long l, OpType opType, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.value = str2;
        this.version = l;
        this.op_type = opType;
    }
}
