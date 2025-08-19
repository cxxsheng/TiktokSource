package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MarkConversationMessageReadResponseBody extends Message<MarkConversationMessageReadResponseBody, Builder> {
    public static final ProtoAdapter<MarkConversationMessageReadResponseBody> ADAPTER = new ProtoAdapter_MarkConversationMessageReadResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_MarkConversationMessageReadResponseBody extends ProtoAdapter<MarkConversationMessageReadResponseBody> {
        public ProtoAdapter_MarkConversationMessageReadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkConversationMessageReadResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody) {
            return markConversationMessageReadResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationMessageReadResponseBody redact(MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody) {
            Builder builderNewBuilder = markConversationMessageReadResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationMessageReadResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, MarkConversationMessageReadResponseBody markConversationMessageReadResponseBody) {
            protoWriter.writeBytes(markConversationMessageReadResponseBody.unknownFields());
        }
    }

    public MarkConversationMessageReadResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MarkConversationMessageReadResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public MarkConversationMessageReadResponseBody build() {
            return new MarkConversationMessageReadResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "MarkConversationMessageReadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof MarkConversationMessageReadResponseBody;
    }

    public MarkConversationMessageReadResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
