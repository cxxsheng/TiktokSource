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
public final class CSBMessage extends Message<CSBMessage, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long index_in_conversation;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long msg_create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long server_message_id;
    public static final ProtoAdapter<CSBMessage> ADAPTER = new ProtoAdapter_CSBMessage();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_SERVER_MESSAGE_ID = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION = 0L;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_MSG_CREATE_TIME = 0L;

    public static final class ProtoAdapter_CSBMessage extends ProtoAdapter<CSBMessage> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CSBMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBMessage.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBMessage redact(CSBMessage cSBMessage) {
            Builder builderNewBuilder = cSBMessage.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBMessage cSBMessage) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, cSBMessage.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, cSBMessage.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(3, cSBMessage.server_message_id) + protoAdapter2.encodedSizeWithTag(4, cSBMessage.index_in_conversation) + protoAdapter2.encodedSizeWithTag(5, cSBMessage.conversation_short_id) + protoAdapter.encodedSizeWithTag(6, cSBMessage.content) + protoAdapter2.encodedSizeWithTag(7, cSBMessage.msg_create_time) + this.ext.encodedSizeWithTag(8, cSBMessage.ext) + cSBMessage.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBMessage decode(ProtoReader protoReader) {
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
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.server_message_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.index_in_conversation(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.msg_create_time(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 8:
                            builder.ext.putAll(this.ext.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, CSBMessage cSBMessage) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, cSBMessage.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, cSBMessage.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, cSBMessage.server_message_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, cSBMessage.index_in_conversation);
            protoAdapter2.encodeWithTag(protoWriter, 5, cSBMessage.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 6, cSBMessage.content);
            protoAdapter2.encodeWithTag(protoWriter, 7, cSBMessage.msg_create_time);
            this.ext.encodeWithTag(protoWriter, 8, cSBMessage.ext);
            protoWriter.writeBytes(cSBMessage.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBMessage, Builder> {
        public String content;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long index_in_conversation;
        public Long msg_create_time;
        public Long server_message_id;

        @Override // com.squareup.wire.Message.Builder
        public CSBMessage build() {
            return new CSBMessage(this.conversation_id, this.conversation_type, this.server_message_id, this.index_in_conversation, this.conversation_short_id, this.content, this.msg_create_time, this.ext, buildUnknownFields());
        }

        public Builder content(String str) {
            this.content = str;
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

        public Builder index_in_conversation(Long l) {
            this.index_in_conversation = l;
            return this;
        }

        public Builder msg_create_time(Long l) {
            this.msg_create_time = l;
            return this;
        }

        public Builder server_message_id(Long l) {
            this.server_message_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.server_message_id = this.server_message_id;
        builder.index_in_conversation = this.index_in_conversation;
        builder.conversation_short_id = this.conversation_short_id;
        builder.content = this.content;
        builder.msg_create_time = this.msg_create_time;
        builder.ext = Internal.copyOf("ext", this.ext);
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode7 = unknownFields().hashCode() * 37;
            String str = this.conversation_id;
            int iHashCode8 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.server_message_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.index_in_conversation;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.conversation_short_id;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str2 = this.content;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Long l4 = this.msg_create_time;
            if (l4 != null) {
                iHashCode8 = l4.hashCode();
            }
            int iHashCode9 = ((i7 + iHashCode8) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode9;
            return iHashCode9;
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
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.server_message_id != null) {
            sb.append(", server_message_id=");
            sb.append(this.server_message_id);
        }
        if (this.index_in_conversation != null) {
            sb.append(", index_in_conversation=");
            sb.append(this.index_in_conversation);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (this.msg_create_time != null) {
            sb.append(", msg_create_time=");
            sb.append(this.msg_create_time);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "CSBMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBMessage)) {
            return false;
        }
        CSBMessage cSBMessage = (CSBMessage) obj;
        if (unknownFields().equals(cSBMessage.unknownFields()) && Internal.equals(this.conversation_id, cSBMessage.conversation_id) && Internal.equals(this.conversation_type, cSBMessage.conversation_type) && Internal.equals(this.server_message_id, cSBMessage.server_message_id) && Internal.equals(this.index_in_conversation, cSBMessage.index_in_conversation) && Internal.equals(this.conversation_short_id, cSBMessage.conversation_short_id) && Internal.equals(this.content, cSBMessage.content) && Internal.equals(this.msg_create_time, cSBMessage.msg_create_time) && this.ext.equals(cSBMessage.ext)) {
            return true;
        }
        return false;
    }

    public CSBMessage(String str, Integer num, Long l, Long l2, Long l3, String str2, Long l4, Map<String, String> map) {
        this(str, num, l, l2, l3, str2, l4, map, ByteString.EMPTY);
    }

    public CSBMessage(String str, Integer num, Long l, Long l2, Long l3, String str2, Long l4, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.server_message_id = l;
        this.index_in_conversation = l2;
        this.conversation_short_id = l3;
        this.content = str2;
        this.msg_create_time = l4;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
