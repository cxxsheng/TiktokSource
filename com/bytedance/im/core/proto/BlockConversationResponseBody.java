package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BlockConversationResponseBody extends Message<BlockConversationResponseBody, Builder> {
    public static final ProtoAdapter<BlockConversationResponseBody> ADAPTER = new ProtoAdapter_BlockConversationResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_BlockConversationResponseBody extends ProtoAdapter<BlockConversationResponseBody> {
        public ProtoAdapter_BlockConversationResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BlockConversationResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlockConversationResponseBody blockConversationResponseBody) {
            return blockConversationResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlockConversationResponseBody redact(BlockConversationResponseBody blockConversationResponseBody) {
            Builder builderNewBuilder = blockConversationResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlockConversationResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, BlockConversationResponseBody blockConversationResponseBody) {
            protoWriter.writeBytes(blockConversationResponseBody.unknownFields());
        }
    }

    public BlockConversationResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<BlockConversationResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public BlockConversationResponseBody build() {
            return new BlockConversationResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "BlockConversationResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof BlockConversationResponseBody;
    }

    public BlockConversationResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
