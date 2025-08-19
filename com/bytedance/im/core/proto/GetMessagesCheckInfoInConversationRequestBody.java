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
public final class GetMessagesCheckInfoInConversationRequestBody extends Message<GetMessagesCheckInfoInConversationRequestBody, Builder> {
    public static final ProtoAdapter<GetMessagesCheckInfoInConversationRequestBody> ADAPTER = new ProtoAdapter_GetMessagesCheckInfoInConversationRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CURSOR_REVERSE_BEGIN = 0L;
    public static final Long DEFAULT_CURSOR_REVERSE_END = 0L;
    public static final Integer DEFAULT_EXPECT_MSG_TOTAL_COUNT = 0;
    public static final Long DEFAULT_MAX_INDEX_V2 = 0L;
    public static final Long DEFAULT_MIN_INDEX_V2 = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long cursor_reverse_begin;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long cursor_reverse_end;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer expect_msg_total_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 18)
    public final Long max_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 19)
    public final Long min_index_v2;

    public static final class ProtoAdapter_GetMessagesCheckInfoInConversationRequestBody extends ProtoAdapter<GetMessagesCheckInfoInConversationRequestBody> {
        public ProtoAdapter_GetMessagesCheckInfoInConversationRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessagesCheckInfoInConversationRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesCheckInfoInConversationRequestBody redact(GetMessagesCheckInfoInConversationRequestBody getMessagesCheckInfoInConversationRequestBody) {
            Builder builderNewBuilder = getMessagesCheckInfoInConversationRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessagesCheckInfoInConversationRequestBody getMessagesCheckInfoInConversationRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(2, getMessagesCheckInfoInConversationRequestBody.conversation_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(5, getMessagesCheckInfoInConversationRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(6, getMessagesCheckInfoInConversationRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(3, getMessagesCheckInfoInConversationRequestBody.cursor_reverse_begin) + protoAdapter.encodedSizeWithTag(7, getMessagesCheckInfoInConversationRequestBody.cursor_reverse_end) + protoAdapter2.encodedSizeWithTag(4, getMessagesCheckInfoInConversationRequestBody.expect_msg_total_count) + protoAdapter.encodedSizeWithTag(18, getMessagesCheckInfoInConversationRequestBody.max_index_v2) + protoAdapter.encodedSizeWithTag(19, getMessagesCheckInfoInConversationRequestBody.min_index_v2) + getMessagesCheckInfoInConversationRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessagesCheckInfoInConversationRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 18) {
                        if (iNextTag != 19) {
                            switch (iNextTag) {
                                case 2:
                                    builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 3:
                                    builder.cursor_reverse_begin(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                case 4:
                                    builder.expect_msg_total_count(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 5:
                                    builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                                    break;
                                case 6:
                                    builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                                    break;
                                case 7:
                                    builder.cursor_reverse_end(ProtoAdapter.INT64.decode(protoReader));
                                    break;
                                default:
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    break;
                            }
                        } else {
                            builder.min_index_v2(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.max_index_v2(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetMessagesCheckInfoInConversationRequestBody getMessagesCheckInfoInConversationRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getMessagesCheckInfoInConversationRequestBody.conversation_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 5, getMessagesCheckInfoInConversationRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 6, getMessagesCheckInfoInConversationRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 3, getMessagesCheckInfoInConversationRequestBody.cursor_reverse_begin);
            protoAdapter.encodeWithTag(protoWriter, 7, getMessagesCheckInfoInConversationRequestBody.cursor_reverse_end);
            protoAdapter2.encodeWithTag(protoWriter, 4, getMessagesCheckInfoInConversationRequestBody.expect_msg_total_count);
            protoAdapter.encodeWithTag(protoWriter, 18, getMessagesCheckInfoInConversationRequestBody.max_index_v2);
            protoAdapter.encodeWithTag(protoWriter, 19, getMessagesCheckInfoInConversationRequestBody.min_index_v2);
            protoWriter.writeBytes(getMessagesCheckInfoInConversationRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessagesCheckInfoInConversationRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long cursor_reverse_begin;
        public Long cursor_reverse_end;
        public Integer expect_msg_total_count;
        public Long max_index_v2;
        public Long min_index_v2;

        @Override // com.squareup.wire.Message.Builder
        public GetMessagesCheckInfoInConversationRequestBody build() {
            return new GetMessagesCheckInfoInConversationRequestBody(this.conversation_short_id, this.conversation_id, this.conversation_type, this.cursor_reverse_begin, this.cursor_reverse_end, this.expect_msg_total_count, this.max_index_v2, this.min_index_v2, buildUnknownFields());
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

        public Builder cursor_reverse_begin(Long l) {
            this.cursor_reverse_begin = l;
            return this;
        }

        public Builder cursor_reverse_end(Long l) {
            this.cursor_reverse_end = l;
            return this;
        }

        public Builder expect_msg_total_count(Integer num) {
            this.expect_msg_total_count = num;
            return this;
        }

        public Builder max_index_v2(Long l) {
            this.max_index_v2 = l;
            return this;
        }

        public Builder min_index_v2(Long l) {
            this.min_index_v2 = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.cursor_reverse_begin = this.cursor_reverse_begin;
        builder.cursor_reverse_end = this.cursor_reverse_end;
        builder.expect_msg_total_count = this.expect_msg_total_count;
        builder.max_index_v2 = this.max_index_v2;
        builder.min_index_v2 = this.min_index_v2;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int iHashCode6;
        int iHashCode7;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode8 = unknownFields().hashCode() * 37;
            Long l = this.conversation_short_id;
            int iHashCode9 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode8 + iHashCode) * 37;
            String str = this.conversation_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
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
            Long l2 = this.cursor_reverse_begin;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.cursor_reverse_end;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num2 = this.expect_msg_total_count;
            if (num2 != null) {
                iHashCode6 = num2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l4 = this.max_index_v2;
            if (l4 != null) {
                iHashCode7 = l4.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            Long l5 = this.min_index_v2;
            if (l5 != null) {
                iHashCode9 = l5.hashCode();
            }
            int i9 = i8 + iHashCode9;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.cursor_reverse_begin != null) {
            sb.append(", cursor_reverse_begin=");
            sb.append(this.cursor_reverse_begin);
        }
        if (this.cursor_reverse_end != null) {
            sb.append(", cursor_reverse_end=");
            sb.append(this.cursor_reverse_end);
        }
        if (this.expect_msg_total_count != null) {
            sb.append(", expect_msg_total_count=");
            sb.append(this.expect_msg_total_count);
        }
        if (this.max_index_v2 != null) {
            sb.append(", max_index_v2=");
            sb.append(this.max_index_v2);
        }
        if (this.min_index_v2 != null) {
            sb.append(", min_index_v2=");
            sb.append(this.min_index_v2);
        }
        sb.replace(0, 2, "GetMessagesCheckInfoInConversationRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessagesCheckInfoInConversationRequestBody)) {
            return false;
        }
        GetMessagesCheckInfoInConversationRequestBody getMessagesCheckInfoInConversationRequestBody = (GetMessagesCheckInfoInConversationRequestBody) obj;
        if (unknownFields().equals(getMessagesCheckInfoInConversationRequestBody.unknownFields()) && Internal.equals(this.conversation_short_id, getMessagesCheckInfoInConversationRequestBody.conversation_short_id) && Internal.equals(this.conversation_id, getMessagesCheckInfoInConversationRequestBody.conversation_id) && Internal.equals(this.conversation_type, getMessagesCheckInfoInConversationRequestBody.conversation_type) && Internal.equals(this.cursor_reverse_begin, getMessagesCheckInfoInConversationRequestBody.cursor_reverse_begin) && Internal.equals(this.cursor_reverse_end, getMessagesCheckInfoInConversationRequestBody.cursor_reverse_end) && Internal.equals(this.expect_msg_total_count, getMessagesCheckInfoInConversationRequestBody.expect_msg_total_count) && Internal.equals(this.max_index_v2, getMessagesCheckInfoInConversationRequestBody.max_index_v2) && Internal.equals(this.min_index_v2, getMessagesCheckInfoInConversationRequestBody.min_index_v2)) {
            return true;
        }
        return false;
    }

    public GetMessagesCheckInfoInConversationRequestBody(Long l, String str, Integer num, Long l2, Long l3, Integer num2, Long l4, Long l5) {
        this(l, str, num, l2, l3, num2, l4, l5, ByteString.EMPTY);
    }

    public GetMessagesCheckInfoInConversationRequestBody(Long l, String str, Integer num, Long l2, Long l3, Integer num2, Long l4, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.conversation_id = str;
        this.conversation_type = num;
        this.cursor_reverse_begin = l2;
        this.cursor_reverse_end = l3;
        this.expect_msg_total_count = num2;
        this.max_index_v2 = l4;
        this.min_index_v2 = l5;
    }
}
