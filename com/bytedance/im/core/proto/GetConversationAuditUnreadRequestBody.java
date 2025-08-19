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
public final class GetConversationAuditUnreadRequestBody extends Message<GetConversationAuditUnreadRequestBody, Builder> {
    public static final ProtoAdapter<GetConversationAuditUnreadRequestBody> ADAPTER = new ProtoAdapter_GetConversationAuditUnreadRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final Map<String, String> biz_ext;

    public static final class Builder extends Message.Builder<GetConversationAuditUnreadRequestBody, Builder> {
        public Map<String, String> biz_ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public GetConversationAuditUnreadRequestBody build() {
            return new GetConversationAuditUnreadRequestBody(this.biz_ext, buildUnknownFields());
        }

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
            return this;
        }
    }

    public static final class ProtoAdapter_GetConversationAuditUnreadRequestBody extends ProtoAdapter<GetConversationAuditUnreadRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;

        public ProtoAdapter_GetConversationAuditUnreadRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationAuditUnreadRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditUnreadRequestBody redact(GetConversationAuditUnreadRequestBody getConversationAuditUnreadRequestBody) {
            Builder builderNewBuilder = getConversationAuditUnreadRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationAuditUnreadRequestBody getConversationAuditUnreadRequestBody) {
            return this.biz_ext.encodedSizeWithTag(1, getConversationAuditUnreadRequestBody.biz_ext) + getConversationAuditUnreadRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationAuditUnreadRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationAuditUnreadRequestBody getConversationAuditUnreadRequestBody) {
            this.biz_ext.encodeWithTag(protoWriter, 1, getConversationAuditUnreadRequestBody.biz_ext);
            protoWriter.writeBytes(getConversationAuditUnreadRequestBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.biz_ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        sb.replace(0, 2, "GetConversationAuditUnreadRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationAuditUnreadRequestBody(Map<String, String> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationAuditUnreadRequestBody)) {
            return false;
        }
        GetConversationAuditUnreadRequestBody getConversationAuditUnreadRequestBody = (GetConversationAuditUnreadRequestBody) obj;
        if (unknownFields().equals(getConversationAuditUnreadRequestBody.unknownFields()) && this.biz_ext.equals(getConversationAuditUnreadRequestBody.biz_ext)) {
            return true;
        }
        return false;
    }

    public GetConversationAuditUnreadRequestBody(Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
    }
}
