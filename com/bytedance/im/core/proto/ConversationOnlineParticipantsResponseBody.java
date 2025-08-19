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
public final class ConversationOnlineParticipantsResponseBody extends Message<ConversationOnlineParticipantsResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long next_cursor;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<Participant> online_participants;
    public static final ProtoAdapter<ConversationOnlineParticipantsResponseBody> ADAPTER = new ProtoAdapter_ConversationOnlineParticipantsResponseBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_ConversationOnlineParticipantsResponseBody extends ProtoAdapter<ConversationOnlineParticipantsResponseBody> {
        public ProtoAdapter_ConversationOnlineParticipantsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationOnlineParticipantsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationOnlineParticipantsResponseBody redact(ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody) {
            Builder builderNewBuilder = conversationOnlineParticipantsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.online_participants, Participant.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationOnlineParticipantsResponseBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(2, conversationOnlineParticipantsResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, conversationOnlineParticipantsResponseBody.has_more) + Participant.ADAPTER.asRepeated().encodedSizeWithTag(4, conversationOnlineParticipantsResponseBody.online_participants) + conversationOnlineParticipantsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationOnlineParticipantsResponseBody decode(ProtoReader protoReader) {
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
                                    builder.online_participants.add(Participant.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationOnlineParticipantsResponseBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationOnlineParticipantsResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, conversationOnlineParticipantsResponseBody.has_more);
            Participant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, conversationOnlineParticipantsResponseBody.online_participants);
            protoWriter.writeBytes(conversationOnlineParticipantsResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.next_cursor.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.online_participants.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.online_participants = Internal.copyOf("online_participants", this.online_participants);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationOnlineParticipantsResponseBody, Builder> {
        public Long conversation_short_id;
        public Boolean has_more;
        public Long next_cursor;
        public List<Participant> online_participants = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ConversationOnlineParticipantsResponseBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.next_cursor != null && this.has_more != null) {
                return new ConversationOnlineParticipantsResponseBody(this.conversation_short_id, this.next_cursor, this.has_more, this.online_participants, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.next_cursor, "next_cursor", this.has_more, "has_more");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder online_participants(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.online_participants = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", next_cursor=");
        sb.append(this.next_cursor);
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (!this.online_participants.isEmpty()) {
            sb.append(", online_participants=");
            sb.append(this.online_participants);
        }
        sb.replace(0, 2, "ConversationOnlineParticipantsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationOnlineParticipantsResponseBody)) {
            return false;
        }
        ConversationOnlineParticipantsResponseBody conversationOnlineParticipantsResponseBody = (ConversationOnlineParticipantsResponseBody) obj;
        if (unknownFields().equals(conversationOnlineParticipantsResponseBody.unknownFields()) && this.conversation_short_id.equals(conversationOnlineParticipantsResponseBody.conversation_short_id) && this.next_cursor.equals(conversationOnlineParticipantsResponseBody.next_cursor) && this.has_more.equals(conversationOnlineParticipantsResponseBody.has_more) && this.online_participants.equals(conversationOnlineParticipantsResponseBody.online_participants)) {
            return true;
        }
        return false;
    }

    public ConversationOnlineParticipantsResponseBody(Long l, Long l2, Boolean bool, List<Participant> list) {
        this(l, l2, bool, list, ByteString.EMPTY);
    }

    public ConversationOnlineParticipantsResponseBody(Long l, Long l2, Boolean bool, List<Participant> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.next_cursor = l2;
        this.has_more = bool;
        this.online_participants = Internal.immutableCopyOf("online_participants", list);
    }
}
