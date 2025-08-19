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
public final class ConversationMessageSearchResponseBody extends Message<ConversationMessageSearchResponseBody, Builder> {
    public static final ProtoAdapter<ConversationMessageSearchResponseBody> ADAPTER = new ProtoAdapter_ConversationMessageSearchResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<MessageBody> message_result;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String scroll_id;

    public static final class ProtoAdapter_ConversationMessageSearchResponseBody extends ProtoAdapter<ConversationMessageSearchResponseBody> {
        public ProtoAdapter_ConversationMessageSearchResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMessageSearchResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessageSearchResponseBody redact(ConversationMessageSearchResponseBody conversationMessageSearchResponseBody) {
            Builder builderNewBuilder = conversationMessageSearchResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.message_result, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMessageSearchResponseBody conversationMessageSearchResponseBody) {
            return MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(1, conversationMessageSearchResponseBody.message_result) + ProtoAdapter.BOOL.encodedSizeWithTag(2, conversationMessageSearchResponseBody.has_more) + ProtoAdapter.STRING.encodedSizeWithTag(3, conversationMessageSearchResponseBody.scroll_id) + conversationMessageSearchResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessageSearchResponseBody decode(ProtoReader protoReader) {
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
                                builder.scroll_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.message_result.add(MessageBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationMessageSearchResponseBody conversationMessageSearchResponseBody) {
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, conversationMessageSearchResponseBody.message_result);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, conversationMessageSearchResponseBody.has_more);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, conversationMessageSearchResponseBody.scroll_id);
            protoWriter.writeBytes(conversationMessageSearchResponseBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_result = Internal.copyOf("message_result", this.message_result);
        builder.has_more = this.has_more;
        builder.scroll_id = this.scroll_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationMessageSearchResponseBody, Builder> {
        public Boolean has_more;
        public List<MessageBody> message_result = Internal.newMutableList();
        public String scroll_id;

        @Override // com.squareup.wire.Message.Builder
        public ConversationMessageSearchResponseBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.scroll_id != null) {
                return new ConversationMessageSearchResponseBody(this.message_result, this.has_more, this.scroll_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bool, "has_more", this.scroll_id, "scroll_id");
        }

        public Builder has_more(Boolean bool) {
            this.has_more = bool;
            return this;
        }

        public Builder scroll_id(String str) {
            this.scroll_id = str;
            return this;
        }

        public Builder message_result(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.message_result = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.message_result.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.scroll_id.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.message_result.isEmpty()) {
            sb.append(", message_result=");
            sb.append(this.message_result);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", scroll_id=");
        sb.append(this.scroll_id);
        sb.replace(0, 2, "ConversationMessageSearchResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMessageSearchResponseBody)) {
            return false;
        }
        ConversationMessageSearchResponseBody conversationMessageSearchResponseBody = (ConversationMessageSearchResponseBody) obj;
        if (unknownFields().equals(conversationMessageSearchResponseBody.unknownFields()) && this.message_result.equals(conversationMessageSearchResponseBody.message_result) && this.has_more.equals(conversationMessageSearchResponseBody.has_more) && this.scroll_id.equals(conversationMessageSearchResponseBody.scroll_id)) {
            return true;
        }
        return false;
    }

    public ConversationMessageSearchResponseBody(List<MessageBody> list, Boolean bool, String str) {
        this(list, bool, str, ByteString.EMPTY);
    }

    public ConversationMessageSearchResponseBody(List<MessageBody> list, Boolean bool, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_result = Internal.immutableCopyOf("message_result", list);
        this.has_more = bool;
        this.scroll_id = str;
    }
}
