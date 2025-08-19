package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ClientBatchACKResponseBody extends Message<ClientBatchACKResponseBody, Builder> {
    public static final ProtoAdapter<ClientBatchACKResponseBody> ADAPTER = new ProtoAdapter_ClientBatchACKResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_ClientBatchACKResponseBody extends ProtoAdapter<ClientBatchACKResponseBody> {
        public ProtoAdapter_ClientBatchACKResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClientBatchACKResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClientBatchACKResponseBody clientBatchACKResponseBody) {
            return clientBatchACKResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClientBatchACKResponseBody redact(ClientBatchACKResponseBody clientBatchACKResponseBody) {
            Builder builderNewBuilder = clientBatchACKResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClientBatchACKResponseBody decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, ClientBatchACKResponseBody clientBatchACKResponseBody) {
            protoWriter.writeBytes(clientBatchACKResponseBody.unknownFields());
        }
    }

    public ClientBatchACKResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ClientBatchACKResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public ClientBatchACKResponseBody build() {
            return new ClientBatchACKResponseBody(buildUnknownFields());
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
        sb.replace(0, 2, "ClientBatchACKResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof ClientBatchACKResponseBody;
    }

    public ClientBatchACKResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
