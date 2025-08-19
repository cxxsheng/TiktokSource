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
public final class GetConversationAuditSwitchResponseBody extends Message<GetConversationAuditSwitchResponseBody, Builder> {
    public static final ProtoAdapter<GetConversationAuditSwitchResponseBody> ADAPTER = new ProtoAdapter_GetConversationAuditSwitchResponseBody();
    public static final Boolean DEFAULT_SWITCH_STATUS = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean switch_status;

    public static final class Builder extends Message.Builder<GetConversationAuditSwitchResponseBody, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Boolean switch_status;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationAuditSwitchResponseBody build() {
            return new GetConversationAuditSwitchResponseBody(this.switch_status, this.ext, buildUnknownFields());
        }

        public Builder switch_status(Boolean bool) {
            this.switch_status = bool;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public static final class ProtoAdapter_GetConversationAuditSwitchResponseBody extends ProtoAdapter<GetConversationAuditSwitchResponseBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetConversationAuditSwitchResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationAuditSwitchResponseBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditSwitchResponseBody redact(GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody) {
            Builder builderNewBuilder = getConversationAuditSwitchResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, getConversationAuditSwitchResponseBody.switch_status) + this.ext.encodedSizeWithTag(2, getConversationAuditSwitchResponseBody.ext) + getConversationAuditSwitchResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditSwitchResponseBody decode(ProtoReader protoReader) {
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
                        builder.switch_status(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, getConversationAuditSwitchResponseBody.switch_status);
            this.ext.encodeWithTag(protoWriter, 2, getConversationAuditSwitchResponseBody.ext);
            protoWriter.writeBytes(getConversationAuditSwitchResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.switch_status = this.switch_status;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Boolean bool = this.switch_status;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.switch_status != null) {
            sb.append(", switch_status=");
            sb.append(this.switch_status);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "GetConversationAuditSwitchResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationAuditSwitchResponseBody)) {
            return false;
        }
        GetConversationAuditSwitchResponseBody getConversationAuditSwitchResponseBody = (GetConversationAuditSwitchResponseBody) obj;
        if (unknownFields().equals(getConversationAuditSwitchResponseBody.unknownFields()) && Internal.equals(this.switch_status, getConversationAuditSwitchResponseBody.switch_status) && this.ext.equals(getConversationAuditSwitchResponseBody.ext)) {
            return true;
        }
        return false;
    }

    public GetConversationAuditSwitchResponseBody(Boolean bool, Map<String, String> map) {
        this(bool, map, ByteString.EMPTY);
    }

    public GetConversationAuditSwitchResponseBody(Boolean bool, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.switch_status = bool;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
