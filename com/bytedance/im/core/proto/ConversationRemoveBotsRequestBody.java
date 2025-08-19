package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ConversationRemoveBotsRequestBody extends Message<ConversationRemoveBotsRequestBody, Builder> {
    public static final ProtoAdapter<ConversationRemoveBotsRequestBody> ADAPTER = new ProtoAdapter_ConversationRemoveBotsRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> biz_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 4)
    public final List<Long> bots;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    public static final class ProtoAdapter_ConversationRemoveBotsRequestBody extends ProtoAdapter<ConversationRemoveBotsRequestBody> {
        public final ProtoAdapter<Map<String, String>> biz_ext;

        public ProtoAdapter_ConversationRemoveBotsRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationRemoveBotsRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.biz_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationRemoveBotsRequestBody redact(ConversationRemoveBotsRequestBody conversationRemoveBotsRequestBody) {
            Builder builderNewBuilder = conversationRemoveBotsRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationRemoveBotsRequestBody conversationRemoveBotsRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, conversationRemoveBotsRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, conversationRemoveBotsRequestBody.conversation_short_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, conversationRemoveBotsRequestBody.conversation_type) + protoAdapter.asRepeated().encodedSizeWithTag(4, conversationRemoveBotsRequestBody.bots) + this.biz_ext.encodedSizeWithTag(5, conversationRemoveBotsRequestBody.biz_ext) + conversationRemoveBotsRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationRemoveBotsRequestBody decode(ProtoReader protoReader) {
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
                                    builder.bots.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationRemoveBotsRequestBody conversationRemoveBotsRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, conversationRemoveBotsRequestBody.conversation_id);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, conversationRemoveBotsRequestBody.conversation_short_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, conversationRemoveBotsRequestBody.conversation_type);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 4, conversationRemoveBotsRequestBody.bots);
            this.biz_ext.encodeWithTag(protoWriter, 5, conversationRemoveBotsRequestBody.biz_ext);
            protoWriter.writeBytes(conversationRemoveBotsRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationRemoveBotsRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public List<Long> bots = Internal.newMutableList();
        public Map<String, String> biz_ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public ConversationRemoveBotsRequestBody build() {
            return new ConversationRemoveBotsRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.bots, this.biz_ext, buildUnknownFields());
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

        public Builder bots(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.bots = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.bots = Internal.copyOf("bots", this.bots);
        builder.biz_ext = Internal.copyOf("biz_ext", this.biz_ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode4 = num.hashCode();
            }
            int iHashCode5 = ((((i3 + iHashCode4) * 37) + this.bots.hashCode()) * 37) + this.biz_ext.hashCode();
            this.hashCode = iHashCode5;
            return iHashCode5;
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
        if (!this.bots.isEmpty()) {
            sb.append(", bots=");
            sb.append(this.bots);
        }
        if (!this.biz_ext.isEmpty()) {
            sb.append(", biz_ext=");
            sb.append(this.biz_ext);
        }
        sb.replace(0, 2, "ConversationRemoveBotsRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationRemoveBotsRequestBody)) {
            return false;
        }
        ConversationRemoveBotsRequestBody conversationRemoveBotsRequestBody = (ConversationRemoveBotsRequestBody) obj;
        if (unknownFields().equals(conversationRemoveBotsRequestBody.unknownFields()) && Internal.equals(this.conversation_id, conversationRemoveBotsRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, conversationRemoveBotsRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, conversationRemoveBotsRequestBody.conversation_type) && this.bots.equals(conversationRemoveBotsRequestBody.bots) && this.biz_ext.equals(conversationRemoveBotsRequestBody.biz_ext)) {
            return true;
        }
        return false;
    }

    public ConversationRemoveBotsRequestBody(String str, Long l, Integer num, List<Long> list, Map<String, String> map) {
        this(str, l, num, list, map, ByteString.EMPTY);
    }

    public ConversationRemoveBotsRequestBody(String str, Long l, Integer num, List<Long> list, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.bots = Internal.immutableCopyOf("bots", list);
        this.biz_ext = Internal.immutableCopyOf("biz_ext", map);
    }
}
