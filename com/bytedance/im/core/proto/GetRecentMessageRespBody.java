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
public final class GetRecentMessageRespBody extends Message<GetRecentMessageRespBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationRecentMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ConversationRecentMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long next_conversation_version;

    @WireField(adapter = "com.bytedance.im.core.proto.GetRecentMsgVersionRange#ADAPTER", tag = 4)
    public final GetRecentMsgVersionRange range;
    public static final ProtoAdapter<GetRecentMessageRespBody> ADAPTER = new ProtoAdapter_GetRecentMessageRespBody();
    public static final Long DEFAULT_NEXT_CONVERSATION_VERSION = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_GetRecentMessageRespBody extends ProtoAdapter<GetRecentMessageRespBody> {
        public ProtoAdapter_GetRecentMessageRespBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentMessageRespBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentMessageRespBody getRecentMessageRespBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getRecentMessageRespBody.next_conversation_version) + ConversationRecentMessage.ADAPTER.asRepeated().encodedSizeWithTag(2, getRecentMessageRespBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getRecentMessageRespBody.has_more) + GetRecentMsgVersionRange.ADAPTER.encodedSizeWithTag(4, getRecentMessageRespBody.range) + getRecentMessageRespBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentMessageRespBody redact(GetRecentMessageRespBody getRecentMessageRespBody) {
            Builder builderNewBuilder = getRecentMessageRespBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, ConversationRecentMessage.ADAPTER);
            GetRecentMsgVersionRange getRecentMsgVersionRange = builderNewBuilder.range;
            if (getRecentMsgVersionRange != null) {
                builderNewBuilder.range = GetRecentMsgVersionRange.ADAPTER.redact(getRecentMsgVersionRange);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentMessageRespBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.range(GetRecentMsgVersionRange.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.messages.add(ConversationRecentMessage.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.next_conversation_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentMessageRespBody getRecentMessageRespBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getRecentMessageRespBody.next_conversation_version);
            ConversationRecentMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, getRecentMessageRespBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getRecentMessageRespBody.has_more);
            GetRecentMsgVersionRange.ADAPTER.encodeWithTag(protoWriter, 4, getRecentMessageRespBody.range);
            protoWriter.writeBytes(getRecentMessageRespBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentMessageRespBody, Builder> {
        public Boolean has_more;
        public List<ConversationRecentMessage> messages = Internal.newMutableList();
        public Long next_conversation_version;
        public GetRecentMsgVersionRange range;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentMessageRespBody build() {
            Long l = this.next_conversation_version;
            if (l != null && this.has_more != null) {
                return new GetRecentMessageRespBody(this.next_conversation_version, this.messages, this.has_more, this.range, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_conversation_version", this.has_more, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_conversation_version(Long l) {
            this.next_conversation_version = l;
            return this;
        }

        public Builder range(GetRecentMsgVersionRange getRecentMsgVersionRange) {
            this.range = getRecentMsgVersionRange;
            return this;
        }

        public Builder messages(List<ConversationRecentMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((unknownFields().hashCode() * 37) + this.next_conversation_version.hashCode()) * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37;
            GetRecentMsgVersionRange getRecentMsgVersionRange = this.range;
            if (getRecentMsgVersionRange != null) {
                iHashCode = getRecentMsgVersionRange.hashCode();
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
        builder.next_conversation_version = this.next_conversation_version;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.range = this.range;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_conversation_version=");
        sb.append(this.next_conversation_version);
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (this.range != null) {
            sb.append(", range=");
            sb.append(this.range);
        }
        sb.replace(0, 2, "GetRecentMessageRespBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentMessageRespBody)) {
            return false;
        }
        GetRecentMessageRespBody getRecentMessageRespBody = (GetRecentMessageRespBody) obj;
        if (unknownFields().equals(getRecentMessageRespBody.unknownFields()) && this.next_conversation_version.equals(getRecentMessageRespBody.next_conversation_version) && this.messages.equals(getRecentMessageRespBody.messages) && this.has_more.equals(getRecentMessageRespBody.has_more) && Internal.equals(this.range, getRecentMessageRespBody.range)) {
            return true;
        }
        return false;
    }

    public GetRecentMessageRespBody(Long l, List<ConversationRecentMessage> list, Boolean bool, GetRecentMsgVersionRange getRecentMsgVersionRange) {
        this(l, list, bool, getRecentMsgVersionRange, ByteString.EMPTY);
    }

    public GetRecentMessageRespBody(Long l, List<ConversationRecentMessage> list, Boolean bool, GetRecentMsgVersionRange getRecentMsgVersionRange, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_conversation_version = l;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.range = getRecentMsgVersionRange;
    }
}
