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
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class GetCmdMessageRangeResponseBody extends Message<GetCmdMessageRangeResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cmd_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 6)
    public final Long cmd_message_chain_v2_index;

    @WireField(adapter = "com.bytedance.im.core.proto.Direction#ADAPTER", tag = 3)
    public final Direction direction;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageBody#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public final List<MessageBody> messages;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long next_cmd_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 7)
    public final Long next_cmd_message_chain_v2_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long size;
    public static final ProtoAdapter<GetCmdMessageRangeResponseBody> ADAPTER = new ProtoAdapter_GetCmdMessageRangeResponseBody();
    public static final Long DEFAULT_CMD_INDEX_V2 = 0L;
    public static final Long DEFAULT_SIZE = 0L;
    public static final Direction DEFAULT_DIRECTION = Direction.ASC;
    public static final Long DEFAULT_NEXT_CMD_INDEX_V2 = 0L;
    public static final Long DEFAULT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;
    public static final Long DEFAULT_NEXT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;

    public static final class ProtoAdapter_GetCmdMessageRangeResponseBody extends ProtoAdapter<GetCmdMessageRangeResponseBody> {
        public ProtoAdapter_GetCmdMessageRangeResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCmdMessageRangeResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageRangeResponseBody redact(GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody) {
            Builder builderNewBuilder = getCmdMessageRangeResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.messages, MessageBody.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getCmdMessageRangeResponseBody.cmd_index_v2) + protoAdapter.encodedSizeWithTag(2, getCmdMessageRangeResponseBody.size) + Direction.ADAPTER.encodedSizeWithTag(3, getCmdMessageRangeResponseBody.direction) + MessageBody.ADAPTER.asRepeated().encodedSizeWithTag(4, getCmdMessageRangeResponseBody.messages) + protoAdapter.encodedSizeWithTag(5, getCmdMessageRangeResponseBody.next_cmd_index_v2) + protoAdapter.encodedSizeWithTag(6, getCmdMessageRangeResponseBody.cmd_message_chain_v2_index) + protoAdapter.encodedSizeWithTag(7, getCmdMessageRangeResponseBody.next_cmd_message_chain_v2_index) + getCmdMessageRangeResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageRangeResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.cmd_index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.size(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 3:
                            try {
                                builder.direction(Direction.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get111", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 4:
                            builder.messages.add(MessageBody.ADAPTER.decode(protoReader));
                            break;
                        case 5:
                            builder.next_cmd_index_v2(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 7:
                            builder.next_cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getCmdMessageRangeResponseBody.cmd_index_v2);
            protoAdapter.encodeWithTag(protoWriter, 2, getCmdMessageRangeResponseBody.size);
            Direction.ADAPTER.encodeWithTag(protoWriter, 3, getCmdMessageRangeResponseBody.direction);
            MessageBody.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, getCmdMessageRangeResponseBody.messages);
            protoAdapter.encodeWithTag(protoWriter, 5, getCmdMessageRangeResponseBody.next_cmd_index_v2);
            protoAdapter.encodeWithTag(protoWriter, 6, getCmdMessageRangeResponseBody.cmd_message_chain_v2_index);
            protoAdapter.encodeWithTag(protoWriter, 7, getCmdMessageRangeResponseBody.next_cmd_message_chain_v2_index);
            protoWriter.writeBytes(getCmdMessageRangeResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCmdMessageRangeResponseBody, Builder> {
        public Long cmd_index_v2;
        public Long cmd_message_chain_v2_index;
        public Direction direction;
        public List<MessageBody> messages = Internal.newMutableList();
        public Long next_cmd_index_v2;
        public Long next_cmd_message_chain_v2_index;
        public Long size;

        @Override // com.squareup.wire.Message.Builder
        public GetCmdMessageRangeResponseBody build() {
            return new GetCmdMessageRangeResponseBody(this.cmd_index_v2, this.size, this.direction, this.messages, this.next_cmd_index_v2, this.cmd_message_chain_v2_index, this.next_cmd_message_chain_v2_index, buildUnknownFields());
        }

        public Builder cmd_index_v2(Long l) {
            this.cmd_index_v2 = l;
            return this;
        }

        public Builder cmd_message_chain_v2_index(Long l) {
            this.cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder direction(Direction direction) {
            this.direction = direction;
            return this;
        }

        public Builder next_cmd_index_v2(Long l) {
            this.next_cmd_index_v2 = l;
            return this;
        }

        public Builder next_cmd_message_chain_v2_index(Long l) {
            this.next_cmd_message_chain_v2_index = l;
            return this;
        }

        public Builder size(Long l) {
            this.size = l;
            return this;
        }

        public Builder messages(List<MessageBody> list) {
            Internal.checkElementsNotNull(list);
            this.messages = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd_index_v2 = this.cmd_index_v2;
        builder.size = this.size;
        builder.direction = this.direction;
        builder.messages = Internal.copyOf("messages", this.messages);
        builder.next_cmd_index_v2 = this.next_cmd_index_v2;
        builder.cmd_message_chain_v2_index = this.cmd_message_chain_v2_index;
        builder.next_cmd_message_chain_v2_index = this.next_cmd_message_chain_v2_index;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode6 = unknownFields().hashCode() * 37;
            Long l = this.cmd_index_v2;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Long l2 = this.size;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Direction direction = this.direction;
            if (direction != null) {
                iHashCode3 = direction.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int iHashCode8 = (((i3 + iHashCode3) * 37) + this.messages.hashCode()) * 37;
            Long l3 = this.next_cmd_index_v2;
            if (l3 != null) {
                iHashCode4 = l3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i4 = (iHashCode8 + iHashCode4) * 37;
            Long l4 = this.cmd_message_chain_v2_index;
            if (l4 != null) {
                iHashCode5 = l4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i5 = (i4 + iHashCode5) * 37;
            Long l5 = this.next_cmd_message_chain_v2_index;
            if (l5 != null) {
                iHashCode7 = l5.hashCode();
            }
            int i6 = i5 + iHashCode7;
            this.hashCode = i6;
            return i6;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cmd_index_v2 != null) {
            sb.append(", cmd_index_v2=");
            sb.append(this.cmd_index_v2);
        }
        if (this.size != null) {
            sb.append(", size=");
            sb.append(this.size);
        }
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        if (!this.messages.isEmpty()) {
            sb.append(", messages=");
            sb.append(this.messages);
        }
        if (this.next_cmd_index_v2 != null) {
            sb.append(", next_cmd_index_v2=");
            sb.append(this.next_cmd_index_v2);
        }
        if (this.cmd_message_chain_v2_index != null) {
            sb.append(", cmd_message_chain_v2_index=");
            sb.append(this.cmd_message_chain_v2_index);
        }
        if (this.next_cmd_message_chain_v2_index != null) {
            sb.append(", next_cmd_message_chain_v2_index=");
            sb.append(this.next_cmd_message_chain_v2_index);
        }
        sb.replace(0, 2, "GetCmdMessageRangeResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCmdMessageRangeResponseBody)) {
            return false;
        }
        GetCmdMessageRangeResponseBody getCmdMessageRangeResponseBody = (GetCmdMessageRangeResponseBody) obj;
        if (unknownFields().equals(getCmdMessageRangeResponseBody.unknownFields()) && Internal.equals(this.cmd_index_v2, getCmdMessageRangeResponseBody.cmd_index_v2) && Internal.equals(this.size, getCmdMessageRangeResponseBody.size) && Internal.equals(this.direction, getCmdMessageRangeResponseBody.direction) && this.messages.equals(getCmdMessageRangeResponseBody.messages) && Internal.equals(this.next_cmd_index_v2, getCmdMessageRangeResponseBody.next_cmd_index_v2) && Internal.equals(this.cmd_message_chain_v2_index, getCmdMessageRangeResponseBody.cmd_message_chain_v2_index) && Internal.equals(this.next_cmd_message_chain_v2_index, getCmdMessageRangeResponseBody.next_cmd_message_chain_v2_index)) {
            return true;
        }
        return false;
    }

    public GetCmdMessageRangeResponseBody(Long l, Long l2, Direction direction, List<MessageBody> list, Long l3, Long l4, Long l5) {
        this(l, l2, direction, list, l3, l4, l5, ByteString.EMPTY);
    }

    public GetCmdMessageRangeResponseBody(Long l, Long l2, Direction direction, List<MessageBody> list, Long l3, Long l4, Long l5, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd_index_v2 = l;
        this.size = l2;
        this.direction = direction;
        this.messages = Internal.immutableCopyOf("messages", list);
        this.next_cmd_index_v2 = l3;
        this.cmd_message_chain_v2_index = l4;
        this.next_cmd_message_chain_v2_index = l5;
    }
}
