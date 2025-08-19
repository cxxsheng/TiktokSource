package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ClearConversationMessageResponseBody extends Message<ClearConversationMessageResponseBody, Builder> {
    public static final ProtoAdapter<ClearConversationMessageResponseBody> ADAPTER = new ProtoAdapter_ClearConversationMessageResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_ClearConversationMessageResponseBody extends ProtoAdapter<ClearConversationMessageResponseBody> {
        public ProtoAdapter_ClearConversationMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClearConversationMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClearConversationMessageResponseBody clearConversationMessageResponseBody) {
            return clearConversationMessageResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationMessageResponseBody redact(ClearConversationMessageResponseBody clearConversationMessageResponseBody) {
            Builder builderNewBuilder = clearConversationMessageResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClearConversationMessageResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, ClearConversationMessageResponseBody clearConversationMessageResponseBody) {
            protoWriter.writeBytes(clearConversationMessageResponseBody.unknownFields());
        }
    }

    public ClearConversationMessageResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ClearConversationMessageResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public ClearConversationMessageResponseBody build() {
            return new ClearConversationMessageResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "ClearConversationMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof ClearConversationMessageResponseBody;
    }

    public ClearConversationMessageResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
