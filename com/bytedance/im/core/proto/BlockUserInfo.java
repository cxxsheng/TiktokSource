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
public final class BlockUserInfo extends Message<BlockUserInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long create_time;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long user_id;
    public static final ProtoAdapter<BlockUserInfo> ADAPTER = new ProtoAdapter_BlockUserInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final Long DEFAULT_CREATE_TIME = 0L;

    public static final class ProtoAdapter_BlockUserInfo extends ProtoAdapter<BlockUserInfo> {
        public ProtoAdapter_BlockUserInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BlockUserInfo.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlockUserInfo redact(BlockUserInfo blockUserInfo) {
            Builder builderNewBuilder = blockUserInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlockUserInfo blockUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, blockUserInfo.user_id) + protoAdapter.encodedSizeWithTag(2, blockUserInfo.create_time) + blockUserInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlockUserInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.create_time(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BlockUserInfo blockUserInfo) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, blockUserInfo.user_id);
            protoAdapter.encodeWithTag(protoWriter, 2, blockUserInfo.create_time);
            protoWriter.writeBytes(blockUserInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BlockUserInfo, Builder> {
        public Long create_time;
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public BlockUserInfo build() {
            return new BlockUserInfo(this.user_id, this.create_time, buildUnknownFields());
        }

        public Builder create_time(Long l) {
            this.create_time = l;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.create_time = this.create_time;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.user_id;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l2 = this.create_time;
            if (l2 != null) {
                iHashCode3 = l2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.user_id != null) {
            sb.append(", user_id=");
            sb.append(this.user_id);
        }
        if (this.create_time != null) {
            sb.append(", create_time=");
            sb.append(this.create_time);
        }
        sb.replace(0, 2, "BlockUserInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlockUserInfo)) {
            return false;
        }
        BlockUserInfo blockUserInfo = (BlockUserInfo) obj;
        if (unknownFields().equals(blockUserInfo.unknownFields()) && Internal.equals(this.user_id, blockUserInfo.user_id) && Internal.equals(this.create_time, blockUserInfo.create_time)) {
            return true;
        }
        return false;
    }

    public BlockUserInfo(Long l, Long l2) {
        this(l, l2, ByteString.EMPTY);
    }

    public BlockUserInfo(Long l, Long l2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.create_time = l2;
    }
}
