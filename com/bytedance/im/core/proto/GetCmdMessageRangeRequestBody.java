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
public final class GetCmdMessageRangeRequestBody extends Message<GetCmdMessageRangeRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cmd_index_v2;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cmd_message_chain_v2_index;

    @WireField(adapter = "com.bytedance.im.core.proto.Direction#ADAPTER", tag = 3)
    public final Direction direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long size;
    public static final ProtoAdapter<GetCmdMessageRangeRequestBody> ADAPTER = new ProtoAdapter_GetCmdMessageRangeRequestBody();
    public static final Long DEFAULT_CMD_INDEX_V2 = 0L;
    public static final Long DEFAULT_SIZE = 0L;
    public static final Direction DEFAULT_DIRECTION = Direction.ASC;
    public static final Long DEFAULT_CMD_MESSAGE_CHAIN_V2_INDEX = 0L;

    public static final class ProtoAdapter_GetCmdMessageRangeRequestBody extends ProtoAdapter<GetCmdMessageRangeRequestBody> {
        public ProtoAdapter_GetCmdMessageRangeRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCmdMessageRangeRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageRangeRequestBody redact(GetCmdMessageRangeRequestBody getCmdMessageRangeRequestBody) {
            Builder builderNewBuilder = getCmdMessageRangeRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCmdMessageRangeRequestBody getCmdMessageRangeRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getCmdMessageRangeRequestBody.cmd_index_v2) + protoAdapter.encodedSizeWithTag(2, getCmdMessageRangeRequestBody.size) + Direction.ADAPTER.encodedSizeWithTag(3, getCmdMessageRangeRequestBody.direction) + protoAdapter.encodedSizeWithTag(4, getCmdMessageRangeRequestBody.cmd_message_chain_v2_index) + getCmdMessageRangeRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageRangeRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.cmd_message_chain_v2_index(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                try {
                                    builder.direction(Direction.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get77", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            builder.size(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.cmd_index_v2(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCmdMessageRangeRequestBody getCmdMessageRangeRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getCmdMessageRangeRequestBody.cmd_index_v2);
            protoAdapter.encodeWithTag(protoWriter, 2, getCmdMessageRangeRequestBody.size);
            Direction.ADAPTER.encodeWithTag(protoWriter, 3, getCmdMessageRangeRequestBody.direction);
            protoAdapter.encodeWithTag(protoWriter, 4, getCmdMessageRangeRequestBody.cmd_message_chain_v2_index);
            protoWriter.writeBytes(getCmdMessageRangeRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCmdMessageRangeRequestBody, Builder> {
        public Long cmd_index_v2;
        public Long cmd_message_chain_v2_index;
        public Direction direction;
        public Long size;

        @Override // com.squareup.wire.Message.Builder
        public GetCmdMessageRangeRequestBody build() {
            return new GetCmdMessageRangeRequestBody(this.cmd_index_v2, this.size, this.direction, this.cmd_message_chain_v2_index, buildUnknownFields());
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

        public Builder size(Long l) {
            this.size = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd_index_v2 = this.cmd_index_v2;
        builder.size = this.size;
        builder.direction = this.direction;
        builder.cmd_message_chain_v2_index = this.cmd_message_chain_v2_index;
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
            Long l = this.cmd_index_v2;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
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
            int i4 = (i3 + iHashCode3) * 37;
            Long l3 = this.cmd_message_chain_v2_index;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            }
            int i5 = i4 + iHashCode5;
            this.hashCode = i5;
            return i5;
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
        if (this.cmd_message_chain_v2_index != null) {
            sb.append(", cmd_message_chain_v2_index=");
            sb.append(this.cmd_message_chain_v2_index);
        }
        sb.replace(0, 2, "GetCmdMessageRangeRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCmdMessageRangeRequestBody)) {
            return false;
        }
        GetCmdMessageRangeRequestBody getCmdMessageRangeRequestBody = (GetCmdMessageRangeRequestBody) obj;
        if (unknownFields().equals(getCmdMessageRangeRequestBody.unknownFields()) && Internal.equals(this.cmd_index_v2, getCmdMessageRangeRequestBody.cmd_index_v2) && Internal.equals(this.size, getCmdMessageRangeRequestBody.size) && Internal.equals(this.direction, getCmdMessageRangeRequestBody.direction) && Internal.equals(this.cmd_message_chain_v2_index, getCmdMessageRangeRequestBody.cmd_message_chain_v2_index)) {
            return true;
        }
        return false;
    }

    public GetCmdMessageRangeRequestBody(Long l, Long l2, Direction direction, Long l3) {
        this(l, l2, direction, l3, ByteString.EMPTY);
    }

    public GetCmdMessageRangeRequestBody(Long l, Long l2, Direction direction, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd_index_v2 = l;
        this.size = l2;
        this.direction = direction;
        this.cmd_message_chain_v2_index = l3;
    }
}
