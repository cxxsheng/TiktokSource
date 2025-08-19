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
public final class GetCmdMessageChainV2RespBody extends Message<GetCmdMessageChainV2RespBody, Builder> {
    public static final ProtoAdapter<GetCmdMessageChainV2RespBody> ADAPTER = new ProtoAdapter_GetCmdMessageChainV2RespBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_cmd_message_chain_v2_index;

    public static final class ProtoAdapter_GetCmdMessageChainV2RespBody extends ProtoAdapter<GetCmdMessageChainV2RespBody> {
        public ProtoAdapter_GetCmdMessageChainV2RespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCmdMessageChainV2RespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageChainV2RespBody redact(GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody) {
            Builder builderNewBuilder = getCmdMessageChainV2RespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, getCmdMessageChainV2RespBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getCmdMessageChainV2RespBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index) + getCmdMessageChainV2RespBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageChainV2RespBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.next_cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getCmdMessageChainV2RespBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getCmdMessageChainV2RespBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index);
            protoWriter.writeBytes(getCmdMessageChainV2RespBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.next_cmd_message_chain_v2_index = this.next_cmd_message_chain_v2_index;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetCmdMessageChainV2RespBody, Builder> {
        public Boolean has_more;
        public List<MessageBody> messages = Internal.newMutableList();
        public Long next_cmd_message_chain_v2_index;

        @Override // com.squareup.wire.Message.Builder
        public GetCmdMessageChainV2RespBody build() {
            Boolean bool = this.has_more;
            if (bool != null) {
                return new GetCmdMessageChainV2RespBody(this.messages, this.has_more, this.next_cmd_message_chain_v2_index, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cmd_message_chain_v2_index(Long l) {
            this.next_cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37;
            Long l = this.next_cmd_message_chain_v2_index;
            if (l != null) {
                iHashCode = l.hashCode();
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
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (this.next_cmd_message_chain_v2_index != null) {
            sb.append(", next_cmd_message_chain_v2_index=");
            sb.append(this.next_cmd_message_chain_v2_index);
        }
        sb.replace(0, 2, "GetCmdMessageChainV2RespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCmdMessageChainV2RespBody)) {
            return false;
        }
        GetCmdMessageChainV2RespBody getCmdMessageChainV2RespBody = (GetCmdMessageChainV2RespBody) obj;
        if (unknownFields().equals(getCmdMessageChainV2RespBody.unknownFields()) && this.messages.equals(getCmdMessageChainV2RespBody.messages) && this.has_more.equals(getCmdMessageChainV2RespBody.has_more) && Internal.equals(this.next_cmd_message_chain_v2_index, getCmdMessageChainV2RespBody.next_cmd_message_chain_v2_index)) {
            return true;
        }
        return false;
    }

    public GetCmdMessageChainV2RespBody(List<MessageBody> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public GetCmdMessageChainV2RespBody(List<MessageBody> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.next_cmd_message_chain_v2_index = l;
    }
}
