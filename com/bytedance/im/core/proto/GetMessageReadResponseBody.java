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
public final class GetMessageReadResponseBody extends Message<GetMessageReadResponseBody, Builder> {
    public static final ProtoAdapter<GetMessageReadResponseBody> ADAPTER = new ProtoAdapter_GetMessageReadResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageRead#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageRead> message_read;

    public static final class ProtoAdapter_GetMessageReadResponseBody extends ProtoAdapter<GetMessageReadResponseBody> {
        public ProtoAdapter_GetMessageReadResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessageReadResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessageReadResponseBody getMessageReadResponseBody) {
            return MessageRead.ADAPTER.asRepeated().encodedSizeWithTag(1, getMessageReadResponseBody.message_read) + getMessageReadResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageReadResponseBody redact(GetMessageReadResponseBody getMessageReadResponseBody) {
            Builder builderNewBuilder = getMessageReadResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.message_read, MessageRead.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageReadResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.message_read.add(MessageRead.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessageReadResponseBody getMessageReadResponseBody) {
            MessageRead.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getMessageReadResponseBody.message_read);
            protoWriter.writeBytes(getMessageReadResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessageReadResponseBody, Builder> {
        public List<MessageRead> message_read = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMessageReadResponseBody build() {
            return new GetMessageReadResponseBody(this.message_read, buildUnknownFields());
        }

        public Builder message_read(List<MessageRead> list) {
            Internal.checkElementsNotNull(list);
            this.message_read = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.message_read.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_read = Internal.copyOf("message_read", this.message_read);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.message_read.isEmpty()) {
            sb.append(", message_read=");
            sb.append(this.message_read);
        }
        sb.replace(0, 2, "GetMessageReadResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetMessageReadResponseBody(List<MessageRead> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessageReadResponseBody)) {
            return false;
        }
        GetMessageReadResponseBody getMessageReadResponseBody = (GetMessageReadResponseBody) obj;
        if (unknownFields().equals(getMessageReadResponseBody.unknownFields()) && this.message_read.equals(getMessageReadResponseBody.message_read)) {
            return true;
        }
        return false;
    }

    public GetMessageReadResponseBody(List<MessageRead> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_read = Internal.immutableCopyOf("message_read", list);
    }
}
