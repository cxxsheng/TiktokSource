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
public final class MassConversationMessageWithoutCommandRequestBody extends Message<MassConversationMessageWithoutCommandRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageDirection#ADAPTER", tag = 6)
    public final MessageDirection direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long index_in_conversation_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long limit;
    public static final ProtoAdapter<MassConversationMessageWithoutCommandRequestBody> ADAPTER = new ProtoAdapter_MassConversationMessageWithoutCommandRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final MessageDirection DEFAULT_DIRECTION = MessageDirection.OLDER;

    public static final class ProtoAdapter_MassConversationMessageWithoutCommandRequestBody extends ProtoAdapter<MassConversationMessageWithoutCommandRequestBody> {
        public ProtoAdapter_MassConversationMessageWithoutCommandRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MassConversationMessageWithoutCommandRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MassConversationMessageWithoutCommandRequestBody redact(MassConversationMessageWithoutCommandRequestBody massConversationMessageWithoutCommandRequestBody) {
            Builder builderNewBuilder = massConversationMessageWithoutCommandRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MassConversationMessageWithoutCommandRequestBody massConversationMessageWithoutCommandRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, massConversationMessageWithoutCommandRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, massConversationMessageWithoutCommandRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, massConversationMessageWithoutCommandRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, massConversationMessageWithoutCommandRequestBody.index_in_conversation_v2) + protoAdapter.encodedSizeWithTag(5, massConversationMessageWithoutCommandRequestBody.limit) + MessageDirection.ADAPTER.encodedSizeWithTag(6, massConversationMessageWithoutCommandRequestBody.direction) + massConversationMessageWithoutCommandRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MassConversationMessageWithoutCommandRequestBody decode(ProtoReader protoReader) {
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
                            builder.index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            try {
                                builder.direction(MessageDirection.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.mas5", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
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
        public void encode(ProtoWriter protoWriter, MassConversationMessageWithoutCommandRequestBody massConversationMessageWithoutCommandRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, massConversationMessageWithoutCommandRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, massConversationMessageWithoutCommandRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, massConversationMessageWithoutCommandRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, massConversationMessageWithoutCommandRequestBody.index_in_conversation_v2);
            protoAdapter.encodeWithTag(protoWriter, 5, massConversationMessageWithoutCommandRequestBody.limit);
            MessageDirection.ADAPTER.encodeWithTag(protoWriter, 6, massConversationMessageWithoutCommandRequestBody.direction);
            protoWriter.writeBytes(massConversationMessageWithoutCommandRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MassConversationMessageWithoutCommandRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public MessageDirection direction;
        public Long index_in_conversation_v2;
        public Long limit;

        @Override // com.squareup.wire.Message.Builder
        public MassConversationMessageWithoutCommandRequestBody build() {
            Long l = this.index_in_conversation_v2;
            if (l != null && this.limit != null) {
                return new MassConversationMessageWithoutCommandRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.index_in_conversation_v2, this.limit, this.direction, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "index_in_conversation_v2", this.limit, "limit");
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

        public Builder direction(MessageDirection messageDirection) {
            this.direction = messageDirection;
            return this;
        }

        public Builder index_in_conversation_v2(Long l) {
            this.index_in_conversation_v2 = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.index_in_conversation_v2 = this.index_in_conversation_v2;
        builder.limit = this.limit;
        builder.direction = this.direction;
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
            int iHashCode6 = (((((i3 + iHashCode3) * 37) + this.index_in_conversation_v2.hashCode()) * 37) + this.limit.hashCode()) * 37;
            MessageDirection messageDirection = this.direction;
            if (messageDirection != null) {
                iHashCode5 = messageDirection.hashCode();
            }
            int i4 = iHashCode6 + iHashCode5;
            this.hashCode = i4;
            return i4;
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
        sb.append(", index_in_conversation_v2=");
        sb.append(this.index_in_conversation_v2);
        sb.append(", limit=");
        sb.append(this.limit);
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        sb.replace(0, 2, "MassConversationMessageWithoutCommandRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MassConversationMessageWithoutCommandRequestBody)) {
            return false;
        }
        MassConversationMessageWithoutCommandRequestBody massConversationMessageWithoutCommandRequestBody = (MassConversationMessageWithoutCommandRequestBody) obj;
        if (unknownFields().equals(massConversationMessageWithoutCommandRequestBody.unknownFields()) && Internal.equals(this.conversation_id, massConversationMessageWithoutCommandRequestBody.conversation_id) && Internal.equals(this.conversation_type, massConversationMessageWithoutCommandRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, massConversationMessageWithoutCommandRequestBody.conversation_short_id) && this.index_in_conversation_v2.equals(massConversationMessageWithoutCommandRequestBody.index_in_conversation_v2) && this.limit.equals(massConversationMessageWithoutCommandRequestBody.limit) && Internal.equals(this.direction, massConversationMessageWithoutCommandRequestBody.direction)) {
            return true;
        }
        return false;
    }

    public MassConversationMessageWithoutCommandRequestBody(String str, Integer num, Long l, Long l2, Long l3, MessageDirection messageDirection) {
        this(str, num, l, l2, l3, messageDirection, ByteString.EMPTY);
    }

    public MassConversationMessageWithoutCommandRequestBody(String str, Integer num, Long l, Long l2, Long l3, MessageDirection messageDirection, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.index_in_conversation_v2 = l2;
        this.limit = l3;
        this.direction = messageDirection;
    }
}
