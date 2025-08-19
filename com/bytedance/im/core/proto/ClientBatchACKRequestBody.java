package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ClientBatchACKRequestBody extends Message<ClientBatchACKRequestBody, Builder> {
    public static final ProtoAdapter<ClientBatchACKRequestBody> ADAPTER = new ProtoAdapter_ClientBatchACKRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ClientACKRequestBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ClientACKRequestBody> ack_list;

    public static final class ProtoAdapter_ClientBatchACKRequestBody extends ProtoAdapter<ClientBatchACKRequestBody> {
        public ProtoAdapter_ClientBatchACKRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ClientBatchACKRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClientBatchACKRequestBody clientBatchACKRequestBody) {
            return ClientACKRequestBody.ADAPTER.asRepeated().encodedSizeWithTag(1, clientBatchACKRequestBody.ack_list) + clientBatchACKRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ClientBatchACKRequestBody redact(ClientBatchACKRequestBody clientBatchACKRequestBody) {
            Builder builderNewBuilder = clientBatchACKRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.ack_list, ClientACKRequestBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClientBatchACKRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.ack_list.add(ClientACKRequestBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClientBatchACKRequestBody clientBatchACKRequestBody) {
            ClientACKRequestBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, clientBatchACKRequestBody.ack_list);
            protoWriter.writeBytes(clientBatchACKRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ClientBatchACKRequestBody, Builder> {
        public List<ClientACKRequestBody> ack_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ClientBatchACKRequestBody build() {
            return new ClientBatchACKRequestBody(this.ack_list, buildUnknownFields());
        }

        public Builder ack_list(List<ClientACKRequestBody> list) {
            Internal.checkElementsNotNull(list);
            this.ack_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.ack_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.ack_list = Internal.copyOf("ack_list", this.ack_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.ack_list.isEmpty()) {
            sb.append(", ack_list=");
            sb.append(this.ack_list);
        }
        sb.replace(0, 2, "ClientBatchACKRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ClientBatchACKRequestBody(List<ClientACKRequestBody> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ClientBatchACKRequestBody)) {
            return false;
        }
        ClientBatchACKRequestBody clientBatchACKRequestBody = (ClientBatchACKRequestBody) obj;
        if (unknownFields().equals(clientBatchACKRequestBody.unknownFields()) && this.ack_list.equals(clientBatchACKRequestBody.ack_list)) {
            return true;
        }
        return false;
    }

    public ClientBatchACKRequestBody(List<ClientACKRequestBody> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ack_list = Internal.immutableCopyOf("ack_list", list);
    }
}
