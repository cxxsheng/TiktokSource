package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationOnlineParticipantsRequestBody extends Message<ConversationOnlineParticipantsRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 4)
    public final Integer conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String mark_type;
    public static final ProtoAdapter<ConversationOnlineParticipantsRequestBody> ADAPTER = new ProtoAdapter_ConversationOnlineParticipantsRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final Integer DEFAULT_CONV_TYPE = 0;

    public static final class ProtoAdapter_ConversationOnlineParticipantsRequestBody extends ProtoAdapter<ConversationOnlineParticipantsRequestBody> {
        public ProtoAdapter_ConversationOnlineParticipantsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationOnlineParticipantsRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationOnlineParticipantsRequestBody redact(ConversationOnlineParticipantsRequestBody conversationOnlineParticipantsRequestBody) {
            Builder builderNewBuilder = conversationOnlineParticipantsRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationOnlineParticipantsRequestBody conversationOnlineParticipantsRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationOnlineParticipantsRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(2, conversationOnlineParticipantsRequestBody.cursor) + protoAdapter.encodedSizeWithTag(3, conversationOnlineParticipantsRequestBody.limit) + ProtoAdapter.INT32.encodedSizeWithTag(4, conversationOnlineParticipantsRequestBody.conv_type) + ProtoAdapter.STRING.encodedSizeWithTag(5, conversationOnlineParticipantsRequestBody.mark_type) + conversationOnlineParticipantsRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationOnlineParticipantsRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.mark_type(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.conv_type(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationOnlineParticipantsRequestBody conversationOnlineParticipantsRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationOnlineParticipantsRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationOnlineParticipantsRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationOnlineParticipantsRequestBody.limit);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 4, conversationOnlineParticipantsRequestBody.conv_type);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, conversationOnlineParticipantsRequestBody.mark_type);
            protoWriter.writeBytes(conversationOnlineParticipantsRequestBody.unknownFields());
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.cursor.hashCode()) * 37) + this.limit.hashCode()) * 37) + this.conv_type.hashCode()) * 37;
            String str = this.mark_type;
            if (str != null) {
                iHashCode = str.hashCode();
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
        builder.conversation_short_id = this.conversation_short_id;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.conv_type = this.conv_type;
        builder.mark_type = this.mark_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationOnlineParticipantsRequestBody, Builder> {
        public Integer conv_type;
        public Long conversation_short_id;
        public Long cursor;
        public Long limit;
        public String mark_type;

        @Override // com.squareup.wire.Message.Builder
        public ConversationOnlineParticipantsRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.cursor != null && this.limit != null && this.conv_type != null) {
                return new ConversationOnlineParticipantsRequestBody(this.conversation_short_id, this.cursor, this.limit, this.conv_type, this.mark_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.cursor, "cursor", this.limit, "limit", this.conv_type, "conv_type");
        }

        public Builder conv_type(Integer num) {
            this.conv_type = num;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder mark_type(String str) {
            this.mark_type = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", cursor=");
        sb.append(this.cursor);
        sb.append(", limit=");
        sb.append(this.limit);
        sb.append(", conv_type=");
        sb.append(this.conv_type);
        if (this.mark_type != null) {
            sb.append(", mark_type=");
            sb.append(this.mark_type);
        }
        sb.replace(0, 2, "ConversationOnlineParticipantsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationOnlineParticipantsRequestBody)) {
            return false;
        }
        ConversationOnlineParticipantsRequestBody conversationOnlineParticipantsRequestBody = (ConversationOnlineParticipantsRequestBody) obj;
        if (unknownFields().equals(conversationOnlineParticipantsRequestBody.unknownFields()) && this.conversation_short_id.equals(conversationOnlineParticipantsRequestBody.conversation_short_id) && this.cursor.equals(conversationOnlineParticipantsRequestBody.cursor) && this.limit.equals(conversationOnlineParticipantsRequestBody.limit) && this.conv_type.equals(conversationOnlineParticipantsRequestBody.conv_type) && Internal.equals(this.mark_type, conversationOnlineParticipantsRequestBody.mark_type)) {
            return true;
        }
        return false;
    }

    public ConversationOnlineParticipantsRequestBody(Long l, Long l2, Long l3, Integer num, String str) {
        this(l, l2, l3, num, str, ByteString.EMPTY);
    }

    public ConversationOnlineParticipantsRequestBody(Long l, Long l2, Long l3, Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.cursor = l2;
        this.limit = l3;
        this.conv_type = num;
        this.mark_type = str;
    }
}
