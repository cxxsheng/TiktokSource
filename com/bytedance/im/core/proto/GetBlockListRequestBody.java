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
public final class GetBlockListRequestBody extends Message<GetBlockListRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean block_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 6)
    public final String conv_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 5)
    public final Long conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ConversationType#ADAPTER", tag = 4)
    public final ConversationType conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 7)
    public final Integer customed_conv_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer limit;
    public static final ProtoAdapter<GetBlockListRequestBody> ADAPTER = new ProtoAdapter_GetBlockListRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_LIMIT = 0;
    public static final Boolean DEFAULT_BLOCK_TYPE = Boolean.FALSE;
    public static final ConversationType DEFAULT_CONV_TYPE = ConversationType.ONE_TO_ONE_CHAT;
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final Integer DEFAULT_CUSTOMED_CONV_TYPE = 0;

    public static final class ProtoAdapter_GetBlockListRequestBody extends ProtoAdapter<GetBlockListRequestBody> {
        public ProtoAdapter_GetBlockListRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetBlockListRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockListRequestBody redact(GetBlockListRequestBody getBlockListRequestBody) {
            Builder builderNewBuilder = getBlockListRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetBlockListRequestBody getBlockListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getBlockListRequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, getBlockListRequestBody.limit) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getBlockListRequestBody.block_type) + ConversationType.ADAPTER.encodedSizeWithTag(4, getBlockListRequestBody.conv_type) + protoAdapter.encodedSizeWithTag(5, getBlockListRequestBody.conv_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(6, getBlockListRequestBody.conv_id) + protoAdapter2.encodedSizeWithTag(7, getBlockListRequestBody.customed_conv_type) + getBlockListRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetBlockListRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.block_type(ProtoAdapter.BOOL.decode(protoReader));
                            break;
                        case 4:
                            try {
                                builder.conv_type(ConversationType.ADAPTER.decode(protoReader));
                                break;
                            } catch (ProtoAdapter.EnumConstantNotFoundException e) {
                                CatcherTrace.reportThrowable(e, "c.b.i.co.pro2.get84", "dec", "com/squareup/wire/ProtoAdapter$EnumConstantNotFoundException", ProfileManager.VERSION);
                                builder.addUnknownField(iNextTag, FieldEncoding.VARINT, Long.valueOf(e.value));
                                break;
                            }
                        case 5:
                            builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 6:
                            builder.conv_id(ProtoAdapter.STRING.decode(protoReader));
                            break;
                        case 7:
                            builder.customed_conv_type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetBlockListRequestBody getBlockListRequestBody) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getBlockListRequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter2 = ProtoAdapter.INT32;
            protoAdapter2.encodeWithTag(protoWriter, 2, getBlockListRequestBody.limit);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getBlockListRequestBody.block_type);
            ConversationType.ADAPTER.encodeWithTag(protoWriter, 4, getBlockListRequestBody.conv_type);
            protoAdapter.encodeWithTag(protoWriter, 5, getBlockListRequestBody.conv_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 6, getBlockListRequestBody.conv_id);
            protoAdapter2.encodeWithTag(protoWriter, 7, getBlockListRequestBody.customed_conv_type);
            protoWriter.writeBytes(getBlockListRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetBlockListRequestBody, Builder> {
        public Boolean block_type;
        public String conv_id;
        public Long conv_short_id;
        public ConversationType conv_type;
        public Long cursor;
        public Integer customed_conv_type;
        public Integer limit;

        @Override // com.squareup.wire.Message.Builder
        public GetBlockListRequestBody build() {
            return new GetBlockListRequestBody(this.cursor, this.limit, this.block_type, this.conv_type, this.conv_short_id, this.conv_id, this.customed_conv_type, buildUnknownFields());
        }

        public Builder block_type(Boolean bool) {
            this.block_type = bool;
            return this;
        }

        public Builder conv_id(String str) {
            this.conv_id = str;
            return this;
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder conv_type(ConversationType conversationType) {
            this.conv_type = conversationType;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder customed_conv_type(Integer num) {
            this.customed_conv_type = num;
            return this;
        }

        public Builder limit(Integer num) {
            this.limit = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.limit = this.limit;
        builder.block_type = this.block_type;
        builder.conv_type = this.conv_type;
        builder.conv_short_id = this.conv_short_id;
        builder.conv_id = this.conv_id;
        builder.customed_conv_type = this.customed_conv_type;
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
            Long l = this.cursor;
            int iHashCode8 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode7 + iHashCode) * 37;
            Integer num = this.limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.block_type;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            ConversationType conversationType = this.conv_type;
            if (conversationType != null) {
                iHashCode4 = conversationType.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Long l2 = this.conv_short_id;
            if (l2 != null) {
                iHashCode5 = l2.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            String str = this.conv_id;
            if (str != null) {
                iHashCode6 = str.hashCode();
            } else {
                iHashCode6 = 0;
            }
            int i7 = (i6 + iHashCode6) * 37;
            Integer num2 = this.customed_conv_type;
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
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.limit != null) {
            sb.append(", limit=");
            sb.append(this.limit);
        }
        if (this.block_type != null) {
            sb.append(", block_type=");
            sb.append(this.block_type);
        }
        if (this.conv_type != null) {
            sb.append(", conv_type=");
            sb.append(this.conv_type);
        }
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (this.conv_id != null) {
            sb.append(", conv_id=");
            sb.append(this.conv_id);
        }
        if (this.customed_conv_type != null) {
            sb.append(", customed_conv_type=");
            sb.append(this.customed_conv_type);
        }
        sb.replace(0, 2, "GetBlockListRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetBlockListRequestBody)) {
            return false;
        }
        GetBlockListRequestBody getBlockListRequestBody = (GetBlockListRequestBody) obj;
        if (unknownFields().equals(getBlockListRequestBody.unknownFields()) && Internal.equals(this.cursor, getBlockListRequestBody.cursor) && Internal.equals(this.limit, getBlockListRequestBody.limit) && Internal.equals(this.block_type, getBlockListRequestBody.block_type) && Internal.equals(this.conv_type, getBlockListRequestBody.conv_type) && Internal.equals(this.conv_short_id, getBlockListRequestBody.conv_short_id) && Internal.equals(this.conv_id, getBlockListRequestBody.conv_id) && Internal.equals(this.customed_conv_type, getBlockListRequestBody.customed_conv_type)) {
            return true;
        }
        return false;
    }

    public GetBlockListRequestBody(Long l, Integer num, Boolean bool, ConversationType conversationType, Long l2, String str, Integer num2) {
        this(l, num, bool, conversationType, l2, str, num2, ByteString.EMPTY);
    }

    public GetBlockListRequestBody(Long l, Integer num, Boolean bool, ConversationType conversationType, Long l2, String str, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.limit = num;
        this.block_type = bool;
        this.conv_type = conversationType;
        this.conv_short_id = l2;
        this.conv_id = str;
        this.customed_conv_type = num2;
    }
}
