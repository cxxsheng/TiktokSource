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
public final class GetTicketRequestBody extends Message<GetTicketRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conversation_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", tag = 2)
    public final ConversationType conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 6)
    public final Integer customed_conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 10)
    public final Map<String, String> ext;

    @WireField(adapter = "com.bytedance.im.core.proto.TicketType#ADAPTER", tag = 1)
    public final TicketType ticket_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long to_id;
    public static final ProtoAdapter<GetTicketRequestBody> ADAPTER = new ProtoAdapter_GetTicketRequestBody();
    public static final TicketType DEFAULT_TICKET_TYPE = TicketType.TICKET_TYPE_APP;
    public static final ConversationType DEFAULT_CONVERSATION_TYPE = ConversationType.ONE_TO_ONE_CHAT;
    public static final Long DEFAULT_TO_ID = 0L;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CUSTOMED_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_GetTicketRequestBody extends ProtoAdapter<GetTicketRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_GetTicketRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetTicketRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetTicketRequestBody redact(GetTicketRequestBody getTicketRequestBody) {
            Builder builderNewBuilder = getTicketRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetTicketRequestBody getTicketRequestBody) {
            int iEncodedSizeWithTag = TicketType.ADAPTER.encodedSizeWithTag(1, getTicketRequestBody.ticket_type) + ConversationType.ADAPTER.encodedSizeWithTag(2, getTicketRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(4, getTicketRequestBody.to_id) + protoAdapter.encodedSizeWithTag(5, getTicketRequestBody.conversation_short_id) + this.ext.encodedSizeWithTag(10, getTicketRequestBody.ext) + ProtoAdapter.INT32.encodedSizeWithTag(6, getTicketRequestBody.customed_conversation_type) + getTicketRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetTicketRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 4) {
                                if (iNextTag != 5) {
                                    if (iNextTag != 6) {
                                        if (iNextTag != 10) {
                                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                        } else {
                                            builder.ext.putAll(this.ext.decode(protoReader));
                                        }
                                    } else {
                                        builder.customed_conversation_type(ProtoAdapter.INT32.decode(protoReader));
                                    }
                                } else {
                                    builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.to_id(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            try {
                                builder.conversation_type(ConversationType.ADAPTER.decode(protoReader));
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get24", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                            }
                        }
                    } else {
                        try {
                            builder.ticket_type(TicketType.ADAPTER.decode(protoReader));
                        } catch (ProtoAdapter.EnumConstantNotFoundException e2) {
                            CatcherTrace.reportThrowable(e2, "c.b.i.co.pro2.get24", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                            builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e2.value));
                        }
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetTicketRequestBody getTicketRequestBody) {
            TicketType.ADAPTER.encodeWithTag(protoWriter, 1, getTicketRequestBody.ticket_type);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 2, getTicketRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 4, getTicketRequestBody.to_id);
            protoAdapter.encodeWithTag(protoWriter, 5, getTicketRequestBody.conversation_short_id);
            this.ext.encodeWithTag(protoWriter, 10, getTicketRequestBody.ext);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 6, getTicketRequestBody.customed_conversation_type);
            protoWriter.writeBytes(getTicketRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetTicketRequestBody, Builder> {
        public Long conversation_short_id;
        public ConversationType conversation_type;
        public Integer customed_conversation_type;
        public Map<String, String> ext = Internal.newMutableMap();
        public TicketType ticket_type;
        public Long to_id;

        @Override // com.squareup.wire.Message.Builder
        public GetTicketRequestBody build() {
            return new GetTicketRequestBody(this.ticket_type, this.conversation_type, this.to_id, this.conversation_short_id, this.ext, this.customed_conversation_type, buildUnknownFields());
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(ConversationType conversationType) {
            this.conversation_type = conversationType;
            return this;
        }

        public Builder customed_conversation_type(Integer num) {
            this.customed_conversation_type = num;
            return this;
        }

        public Builder ticket_type(TicketType ticketType) {
            this.ticket_type = ticketType;
            return this;
        }

        public Builder to_id(Long l) {
            this.to_id = l;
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
        builder.ticket_type = this.ticket_type;
        builder.conversation_type = this.conversation_type;
        builder.to_id = this.to_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.customed_conversation_type = this.customed_conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            TicketType ticketType = this.ticket_type;
            int iHashCode6 = 0;
            if (ticketType != null) {
                iHashCode = ticketType.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            ConversationType conversationType = this.conversation_type;
            if (conversationType != null) {
                iHashCode2 = conversationType.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.to_id;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.conversation_short_id;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int iHashCode7 = (((i4 + iHashCode4) * 37) + this.ext.hashCode()) * 37;
            Integer num = this.customed_conversation_type;
            if (num != null) {
                iHashCode6 = num.hashCode();
            }
            int i5 = iHashCode7 + iHashCode6;
            this.hashCode = i5;
            return i5;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.ticket_type != null) {
            sb.append(", ticket_type=");
            sb.append(this.ticket_type);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.to_id != null) {
            sb.append(", to_id=");
            sb.append(this.to_id);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.customed_conversation_type != null) {
            sb.append(", customed_conversation_type=");
            sb.append(this.customed_conversation_type);
        }
        sb.replace(0, 2, "GetTicketRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetTicketRequestBody)) {
            return false;
        }
        GetTicketRequestBody getTicketRequestBody = (GetTicketRequestBody) obj;
        if (unknownFields().equals(getTicketRequestBody.unknownFields()) && Internal.equals(this.ticket_type, getTicketRequestBody.ticket_type) && Internal.equals(this.conversation_type, getTicketRequestBody.conversation_type) && Internal.equals(this.to_id, getTicketRequestBody.to_id) && Internal.equals(this.conversation_short_id, getTicketRequestBody.conversation_short_id) && this.ext.equals(getTicketRequestBody.ext) && Internal.equals(this.customed_conversation_type, getTicketRequestBody.customed_conversation_type)) {
            return true;
        }
        return false;
    }

    public GetTicketRequestBody(TicketType ticketType, ConversationType conversationType, Long l, Long l2, Map<String, String> map, Integer num) {
        this(ticketType, conversationType, l, l2, map, num, ByteString.EMPTY);
    }

    public GetTicketRequestBody(TicketType ticketType, ConversationType conversationType, Long l, Long l2, Map<String, String> map, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.ticket_type = ticketType;
        this.conversation_type = conversationType;
        this.to_id = l;
        this.conversation_short_id = l2;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.customed_conversation_type = num;
    }
}
