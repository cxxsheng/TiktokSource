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
public final class GetCSBRecentConvAndMsgRequestBody extends Message<GetCSBRecentConvAndMsgRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer csb_biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer csb_inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long csb_version;
    public static final ProtoAdapter<GetCSBRecentConvAndMsgRequestBody> ADAPTER = new ProtoAdapter_GetCSBRecentConvAndMsgRequestBody();
    public static final Long DEFAULT_CSB_VERSION = 0L;
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;
    public static final Integer DEFAULT_CSB_INBOX_TYPE = 0;

    public static final class ProtoAdapter_GetCSBRecentConvAndMsgRequestBody extends ProtoAdapter<GetCSBRecentConvAndMsgRequestBody> {
        public ProtoAdapter_GetCSBRecentConvAndMsgRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBRecentConvAndMsgRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBRecentConvAndMsgRequestBody redact(GetCSBRecentConvAndMsgRequestBody getCSBRecentConvAndMsgRequestBody) {
            Builder builderNewBuilder = getCSBRecentConvAndMsgRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBRecentConvAndMsgRequestBody getCSBRecentConvAndMsgRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, getCSBRecentConvAndMsgRequestBody.csb_version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, getCSBRecentConvAndMsgRequestBody.csb_biz_id) + protoAdapter.encodedSizeWithTag(3, getCSBRecentConvAndMsgRequestBody.csb_inbox_type) + getCSBRecentConvAndMsgRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBRecentConvAndMsgRequestBody decode(ProtoReader protoReader) {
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
                                builder.csb_inbox_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.csb_biz_id(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetCSBRecentConvAndMsgRequestBody getCSBRecentConvAndMsgRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getCSBRecentConvAndMsgRequestBody.csb_version);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, getCSBRecentConvAndMsgRequestBody.csb_biz_id);
            protoAdapter.encodeWithTag(protoWriter, 3, getCSBRecentConvAndMsgRequestBody.csb_inbox_type);
            protoWriter.writeBytes(getCSBRecentConvAndMsgRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBRecentConvAndMsgRequestBody, Builder> {
        public Integer csb_biz_id;
        public Integer csb_inbox_type;
        public Long csb_version;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBRecentConvAndMsgRequestBody build() {
            return new GetCSBRecentConvAndMsgRequestBody(this.csb_version, this.csb_biz_id, this.csb_inbox_type, buildUnknownFields());
        }

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }

        public Builder csb_inbox_type(Integer num) {
            this.csb_inbox_type = num;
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
        builder.csb_biz_id = this.csb_biz_id;
        builder.csb_inbox_type = this.csb_inbox_type;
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
            Integer num = this.csb_biz_id;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num2 = this.csb_inbox_type;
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
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
        if (this.csb_inbox_type != null) {
            sb.append(", csb_inbox_type=");
            sb.append(this.csb_inbox_type);
        }
        sb.replace(0, 2, "GetCSBRecentConvAndMsgRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBRecentConvAndMsgRequestBody)) {
            return false;
        }
        GetCSBRecentConvAndMsgRequestBody getCSBRecentConvAndMsgRequestBody = (GetCSBRecentConvAndMsgRequestBody) obj;
        if (unknownFields().equals(getCSBRecentConvAndMsgRequestBody.unknownFields()) && Internal.equals(this.csb_version, getCSBRecentConvAndMsgRequestBody.csb_version) && Internal.equals(this.csb_biz_id, getCSBRecentConvAndMsgRequestBody.csb_biz_id) && Internal.equals(this.csb_inbox_type, getCSBRecentConvAndMsgRequestBody.csb_inbox_type)) {
            return true;
        }
        return false;
    }

    public GetCSBRecentConvAndMsgRequestBody(Long l, Integer num, Integer num2) {
        this(l, num, num2, ByteString.EMPTY);
    }

    public GetCSBRecentConvAndMsgRequestBody(Long l, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.csb_version = l;
        this.csb_biz_id = num;
        this.csb_inbox_type = num2;
    }
}
