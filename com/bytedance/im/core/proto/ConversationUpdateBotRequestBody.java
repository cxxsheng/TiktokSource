package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationUpdateBotRequestBody extends Message<ConversationUpdateBotRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long bot_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;
    public static final ProtoAdapter<ConversationUpdateBotRequestBody> ADAPTER = new ProtoAdapter_ConversationUpdateBotRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_BOT_ID = 0L;

    public static final class ProtoAdapter_ConversationUpdateBotRequestBody extends ProtoAdapter<ConversationUpdateBotRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;

        public ProtoAdapter_ConversationUpdateBotRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationUpdateBotRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationUpdateBotRequestBody redact(ConversationUpdateBotRequestBody conversationUpdateBotRequestBody) {
            Builder builderNewBuilder = conversationUpdateBotRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationUpdateBotRequestBody conversationUpdateBotRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, conversationUpdateBotRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, conversationUpdateBotRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, conversationUpdateBotRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(4, conversationUpdateBotRequestBody.bot_id) + this.biz_ext.encodedSizeWithTag(5, conversationUpdateBotRequestBody.biz_ext) + conversationUpdateBotRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationUpdateBotRequestBody decode(ProtoReader protoReader) {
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
                                        builder.biz_ext.putAll(this.biz_ext.decode(protoReader));
                                    }
                                } else {
                                    builder.bot_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ConversationUpdateBotRequestBody conversationUpdateBotRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, conversationUpdateBotRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, conversationUpdateBotRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, conversationUpdateBotRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationUpdateBotRequestBody.bot_id);
            this.biz_ext.encodeWithTag(protoWriter, 5, conversationUpdateBotRequestBody.biz_ext);
            protoWriter.writeBytes(conversationUpdateBotRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationUpdateBotRequestBody, Builder> {
        public Map<String, String> biz_ext = Internal.newMutableMap();
        public Long bot_id;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;

        @Override // com.squareup.wire.Message.Builder
        public ConversationUpdateBotRequestBody build() {
            return new ConversationUpdateBotRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.bot_id, this.biz_ext, buildUnknownFields());
        }

        public Builder bot_id(Long l) {
            this.bot_id = l;
            return this;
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

        public Builder biz_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.biz_ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.bot_id = this.bot_id;
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode4 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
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
            Long l2 = this.bot_id;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            }
            int iHashCode6 = ((i4 + iHashCode5) * 37) + this.biz_ext.hashCode();
            this.hashCode = iHashCode6;
            return iHashCode6;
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
        if (this.bot_id != null) {
            sb.append(", bot_id=");
            sb.append(this.bot_id);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        sb.replace(0, 2, "ConversationUpdateBotRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationUpdateBotRequestBody)) {
            return false;
        }
        ConversationUpdateBotRequestBody conversationUpdateBotRequestBody = (ConversationUpdateBotRequestBody) obj;
        if (unknownFields().equals(conversationUpdateBotRequestBody.unknownFields()) && Internal.equals(this.conversation_id, conversationUpdateBotRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, conversationUpdateBotRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, conversationUpdateBotRequestBody.conversation_type) && Internal.equals(this.bot_id, conversationUpdateBotRequestBody.bot_id) && this.biz_ext.equals(conversationUpdateBotRequestBody.biz_ext)) {
            return true;
        }
        return false;
    }

    public ConversationUpdateBotRequestBody(String str, Long l, Integer num, Long l2, Map<String, String> map) {
        this(str, l, num, l2, map, ByteString.EMPTY);
    }

    public ConversationUpdateBotRequestBody(String str, Long l, Integer num, Long l2, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.bot_id = l2;
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
    }
}
