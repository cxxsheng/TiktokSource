package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BroadcastUserInfo extends Message<BroadcastUserInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer counter;
    public static final ProtoAdapter<BroadcastUserInfo> ADAPTER = new ProtoAdapter_BroadcastUserInfo();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_COUNTER = 0;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;

    public static final class ProtoAdapter_BroadcastUserInfo extends ProtoAdapter<BroadcastUserInfo> {
        public ProtoAdapter_BroadcastUserInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastUserInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastUserInfo redact(BroadcastUserInfo broadcastUserInfo) {
            Builder builderNewBuilder = broadcastUserInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastUserInfo broadcastUserInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, broadcastUserInfo.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, broadcastUserInfo.counter) + protoAdapter.encodedSizeWithTag(3, broadcastUserInfo.conversation_type) + broadcastUserInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastUserInfo decode(ProtoReader protoReader) {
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
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.counter(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BroadcastUserInfo broadcastUserInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, broadcastUserInfo.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, broadcastUserInfo.counter);
            protoAdapter.encodeWithTag(protoWriter, 3, broadcastUserInfo.conversation_type);
            protoWriter.writeBytes(broadcastUserInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastUserInfo, Builder> {
        public Long conversation_short_id;
        public Integer conversation_type;
        public Integer counter;

        @Override // com.squareup.wire.Message.Builder
        public BroadcastUserInfo build() {
            return new BroadcastUserInfo(this.conversation_short_id, this.counter, this.conversation_type, buildUnknownFields());
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder conversation_type(Integer num) {
            this.conversation_type = num;
            return this;
        }

        public Builder counter(Integer num) {
            this.counter = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.counter = this.counter;
        builder.conversation_type = this.conversation_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.conversation_short_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num = this.counter;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.conversation_type;
            if (num2 != null) {
                iHashCode4 = num2.hashCode();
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
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.counter != null) {
            sb.append(", counter=");
            sb.append(this.counter);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        sb.replace(0, 2, "BroadcastUserInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastUserInfo)) {
            return false;
        }
        BroadcastUserInfo broadcastUserInfo = (BroadcastUserInfo) obj;
        if (unknownFields().equals(broadcastUserInfo.unknownFields()) && Internal.equals(this.conversation_short_id, broadcastUserInfo.conversation_short_id) && Internal.equals(this.counter, broadcastUserInfo.counter) && Internal.equals(this.conversation_type, broadcastUserInfo.conversation_type)) {
            return true;
        }
        return false;
    }

    public BroadcastUserInfo(Long l, Integer num, Integer num2) {
        this(l, num, num2, ByteString.EMPTY);
    }

    public BroadcastUserInfo(Long l, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.counter = num;
        this.conversation_type = num2;
    }
}
