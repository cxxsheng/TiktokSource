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
public final class GetRecentCmdConvResponseBody extends Message<GetRecentCmdConvResponseBody, Builder> {
    public static final ProtoAdapter<GetRecentCmdConvResponseBody> ADAPTER = new ProtoAdapter_GetRecentCmdConvResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_NEXT_CMD_MESSAGE_CONV_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationInfoV2#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationInfoV2> conversation_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long next_cmd_message_conv_version;

    public static final class ProtoAdapter_GetRecentCmdConvResponseBody extends ProtoAdapter<GetRecentCmdConvResponseBody> {
        public ProtoAdapter_GetRecentCmdConvResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentCmdConvResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentCmdConvResponseBody redact(GetRecentCmdConvResponseBody getRecentCmdConvResponseBody) {
            Builder builderNewBuilder = getRecentCmdConvResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversation_info, ConversationInfoV2.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentCmdConvResponseBody getRecentCmdConvResponseBody) {
            return ConversationInfoV2.ADAPTER.asRepeated().encodedSizeWithTag(1, getRecentCmdConvResponseBody.conversation_info) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getRecentCmdConvResponseBody.has_more) + ProtoAdapter.INT64.encodedSizeWithTag(3, getRecentCmdConvResponseBody.next_cmd_message_conv_version) + getRecentCmdConvResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentCmdConvResponseBody decode(ProtoReader protoReader) {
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
                                builder.next_cmd_message_conv_version(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.conversation_info.add(ConversationInfoV2.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentCmdConvResponseBody getRecentCmdConvResponseBody) {
            ConversationInfoV2.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, getRecentCmdConvResponseBody.conversation_info);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getRecentCmdConvResponseBody.has_more);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, getRecentCmdConvResponseBody.next_cmd_message_conv_version);
            protoWriter.writeBytes(getRecentCmdConvResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentCmdConvResponseBody, Builder> {
        public List<ConversationInfoV2> conversation_info = Internal.newMutableList();
        public Boolean has_more;
        public Long next_cmd_message_conv_version;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentCmdConvResponseBody build() {
            return new GetRecentCmdConvResponseBody(this.conversation_info, this.has_more, this.next_cmd_message_conv_version, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cmd_message_conv_version(Long l) {
            this.next_cmd_message_conv_version = l;
            return this;
        }

        public Builder conversation_info(List<ConversationInfoV2> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_info = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_info = Internal.copyOf("conversation_info", this.conversation_info);
        builder.has_more = this.has_more;
        builder.next_cmd_message_conv_version = this.next_cmd_message_conv_version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.conversation_info.hashCode()) * 37;
            Boolean bool = this.has_more;
            int iHashCode3 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.next_cmd_message_conv_version;
            if (l != null) {
                iHashCode3 = l.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversation_info.isEmpty()) {
            sb.append(", conversation_info=");
            sb.append(this.conversation_info);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.next_cmd_message_conv_version != null) {
            sb.append(", next_cmd_message_conv_version=");
            sb.append(this.next_cmd_message_conv_version);
        }
        sb.replace(0, 2, "GetRecentCmdConvResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentCmdConvResponseBody)) {
            return false;
        }
        GetRecentCmdConvResponseBody getRecentCmdConvResponseBody = (GetRecentCmdConvResponseBody) obj;
        if (unknownFields().equals(getRecentCmdConvResponseBody.unknownFields()) && this.conversation_info.equals(getRecentCmdConvResponseBody.conversation_info) && Internal.equals(this.has_more, getRecentCmdConvResponseBody.has_more) && Internal.equals(this.next_cmd_message_conv_version, getRecentCmdConvResponseBody.next_cmd_message_conv_version)) {
            return true;
        }
        return false;
    }

    public GetRecentCmdConvResponseBody(List<ConversationInfoV2> list, Boolean bool, Long l) {
        this(list, bool, l, ByteString.EMPTY);
    }

    public GetRecentCmdConvResponseBody(List<ConversationInfoV2> list, Boolean bool, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_info = Internal.immutableCopyOf("conversation_info", list);
        this.has_more = bool;
        this.next_cmd_message_conv_version = l;
    }
}
