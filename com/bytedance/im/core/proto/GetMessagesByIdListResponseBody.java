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
public final class GetMessagesByIdListResponseBody extends Message<GetMessagesByIdListResponseBody, Builder> {
    public static final ProtoAdapter<GetMessagesByIdListResponseBody> ADAPTER = new ProtoAdapter_GetMessagesByIdListResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageInfo> msg_info_list;

    public static final class ProtoAdapter_GetMessagesByIdListResponseBody extends ProtoAdapter<GetMessagesByIdListResponseBody> {
        public ProtoAdapter_GetMessagesByIdListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessagesByIdListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessagesByIdListResponseBody getMessagesByIdListResponseBody) {
            return MessageInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, getMessagesByIdListResponseBody.msg_info_list) + getMessagesByIdListResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByIdListResponseBody redact(GetMessagesByIdListResponseBody getMessagesByIdListResponseBody) {
            Builder builderNewBuilder = getMessagesByIdListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.msg_info_list, MessageInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesByIdListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.msg_info_list.add(MessageInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessagesByIdListResponseBody getMessagesByIdListResponseBody) {
            MessageInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getMessagesByIdListResponseBody.msg_info_list);
            protoWriter.writeBytes(getMessagesByIdListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessagesByIdListResponseBody, Builder> {
        public List<MessageInfo> msg_info_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetMessagesByIdListResponseBody build() {
            return new GetMessagesByIdListResponseBody(this.msg_info_list, buildUnknownFields());
        }

        public Builder msg_info_list(List<MessageInfo> list) {
            Internal.checkElementsNotNull(list);
            this.msg_info_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.msg_info_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.msg_info_list = Internal.copyOf("msg_info_list", this.msg_info_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.msg_info_list.isEmpty()) {
            sb.append(", msg_info_list=");
            sb.append(this.msg_info_list);
        }
        sb.replace(0, 2, "GetMessagesByIdListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetMessagesByIdListResponseBody(List<MessageInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessagesByIdListResponseBody)) {
            return false;
        }
        GetMessagesByIdListResponseBody getMessagesByIdListResponseBody = (GetMessagesByIdListResponseBody) obj;
        if (unknownFields().equals(getMessagesByIdListResponseBody.unknownFields()) && this.msg_info_list.equals(getMessagesByIdListResponseBody.msg_info_list)) {
            return true;
        }
        return false;
    }

    public GetMessagesByIdListResponseBody(List<MessageInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.msg_info_list = Internal.immutableCopyOf("msg_info_list", list);
    }
}
