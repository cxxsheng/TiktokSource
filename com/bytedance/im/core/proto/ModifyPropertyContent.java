package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ModifyPropertyContent extends Message<ModifyPropertyContent, Builder> {
    public static final ProtoAdapter<ModifyPropertyContent> ADAPTER = new ProtoAdapter_ModifyPropertyContent();
    public static final OPERATION_TYPE DEFAULT_OPERATION = OPERATION_TYPE.ADD_PROPERTY_ITEM;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String idempotent_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String key;

    @WireField(adapter = "com.bytedance.im.core.proto.OPERATION_TYPE#ADAPTER", tag = 1)
    public final OPERATION_TYPE operation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String value;

    public static final class ProtoAdapter_ModifyPropertyContent extends ProtoAdapter<ModifyPropertyContent> {
        public ProtoAdapter_ModifyPropertyContent() {
            super(FieldEncoding.LENGTH_DELIMITED, ModifyPropertyContent.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ModifyPropertyContent redact(ModifyPropertyContent modifyPropertyContent) {
            Builder builderNewBuilder = modifyPropertyContent.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ModifyPropertyContent modifyPropertyContent) {
            int iEncodedSizeWithTag = OPERATION_TYPE.ADAPTER.encodedSizeWithTag(1, modifyPropertyContent.operation);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, modifyPropertyContent.key) + protoAdapter.encodedSizeWithTag(3, modifyPropertyContent.value) + protoAdapter.encodedSizeWithTag(4, modifyPropertyContent.idempotent_id) + modifyPropertyContent.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ModifyPropertyContent decode(ProtoReader protoReader) {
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
                                    builder.idempotent_id(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.value(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.key(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.operation(OPERATION_TYPE.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mod23", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ModifyPropertyContent modifyPropertyContent) {
            OPERATION_TYPE.ADAPTER.encodeWithTag(protoWriter, 1, modifyPropertyContent.operation);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, modifyPropertyContent.key);
            protoAdapter.encodeWithTag(protoWriter, 3, modifyPropertyContent.value);
            protoAdapter.encodeWithTag(protoWriter, 4, modifyPropertyContent.idempotent_id);
            protoWriter.writeBytes(modifyPropertyContent.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ModifyPropertyContent, Builder> {
        public String idempotent_id;
        public String key;
        public OPERATION_TYPE operation;
        public String value;

        @Override // com.squareup.wire.Message.Builder
        public ModifyPropertyContent build() {
            return new ModifyPropertyContent(this.operation, this.key, this.value, this.idempotent_id, buildUnknownFields());
        }

        public Builder idempotent_id(String str) {
            this.idempotent_id = str;
            return this;
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder operation(OPERATION_TYPE operation_type) {
            this.operation = operation_type;
            return this;
        }

        public Builder value(String str) {
            this.value = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.operation = this.operation;
        builder.key = this.key;
        builder.value = this.value;
        builder.idempotent_id = this.idempotent_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            OPERATION_TYPE operation_type = this.operation;
            int iHashCode5 = 0;
            if (operation_type != null) {
                iHashCode = operation_type.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            String str = this.key;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.value;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str3 = this.idempotent_id;
            if (str3 != null) {
                iHashCode5 = str3.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.operation != null) {
            sb.append(", operation=");
            sb.append(this.operation);
        }
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.value != null) {
            sb.append(", value=");
            sb.append(this.value);
        }
        if (this.idempotent_id != null) {
            sb.append(", idempotent_id=");
            sb.append(this.idempotent_id);
        }
        sb.replace(0, 2, "ModifyPropertyContent{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ModifyPropertyContent)) {
            return false;
        }
        ModifyPropertyContent modifyPropertyContent = (ModifyPropertyContent) obj;
        if (unknownFields().equals(modifyPropertyContent.unknownFields()) && Internal.equals(this.operation, modifyPropertyContent.operation) && Internal.equals(this.key, modifyPropertyContent.key) && Internal.equals(this.value, modifyPropertyContent.value) && Internal.equals(this.idempotent_id, modifyPropertyContent.idempotent_id)) {
            return true;
        }
        return false;
    }

    public ModifyPropertyContent(OPERATION_TYPE operation_type, String str, String str2, String str3) {
        this(operation_type, str, str2, str3, ByteString.EMPTY);
    }

    public ModifyPropertyContent(OPERATION_TYPE operation_type, String str, String str2, String str3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.operation = operation_type;
        this.key = str;
        this.value = str2;
        this.idempotent_id = str3;
    }
}
