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
public final class CheckTokenResponseBody extends Message<CheckTokenResponseBody, Builder> {
    public static final ProtoAdapter<CheckTokenResponseBody> ADAPTER = new ProtoAdapter_CheckTokenResponseBody();
    public static final Boolean DEFAULT_IS_MATCHED = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 1)
    public final Boolean is_matched;

    public static final class ProtoAdapter_CheckTokenResponseBody extends ProtoAdapter<CheckTokenResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CheckTokenResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckTokenResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CheckTokenResponseBody redact(CheckTokenResponseBody checkTokenResponseBody) {
            Builder builderNewBuilder = checkTokenResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CheckTokenResponseBody checkTokenResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, checkTokenResponseBody.is_matched) + this.ext.encodedSizeWithTag(2, checkTokenResponseBody.ext) + checkTokenResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CheckTokenResponseBody decode(ProtoReader protoReader) {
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
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.is_matched(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CheckTokenResponseBody checkTokenResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, checkTokenResponseBody.is_matched);
            this.ext.encodeWithTag(protoWriter, 2, checkTokenResponseBody.ext);
            protoWriter.writeBytes(checkTokenResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_matched = this.is_matched;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<CheckTokenResponseBody, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Boolean is_matched;

        @Override // com.squareup.wire.Message.Builder
        public CheckTokenResponseBody build() {
            Boolean bool = this.is_matched;
            if (bool != null) {
                return new CheckTokenResponseBody(this.is_matched, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "is_matched");
        }

        public Builder is_matched(Boolean bool) {
            this.is_matched = bool;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.is_matched.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", is_matched=");
        sb.append(this.is_matched);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "CheckTokenResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckTokenResponseBody)) {
            return false;
        }
        CheckTokenResponseBody checkTokenResponseBody = (CheckTokenResponseBody) obj;
        if (unknownFields().equals(checkTokenResponseBody.unknownFields()) && this.is_matched.equals(checkTokenResponseBody.is_matched) && this.ext.equals(checkTokenResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public CheckTokenResponseBody(Boolean bool, Map<String, String> map) {
        this(bool, map, ByteString.EMPTY);
    }

    public CheckTokenResponseBody(Boolean bool, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_matched = bool;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
