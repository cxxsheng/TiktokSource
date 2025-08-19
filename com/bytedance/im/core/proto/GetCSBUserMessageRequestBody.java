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
public final class GetCSBUserMessageRequestBody extends Message<GetCSBUserMessageRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer csb_biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long csb_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String source;
    public static final ProtoAdapter<GetCSBUserMessageRequestBody> ADAPTER = new ProtoAdapter_GetCSBUserMessageRequestBody();
    public static final Long DEFAULT_CSB_VERSION = 0L;
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;

    public static final class ProtoAdapter_GetCSBUserMessageRequestBody extends ProtoAdapter<GetCSBUserMessageRequestBody> {
        public ProtoAdapter_GetCSBUserMessageRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBUserMessageRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBUserMessageRequestBody redact(GetCSBUserMessageRequestBody getCSBUserMessageRequestBody) {
            Builder builderNewBuilder = getCSBUserMessageRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBUserMessageRequestBody getCSBUserMessageRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getCSBUserMessageRequestBody.csb_version) + ProtoAdapter.STRING.encodedSizeWithTag(2, getCSBUserMessageRequestBody.source) + ProtoAdapter.INT32.encodedSizeWithTag(3, getCSBUserMessageRequestBody.csb_biz_id) + getCSBUserMessageRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBUserMessageRequestBody decode(ProtoReader protoReader) {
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
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, GetCSBUserMessageRequestBody getCSBUserMessageRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getCSBUserMessageRequestBody.csb_version);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, getCSBUserMessageRequestBody.source);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getCSBUserMessageRequestBody.csb_biz_id);
            protoWriter.writeBytes(getCSBUserMessageRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBUserMessageRequestBody, Builder> {
        public Integer csb_biz_id;
        public Long csb_version;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBUserMessageRequestBody build() {
            return new GetCSBUserMessageRequestBody(this.csb_version, this.source, this.csb_biz_id, buildUnknownFields());
        }

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }

        public Builder csb_version(Long l) {
            this.csb_version = l;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.csb_version = this.csb_version;
        builder.source = this.source;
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
            String str = this.source;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.csb_biz_id;
            if (num != null) {
                iHashCode4 = num.hashCode();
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
        if (this.source != null) {
            sb.append(", source=");
            sb.append(this.source);
        }
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
        sb.replace(0, 2, "GetCSBUserMessageRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBUserMessageRequestBody)) {
            return false;
        }
        GetCSBUserMessageRequestBody getCSBUserMessageRequestBody = (GetCSBUserMessageRequestBody) obj;
        if (unknownFields().equals(getCSBUserMessageRequestBody.unknownFields()) && Internal.equals(this.csb_version, getCSBUserMessageRequestBody.csb_version) && Internal.equals(this.source, getCSBUserMessageRequestBody.source) && Internal.equals(this.csb_biz_id, getCSBUserMessageRequestBody.csb_biz_id)) {
            return true;
        }
        return false;
    }

    public GetCSBUserMessageRequestBody(Long l, String str, Integer num) {
        this(l, str, num, ByteString.EMPTY);
    }

    public GetCSBUserMessageRequestBody(Long l, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.csb_version = l;
        this.source = str;
        this.csb_biz_id = num;
    }
}
