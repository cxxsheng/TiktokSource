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
public final class GetStrangerConversationListResponseBody extends Message<GetStrangerConversationListResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.StrangerConversation#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<StrangerConversation> conversation_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long next_cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer total_unread;
    public static final ProtoAdapter<GetStrangerConversationListResponseBody> ADAPTER = new ProtoAdapter_GetStrangerConversationListResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Integer DEFAULT_TOTAL_UNREAD = 0;

    public static final class ProtoAdapter_GetStrangerConversationListResponseBody extends ProtoAdapter<GetStrangerConversationListResponseBody> {
        public ProtoAdapter_GetStrangerConversationListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetStrangerConversationListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetStrangerConversationListResponseBody redact(GetStrangerConversationListResponseBody getStrangerConversationListResponseBody) {
            Builder builderNewBuilder = getStrangerConversationListResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversation_list, StrangerConversation.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetStrangerConversationListResponseBody getStrangerConversationListResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getStrangerConversationListResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getStrangerConversationListResponseBody.has_more) + ProtoAdapter.INT32.encodedSizeWithTag(3, getStrangerConversationListResponseBody.total_unread) + StrangerConversation.ADAPTER.asRepeated().encodedSizeWithTag(4, getStrangerConversationListResponseBody.conversation_list) + getStrangerConversationListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetStrangerConversationListResponseBody decode(ProtoReader protoReader) {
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
                                    builder.conversation_list.add(StrangerConversation.ADAPTER.decode(protoReader));
                                }
                            } else {
                                builder.total_unread(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetStrangerConversationListResponseBody getStrangerConversationListResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getStrangerConversationListResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getStrangerConversationListResponseBody.has_more);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getStrangerConversationListResponseBody.total_unread);
            StrangerConversation.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, getStrangerConversationListResponseBody.conversation_list);
            protoWriter.writeBytes(getStrangerConversationListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetStrangerConversationListResponseBody, Builder> {
        public List<StrangerConversation> conversation_list = Internal.newMutableList();
        public Boolean has_more;
        public Long next_cursor;
        public Integer total_unread;

        @Override // com.squareup.wire.Message.Builder
        public GetStrangerConversationListResponseBody build() {
            return new GetStrangerConversationListResponseBody(this.next_cursor, this.has_more, this.total_unread, this.conversation_list, buildUnknownFields());
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder next_cursor(Long l) {
            this.next_cursor = l;
            return this;
        }

        public Builder total_unread(Integer num) {
            this.total_unread = num;
            return this;
        }

        public Builder conversation_list(List<StrangerConversation> list) {
            Internal.checkElementsNotNull(list);
            this.conversation_list = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.next_cursor;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Boolean bool = this.has_more;
            if (bool != null) {
                iHashCode2 = bool.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.total_unread;
            if (num != null) {
                iHashCode4 = num.hashCode();
            }
            int iHashCode5 = ((i3 + iHashCode4) * 37) + this.conversation_list.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.total_unread = this.total_unread;
        builder.conversation_list = Internal.copyOf("conversation_list", this.conversation_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.next_cursor != null) {
            sb.append(", next_cursor=");
            sb.append(this.next_cursor);
        }
        if (this.has_more != null) {
            sb.append(", has_more=");
            sb.append(this.has_more);
        }
        if (this.total_unread != null) {
            sb.append(", total_unread=");
            sb.append(this.total_unread);
        }
        if (!this.conversation_list.isEmpty()) {
            sb.append(", conversation_list=");
            sb.append(this.conversation_list);
        }
        sb.replace(0, 2, "GetStrangerConversationListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetStrangerConversationListResponseBody)) {
            return false;
        }
        GetStrangerConversationListResponseBody getStrangerConversationListResponseBody = (GetStrangerConversationListResponseBody) obj;
        if (unknownFields().equals(getStrangerConversationListResponseBody.unknownFields()) && Internal.equals(this.next_cursor, getStrangerConversationListResponseBody.next_cursor) && Internal.equals(this.has_more, getStrangerConversationListResponseBody.has_more) && Internal.equals(this.total_unread, getStrangerConversationListResponseBody.total_unread) && this.conversation_list.equals(getStrangerConversationListResponseBody.conversation_list)) {
            return true;
        }
        return false;
    }

    public GetStrangerConversationListResponseBody(Long l, Boolean bool, Integer num, List<StrangerConversation> list) {
        this(l, bool, num, list, ByteString.EMPTY);
    }

    public GetStrangerConversationListResponseBody(Long l, Boolean bool, Integer num, List<StrangerConversation> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.next_cursor = l;
        this.has_more = bool;
        this.total_unread = num;
        this.conversation_list = Internal.immutableCopyOf("conversation_list", list);
    }
}
