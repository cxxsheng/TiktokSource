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
public final class GetConversationApplyRequestBody extends Message<GetConversationApplyRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conv_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<GetConversationApplyRequestBody> ADAPTER = new ProtoAdapter_GetConversationApplyRequestBody();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_GetConversationApplyRequestBody extends ProtoAdapter<GetConversationApplyRequestBody> {
        public ProtoAdapter_GetConversationApplyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationApplyRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationApplyRequestBody redact(GetConversationApplyRequestBody getConversationApplyRequestBody) {
            Builder builderNewBuilder = getConversationApplyRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationApplyRequestBody getConversationApplyRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getConversationApplyRequestBody.user_id) + protoAdapter.encodedSizeWithTag(2, getConversationApplyRequestBody.conv_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, getConversationApplyRequestBody.conversation_type) + getConversationApplyRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationApplyRequestBody decode(ProtoReader protoReader) {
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
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationApplyRequestBody getConversationApplyRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getConversationApplyRequestBody.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, getConversationApplyRequestBody.conv_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getConversationApplyRequestBody.conversation_type);
            protoWriter.writeBytes(getConversationApplyRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConversationApplyRequestBody, Builder> {
        public Long conv_short_id;
        public Integer conversation_type;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationApplyRequestBody build() {
            return new GetConversationApplyRequestBody(this.user_id, this.conv_short_id, this.conversation_type, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.conv_short_id = this.conv_short_id;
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
            Long l = this.user_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.conv_short_id;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode4 = num.hashCode();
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
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.replace(0, 2, "GetConversationApplyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationApplyRequestBody)) {
            return false;
        }
        GetConversationApplyRequestBody getConversationApplyRequestBody = (GetConversationApplyRequestBody) obj;
        if (unknownFields().equals(getConversationApplyRequestBody.unknownFields()) && Internal.equals(this.user_id, getConversationApplyRequestBody.user_id) && Internal.equals(this.conv_short_id, getConversationApplyRequestBody.conv_short_id) && Internal.equals(this.conversation_type, getConversationApplyRequestBody.conversation_type)) {
            return true;
        }
        return false;
    }

    public GetConversationApplyRequestBody(Long l, Long l2, Integer num) {
        this(l, l2, num, ByteString.EMPTY);
    }

    public GetConversationApplyRequestBody(Long l, Long l2, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.conv_short_id = l2;
        this.conversation_type = num;
    }
}
