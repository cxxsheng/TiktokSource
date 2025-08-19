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
public final class ConversationCoreSearchResponseBody extends Message<ConversationCoreSearchResponseBody, Builder> {
    public static final ProtoAdapter<ConversationCoreSearchResponseBody> ADAPTER = new ProtoAdapter_ConversationCoreSearchResponseBody();
    public static final Boolean DEFAULT_HAS_MORE = Boolean.FALSE;
    public static final Long DEFAULT_TOTAL_COUNT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<ConversationCoreInfo> conversations;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public final Boolean has_more;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 3)
    public final String scroll_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long total_count;

    public static final class ProtoAdapter_ConversationCoreSearchResponseBody extends ProtoAdapter<ConversationCoreSearchResponseBody> {
        public ProtoAdapter_ConversationCoreSearchResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationCoreSearchResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreSearchResponseBody redact(ConversationCoreSearchResponseBody conversationCoreSearchResponseBody) {
            Builder builderNewBuilder = conversationCoreSearchResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.conversations, ConversationCoreInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationCoreSearchResponseBody conversationCoreSearchResponseBody) {
            return ConversationCoreInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, conversationCoreSearchResponseBody.conversations) + ProtoAdapter.BOOL.encodedSizeWithTag(2, conversationCoreSearchResponseBody.has_more) + ProtoAdapter.STRING.encodedSizeWithTag(3, conversationCoreSearchResponseBody.scroll_id) + ProtoAdapter.INT64.encodedSizeWithTag(4, conversationCoreSearchResponseBody.total_count) + conversationCoreSearchResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreSearchResponseBody decode(ProtoReader protoReader) {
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
                                    builder.total_count(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.scroll_id(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.has_more(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.conversations.add(ConversationCoreInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationCoreSearchResponseBody conversationCoreSearchResponseBody) {
            ConversationCoreInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, conversationCoreSearchResponseBody.conversations);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, conversationCoreSearchResponseBody.has_more);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, conversationCoreSearchResponseBody.scroll_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 4, conversationCoreSearchResponseBody.total_count);
            protoWriter.writeBytes(conversationCoreSearchResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationCoreSearchResponseBody, Builder> {
        public List<ConversationCoreInfo> conversations = Internal.newMutableList();
        public Boolean has_more;
        public String scroll_id;
        public Long total_count;

        @Override // com.squareup.wire.Message.Builder
        public ConversationCoreSearchResponseBody build() {
            Boolean bool = this.has_more;
            if (bool != null && this.scroll_id != null) {
                return new ConversationCoreSearchResponseBody(this.conversations, this.has_more, this.scroll_id, this.total_count, buildUnknownFields());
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

        public Builder total_count(Long l) {
            this.total_count = l;
            return this;
        }

        public Builder conversations(List<ConversationCoreInfo> list) {
            Internal.checkElementsNotNull(list);
            this.conversations = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((unknownFields().hashCode() * 37) + this.conversations.hashCode()) * 37) + this.has_more.hashCode()) * 37) + this.scroll_id.hashCode()) * 37;
            Long l = this.total_count;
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
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversations = Internal.copyOf("conversations", this.conversations);
        builder.has_more = this.has_more;
        builder.scroll_id = this.scroll_id;
        builder.total_count = this.total_count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.conversations.isEmpty()) {
            sb.append(", conversations=");
            sb.append(this.conversations);
        }
        sb.append(", has_more=");
        sb.append(this.has_more);
        sb.append(", scroll_id=");
        sb.append(this.scroll_id);
        if (this.total_count != null) {
            sb.append(", total_count=");
            sb.append(this.total_count);
        }
        sb.replace(0, 2, "ConversationCoreSearchResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationCoreSearchResponseBody)) {
            return false;
        }
        ConversationCoreSearchResponseBody conversationCoreSearchResponseBody = (ConversationCoreSearchResponseBody) obj;
        if (unknownFields().equals(conversationCoreSearchResponseBody.unknownFields()) && this.conversations.equals(conversationCoreSearchResponseBody.conversations) && this.has_more.equals(conversationCoreSearchResponseBody.has_more) && this.scroll_id.equals(conversationCoreSearchResponseBody.scroll_id) && Internal.equals(this.total_count, conversationCoreSearchResponseBody.total_count)) {
            return true;
        }
        return false;
    }

    public ConversationCoreSearchResponseBody(List<ConversationCoreInfo> list, Boolean bool, String str, Long l) {
        this(list, bool, str, l, ByteString.EMPTY);
    }

    public ConversationCoreSearchResponseBody(List<ConversationCoreInfo> list, Boolean bool, String str, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversations = Internal.immutableCopyOf("conversations", list);
        this.has_more = bool;
        this.scroll_id = str;
        this.total_count = l;
    }
}
