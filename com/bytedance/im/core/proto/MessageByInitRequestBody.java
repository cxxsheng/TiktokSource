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
public final class MessageByInitRequestBody extends Message<MessageByInitRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 5)
    public final Integer init_sub_type;

    @WireField(adapter = "com.bytedance.im.core.proto.MemberParam#ADAPTER", tag = 6)
    public final MemberParam member_param;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer msg_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer page;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long version;
    public static final ProtoAdapter<MessageByInitRequestBody> ADAPTER = new ProtoAdapter_MessageByInitRequestBody();
    public static final Long DEFAULT_VERSION = 0L;
    public static final Integer DEFAULT_PAGE = 0;
    public static final Integer DEFAULT_CONV_LIMIT = 0;
    public static final Integer DEFAULT_MSG_LIMIT = 0;
    public static final Integer DEFAULT_INIT_SUB_TYPE = 0;

    public static final class ProtoAdapter_MessageByInitRequestBody extends ProtoAdapter<MessageByInitRequestBody> {
        public ProtoAdapter_MessageByInitRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MessageByInitRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MessageByInitRequestBody redact(MessageByInitRequestBody messageByInitRequestBody) {
            Builder builderNewBuilder = messageByInitRequestBody.newBuilder();
            MemberParam memberParam = builderNewBuilder.member_param;
            if (memberParam != null) {
                builderNewBuilder.member_param = MemberParam.ADAPTER.redact(memberParam);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MessageByInitRequestBody messageByInitRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, messageByInitRequestBody.version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, messageByInitRequestBody.page) + protoAdapter.encodedSizeWithTag(3, messageByInitRequestBody.conv_limit) + protoAdapter.encodedSizeWithTag(4, messageByInitRequestBody.msg_limit) + protoAdapter.encodedSizeWithTag(5, messageByInitRequestBody.init_sub_type) + MemberParam.ADAPTER.encodedSizeWithTag(6, messageByInitRequestBody.member_param) + messageByInitRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MessageByInitRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    switch (iNextTag) {
                        case 1:
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                            break;
                        case 2:
                            builder.page(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 3:
                            builder.conv_limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 4:
                            builder.msg_limit(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 5:
                            builder.init_sub_type(ProtoAdapter.INT32.decode(protoReader));
                            break;
                        case 6:
                            builder.member_param(MemberParam.ADAPTER.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, MessageByInitRequestBody messageByInitRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, messageByInitRequestBody.version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, messageByInitRequestBody.page);
            protoAdapter.encodeWithTag(protoWriter, 3, messageByInitRequestBody.conv_limit);
            protoAdapter.encodeWithTag(protoWriter, 4, messageByInitRequestBody.msg_limit);
            protoAdapter.encodeWithTag(protoWriter, 5, messageByInitRequestBody.init_sub_type);
            MemberParam.ADAPTER.encodeWithTag(protoWriter, 6, messageByInitRequestBody.member_param);
            protoWriter.writeBytes(messageByInitRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MessageByInitRequestBody, Builder> {
        public Integer conv_limit;
        public Integer init_sub_type;
        public MemberParam member_param;
        public Integer msg_limit;
        public Integer page;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public MessageByInitRequestBody build() {
            return new MessageByInitRequestBody(this.version, this.page, this.conv_limit, this.msg_limit, this.init_sub_type, this.member_param, buildUnknownFields());
        }

        public Builder conv_limit(Integer num) {
            this.conv_limit = num;
            return this;
        }

        public Builder init_sub_type(Integer num) {
            this.init_sub_type = num;
            return this;
        }

        public Builder member_param(MemberParam memberParam) {
            this.member_param = memberParam;
            return this;
        }

        public Builder msg_limit(Integer num) {
            this.msg_limit = num;
            return this;
        }

        public Builder page(Integer num) {
            this.page = num;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.page = this.page;
        builder.conv_limit = this.conv_limit;
        builder.msg_limit = this.msg_limit;
        builder.init_sub_type = this.init_sub_type;
        builder.member_param = this.member_param;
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
            Long l = this.version;
            int iHashCode7 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode6 + iHashCode) * 37;
            Integer num = this.page;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.conv_limit;
            if (num2 != null) {
                iHashCode3 = num2.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num3 = this.msg_limit;
            if (num3 != null) {
                iHashCode4 = num3.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            Integer num4 = this.init_sub_type;
            if (num4 != null) {
                iHashCode5 = num4.hashCode();
            } else {
                iHashCode5 = 0;
            }
            int i6 = (i5 + iHashCode5) * 37;
            MemberParam memberParam = this.member_param;
            if (memberParam != null) {
                iHashCode7 = memberParam.hashCode();
            }
            int i7 = i6 + iHashCode7;
            this.hashCode = i7;
            return i7;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (this.page != null) {
            sb.append(", page=");
            sb.append(this.page);
        }
        if (this.conv_limit != null) {
            sb.append(", conv_limit=");
            sb.append(this.conv_limit);
        }
        if (this.msg_limit != null) {
            sb.append(", msg_limit=");
            sb.append(this.msg_limit);
        }
        if (this.init_sub_type != null) {
            sb.append(", init_sub_type=");
            sb.append(this.init_sub_type);
        }
        if (this.member_param != null) {
            sb.append(", member_param=");
            sb.append(this.member_param);
        }
        sb.replace(0, 2, "MessageByInitRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MessageByInitRequestBody)) {
            return false;
        }
        MessageByInitRequestBody messageByInitRequestBody = (MessageByInitRequestBody) obj;
        if (unknownFields().equals(messageByInitRequestBody.unknownFields()) && Internal.equals(this.version, messageByInitRequestBody.version) && Internal.equals(this.page, messageByInitRequestBody.page) && Internal.equals(this.conv_limit, messageByInitRequestBody.conv_limit) && Internal.equals(this.msg_limit, messageByInitRequestBody.msg_limit) && Internal.equals(this.init_sub_type, messageByInitRequestBody.init_sub_type) && Internal.equals(this.member_param, messageByInitRequestBody.member_param)) {
            return true;
        }
        return false;
    }

    public MessageByInitRequestBody(Long l, Integer num, Integer num2, Integer num3, Integer num4, MemberParam memberParam) {
        this(l, num, num2, num3, num4, memberParam, ByteString.EMPTY);
    }

    public MessageByInitRequestBody(Long l, Integer num, Integer num2, Integer num3, Integer num4, MemberParam memberParam, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = l;
        this.page = num;
        this.conv_limit = num2;
        this.msg_limit = num3;
        this.init_sub_type = num4;
        this.member_param = memberParam;
    }
}
