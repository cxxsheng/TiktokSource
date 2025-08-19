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
public final class ConversationGetBlockMemberListResponseBody extends Message<ConversationGetBlockMemberListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Participant#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<Participant> block_member_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long next_cursor;
    public static final ProtoAdapter<ConversationGetBlockMemberListResponseBody> ADAPTER = new ProtoAdapter_ConversationGetBlockMemberListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_ConversationGetBlockMemberListResponseBody extends ProtoAdapter<ConversationGetBlockMemberListResponseBody> {
        public ProtoAdapter_ConversationGetBlockMemberListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationGetBlockMemberListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationGetBlockMemberListResponseBody redact(ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody) {
            Builder builderNewBuilder = conversationGetBlockMemberListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.block_member_list, Participant.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, conversationGetBlockMemberListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, conversationGetBlockMemberListResponseBody.has_more) + Participant.ADAPTER.asRepeated().encodedSizeWithTag(3, conversationGetBlockMemberListResponseBody.block_member_list) + conversationGetBlockMemberListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationGetBlockMemberListResponseBody decode(ProtoReader protoReader) {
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
                                builder.block_member_list.add(Participant.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, conversationGetBlockMemberListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, conversationGetBlockMemberListResponseBody.has_more);
            Participant.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, conversationGetBlockMemberListResponseBody.block_member_list);
            protoWriter.writeBytes(conversationGetBlockMemberListResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.block_member_list = Internal.copyOf("block_member_list", this.block_member_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationGetBlockMemberListResponseBody, Builder> {
        public List<Participant> block_member_list = Internal.newMutableList();
        public Boolean has_more;
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public ConversationGetBlockMemberListResponseBody build() {
            Long l = this.next_cursor;
            if (l != null && this.has_more != null) {
                return new ConversationGetBlockMemberListResponseBody(this.next_cursor, this.has_more, this.block_member_list, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "next_cursor", this.has_more, "has_more");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder block_member_list(List<Participant> list) {
            Internal.checkElementsNotNull(list);
            this.block_member_list = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.next_cursor.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.block_member_list.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", next_cursor=");
        sb.append(this.next_cursor);
        sb.append(", has_more=");
        sb.append(this.has_more);
        if (!this.block_member_list.isEmpty()) {
            sb.append(", block_member_list=");
            sb.append(this.block_member_list);
        }
        sb.replace(0, 2, "ConversationGetBlockMemberListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationGetBlockMemberListResponseBody)) {
            return false;
        }
        ConversationGetBlockMemberListResponseBody conversationGetBlockMemberListResponseBody = (ConversationGetBlockMemberListResponseBody) obj;
        if (unknownFields().equals(conversationGetBlockMemberListResponseBody.unknownFields()) && this.next_cursor.equals(conversationGetBlockMemberListResponseBody.next_cursor) && this.has_more.equals(conversationGetBlockMemberListResponseBody.has_more) && this.block_member_list.equals(conversationGetBlockMemberListResponseBody.block_member_list)) {
            return true;
        }
        return false;
    }

    public ConversationGetBlockMemberListResponseBody(Long l, Boolean bool, List<Participant> list) {
        this(l, bool, list, ByteString.EMPTY);
    }

    public ConversationGetBlockMemberListResponseBody(Long l, Boolean bool, List<Participant> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.block_member_list = Internal.immutableCopyOf("block_member_list", list);
    }
}
