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
public final class GetMessageInfoByIndexV2RangeRequestBody extends Message<GetMessageInfoByIndexV2RangeRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageDirection#ADAPTER", tag = 6)
    public final MessageDirection direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long max_index_in_conversation_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long min_index_in_conversation_v2;
    public static final ProtoAdapter<GetMessageInfoByIndexV2RangeRequestBody> ADAPTER = new ProtoAdapter_GetMessageInfoByIndexV2RangeRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_MIN_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final Long DEFAULT_MAX_INDEX_IN_CONVERSATION_V2 = 0L;
    public static final MessageDirection DEFAULT_DIRECTION = MessageDirection.OLDER;

    public static final class ProtoAdapter_GetMessageInfoByIndexV2RangeRequestBody extends ProtoAdapter<GetMessageInfoByIndexV2RangeRequestBody> {
        public ProtoAdapter_GetMessageInfoByIndexV2RangeRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetMessageInfoByIndexV2RangeRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageInfoByIndexV2RangeRequestBody redact(GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBody) {
            Builder builderNewBuilder = getMessageInfoByIndexV2RangeRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getMessageInfoByIndexV2RangeRequestBody.conversation_id) + ProtoAdapter.INT32.encodedSizeWithTag(2, getMessageInfoByIndexV2RangeRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, getMessageInfoByIndexV2RangeRequestBody.conversation_short_id) + protoAdapter.encodedSizeWithTag(4, getMessageInfoByIndexV2RangeRequestBody.min_index_in_conversation_v2) + protoAdapter.encodedSizeWithTag(5, getMessageInfoByIndexV2RangeRequestBody.max_index_in_conversation_v2) + MessageDirection.ADAPTER.encodedSizeWithTag(6, getMessageInfoByIndexV2RangeRequestBody.direction) + getMessageInfoByIndexV2RangeRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetMessageInfoByIndexV2RangeRequestBody decode(ProtoReader protoReader) {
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
                            builder.min_index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.max_index_in_conversation_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            try {
                                builder.direction(MessageDirection.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get103", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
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
        public void encode(ProtoWriter protoWriter, GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getMessageInfoByIndexV2RangeRequestBody.conversation_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, getMessageInfoByIndexV2RangeRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 3, getMessageInfoByIndexV2RangeRequestBody.conversation_short_id);
            protoAdapter.encodeWithTag(protoWriter, 4, getMessageInfoByIndexV2RangeRequestBody.min_index_in_conversation_v2);
            protoAdapter.encodeWithTag(protoWriter, 5, getMessageInfoByIndexV2RangeRequestBody.max_index_in_conversation_v2);
            MessageDirection.ADAPTER.encodeWithTag(protoWriter, 6, getMessageInfoByIndexV2RangeRequestBody.direction);
            protoWriter.writeBytes(getMessageInfoByIndexV2RangeRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetMessageInfoByIndexV2RangeRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public MessageDirection direction;
        public Long max_index_in_conversation_v2;
        public Long min_index_in_conversation_v2;

        @Override // com.squareup.wire.Message.Builder
        public GetMessageInfoByIndexV2RangeRequestBody build() {
            Long l = this.min_index_in_conversation_v2;
            if (l != null && this.max_index_in_conversation_v2 != null) {
                return new GetMessageInfoByIndexV2RangeRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.min_index_in_conversation_v2, this.max_index_in_conversation_v2, this.direction, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "min_index_in_conversation_v2", this.max_index_in_conversation_v2, "max_index_in_conversation_v2");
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

        public Builder max_index_in_conversation_v2(Long l) {
            this.max_index_in_conversation_v2 = l;
            return this;
        }

        public Builder min_index_in_conversation_v2(Long l) {
            this.min_index_in_conversation_v2 = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.min_index_in_conversation_v2 = this.min_index_in_conversation_v2;
        builder.max_index_in_conversation_v2 = this.max_index_in_conversation_v2;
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
            int iHashCode6 = (((((i3 + iHashCode3) * 37) + this.min_index_in_conversation_v2.hashCode()) * 37) + this.max_index_in_conversation_v2.hashCode()) * 37;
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
        sb.append(", min_index_in_conversation_v2=");
        sb.append(this.min_index_in_conversation_v2);
        sb.append(", max_index_in_conversation_v2=");
        sb.append(this.max_index_in_conversation_v2);
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        sb.replace(0, 2, "GetMessageInfoByIndexV2RangeRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetMessageInfoByIndexV2RangeRequestBody)) {
            return false;
        }
        GetMessageInfoByIndexV2RangeRequestBody getMessageInfoByIndexV2RangeRequestBody = (GetMessageInfoByIndexV2RangeRequestBody) obj;
        if (unknownFields().equals(getMessageInfoByIndexV2RangeRequestBody.unknownFields()) && Internal.equals(this.conversation_id, getMessageInfoByIndexV2RangeRequestBody.conversation_id) && Internal.equals(this.conversation_type, getMessageInfoByIndexV2RangeRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, getMessageInfoByIndexV2RangeRequestBody.conversation_short_id) && this.min_index_in_conversation_v2.equals(getMessageInfoByIndexV2RangeRequestBody.min_index_in_conversation_v2) && this.max_index_in_conversation_v2.equals(getMessageInfoByIndexV2RangeRequestBody.max_index_in_conversation_v2) && Internal.equals(this.direction, getMessageInfoByIndexV2RangeRequestBody.direction)) {
            return true;
        }
        return false;
    }

    public GetMessageInfoByIndexV2RangeRequestBody(String str, Integer num, Long l, Long l2, Long l3, MessageDirection messageDirection) {
        this(str, num, l, l2, l3, messageDirection, ByteString.EMPTY);
    }

    public GetMessageInfoByIndexV2RangeRequestBody(String str, Integer num, Long l, Long l2, Long l3, MessageDirection messageDirection, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.min_index_in_conversation_v2 = l2;
        this.max_index_in_conversation_v2 = l3;
        this.direction = messageDirection;
    }
}
