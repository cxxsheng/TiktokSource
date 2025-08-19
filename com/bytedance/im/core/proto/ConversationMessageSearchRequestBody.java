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
public final class ConversationMessageSearchRequestBody extends Message<ConversationMessageSearchRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long end_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer frag_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String scroll_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String search_query;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long start_time;
    public static final ProtoAdapter<ConversationMessageSearchRequestBody> ADAPTER = new ProtoAdapter_ConversationMessageSearchRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Long DEFAULT_START_TIME = 0L;
    public static final Long DEFAULT_END_TIME = 0L;
    public static final Integer DEFAULT_FRAG_SIZE = 0;

    public static final class ProtoAdapter_ConversationMessageSearchRequestBody extends ProtoAdapter<ConversationMessageSearchRequestBody> {
        public ProtoAdapter_ConversationMessageSearchRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationMessageSearchRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessageSearchRequestBody redact(ConversationMessageSearchRequestBody conversationMessageSearchRequestBody) {
            Builder builderNewBuilder = conversationMessageSearchRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationMessageSearchRequestBody conversationMessageSearchRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, conversationMessageSearchRequestBody.search_query);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, conversationMessageSearchRequestBody.conv_short_id) + protoAdapter2.encodedSizeWithTag(3, conversationMessageSearchRequestBody.start_time) + protoAdapter2.encodedSizeWithTag(4, conversationMessageSearchRequestBody.end_time) + ProtoAdapter.INT32.encodedSizeWithTag(5, conversationMessageSearchRequestBody.frag_size) + protoAdapter.encodedSizeWithTag(6, conversationMessageSearchRequestBody.scroll_id) + conversationMessageSearchRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationMessageSearchRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.search_query(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 2:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.start_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.end_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.frag_size(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.scroll_id(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationMessageSearchRequestBody conversationMessageSearchRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationMessageSearchRequestBody.search_query);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, conversationMessageSearchRequestBody.conv_short_id);
            protoAdapter2.encodeWithTag(protoWriter, 3, conversationMessageSearchRequestBody.start_time);
            protoAdapter2.encodeWithTag(protoWriter, 4, conversationMessageSearchRequestBody.end_time);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 5, conversationMessageSearchRequestBody.frag_size);
            protoAdapter.encodeWithTag(protoWriter, 6, conversationMessageSearchRequestBody.scroll_id);
            protoWriter.writeBytes(conversationMessageSearchRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationMessageSearchRequestBody, Builder> {
        public Long conv_short_id;
        public Long end_time;
        public Integer frag_size;
        public String scroll_id;
        public String search_query;
        public Long start_time;

        @Override // com.squareup.wire.Message.Builder
        public ConversationMessageSearchRequestBody build() {
            String str = this.search_query;
            if (str != null && this.conv_short_id != null) {
                return new ConversationMessageSearchRequestBody(this.search_query, this.conv_short_id, this.start_time, this.end_time, this.frag_size, this.scroll_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "search_query", this.conv_short_id, "conv_short_id");
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder end_time(Long l) {
            this.end_time = l;
            return this;
        }

        public Builder frag_size(Integer num) {
            this.frag_size = num;
            return this;
        }

        public Builder scroll_id(String str) {
            this.scroll_id = str;
            return this;
        }

        public Builder search_query(String str) {
            this.search_query = str;
            return this;
        }

        public Builder start_time(Long l) {
            this.start_time = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.search_query = this.search_query;
        builder.conv_short_id = this.conv_short_id;
        builder.start_time = this.start_time;
        builder.end_time = this.end_time;
        builder.frag_size = this.frag_size;
        builder.scroll_id = this.scroll_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = ((((unknownFields().hashCode() * 37) + this.search_query.hashCode()) * 37) + this.conv_short_id.hashCode()) * 37;
            Long l = this.start_time;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l2 = this.end_time;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.frag_size;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str = this.scroll_id;
            if (str != null) {
                iHashCode5 = str.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", search_query=");
        sb.append(this.search_query);
        sb.append(", conv_short_id=");
        sb.append(this.conv_short_id);
        if (this.start_time != null) {
            sb.append(", start_time=");
            sb.append(this.start_time);
        }
        if (this.end_time != null) {
            sb.append(", end_time=");
            sb.append(this.end_time);
        }
        if (this.frag_size != null) {
            sb.append(", frag_size=");
            sb.append(this.frag_size);
        }
        if (this.scroll_id != null) {
            sb.append(", scroll_id=");
            sb.append(this.scroll_id);
        }
        sb.replace(0, 2, "ConversationMessageSearchRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationMessageSearchRequestBody)) {
            return false;
        }
        ConversationMessageSearchRequestBody conversationMessageSearchRequestBody = (ConversationMessageSearchRequestBody) obj;
        if (unknownFields().equals(conversationMessageSearchRequestBody.unknownFields()) && this.search_query.equals(conversationMessageSearchRequestBody.search_query) && this.conv_short_id.equals(conversationMessageSearchRequestBody.conv_short_id) && Internal.equals(this.start_time, conversationMessageSearchRequestBody.start_time) && Internal.equals(this.end_time, conversationMessageSearchRequestBody.end_time) && Internal.equals(this.frag_size, conversationMessageSearchRequestBody.frag_size) && Internal.equals(this.scroll_id, conversationMessageSearchRequestBody.scroll_id)) {
            return true;
        }
        return false;
    }

    public ConversationMessageSearchRequestBody(String str, Long l, Long l2, Long l3, Integer num, String str2) {
        this(str, l, l2, l3, num, str2, ByteString.EMPTY);
    }

    public ConversationMessageSearchRequestBody(String str, Long l, Long l2, Long l3, Integer num, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.search_query = str;
        this.conv_short_id = l;
        this.start_time = l2;
        this.end_time = l3;
        this.frag_size = num;
        this.scroll_id = str2;
    }
}
