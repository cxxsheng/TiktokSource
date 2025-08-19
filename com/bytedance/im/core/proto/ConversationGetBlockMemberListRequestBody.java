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
public final class ConversationGetBlockMemberListRequestBody extends Message<ConversationGetBlockMemberListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.BlockAction#ADAPTER", label = WireField.Label.REQUIRED, tag = 4)
    public final BlockAction block_action;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", label = WireField.Label.REQUIRED, tag = 5)
    public final ConversationType conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 3)
    public final Long limit;
    public static final ProtoAdapter<ConversationGetBlockMemberListRequestBody> ADAPTER = new ProtoAdapter_ConversationGetBlockMemberListRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final BlockAction DEFAULT_BLOCK_ACTION = BlockAction.SILENT_MEMBER;
    public static final ConversationType DEFAULT_CONV_TYPE = ConversationType.ONE_TO_ONE_CHAT;

    public static final class ProtoAdapter_ConversationGetBlockMemberListRequestBody extends ProtoAdapter<ConversationGetBlockMemberListRequestBody> {
        public ProtoAdapter_ConversationGetBlockMemberListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationGetBlockMemberListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationGetBlockMemberListRequestBody redact(ConversationGetBlockMemberListRequestBody conversationGetBlockMemberListRequestBody) {
            Builder builderNewBuilder = conversationGetBlockMemberListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationGetBlockMemberListRequestBody conversationGetBlockMemberListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, conversationGetBlockMemberListRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(2, conversationGetBlockMemberListRequestBody.cursor) + protoAdapter.encodedSizeWithTag(3, conversationGetBlockMemberListRequestBody.limit) + BlockAction.ADAPTER.encodedSizeWithTag(4, conversationGetBlockMemberListRequestBody.block_action) + ConversationType.ADAPTER.encodedSizeWithTag(5, conversationGetBlockMemberListRequestBody.conv_type) + conversationGetBlockMemberListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationGetBlockMemberListRequestBody decode(ProtoReader protoReader) {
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
                                        try {
                                            builder.conv_type(ConversationType.ADAPTER.decode(protoReader));
                                        } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                            CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.con52", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                        }
                                    }
                                } else {
                                    try {
                                        builder.block_action(BlockAction.ADAPTER.decode(protoReader));
                                    } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                                        CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.con52", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                        builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                                    }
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
        public void encode(ProtoWriter protoWriter, ConversationGetBlockMemberListRequestBody conversationGetBlockMemberListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, conversationGetBlockMemberListRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 2, conversationGetBlockMemberListRequestBody.cursor);
            protoAdapter.encodeWithTag(protoWriter, 3, conversationGetBlockMemberListRequestBody.limit);
            BlockAction.ADAPTER.encodeWithTag(protoWriter, 4, conversationGetBlockMemberListRequestBody.block_action);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 5, conversationGetBlockMemberListRequestBody.conv_type);
            protoWriter.writeBytes(conversationGetBlockMemberListRequestBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.cursor.hashCode()) * 37) + this.limit.hashCode()) * 37) + this.block_action.hashCode()) * 37) + this.conv_type.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.block_action = this.block_action;
        builder.conv_type = this.conv_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ConversationGetBlockMemberListRequestBody, Builder> {
        public BlockAction block_action;
        public ConversationType conv_type;
        public Long conversation_short_id;
        public Long cursor;
        public Long limit;

        @Override // com.squareup.wire.Message.Builder
        public ConversationGetBlockMemberListRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.cursor != null && this.limit != null && this.block_action != null && this.conv_type != null) {
                return new ConversationGetBlockMemberListRequestBody(this.conversation_short_id, this.cursor, this.limit, this.block_action, this.conv_type, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.cursor, "cursor", this.limit, "limit", this.block_action, "block_action", this.conv_type, "conv_type");
        }

        public Builder block_action(BlockAction blockAction) {
            this.block_action = blockAction;
            return this;
        }

        public Builder conv_type(ConversationType conversationType) {
            this.conv_type = conversationType;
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
        sb.append(", block_action=");
        sb.append(this.block_action);
        sb.append(", conv_type=");
        sb.append(this.conv_type);
        sb.replace(0, 2, "ConversationGetBlockMemberListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationGetBlockMemberListRequestBody)) {
            return false;
        }
        ConversationGetBlockMemberListRequestBody conversationGetBlockMemberListRequestBody = (ConversationGetBlockMemberListRequestBody) obj;
        if (unknownFields().equals(conversationGetBlockMemberListRequestBody.unknownFields()) && this.conversation_short_id.equals(conversationGetBlockMemberListRequestBody.conversation_short_id) && this.cursor.equals(conversationGetBlockMemberListRequestBody.cursor) && this.limit.equals(conversationGetBlockMemberListRequestBody.limit) && this.block_action.equals(conversationGetBlockMemberListRequestBody.block_action) && this.conv_type.equals(conversationGetBlockMemberListRequestBody.conv_type)) {
            return true;
        }
        return false;
    }

    public ConversationGetBlockMemberListRequestBody(Long l, Long l2, Long l3, BlockAction blockAction, ConversationType conversationType) {
        this(l, l2, l3, blockAction, conversationType, ByteString.EMPTY);
    }

    public ConversationGetBlockMemberListRequestBody(Long l, Long l2, Long l3, BlockAction blockAction, ConversationType conversationType, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.cursor = l2;
        this.limit = l3;
        this.block_action = blockAction;
        this.conv_type = conversationType;
    }
}
