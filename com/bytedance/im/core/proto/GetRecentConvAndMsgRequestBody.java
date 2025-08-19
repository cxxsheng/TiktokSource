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
public final class GetRecentConvAndMsgRequestBody extends Message<GetRecentConvAndMsgRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.MessageDirection#ADAPTER", tag = 3)
    public final MessageDirection direction;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long left_side;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long right_side;
    public static final ProtoAdapter<GetRecentConvAndMsgRequestBody> ADAPTER = new ProtoAdapter_GetRecentConvAndMsgRequestBody();
    public static final Long DEFAULT_LEFT_SIDE = 0L;
    public static final Long DEFAULT_RIGHT_SIDE = 0L;
    public static final MessageDirection DEFAULT_DIRECTION = MessageDirection.OLDER;

    public static final class ProtoAdapter_GetRecentConvAndMsgRequestBody extends ProtoAdapter<GetRecentConvAndMsgRequestBody> {
        public ProtoAdapter_GetRecentConvAndMsgRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentConvAndMsgRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentConvAndMsgRequestBody redact(GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody) {
            Builder builderNewBuilder = getRecentConvAndMsgRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, getRecentConvAndMsgRequestBody.left_side) + protoAdapter.encodedSizeWithTag(2, getRecentConvAndMsgRequestBody.right_side) + MessageDirection.ADAPTER.encodedSizeWithTag(3, getRecentConvAndMsgRequestBody.direction) + getRecentConvAndMsgRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentConvAndMsgRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                try {
                                    builder.direction(MessageDirection.ADAPTER.decode(protoReader));
                                } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                    CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get40", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                    builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                }
                            }
                        } else {
                            builder.right_side(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.left_side(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getRecentConvAndMsgRequestBody.left_side);
            protoAdapter.encodeWithTag(protoWriter, 2, getRecentConvAndMsgRequestBody.right_side);
            MessageDirection.ADAPTER.encodeWithTag(protoWriter, 3, getRecentConvAndMsgRequestBody.direction);
            protoWriter.writeBytes(getRecentConvAndMsgRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentConvAndMsgRequestBody, Builder> {
        public MessageDirection direction;
        public Long left_side;
        public Long right_side;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentConvAndMsgRequestBody build() {
            return new GetRecentConvAndMsgRequestBody(this.left_side, this.right_side, this.direction, buildUnknownFields());
        }

        public Builder direction(MessageDirection messageDirection) {
            this.direction = messageDirection;
            return this;
        }

        public Builder left_side(Long l) {
            this.left_side = l;
            return this;
        }

        public Builder right_side(Long l) {
            this.right_side = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.left_side = this.left_side;
        builder.right_side = this.right_side;
        builder.direction = this.direction;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.left_side;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l2 = this.right_side;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            MessageDirection messageDirection = this.direction;
            if (messageDirection != null) {
                iHashCode4 = messageDirection.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.left_side != null) {
            sb.append(", left_side=");
            sb.append(this.left_side);
        }
        if (this.right_side != null) {
            sb.append(", right_side=");
            sb.append(this.right_side);
        }
        if (this.direction != null) {
            sb.append(", direction=");
            sb.append(this.direction);
        }
        sb.replace(0, 2, "GetRecentConvAndMsgRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentConvAndMsgRequestBody)) {
            return false;
        }
        GetRecentConvAndMsgRequestBody getRecentConvAndMsgRequestBody = (GetRecentConvAndMsgRequestBody) obj;
        if (unknownFields().equals(getRecentConvAndMsgRequestBody.unknownFields()) && Internal.equals(this.left_side, getRecentConvAndMsgRequestBody.left_side) && Internal.equals(this.right_side, getRecentConvAndMsgRequestBody.right_side) && Internal.equals(this.direction, getRecentConvAndMsgRequestBody.direction)) {
            return true;
        }
        return false;
    }

    public GetRecentConvAndMsgRequestBody(Long l, Long l2, MessageDirection messageDirection) {
        this(l, l2, messageDirection, ByteString.EMPTY);
    }

    public GetRecentConvAndMsgRequestBody(Long l, Long l2, MessageDirection messageDirection, ByteString byteString) {
        super(ADAPTER, byteString);
        this.left_side = l;
        this.right_side = l2;
        this.direction = messageDirection;
    }
}
