package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationsPerUserByTopV2RequestBody extends Message<ConversationsPerUserByTopV2RequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;
    public static final ProtoAdapter<ConversationsPerUserByTopV2RequestBody> ADAPTER = new ProtoAdapter_ConversationsPerUserByTopV2RequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = Integer.valueOf(LivePhotoEditExperiments.DEFAULT);
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_ConversationsPerUserByTopV2RequestBody extends ProtoAdapter<ConversationsPerUserByTopV2RequestBody> {
        public ProtoAdapter_ConversationsPerUserByTopV2RequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationsPerUserByTopV2RequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationsPerUserByTopV2RequestBody redact(ConversationsPerUserByTopV2RequestBody conversationsPerUserByTopV2RequestBody) {
            Builder builderNewBuilder = conversationsPerUserByTopV2RequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationsPerUserByTopV2RequestBody conversationsPerUserByTopV2RequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, conversationsPerUserByTopV2RequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, conversationsPerUserByTopV2RequestBody.limit) + protoAdapter.encodedSizeWithTag(3, conversationsPerUserByTopV2RequestBody.conversation_type) + conversationsPerUserByTopV2RequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationsPerUserByTopV2RequestBody decode(ProtoReader protoReader) {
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
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.limit(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationsPerUserByTopV2RequestBody conversationsPerUserByTopV2RequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, conversationsPerUserByTopV2RequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, conversationsPerUserByTopV2RequestBody.limit);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationsPerUserByTopV2RequestBody.conversation_type);
            protoWriter.writeBytes(conversationsPerUserByTopV2RequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationsPerUserByTopV2RequestBody, Builder> {
        public Integer conversation_type;
        public Long cursor;
        public Integer limit;

        @Override // com.squareup.wire.Message.Builder
        public ConversationsPerUserByTopV2RequestBody build() {
            return new ConversationsPerUserByTopV2RequestBody(this.cursor, this.limit, this.conversation_type, buildUnknownFields());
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
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.conversation_type = this.conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.cursor;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.conversation_type;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.replace(0, 2, "ConversationsPerUserByTopV2RequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationsPerUserByTopV2RequestBody)) {
            return false;
        }
        ConversationsPerUserByTopV2RequestBody conversationsPerUserByTopV2RequestBody = (ConversationsPerUserByTopV2RequestBody) obj;
        if (unknownFields().equals(conversationsPerUserByTopV2RequestBody.unknownFields()) && Internal.equals(this.cursor, conversationsPerUserByTopV2RequestBody.cursor) && Internal.equals(this.limit, conversationsPerUserByTopV2RequestBody.limit) && Internal.equals(this.conversation_type, conversationsPerUserByTopV2RequestBody.conversation_type)) {
            return true;
        }
        return false;
    }

    public ConversationsPerUserByTopV2RequestBody(Long l, Integer num, Integer num2) {
        this(l, num, num2, ByteString.EMPTY);
    }

    public ConversationsPerUserByTopV2RequestBody(Long l, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = num;
        this.conversation_type = num2;
    }
}
