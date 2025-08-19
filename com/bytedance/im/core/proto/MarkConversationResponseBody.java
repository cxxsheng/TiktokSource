package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MarkConversationResponseBody extends Message<MarkConversationResponseBody, Builder> {
    public static final ProtoAdapter<MarkConversationResponseBody> ADAPTER = new ProtoAdapter_MarkConversationResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_MarkConversationResponseBody extends ProtoAdapter<MarkConversationResponseBody> {
        public ProtoAdapter_MarkConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkConversationResponseBody markConversationResponseBody) {
            return markConversationResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationResponseBody redact(MarkConversationResponseBody markConversationResponseBody) {
            Builder builderNewBuilder = markConversationResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkConversationResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, MarkConversationResponseBody markConversationResponseBody) {
            protoWriter.writeBytes(markConversationResponseBody.unknownFields());
        }
    }

    public MarkConversationResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MarkConversationResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public MarkConversationResponseBody build() {
            return new MarkConversationResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "MarkConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof MarkConversationResponseBody;
    }

    public MarkConversationResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
