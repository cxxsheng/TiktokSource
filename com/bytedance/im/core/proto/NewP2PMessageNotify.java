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
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class NewP2PMessageNotify extends Message<NewP2PMessageNotify, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 8)
    public final String content;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 10)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 9)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer message_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String sec_sender;

    @WireField(adapter = "com.bytedance.im.core.proto.SendType#ADAPTER", tag = 1)
    public final SendType send_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long sender;
    public static final ProtoAdapter<NewP2PMessageNotify> ADAPTER = new ProtoAdapter_NewP2PMessageNotify();
    public static final SendType DEFAULT_SEND_TYPE = SendType.BY_CONVERSATION;
    public static final Long DEFAULT_SENDER = 0L;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Integer DEFAULT_MESSAGE_TYPE = 0;
    public static final Long DEFAULT_CREATE_TIME = 0L;

    public static final class ProtoAdapter_NewP2PMessageNotify extends ProtoAdapter<NewP2PMessageNotify> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_NewP2PMessageNotify() {
            super(FieldEncoding.LENGTH_DELIMITED, NewP2PMessageNotify.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public NewP2PMessageNotify redact(NewP2PMessageNotify newP2PMessageNotify) {
            Builder builderNewBuilder = newP2PMessageNotify.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(NewP2PMessageNotify newP2PMessageNotify) {
            int iEncodedSizeWithTag = SendType.ADAPTER.encodedSizeWithTag(1, newP2PMessageNotify.send_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, newP2PMessageNotify.sender);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, newP2PMessageNotify.sec_sender) + protoAdapter2.encodedSizeWithTag(4, newP2PMessageNotify.conversation_id) + protoAdapter.encodedSizeWithTag(5, newP2PMessageNotify.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(6, newP2PMessageNotify.conversation_type) + protoAdapter3.encodedSizeWithTag(7, newP2PMessageNotify.message_type) + protoAdapter2.encodedSizeWithTag(8, newP2PMessageNotify.content) + this.ext.encodedSizeWithTag(9, newP2PMessageNotify.ext) + protoAdapter.encodedSizeWithTag(10, newP2PMessageNotify.create_time) + newP2PMessageNotify.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public NewP2PMessageNotify decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            try {
                                builder.send_type(SendType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.new73", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 2:
                            builder.sender(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            builder.sec_sender(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 4:
                            builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 5:
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 7:
                            builder.message_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 8:
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 9:
                            builder.ext.putAll(this.ext.decode(protoReader));
                            break;
                        case 10:
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, NewP2PMessageNotify newP2PMessageNotify) {
            SendType.ADAPTER.encodeWithTag(protoWriter, 1, newP2PMessageNotify.send_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, newP2PMessageNotify.sender);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, newP2PMessageNotify.sec_sender);
            protoAdapter2.encodeWithTag(protoWriter, 4, newP2PMessageNotify.conversation_id);
            protoAdapter.encodeWithTag(protoWriter, 5, newP2PMessageNotify.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter3 = ProtoAdapter.INT32;
            protoAdapter3.encodeWithTag(protoWriter, 6, newP2PMessageNotify.conversation_type);
            protoAdapter3.encodeWithTag(protoWriter, 7, newP2PMessageNotify.message_type);
            protoAdapter2.encodeWithTag(protoWriter, 8, newP2PMessageNotify.content);
            this.ext.encodeWithTag(protoWriter, 9, newP2PMessageNotify.ext);
            protoAdapter.encodeWithTag(protoWriter, 10, newP2PMessageNotify.create_time);
            protoWriter.writeBytes(newP2PMessageNotify.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<NewP2PMessageNotify, Builder> {
        public String content;
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long create_time;
        public Map<String, String> ext = Internal.newMutableMap();
        public Integer message_type;
        public String sec_sender;
        public SendType send_type;
        public Long sender;

        @Override // com.squareup.wire.Message.Builder
        public NewP2PMessageNotify build() {
            return new NewP2PMessageNotify(this.send_type, this.sender, this.sec_sender, this.conversation_id, this.conversation_short_id, this.conversation_type, this.message_type, this.content, this.ext, this.create_time, buildUnknownFields());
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

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder message_type(Integer num) {
            this.message_type = num;
            return this;
        }

        public Builder sec_sender(String str) {
            this.sec_sender = str;
            return this;
        }

        public Builder send_type(SendType sendType) {
            this.send_type = sendType;
            return this;
        }

        public Builder sender(Long l) {
            this.sender = l;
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
        builder.send_type = this.send_type;
        builder.sender = this.sender;
        builder.sec_sender = this.sec_sender;
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.message_type = this.message_type;
        builder.content = this.content;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.create_time = this.create_time;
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
        int iHashCode7;
        int iHashCode8;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode9 = unknownFields().hashCode() * 37;
            SendType sendType = this.send_type;
            int iHashCode10 = 0;
            if (sendType != null) {
                iHashCode = sendType.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode9 + iHashCode) * 37;
            Long l = this.sender;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.sec_sender;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.conversation_id;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.conversation_short_id;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode6 = num.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num2 = this.message_type;
            if (num2 != null) {
                iHashCode7 = num2.hashCode();
            } else {
                iHashCode7 = 0;
            }
            int i8 = (i7 + iHashCode7) * 37;
            String str3 = this.content;
            if (str3 != null) {
                iHashCode8 = str3.hashCode();
            } else {
                iHashCode8 = 0;
            }
            int iHashCode11 = (((i8 + iHashCode8) * 37) + this.ext.hashCode()) * 37;
            Long l3 = this.create_time;
            if (l3 != null) {
                iHashCode10 = l3.hashCode();
            }
            int i9 = iHashCode11 + iHashCode10;
            this.hashCode = i9;
            return i9;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.send_type != null) {
            sb.append(", send_type=");
            sb.append(this.send_type);
        }
        if (this.sender != null) {
            sb.append(", sender=");
            sb.append(this.sender);
        }
        if (this.sec_sender != null) {
            sb.append(", sec_sender=");
            sb.append(this.sec_sender);
        }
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
        if (this.message_type != null) {
            sb.append(", message_type=");
            sb.append(this.message_type);
        }
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        sb.replace(0, 2, "NewP2PMessageNotify{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NewP2PMessageNotify)) {
            return false;
        }
        NewP2PMessageNotify newP2PMessageNotify = (NewP2PMessageNotify) obj;
        if (unknownFields().equals(newP2PMessageNotify.unknownFields()) && Internal.equals(this.send_type, newP2PMessageNotify.send_type) && Internal.equals(this.sender, newP2PMessageNotify.sender) && Internal.equals(this.sec_sender, newP2PMessageNotify.sec_sender) && Internal.equals(this.conversation_id, newP2PMessageNotify.conversation_id) && Internal.equals(this.conversation_short_id, newP2PMessageNotify.conversation_short_id) && Internal.equals(this.conversation_type, newP2PMessageNotify.conversation_type) && Internal.equals(this.message_type, newP2PMessageNotify.message_type) && Internal.equals(this.content, newP2PMessageNotify.content) && this.ext.equals(newP2PMessageNotify.ext) && Internal.equals(this.create_time, newP2PMessageNotify.create_time)) {
            return true;
        }
        return false;
    }

    public NewP2PMessageNotify(SendType sendType, Long l, String str, String str2, Long l2, Integer num, Integer num2, String str3, Map<String, String> map, Long l3) {
        this(sendType, l, str, str2, l2, num, num2, str3, map, l3, ByteString.EMPTY);
    }

    public NewP2PMessageNotify(SendType sendType, Long l, String str, String str2, Long l2, Integer num, Integer num2, String str3, Map<String, String> map, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.send_type = sendType;
        this.sender = l;
        this.sec_sender = str;
        this.conversation_id = str2;
        this.conversation_short_id = l2;
        this.conversation_type = num;
        this.message_type = num2;
        this.content = str3;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.create_time = l3;
    }
}
