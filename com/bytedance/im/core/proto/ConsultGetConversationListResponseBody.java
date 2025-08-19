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
public final class ConsultGetConversationListResponseBody extends Message<ConsultGetConversationListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer inbox_type;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationRecentMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ConversationRecentMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long next_version;
    public static final ProtoAdapter<ConsultGetConversationListResponseBody> ADAPTER = new ProtoAdapter_ConsultGetConversationListResponseBody();
    public static final Long DEFAULT_NEXT_VERSION = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Integer DEFAULT_INBOX_TYPE = 0;

    public static final class ProtoAdapter_ConsultGetConversationListResponseBody extends ProtoAdapter<ConsultGetConversationListResponseBody> {
        public ProtoAdapter_ConsultGetConversationListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConsultGetConversationListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConsultGetConversationListResponseBody redact(ConsultGetConversationListResponseBody consultGetConversationListResponseBody) {
            Builder builderNewBuilder = consultGetConversationListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, ConversationRecentMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConsultGetConversationListResponseBody consultGetConversationListResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, consultGetConversationListResponseBody.next_version) + ConversationRecentMessage.ADAPTER.asRepeated().encodedSizeWithTag(2, consultGetConversationListResponseBody.messages) + ProtoAdapter.BOOL.encodedSizeWithTag(3, consultGetConversationListResponseBody.has_more) + ProtoAdapter.INT32.encodedSizeWithTag(4, consultGetConversationListResponseBody.inbox_type) + consultGetConversationListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConsultGetConversationListResponseBody decode(ProtoReader protoReader) {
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
                                    builder.inbox_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.messages.add(ConversationRecentMessage.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.next_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConsultGetConversationListResponseBody consultGetConversationListResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, consultGetConversationListResponseBody.next_version);
            ConversationRecentMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, consultGetConversationListResponseBody.messages);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, consultGetConversationListResponseBody.has_more);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, consultGetConversationListResponseBody.inbox_type);
            protoWriter.writeBytes(consultGetConversationListResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.next_version.hashCode()) * 37) + this.messages.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.inbox_type.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_version = this.next_version;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.has_more = this.has_more;
        builder.inbox_type = this.inbox_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConsultGetConversationListResponseBody, Builder> {
        public Boolean has_more;
        public Integer inbox_type;
        public List<ConversationRecentMessage> messages = Internal.newMutableList();
        public Long next_version;

        @Override // com.squareup.wire.Message.Builder
        public ConsultGetConversationListResponseBody build() {
            Long l = this.next_version;
            if (l != null && this.has_more != null && this.inbox_type != null) {
                return new ConsultGetConversationListResponseBody(this.next_version, this.messages, this.has_more, this.inbox_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_version", this.has_more, "has_more", this.inbox_type, "inbox_type");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder inbox_type(Integer num) {
            this.inbox_type = num;
            return this;
        }

        public Builder next_version(Long l) {
            this.next_version = l;
            return this;
        }

        public Builder messages(List<ConversationRecentMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_version=");
        sb.append(this.next_version);
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", inbox_type=");
        sb.append(this.inbox_type);
        sb.replace(0, 2, "ConsultGetConversationListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConsultGetConversationListResponseBody)) {
            return false;
        }
        ConsultGetConversationListResponseBody consultGetConversationListResponseBody = (ConsultGetConversationListResponseBody) obj;
        if (unknownFields().equals(consultGetConversationListResponseBody.unknownFields()) && this.next_version.equals(consultGetConversationListResponseBody.next_version) && this.messages.equals(consultGetConversationListResponseBody.messages) && this.has_more.equals(consultGetConversationListResponseBody.has_more) && this.inbox_type.equals(consultGetConversationListResponseBody.inbox_type)) {
            return true;
        }
        return false;
    }

    public ConsultGetConversationListResponseBody(Long l, List<ConversationRecentMessage> list, Boolean bool, Integer num) {
        this(l, list, bool, num, ByteString.EMPTY);
    }

    public ConsultGetConversationListResponseBody(Long l, List<ConversationRecentMessage> list, Boolean bool, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_version = l;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.has_more = bool;
        this.inbox_type = num;
    }
}
