package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationsCheckInfoRequestBody extends Message<GetConversationsCheckInfoRequestBody, Builder> {
    public static final ProtoAdapter<GetConversationsCheckInfoRequestBody> ADAPTER = new ProtoAdapter_GetConversationsCheckInfoRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer conversation_type;

    public static final class ProtoAdapter_GetConversationsCheckInfoRequestBody extends ProtoAdapter<GetConversationsCheckInfoRequestBody> {
        public ProtoAdapter_GetConversationsCheckInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationsCheckInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoRequestBody redact(GetConversationsCheckInfoRequestBody getConversationsCheckInfoRequestBody) {
            Builder builderNewBuilder = getConversationsCheckInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationsCheckInfoRequestBody getConversationsCheckInfoRequestBody) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, getConversationsCheckInfoRequestBody.conversation_type) + getConversationsCheckInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationsCheckInfoRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationsCheckInfoRequestBody getConversationsCheckInfoRequestBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, getConversationsCheckInfoRequestBody.conversation_type);
            protoWriter.writeBytes(getConversationsCheckInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationsCheckInfoRequestBody, Builder> {
        public Integer conversation_type;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationsCheckInfoRequestBody build() {
            return new GetConversationsCheckInfoRequestBody(this.conversation_type, buildUnknownFields());
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_type = this.conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.replace(0, 2, "GetConversationsCheckInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetConversationsCheckInfoRequestBody(Integer num) {
        this(num, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationsCheckInfoRequestBody)) {
            return false;
        }
        GetConversationsCheckInfoRequestBody getConversationsCheckInfoRequestBody = (GetConversationsCheckInfoRequestBody) obj;
        if (unknownFields().equals(getConversationsCheckInfoRequestBody.unknownFields()) && Internal.equals(this.conversation_type, getConversationsCheckInfoRequestBody.conversation_type)) {
            return true;
        }
        return false;
    }

    public GetConversationsCheckInfoRequestBody(Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_type = num;
    }
}
