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
public final class GetUserConversationsByTagRequestBody extends Message<GetUserConversationsByTagRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cursor;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 3)
    public final Boolean reverse;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer tag;
    public static final ProtoAdapter<GetUserConversationsByTagRequestBody> ADAPTER = new ProtoAdapter_GetUserConversationsByTagRequestBody();
    public static final Long DEFAULT_CURSOR = 0L;
    public static final Integer DEFAULT_CONV_LIMIT = 10;
    public static final Boolean DEFAULT_REVERSE = Boolean.FALSE;
    public static final Integer DEFAULT_TAG = 0;

    public static final class ProtoAdapter_GetUserConversationsByTagRequestBody extends ProtoAdapter<GetUserConversationsByTagRequestBody> {
        public ProtoAdapter_GetUserConversationsByTagRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetUserConversationsByTagRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetUserConversationsByTagRequestBody redact(GetUserConversationsByTagRequestBody getUserConversationsByTagRequestBody) {
            Builder builderNewBuilder = getUserConversationsByTagRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetUserConversationsByTagRequestBody getUserConversationsByTagRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, getUserConversationsByTagRequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getUserConversationsByTagRequestBody.conv_limit) + ProtoAdapter.BOOL.encodedSizeWithTag(3, getUserConversationsByTagRequestBody.reverse) + protoAdapter.encodedSizeWithTag(4, getUserConversationsByTagRequestBody.tag) + getUserConversationsByTagRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetUserConversationsByTagRequestBody decode(ProtoReader protoReader) {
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
                                    builder.tag(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.reverse(ProtoAdapter.BOOL.decode(protoReader));
                            }
                        } else {
                            builder.conv_limit(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.cursor(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetUserConversationsByTagRequestBody getUserConversationsByTagRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getUserConversationsByTagRequestBody.cursor);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, getUserConversationsByTagRequestBody.conv_limit);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 3, getUserConversationsByTagRequestBody.reverse);
            protoAdapter.encodeWithTag(protoWriter, 4, getUserConversationsByTagRequestBody.tag);
            protoWriter.writeBytes(getUserConversationsByTagRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetUserConversationsByTagRequestBody, Builder> {
        public Integer conv_limit;
        public Long cursor;
        public Boolean reverse;
        public Integer tag;

        @Override // com.squareup.wire.Message.Builder
        public GetUserConversationsByTagRequestBody build() {
            return new GetUserConversationsByTagRequestBody(this.cursor, this.conv_limit, this.reverse, this.tag, buildUnknownFields());
        }

        public Builder conv_limit(Integer num) {
            this.conv_limit = num;
            return this;
        }

        public Builder cursor(Long l) {
            this.cursor = l;
            return this;
        }

        public Builder reverse(Boolean bool) {
            this.reverse = bool;
            return this;
        }

        public Builder tag(Integer num) {
            this.tag = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cursor = this.cursor;
        builder.conv_limit = this.conv_limit;
        builder.reverse = this.reverse;
        builder.tag = this.tag;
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
            Long l = this.cursor;
            int iHashCode5 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.conv_limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Boolean bool = this.reverse;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num2 = this.tag;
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
        if (this.cursor != null) {
            sb.append(", cursor=");
            sb.append(this.cursor);
        }
        if (this.conv_limit != null) {
            sb.append(", conv_limit=");
            sb.append(this.conv_limit);
        }
        if (this.reverse != null) {
            sb.append(", reverse=");
            sb.append(this.reverse);
        }
        if (this.tag != null) {
            sb.append(", tag=");
            sb.append(this.tag);
        }
        sb.replace(0, 2, "GetUserConversationsByTagRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetUserConversationsByTagRequestBody)) {
            return false;
        }
        GetUserConversationsByTagRequestBody getUserConversationsByTagRequestBody = (GetUserConversationsByTagRequestBody) obj;
        if (unknownFields().equals(getUserConversationsByTagRequestBody.unknownFields()) && Internal.equals(this.cursor, getUserConversationsByTagRequestBody.cursor) && Internal.equals(this.conv_limit, getUserConversationsByTagRequestBody.conv_limit) && Internal.equals(this.reverse, getUserConversationsByTagRequestBody.reverse) && Internal.equals(this.tag, getUserConversationsByTagRequestBody.tag)) {
            return true;
        }
        return false;
    }

    public GetUserConversationsByTagRequestBody(Long l, Integer num, Boolean bool, Integer num2) {
        this(l, num, bool, num2, ByteString.EMPTY);
    }

    public GetUserConversationsByTagRequestBody(Long l, Integer num, Boolean bool, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cursor = l;
        this.conv_limit = num;
        this.reverse = bool;
        this.tag = num2;
    }
}
