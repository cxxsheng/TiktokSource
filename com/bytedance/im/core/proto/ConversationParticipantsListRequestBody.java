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
public final class ConversationParticipantsListRequestBody extends Message<ConversationParticipantsListRequestBody, Builder> {
    public static final ProtoAdapter<ConversationParticipantsListRequestBody> ADAPTER = new ProtoAdapter_ConversationParticipantsListRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 100;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 6)
    public final List<String> biz_roles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer limit;

    public static final class ProtoAdapter_ConversationParticipantsListRequestBody extends ProtoAdapter<ConversationParticipantsListRequestBody> {
        public ProtoAdapter_ConversationParticipantsListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationParticipantsListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationParticipantsListRequestBody redact(ConversationParticipantsListRequestBody conversationParticipantsListRequestBody) {
            Builder builderNewBuilder = conversationParticipantsListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationParticipantsListRequestBody conversationParticipantsListRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationParticipantsListRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationParticipantsListRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, conversationParticipantsListRequestBody.conversation_type) + protoAdapter2.encodedSizeWithTag(4, conversationParticipantsListRequestBody.cursor) + protoAdapter3.encodedSizeWithTag(5, conversationParticipantsListRequestBody.limit) + protoAdapter.asRepeated().encodedSizeWithTag(6, conversationParticipantsListRequestBody.biz_roles) + conversationParticipantsListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationParticipantsListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.biz_roles.add(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        default:
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            break;
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationParticipantsListRequestBody conversationParticipantsListRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationParticipantsListRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationParticipantsListRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 3, conversationParticipantsListRequestBody.conversation_type);
            protoAdapter2.encodeWithTag(protoWriter, 4, conversationParticipantsListRequestBody.cursor);
            protoAdapter3.encodeWithTag(protoWriter, 5, conversationParticipantsListRequestBody.limit);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 6, conversationParticipantsListRequestBody.biz_roles);
            protoWriter.writeBytes(conversationParticipantsListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationParticipantsListRequestBody, Builder> {
        public List<String> biz_roles = Internal.newMutableList();
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long cursor;
        public Integer limit;

        @Override // com.squareup.wire.Message.Builder
        public ConversationParticipantsListRequestBody build() {
            return new ConversationParticipantsListRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.cursor, this.limit, this.biz_roles, buildUnknownFields());
        }

        public Builder conversation_id(String str) {
            this.conversation_id = str;
            return this;
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }

        public Builder biz_roles(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.biz_roles = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.biz_roles = Internal.copyOf("biz_roles", this.biz_roles);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode6 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.cursor;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num2 = this.limit;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            }
            int iHashCode7 = ((i5 + iHashCode6) * 37) + this.biz_roles.hashCode();
            this.hashCode = iHashCode7;
            return iHashCode7;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (!this.biz_roles.isEmpty()) {
            sb.append(", biz_roles=");
            sb.append(this.biz_roles);
        }
        sb.replace(0, 2, "ConversationParticipantsListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationParticipantsListRequestBody)) {
            return false;
        }
        ConversationParticipantsListRequestBody conversationParticipantsListRequestBody = (ConversationParticipantsListRequestBody) obj;
        if (unknownFields().equals(conversationParticipantsListRequestBody.unknownFields()) && Internal.equals(this.conversation_id, conversationParticipantsListRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, conversationParticipantsListRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, conversationParticipantsListRequestBody.conversation_type) && Internal.equals(this.cursor, conversationParticipantsListRequestBody.cursor) && Internal.equals(this.limit, conversationParticipantsListRequestBody.limit) && this.biz_roles.equals(conversationParticipantsListRequestBody.biz_roles)) {
            return true;
        }
        return false;
    }

    public ConversationParticipantsListRequestBody(String str, Long l, Integer num, Long l2, Integer num2, List<String> list) {
        this(str, l, num, l2, num2, list, ByteString.EMPTY);
    }

    public ConversationParticipantsListRequestBody(String str, Long l, Integer num, Long l2, Integer num2, List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.cursor = l2;
        this.limit = num2;
        this.biz_roles = Internal.immutableCopyOf("biz_roles", list);
    }
}
