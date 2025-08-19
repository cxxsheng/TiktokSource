package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ModifyMessageExtResponseBody extends Message<ModifyMessageExtResponseBody, Builder> {
    public static final ProtoAdapter<ModifyMessageExtResponseBody> ADAPTER = new ProtoAdapter_ModifyMessageExtResponseBody();
    public static final Long DEFAULT_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long version;

    public static final class Builder extends Message.Builder<ModifyMessageExtResponseBody, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public ModifyMessageExtResponseBody build() {
            return new ModifyMessageExtResponseBody(this.ext, this.version, buildUnknownFields());
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public static final class ProtoAdapter_ModifyMessageExtResponseBody extends ProtoAdapter<ModifyMessageExtResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_ModifyMessageExtResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ModifyMessageExtResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ModifyMessageExtResponseBody redact(ModifyMessageExtResponseBody modifyMessageExtResponseBody) {
            Builder builderNewBuilder = modifyMessageExtResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ModifyMessageExtResponseBody modifyMessageExtResponseBody) {
            return this.ext.encodedSizeWithTag(1, modifyMessageExtResponseBody.ext) + ProtoAdapter.INT64.encodedSizeWithTag(2, modifyMessageExtResponseBody.version) + modifyMessageExtResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ModifyMessageExtResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.ext.putAll(this.ext.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ModifyMessageExtResponseBody modifyMessageExtResponseBody) {
            this.ext.encodeWithTag(protoWriter, 1, modifyMessageExtResponseBody.ext);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, modifyMessageExtResponseBody.version);
            protoWriter.writeBytes(modifyMessageExtResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.version = this.version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.ext.hashCode()) * 37;
            Long l = this.version;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        sb.replace(0, 2, "ModifyMessageExtResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ModifyMessageExtResponseBody)) {
            return false;
        }
        ModifyMessageExtResponseBody modifyMessageExtResponseBody = (ModifyMessageExtResponseBody) obj;
        if (unknownFields().equals(modifyMessageExtResponseBody.unknownFields()) && this.ext.equals(modifyMessageExtResponseBody.ext) && Internal.equals(this.version, modifyMessageExtResponseBody.version)) {
            return true;
        }
        return false;
    }

    public ModifyMessageExtResponseBody(Map<String, String> map, Long l) {
        this(map, l, ByteString.EMPTY);
    }

    public ModifyMessageExtResponseBody(Map<String, String> map, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ext = Internal.immutableCopyOf("ext", map);
        this.version = l;
    }
}
