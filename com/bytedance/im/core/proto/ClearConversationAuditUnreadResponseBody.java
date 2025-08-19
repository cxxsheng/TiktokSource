package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ClearConversationAuditUnreadResponseBody extends Message<ClearConversationAuditUnreadResponseBody, Builder> {
    public static final ProtoAdapter<ClearConversationAuditUnreadResponseBody> ADAPTER = new ProtoAdapter_ClearConversationAuditUnreadResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_ClearConversationAuditUnreadResponseBody extends ProtoAdapter<ClearConversationAuditUnreadResponseBody> {
        public ProtoAdapter_ClearConversationAuditUnreadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearConversationAuditUnreadResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody) {
            return clearConversationAuditUnreadResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationAuditUnreadResponseBody redact(ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody) {
            Builder builderNewBuilder = clearConversationAuditUnreadResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationAuditUnreadResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClearConversationAuditUnreadResponseBody clearConversationAuditUnreadResponseBody) {
            protoWriter.writeBytes(clearConversationAuditUnreadResponseBody.unknownFields());
        }
    }

    public ClearConversationAuditUnreadResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ClearConversationAuditUnreadResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public ClearConversationAuditUnreadResponseBody build() {
            return new ClearConversationAuditUnreadResponseBody(buildUnknownFields());
        }
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.replace(0, 2, "ClearConversationAuditUnreadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof ClearConversationAuditUnreadResponseBody;
    }

    public ClearConversationAuditUnreadResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
