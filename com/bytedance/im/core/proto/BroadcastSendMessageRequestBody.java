package com.bytedance.im.core.proto;

import com.bytedance.im.core.internal.utils.Exclude;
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
public final class BroadcastSendMessageRequestBody extends Message<BroadcastSendMessageRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String client_message_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    @Exclude
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 9)
    public final List<Long> mentioned_users;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 7)
    public final String ticket;
    public static final ProtoAdapter<BroadcastSendMessageRequestBody> ADAPTER = new ProtoAdapter_BroadcastSendMessageRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_MESSAGE_TYPE = 0;

    public static final class ProtoAdapter_BroadcastSendMessageRequestBody extends ProtoAdapter<BroadcastSendMessageRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BroadcastSendMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastSendMessageRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastSendMessageRequestBody redact(BroadcastSendMessageRequestBody broadcastSendMessageRequestBody) {
            Builder builderNewBuilder = broadcastSendMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastSendMessageRequestBody broadcastSendMessageRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, broadcastSendMessageRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, broadcastSendMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter3.encodedSizeWithTag(3, broadcastSendMessageRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, broadcastSendMessageRequestBody.content) + this.ext.encodedSizeWithTag(5, broadcastSendMessageRequestBody.ext) + protoAdapter2.encodedSizeWithTag(6, broadcastSendMessageRequestBody.message_type) + protoAdapter.encodedSizeWithTag(7, broadcastSendMessageRequestBody.ticket) + protoAdapter.encodedSizeWithTag(8, broadcastSendMessageRequestBody.client_message_id) + protoAdapter3.asRepeated().encodedSizeWithTag(9, broadcastSendMessageRequestBody.mentioned_users) + broadcastSendMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastSendMessageRequestBody decode(ProtoReader protoReader) {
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
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 4:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 6:
                            builder.message_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.ticket(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 8:
                            builder.client_message_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.mentioned_users.add(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BroadcastSendMessageRequestBody broadcastSendMessageRequestBody) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, broadcastSendMessageRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, broadcastSendMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter3 = ProtoAdapter.INT64;
            protoAdapter3.encodeWithTag(protoWriter, 3, broadcastSendMessageRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, broadcastSendMessageRequestBody.content);
            this.ext.encodeWithTag(protoWriter, 5, broadcastSendMessageRequestBody.ext);
            protoAdapter2.encodeWithTag(protoWriter, 6, broadcastSendMessageRequestBody.message_type);
            protoAdapter.encodeWithTag(protoWriter, 7, broadcastSendMessageRequestBody.ticket);
            protoAdapter.encodeWithTag(protoWriter, 8, broadcastSendMessageRequestBody.client_message_id);
            protoAdapter3.asRepeated().encodeWithTag(protoWriter, 9, broadcastSendMessageRequestBody.mentioned_users);
            protoWriter.writeBytes(broadcastSendMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastSendMessageRequestBody, Builder> {
        public String client_message_id;
        public String content;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Map<String, String> ext = Internal.newMutableMap();
        public List<Long> mentioned_users = Internal.newMutableList();
        public Integer message_type;
        public String ticket;

        @Override // com.squareup.wire.Message.Builder
        public BroadcastSendMessageRequestBody build() {
            return new BroadcastSendMessageRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.content, this.ext, this.message_type, this.ticket, this.client_message_id, this.mentioned_users, buildUnknownFields());
        }

        public Builder client_message_id(String str) {
            this.client_message_id = str;
            return this;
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

        public Builder message_type(Integer num) {
            this.message_type = num;
            return this;
        }

        public Builder ticket(String str) {
            this.ticket = str;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder mentioned_users(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.mentioned_users = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.content = this.content;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.message_type = this.message_type;
        builder.ticket = this.ticket;
        builder.client_message_id = this.client_message_id;
        builder.mentioned_users = Internal.copyOf("mentioned_users", this.mentioned_users);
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
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.content;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode9 = (((i4 + iHashCode4) * 37) + this.ext.hashCode()) * 37;
            Integer num2 = this.message_type;
            if (num2 != null) {
                iHashCode5 = num2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (iHashCode9 + iHashCode5) * 37;
            String str3 = this.ticket;
            if (str3 != null) {
                iHashCode6 = str3.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i6 = (i5 + iHashCode6) * 37;
            String str4 = this.client_message_id;
            if (str4 != null) {
                iHashCode8 = str4.hashCode();
            }
            int iHashCode10 = ((i6 + iHashCode8) * 37) + this.mentioned_users.hashCode();
            this.hashCode = iHashCode10;
            return iHashCode10;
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.message_type != null) {
            sb.append(", message_type=");
            sb.append(this.message_type);
        }
        if (this.ticket != null) {
            sb.append(", ticket=");
            sb.append(this.ticket);
        }
        if (this.client_message_id != null) {
            sb.append(", client_message_id=");
            sb.append(this.client_message_id);
        }
        if (!this.mentioned_users.isEmpty()) {
            sb.append(", mentioned_users=");
            sb.append(this.mentioned_users);
        }
        sb.replace(0, 2, "BroadcastSendMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastSendMessageRequestBody)) {
            return false;
        }
        BroadcastSendMessageRequestBody broadcastSendMessageRequestBody = (BroadcastSendMessageRequestBody) obj;
        if (unknownFields().equals(broadcastSendMessageRequestBody.unknownFields()) && Internal.equals(this.conversation_id, broadcastSendMessageRequestBody.conversation_id) && Internal.equals(this.conversation_type, broadcastSendMessageRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, broadcastSendMessageRequestBody.conversation_short_id) && Internal.equals(this.content, broadcastSendMessageRequestBody.content) && this.ext.equals(broadcastSendMessageRequestBody.ext) && Internal.equals(this.message_type, broadcastSendMessageRequestBody.message_type) && Internal.equals(this.ticket, broadcastSendMessageRequestBody.ticket) && Internal.equals(this.client_message_id, broadcastSendMessageRequestBody.client_message_id) && this.mentioned_users.equals(broadcastSendMessageRequestBody.mentioned_users)) {
            return true;
        }
        return false;
    }

    public BroadcastSendMessageRequestBody(String str, Integer num, Long l, String str2, Map<String, String> map, Integer num2, String str3, String str4, List<Long> list) {
        this(str, num, l, str2, map, num2, str3, str4, list, ByteString.EMPTY);
    }

    public BroadcastSendMessageRequestBody(String str, Integer num, Long l, String str2, Map<String, String> map, Integer num2, String str3, String str4, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.content = str2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.message_type = num2;
        this.ticket = str3;
        this.client_message_id = str4;
        this.mentioned_users = Internal.immutableCopyOf("mentioned_users", list);
    }
}
