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
public final class GetCSBMessageByInitRequestBody extends Message<GetCSBMessageByInitRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer conv_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer csb_biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long csb_version;
    public static final ProtoAdapter<GetCSBMessageByInitRequestBody> ADAPTER = new ProtoAdapter_GetCSBMessageByInitRequestBody();
    public static final Long DEFAULT_CSB_VERSION = 0L;
    public static final Integer DEFAULT_CONV_LIMIT = 0;
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;

    public static final class ProtoAdapter_GetCSBMessageByInitRequestBody extends ProtoAdapter<GetCSBMessageByInitRequestBody> {
        public ProtoAdapter_GetCSBMessageByInitRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBMessageByInitRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBMessageByInitRequestBody redact(GetCSBMessageByInitRequestBody getCSBMessageByInitRequestBody) {
            Builder builderNewBuilder = getCSBMessageByInitRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBMessageByInitRequestBody getCSBMessageByInitRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, getCSBMessageByInitRequestBody.csb_version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getCSBMessageByInitRequestBody.conv_limit) + protoAdapter.encodedSizeWithTag(3, getCSBMessageByInitRequestBody.csb_biz_id) + getCSBMessageByInitRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBMessageByInitRequestBody decode(ProtoReader protoReader) {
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
                                builder.csb_biz_id(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.conv_limit(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.csb_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCSBMessageByInitRequestBody getCSBMessageByInitRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getCSBMessageByInitRequestBody.csb_version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, getCSBMessageByInitRequestBody.conv_limit);
            protoAdapter.encodeWithTag(protoWriter, 3, getCSBMessageByInitRequestBody.csb_biz_id);
            protoWriter.writeBytes(getCSBMessageByInitRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBMessageByInitRequestBody, Builder> {
        public Integer conv_limit;
        public Integer csb_biz_id;
        public Long csb_version;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBMessageByInitRequestBody build() {
            return new GetCSBMessageByInitRequestBody(this.csb_version, this.conv_limit, this.csb_biz_id, buildUnknownFields());
        }

        public Builder conv_limit(Integer num) {
            this.conv_limit = num;
            return this;
        }

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }

        public Builder csb_version(Long l) {
            this.csb_version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.csb_version = this.csb_version;
        builder.conv_limit = this.conv_limit;
        builder.csb_biz_id = this.csb_biz_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.csb_version;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num = this.conv_limit;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.csb_biz_id;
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
        if (this.csb_version != null) {
            sb.append(", csb_version=");
            sb.append(this.csb_version);
        }
        if (this.conv_limit != null) {
            sb.append(", conv_limit=");
            sb.append(this.conv_limit);
        }
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
        sb.replace(0, 2, "GetCSBMessageByInitRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBMessageByInitRequestBody)) {
            return false;
        }
        GetCSBMessageByInitRequestBody getCSBMessageByInitRequestBody = (GetCSBMessageByInitRequestBody) obj;
        if (unknownFields().equals(getCSBMessageByInitRequestBody.unknownFields()) && Internal.equals(this.csb_version, getCSBMessageByInitRequestBody.csb_version) && Internal.equals(this.conv_limit, getCSBMessageByInitRequestBody.conv_limit) && Internal.equals(this.csb_biz_id, getCSBMessageByInitRequestBody.csb_biz_id)) {
            return true;
        }
        return false;
    }

    public GetCSBMessageByInitRequestBody(Long l, Integer num, Integer num2) {
        this(l, num, num2, ByteString.EMPTY);
    }

    public GetCSBMessageByInitRequestBody(Long l, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.csb_version = l;
        this.conv_limit = num;
        this.csb_biz_id = num2;
    }
}
