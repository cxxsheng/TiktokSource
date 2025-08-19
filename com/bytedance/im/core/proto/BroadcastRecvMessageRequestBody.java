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
public final class BroadcastRecvMessageRequestBody extends Message<BroadcastRecvMessageRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer pull_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 6)
    public final Boolean reverse;
    public static final ProtoAdapter<BroadcastRecvMessageRequestBody> ADAPTER = new ProtoAdapter_BroadcastRecvMessageRequestBody();
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Long DEFAULT_LIMIT = 0L;
    public static final Boolean DEFAULT_REVERSE = Boolean.FALSE;
    public static final Integer DEFAULT_PULL_TYPE = 0;

    public static final class ProtoAdapter_BroadcastRecvMessageRequestBody extends ProtoAdapter<BroadcastRecvMessageRequestBody> {
        public ProtoAdapter_BroadcastRecvMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastRecvMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastRecvMessageRequestBody redact(BroadcastRecvMessageRequestBody broadcastRecvMessageRequestBody) {
            Builder builderNewBuilder = broadcastRecvMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastRecvMessageRequestBody broadcastRecvMessageRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, broadcastRecvMessageRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, broadcastRecvMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, broadcastRecvMessageRequestBody.conversation_short_id) + protoAdapter2.encodedSizeWithTag(4, broadcastRecvMessageRequestBody.cursor) + protoAdapter2.encodedSizeWithTag(5, broadcastRecvMessageRequestBody.limit) + ProtoAdapter.BOOL.encodedSizeWithTag(6, broadcastRecvMessageRequestBody.reverse) + protoAdapter.encodedSizeWithTag(7, broadcastRecvMessageRequestBody.pull_type) + broadcastRecvMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastRecvMessageRequestBody decode(ProtoReader protoReader) {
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
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 5:
                            builder.limit(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.reverse(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 7:
                            builder.pull_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, BroadcastRecvMessageRequestBody broadcastRecvMessageRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, broadcastRecvMessageRequestBody.conversation_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, broadcastRecvMessageRequestBody.conversation_type);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 3, broadcastRecvMessageRequestBody.conversation_short_id);
            protoAdapter2.encodeWithTag(protoWriter, 4, broadcastRecvMessageRequestBody.cursor);
            protoAdapter2.encodeWithTag(protoWriter, 5, broadcastRecvMessageRequestBody.limit);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 6, broadcastRecvMessageRequestBody.reverse);
            protoAdapter.encodeWithTag(protoWriter, 7, broadcastRecvMessageRequestBody.pull_type);
            protoWriter.writeBytes(broadcastRecvMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastRecvMessageRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Long cursor;
        public Long limit;
        public Integer pull_type;
        public Boolean reverse;

        @Override // com.squareup.wire.Message.Builder
        public BroadcastRecvMessageRequestBody build() {
            return new BroadcastRecvMessageRequestBody(this.conversation_id, this.conversation_type, this.conversation_short_id, this.cursor, this.limit, this.reverse, this.pull_type, buildUnknownFields());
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

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder limit(Long l) {
            this.limit = l;
            return this;
        }

        public Builder pull_type(Integer num) {
            this.pull_type = num;
            return this;
        }

        public Builder reverse(Boolean bool) {
            this.reverse = bool;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_type = this.conversation_type;
        builder.conversation_short_id = this.conversation_short_id;
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.reverse = this.reverse;
        builder.pull_type = this.pull_type;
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
            Long l2 = this.cursor;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l3 = this.limit;
            if (l3 != null) {
                iHashCode5 = l3.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            Boolean bool = this.reverse;
            if (bool != null) {
                iHashCode6 = bool.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num2 = this.pull_type;
            if (num2 != null) {
                iHashCode8 = num2.hashCode();
            }
            int i8 = i7 + iHashCode8;
            this.hashCode = i8;
            return i8;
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
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.reverse != null) {
            sb.append(", reverse=");
            sb.append(this.reverse);
        }
        if (this.pull_type != null) {
            sb.append(", pull_type=");
            sb.append(this.pull_type);
        }
        sb.replace(0, 2, "BroadcastRecvMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastRecvMessageRequestBody)) {
            return false;
        }
        BroadcastRecvMessageRequestBody broadcastRecvMessageRequestBody = (BroadcastRecvMessageRequestBody) obj;
        if (unknownFields().equals(broadcastRecvMessageRequestBody.unknownFields()) && Internal.equals(this.conversation_id, broadcastRecvMessageRequestBody.conversation_id) && Internal.equals(this.conversation_type, broadcastRecvMessageRequestBody.conversation_type) && Internal.equals(this.conversation_short_id, broadcastRecvMessageRequestBody.conversation_short_id) && Internal.equals(this.cursor, broadcastRecvMessageRequestBody.cursor) && Internal.equals(this.limit, broadcastRecvMessageRequestBody.limit) && Internal.equals(this.reverse, broadcastRecvMessageRequestBody.reverse) && Internal.equals(this.pull_type, broadcastRecvMessageRequestBody.pull_type)) {
            return true;
        }
        return false;
    }

    public BroadcastRecvMessageRequestBody(String str, Integer num, Long l, Long l2, Long l3, Boolean bool, Integer num2) {
        this(str, num, l, l2, l3, bool, num2, ByteString.EMPTY);
    }

    public BroadcastRecvMessageRequestBody(String str, Integer num, Long l, Long l2, Long l3, Boolean bool, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_type = num;
        this.conversation_short_id = l;
        this.cursor = l2;
        this.limit = l3;
        this.reverse = bool;
        this.pull_type = num2;
    }
}
