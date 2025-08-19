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
public final class ConversationCoreSearchRequestBody extends Message<ConversationCoreSearchRequestBody, Builder> {
    public static final ProtoAdapter<ConversationCoreSearchRequestBody> ADAPTER = new ProtoAdapter_ConversationCoreSearchRequestBody();
    public static final Integer DEFAULT_FRAG_SIZE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer frag_size;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String scroll_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationCoreSearchQuery#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final ConversationCoreSearchQuery search_query;

    public static final class ProtoAdapter_ConversationCoreSearchRequestBody extends ProtoAdapter<ConversationCoreSearchRequestBody> {
        public ProtoAdapter_ConversationCoreSearchRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationCoreSearchRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreSearchRequestBody redact(ConversationCoreSearchRequestBody conversationCoreSearchRequestBody) {
            Builder builderNewBuilder = conversationCoreSearchRequestBody.newBuilder();
            builderNewBuilder.search_query = ConversationCoreSearchQuery.ADAPTER.redact(builderNewBuilder.search_query);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationCoreSearchRequestBody conversationCoreSearchRequestBody) {
            return ConversationCoreSearchQuery.ADAPTER.encodedSizeWithTag(1, conversationCoreSearchRequestBody.search_query) + ProtoAdapter.INT32.encodedSizeWithTag(2, conversationCoreSearchRequestBody.frag_size) + ProtoAdapter.STRING.encodedSizeWithTag(3, conversationCoreSearchRequestBody.scroll_id) + conversationCoreSearchRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationCoreSearchRequestBody decode(ProtoReader protoReader) {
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
                            builder.frag_size(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.search_query(ConversationCoreSearchQuery.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationCoreSearchRequestBody conversationCoreSearchRequestBody) {
            ConversationCoreSearchQuery.ADAPTER.encodeWithTag(protoWriter, 1, conversationCoreSearchRequestBody.search_query);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, conversationCoreSearchRequestBody.frag_size);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, conversationCoreSearchRequestBody.scroll_id);
            protoWriter.writeBytes(conversationCoreSearchRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.search_query = this.search_query;
        builder.frag_size = this.frag_size;
        builder.scroll_id = this.scroll_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationCoreSearchRequestBody, Builder> {
        public Integer frag_size;
        public String scroll_id;
        public ConversationCoreSearchQuery search_query;

        @Override // com.squareup.wire.Message.Builder
        public ConversationCoreSearchRequestBody build() {
            ConversationCoreSearchQuery conversationCoreSearchQuery = this.search_query;
            if (conversationCoreSearchQuery != null) {
                return new ConversationCoreSearchRequestBody(this.search_query, this.frag_size, this.scroll_id, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(conversationCoreSearchQuery, "search_query");
        }

        public Builder frag_size(Integer num) {
            this.frag_size = num;
            return this;
        }

        public Builder scroll_id(String str) {
            this.scroll_id = str;
            return this;
        }

        public Builder search_query(ConversationCoreSearchQuery conversationCoreSearchQuery) {
            this.search_query = conversationCoreSearchQuery;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.search_query.hashCode()) * 37;
            Integer num = this.frag_size;
            int iHashCode3 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.scroll_id;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", search_query=");
        sb.append(this.search_query);
        if (this.frag_size != null) {
            sb.append(", frag_size=");
            sb.append(this.frag_size);
        }
        if (this.scroll_id != null) {
            sb.append(", scroll_id=");
            sb.append(this.scroll_id);
        }
        sb.replace(0, 2, "ConversationCoreSearchRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationCoreSearchRequestBody)) {
            return false;
        }
        ConversationCoreSearchRequestBody conversationCoreSearchRequestBody = (ConversationCoreSearchRequestBody) obj;
        if (unknownFields().equals(conversationCoreSearchRequestBody.unknownFields()) && this.search_query.equals(conversationCoreSearchRequestBody.search_query) && Internal.equals(this.frag_size, conversationCoreSearchRequestBody.frag_size) && Internal.equals(this.scroll_id, conversationCoreSearchRequestBody.scroll_id)) {
            return true;
        }
        return false;
    }

    public ConversationCoreSearchRequestBody(ConversationCoreSearchQuery conversationCoreSearchQuery, Integer num, String str) {
        this(conversationCoreSearchQuery, num, str, ByteString.EMPTY);
    }

    public ConversationCoreSearchRequestBody(ConversationCoreSearchQuery conversationCoreSearchQuery, Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.search_query = conversationCoreSearchQuery;
        this.frag_size = num;
        this.scroll_id = str;
    }
}
