package com.bytedance.im.core.proto;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetConversationSpecifiedMessageListRequestBody extends Message<GetConversationSpecifiedMessageListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long count;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationMessageListType#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final ConversationMessageListType message_list_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long offset;
    public static final ProtoAdapter<GetConversationSpecifiedMessageListRequestBody> ADAPTER = new ProtoAdapter_GetConversationSpecifiedMessageListRequestBody();
    public static final ConversationMessageListType DEFAULT_MESSAGE_LIST_TYPE = ConversationMessageListType.OWNER_MESSAGE_LIST;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_OFFSET = 0L;
    public static final Long DEFAULT_COUNT = 0L;

    public static final class ProtoAdapter_GetConversationSpecifiedMessageListRequestBody extends ProtoAdapter<GetConversationSpecifiedMessageListRequestBody> {
        public ProtoAdapter_GetConversationSpecifiedMessageListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConversationSpecifiedMessageListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSpecifiedMessageListRequestBody redact(GetConversationSpecifiedMessageListRequestBody getConversationSpecifiedMessageListRequestBody) {
            Builder builderNewBuilder = getConversationSpecifiedMessageListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConversationSpecifiedMessageListRequestBody getConversationSpecifiedMessageListRequestBody) {
            int iEncodedSizeWithTag = ConversationMessageListType.ADAPTER.encodedSizeWithTag(1, getConversationSpecifiedMessageListRequestBody.message_list_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getConversationSpecifiedMessageListRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(3, getConversationSpecifiedMessageListRequestBody.offset) + protoAdapter.encodedSizeWithTag(4, getConversationSpecifiedMessageListRequestBody.count) + getConversationSpecifiedMessageListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConversationSpecifiedMessageListRequestBody decode(ProtoReader protoReader) {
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
                                    builder.count(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.offset(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        try {
                            builder.message_list_type(ConversationMessageListType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get115", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConversationSpecifiedMessageListRequestBody getConversationSpecifiedMessageListRequestBody) {
            ConversationMessageListType.ADAPTER.encodeWithTag(protoWriter, 1, getConversationSpecifiedMessageListRequestBody.message_list_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, getConversationSpecifiedMessageListRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 3, getConversationSpecifiedMessageListRequestBody.offset);
            protoAdapter.encodeWithTag(protoWriter, 4, getConversationSpecifiedMessageListRequestBody.count);
            protoWriter.writeBytes(getConversationSpecifiedMessageListRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.message_list_type = this.message_list_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.offset = this.offset;
        builder.count = this.count;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.message_list_type.hashCode()) * 37) + this.conversation_short_id.hashCode()) * 37) + this.offset.hashCode()) * 37) + this.count.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", message_list_type=");
        sb.append(this.message_list_type);
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", offset=");
        sb.append(this.offset);
        sb.append(", count=");
        sb.append(this.count);
        sb.replace(0, 2, "GetConversationSpecifiedMessageListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public static final class Builder extends Message.Builder<GetConversationSpecifiedMessageListRequestBody, Builder> {
        public Long conversation_short_id;
        public Long count;
        public ConversationMessageListType message_list_type;
        public Long offset;

        @Override // com.squareup.wire.Message.Builder
        public GetConversationSpecifiedMessageListRequestBody build() {
            ConversationMessageListType conversationMessageListType = this.message_list_type;
            if (conversationMessageListType != null && this.conversation_short_id != null && this.offset != null && this.count != null) {
                return new GetConversationSpecifiedMessageListRequestBody(this.message_list_type, this.conversation_short_id, this.offset, this.count, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(conversationMessageListType, "message_list_type", this.conversation_short_id, "conversation_short_id", this.offset, "offset", this.count, "count");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder count(Long l) {
            this.count = l;
            return this;
        }

        public Builder message_list_type(ConversationMessageListType conversationMessageListType) {
            this.message_list_type = conversationMessageListType;
            return this;
        }

        public Builder offset(Long l) {
            this.offset = l;
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConversationSpecifiedMessageListRequestBody)) {
            return false;
        }
        GetConversationSpecifiedMessageListRequestBody getConversationSpecifiedMessageListRequestBody = (GetConversationSpecifiedMessageListRequestBody) obj;
        if (unknownFields().equals(getConversationSpecifiedMessageListRequestBody.unknownFields()) && this.message_list_type.equals(getConversationSpecifiedMessageListRequestBody.message_list_type) && this.conversation_short_id.equals(getConversationSpecifiedMessageListRequestBody.conversation_short_id) && this.offset.equals(getConversationSpecifiedMessageListRequestBody.offset) && this.count.equals(getConversationSpecifiedMessageListRequestBody.count)) {
            return true;
        }
        return false;
    }

    public GetConversationSpecifiedMessageListRequestBody(ConversationMessageListType conversationMessageListType, Long l, Long l2, Long l3) {
        this(conversationMessageListType, l, l2, l3, ByteString.EMPTY);
    }

    public GetConversationSpecifiedMessageListRequestBody(ConversationMessageListType conversationMessageListType, Long l, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.message_list_type = conversationMessageListType;
        this.conversation_short_id = l;
        this.offset = l2;
        this.count = l3;
    }
}
