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
public final class GetCSBConversationInfoRequestBody extends Message<GetCSBConversationInfoRequestBody, Builder> {
    public static final ProtoAdapter<GetCSBConversationInfoRequestBody> ADAPTER = new ProtoAdapter_GetCSBConversationInfoRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_CONVERSATION_TYPE = 0;
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conversation_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer conversation_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer csb_biz_id;

    public static final class ProtoAdapter_GetCSBConversationInfoRequestBody extends ProtoAdapter<GetCSBConversationInfoRequestBody> {
        public ProtoAdapter_GetCSBConversationInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCSBConversationInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBConversationInfoRequestBody redact(GetCSBConversationInfoRequestBody getCSBConversationInfoRequestBody) {
            Builder builderNewBuilder = getCSBConversationInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCSBConversationInfoRequestBody getCSBConversationInfoRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, getCSBConversationInfoRequestBody.conversation_id) + ProtoAdapter.INT64.encodedSizeWithTag(2, getCSBConversationInfoRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, getCSBConversationInfoRequestBody.conversation_type) + protoAdapter.encodedSizeWithTag(4, getCSBConversationInfoRequestBody.csb_biz_id) + getCSBConversationInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCSBConversationInfoRequestBody decode(ProtoReader protoReader) {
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
                                    builder.csb_biz_id(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.conversation_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.conversation_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCSBConversationInfoRequestBody getCSBConversationInfoRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, getCSBConversationInfoRequestBody.conversation_id);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, getCSBConversationInfoRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 3, getCSBConversationInfoRequestBody.conversation_type);
            protoAdapter.encodeWithTag(protoWriter, 4, getCSBConversationInfoRequestBody.csb_biz_id);
            protoWriter.writeBytes(getCSBConversationInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetCSBConversationInfoRequestBody, Builder> {
        public String conversation_id;
        public Long conversation_short_id;
        public Integer conversation_type;
        public Integer csb_biz_id;

        @Override // com.squareup.wire.Message.Builder
        public GetCSBConversationInfoRequestBody build() {
            return new GetCSBConversationInfoRequestBody(this.conversation_id, this.conversation_short_id, this.conversation_type, this.csb_biz_id, buildUnknownFields());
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

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_id = this.conversation_id;
        builder.conversation_short_id = this.conversation_short_id;
        builder.conversation_type = this.conversation_type;
        builder.csb_biz_id = this.csb_biz_id;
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
            String str = this.conversation_id;
            int iHashCode5 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Long l = this.conversation_short_id;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.conversation_type;
            if (num != null) {
                iHashCode3 = num.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Integer num2 = this.csb_biz_id;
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
        if (this.conversation_id != null) {
            sb.append(", conversation_id=");
            sb.append(this.conversation_id);
        }
        if (this.conversation_short_id != null) {
            sb.append(", conversation_short_id=");
            sb.append(this.conversation_short_id);
        }
        if (this.conversation_type != null) {
            sb.append(", conversation_type=");
            sb.append(this.conversation_type);
        }
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
        sb.replace(0, 2, "GetCSBConversationInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCSBConversationInfoRequestBody)) {
            return false;
        }
        GetCSBConversationInfoRequestBody getCSBConversationInfoRequestBody = (GetCSBConversationInfoRequestBody) obj;
        if (unknownFields().equals(getCSBConversationInfoRequestBody.unknownFields()) && Internal.equals(this.conversation_id, getCSBConversationInfoRequestBody.conversation_id) && Internal.equals(this.conversation_short_id, getCSBConversationInfoRequestBody.conversation_short_id) && Internal.equals(this.conversation_type, getCSBConversationInfoRequestBody.conversation_type) && Internal.equals(this.csb_biz_id, getCSBConversationInfoRequestBody.csb_biz_id)) {
            return true;
        }
        return false;
    }

    public GetCSBConversationInfoRequestBody(String str, Long l, Integer num, Integer num2) {
        this(str, l, num, num2, ByteString.EMPTY);
    }

    public GetCSBConversationInfoRequestBody(String str, Long l, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_id = str;
        this.conversation_short_id = l;
        this.conversation_type = num;
        this.csb_biz_id = num2;
    }
}
