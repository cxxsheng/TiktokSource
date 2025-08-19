package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class MarkNewChatResponseBody extends Message<MarkNewChatResponseBody, Builder> {
    public static final ProtoAdapter<MarkNewChatResponseBody> ADAPTER = new ProtoAdapter_MarkNewChatResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_MarkNewChatResponseBody extends ProtoAdapter<MarkNewChatResponseBody> {
        public ProtoAdapter_MarkNewChatResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkNewChatResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkNewChatResponseBody markNewChatResponseBody) {
            return markNewChatResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkNewChatResponseBody redact(MarkNewChatResponseBody markNewChatResponseBody) {
            Builder builderNewBuilder = markNewChatResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkNewChatResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, MarkNewChatResponseBody markNewChatResponseBody) {
            protoWriter.writeBytes(markNewChatResponseBody.unknownFields());
        }
    }

    public MarkNewChatResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<MarkNewChatResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public MarkNewChatResponseBody build() {
            return new MarkNewChatResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "MarkNewChatResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof MarkNewChatResponseBody;
    }

    public MarkNewChatResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
