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
public final class GetMessageByIdResponseBody extends Message<GetMessageByIdResponseBody, Builder> {
    public static final ProtoAdapter<GetMessageByIdResponseBody> ADAPTER = new ProtoAdapter_GetMessageByIdResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageInfo#ADAPTER", tag = 1)
    public final MessageInfo msg_info;

    public static final class ProtoAdapter_GetMessageByIdResponseBody extends ProtoAdapter<GetMessageByIdResponseBody> {
        public ProtoAdapter_GetMessageByIdResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessageByIdResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessageByIdResponseBody getMessageByIdResponseBody) {
            return MessageInfo.ADAPTER.encodedSizeWithTag(1, getMessageByIdResponseBody.msg_info) + getMessageByIdResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageByIdResponseBody redact(GetMessageByIdResponseBody getMessageByIdResponseBody) {
            Builder builderNewBuilder = getMessageByIdResponseBody.newBuilder();
            MessageInfo messageInfo = builderNewBuilder.msg_info;
            if (messageInfo != null) {
                builderNewBuilder.msg_info = MessageInfo.ADAPTER.redact(messageInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageByIdResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.msg_info(MessageInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessageByIdResponseBody getMessageByIdResponseBody) {
            MessageInfo.ADAPTER.encodeWithTag(protoWriter, 1, getMessageByIdResponseBody.msg_info);
            protoWriter.writeBytes(getMessageByIdResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessageByIdResponseBody, Builder> {
        public MessageInfo msg_info;

        @Override // com.squareup.wire.Message.Builder
        public GetMessageByIdResponseBody build() {
            return new GetMessageByIdResponseBody(this.msg_info, buildUnknownFields());
        }

        public Builder msg_info(MessageInfo messageInfo) {
            this.msg_info = messageInfo;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            MessageInfo messageInfo = this.msg_info;
            if (messageInfo != null) {
                iHashCode = messageInfo.hashCode();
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
        builder.msg_info = this.msg_info;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.msg_info != null) {
            sb.append(", msg_info=");
            sb.append(this.msg_info);
        }
        sb.replace(0, 2, "GetMessageByIdResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetMessageByIdResponseBody(MessageInfo messageInfo) {
        this(messageInfo, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessageByIdResponseBody)) {
            return false;
        }
        GetMessageByIdResponseBody getMessageByIdResponseBody = (GetMessageByIdResponseBody) obj;
        if (unknownFields().equals(getMessageByIdResponseBody.unknownFields()) && Internal.equals(this.msg_info, getMessageByIdResponseBody.msg_info)) {
            return true;
        }
        return false;
    }

    public GetMessageByIdResponseBody(MessageInfo messageInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.msg_info = messageInfo;
    }
}
