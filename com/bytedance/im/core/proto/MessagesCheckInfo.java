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
public final class MessagesCheckInfo extends Message<MessagesCheckInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long head_msg_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 4)
    public final Integer indexes_checksum;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer msg_count;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long tail_msg_index;
    public static final ProtoAdapter<MessagesCheckInfo> ADAPTER = new ProtoAdapter_MessagesCheckInfo();
    public static final Long DEFAULT_HEAD_MSG_INDEX = 0L;
    public static final Long DEFAULT_TAIL_MSG_INDEX = 0L;
    public static final Integer DEFAULT_MSG_COUNT = 0;
    public static final Integer DEFAULT_INDEXES_CHECKSUM = 0;

    public static final class ProtoAdapter_MessagesCheckInfo extends ProtoAdapter<MessagesCheckInfo> {
        public ProtoAdapter_MessagesCheckInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MessagesCheckInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessagesCheckInfo redact(MessagesCheckInfo messagesCheckInfo) {
            Builder builderNewBuilder = messagesCheckInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessagesCheckInfo messagesCheckInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, messagesCheckInfo.head_msg_index) + protoAdapter.encodedSizeWithTag(2, messagesCheckInfo.tail_msg_index) + ProtoAdapter.INT32.encodedSizeWithTag(3, messagesCheckInfo.msg_count) + ProtoAdapter.UINT32.encodedSizeWithTag(4, messagesCheckInfo.indexes_checksum) + messagesCheckInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessagesCheckInfo decode(ProtoReader protoReader) {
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
                                    builder.indexes_checksum(ProtoAdapter.UINT32.decode(protoReader));
                                }
                            } else {
                                builder.msg_count(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.tail_msg_index(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.head_msg_index(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MessagesCheckInfo messagesCheckInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, messagesCheckInfo.head_msg_index);
            protoAdapter.encodeWithTag(protoWriter, 2, messagesCheckInfo.tail_msg_index);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, messagesCheckInfo.msg_count);
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 4, messagesCheckInfo.indexes_checksum);
            protoWriter.writeBytes(messagesCheckInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessagesCheckInfo, Builder> {
        public Long head_msg_index;
        public Integer indexes_checksum;
        public Integer msg_count;
        public Long tail_msg_index;

        @Override // com.squareup.wire.Message.Builder
        public MessagesCheckInfo build() {
            return new MessagesCheckInfo(this.head_msg_index, this.tail_msg_index, this.msg_count, this.indexes_checksum, buildUnknownFields());
        }

        public Builder head_msg_index(Long l) {
            this.head_msg_index = l;
            return this;
        }

        public Builder indexes_checksum(Integer num) {
            this.indexes_checksum = num;
            return this;
        }

        public Builder msg_count(Integer num) {
            this.msg_count = num;
            return this;
        }

        public Builder tail_msg_index(Long l) {
            this.tail_msg_index = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.head_msg_index = this.head_msg_index;
        builder.tail_msg_index = this.tail_msg_index;
        builder.msg_count = this.msg_count;
        builder.indexes_checksum = this.indexes_checksum;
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
            Long l = this.head_msg_index;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l2 = this.tail_msg_index;
            if (l2 != null) {
                iHashCode2 = l2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.msg_count;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num2 = this.indexes_checksum;
            if (num2 != null) {
                iHashCode5 = num2.hashCode();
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
        if (this.head_msg_index != null) {
            sb.append(", head_msg_index=");
            sb.append(this.head_msg_index);
        }
        if (this.tail_msg_index != null) {
            sb.append(", tail_msg_index=");
            sb.append(this.tail_msg_index);
        }
        if (this.msg_count != null) {
            sb.append(", msg_count=");
            sb.append(this.msg_count);
        }
        if (this.indexes_checksum != null) {
            sb.append(", indexes_checksum=");
            sb.append(this.indexes_checksum);
        }
        sb.replace(0, 2, "MessagesCheckInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessagesCheckInfo)) {
            return false;
        }
        MessagesCheckInfo messagesCheckInfo = (MessagesCheckInfo) obj;
        if (unknownFields().equals(messagesCheckInfo.unknownFields()) && Internal.equals(this.head_msg_index, messagesCheckInfo.head_msg_index) && Internal.equals(this.tail_msg_index, messagesCheckInfo.tail_msg_index) && Internal.equals(this.msg_count, messagesCheckInfo.msg_count) && Internal.equals(this.indexes_checksum, messagesCheckInfo.indexes_checksum)) {
            return true;
        }
        return false;
    }

    public MessagesCheckInfo(Long l, Long l2, Integer num, Integer num2) {
        this(l, l2, num, num2, ByteString.EMPTY);
    }

    public MessagesCheckInfo(Long l, Long l2, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.head_msg_index = l;
        this.tail_msg_index = l2;
        this.msg_count = num;
        this.indexes_checksum = num2;
    }
}
