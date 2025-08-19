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
public final class ListCommandMessageResponseBody extends Message<ListCommandMessageResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 3)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.FriendCommandMessage#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<FriendCommandMessage> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long next_cursor;
    public static final ProtoAdapter<ListCommandMessageResponseBody> ADAPTER = new ProtoAdapter_ListCommandMessageResponseBody();
    public static final Long DEFAULT_NEXT_CURSOR = 0L;
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;

    public static final class ProtoAdapter_ListCommandMessageResponseBody extends ProtoAdapter<ListCommandMessageResponseBody> {
        public ProtoAdapter_ListCommandMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ListCommandMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ListCommandMessageResponseBody redact(ListCommandMessageResponseBody listCommandMessageResponseBody) {
            Builder builderNewBuilder = listCommandMessageResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, FriendCommandMessage.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ListCommandMessageResponseBody listCommandMessageResponseBody) {
            return FriendCommandMessage.ADAPTER.asRepeated().encodedSizeWithTag(1, listCommandMessageResponseBody.messages) + ProtoAdapter.INT64.encodedSizeWithTag(2, listCommandMessageResponseBody.next_cursor) + ProtoAdapter.BOOL.encodedSizeWithTag(3, listCommandMessageResponseBody.has_more) + listCommandMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ListCommandMessageResponseBody decode(ProtoReader protoReader) {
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
                                builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.next_cursor(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.messages.add(FriendCommandMessage.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ListCommandMessageResponseBody listCommandMessageResponseBody) {
            FriendCommandMessage.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, listCommandMessageResponseBody.messages);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, listCommandMessageResponseBody.next_cursor);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, listCommandMessageResponseBody.has_more);
            protoWriter.writeBytes(listCommandMessageResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.next_cursor = this.next_cursor;
        builder.has_more = this.has_more;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ListCommandMessageResponseBody, Builder> {
        public Boolean has_more;
        public List<FriendCommandMessage> messages = Internal.newMutableList();
        public Long next_cursor;

        @Override // com.squareup.wire.Message.Builder
        public ListCommandMessageResponseBody build() {
            Long l = this.next_cursor;
            if (l != null && this.has_more != null) {
                return new ListCommandMessageResponseBody(this.messages, this.next_cursor, this.has_more, buildUnknownFields());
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

        public Builder messages(List<FriendCommandMessage> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.messages.hashCode()) * 37) + this.next_cursor.hashCode()) * 37) + this.has_more.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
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
        sb.append(", next_cursor=");
        sb.append(this.next_cursor);
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.replace(0, 2, "ListCommandMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ListCommandMessageResponseBody)) {
            return false;
        }
        ListCommandMessageResponseBody listCommandMessageResponseBody = (ListCommandMessageResponseBody) obj;
        if (unknownFields().equals(listCommandMessageResponseBody.unknownFields()) && this.messages.equals(listCommandMessageResponseBody.messages) && this.next_cursor.equals(listCommandMessageResponseBody.next_cursor) && this.has_more.equals(listCommandMessageResponseBody.has_more)) {
            return true;
        }
        return false;
    }

    public ListCommandMessageResponseBody(List<FriendCommandMessage> list, Long l, Boolean bool) {
        this(list, l, bool, ByteString.EMPTY);
    }

    public ListCommandMessageResponseBody(List<FriendCommandMessage> list, Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.messages = Internal.immutableCopyOf("messages", list);
        this.next_cursor = l;
        this.has_more = bool;
    }
}
