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
public final class CSBRecentMessageResponseBody extends Message<CSBRecentMessageResponseBody, Builder> {
    public static final ProtoAdapter<CSBRecentMessageResponseBody> ADAPTER = new ProtoAdapter_CSBRecentMessageResponseBody();
    public static final Integer DEFAULT_CSB_BIZ_ID = 0;
    public static final Integer DEFAULT_CSB_INBOX_TYPE = 0;
    public static final Integer DEFAULT_HAS_CSB_MESSAGE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer csb_biz_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer csb_inbox_type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer has_csb_message;

    public static final class ProtoAdapter_CSBRecentMessageResponseBody extends ProtoAdapter<CSBRecentMessageResponseBody> {
        public ProtoAdapter_CSBRecentMessageResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CSBRecentMessageResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CSBRecentMessageResponseBody redact(CSBRecentMessageResponseBody cSBRecentMessageResponseBody) {
            Builder builderNewBuilder = cSBRecentMessageResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CSBRecentMessageResponseBody cSBRecentMessageResponseBody) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            return protoAdapter.encodedSizeWithTag(1, cSBRecentMessageResponseBody.csb_biz_id) + protoAdapter.encodedSizeWithTag(2, cSBRecentMessageResponseBody.csb_inbox_type) + protoAdapter.encodedSizeWithTag(3, cSBRecentMessageResponseBody.has_csb_message) + cSBRecentMessageResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CSBRecentMessageResponseBody decode(ProtoReader protoReader) {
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
                                builder.has_csb_message(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.csb_inbox_type(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.csb_biz_id(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CSBRecentMessageResponseBody cSBRecentMessageResponseBody) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 1, cSBRecentMessageResponseBody.csb_biz_id);
            protoAdapter.encodeWithTag(protoWriter, 2, cSBRecentMessageResponseBody.csb_inbox_type);
            protoAdapter.encodeWithTag(protoWriter, 3, cSBRecentMessageResponseBody.has_csb_message);
            protoWriter.writeBytes(cSBRecentMessageResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CSBRecentMessageResponseBody, Builder> {
        public Integer csb_biz_id;
        public Integer csb_inbox_type;
        public Integer has_csb_message;

        @Override // com.squareup.wire.Message.Builder
        public CSBRecentMessageResponseBody build() {
            return new CSBRecentMessageResponseBody(this.csb_biz_id, this.csb_inbox_type, this.has_csb_message, buildUnknownFields());
        }

        public Builder csb_biz_id(Integer num) {
            this.csb_biz_id = num;
            return this;
        }

        public Builder csb_inbox_type(Integer num) {
            this.csb_inbox_type = num;
            return this;
        }

        public Builder has_csb_message(Integer num) {
            this.has_csb_message = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.csb_biz_id = this.csb_biz_id;
        builder.csb_inbox_type = this.csb_inbox_type;
        builder.has_csb_message = this.has_csb_message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Integer num = this.csb_biz_id;
            int iHashCode4 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num2 = this.csb_inbox_type;
            if (num2 != null) {
                iHashCode2 = num2.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num3 = this.has_csb_message;
            if (num3 != null) {
                iHashCode4 = num3.hashCode();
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
        if (this.csb_biz_id != null) {
            sb.append(", csb_biz_id=");
            sb.append(this.csb_biz_id);
        }
        if (this.csb_inbox_type != null) {
            sb.append(", csb_inbox_type=");
            sb.append(this.csb_inbox_type);
        }
        if (this.has_csb_message != null) {
            sb.append(", has_csb_message=");
            sb.append(this.has_csb_message);
        }
        sb.replace(0, 2, "CSBRecentMessageResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CSBRecentMessageResponseBody)) {
            return false;
        }
        CSBRecentMessageResponseBody cSBRecentMessageResponseBody = (CSBRecentMessageResponseBody) obj;
        if (unknownFields().equals(cSBRecentMessageResponseBody.unknownFields()) && Internal.equals(this.csb_biz_id, cSBRecentMessageResponseBody.csb_biz_id) && Internal.equals(this.csb_inbox_type, cSBRecentMessageResponseBody.csb_inbox_type) && Internal.equals(this.has_csb_message, cSBRecentMessageResponseBody.has_csb_message)) {
            return true;
        }
        return false;
    }

    public CSBRecentMessageResponseBody(Integer num, Integer num2, Integer num3) {
        this(num, num2, num3, ByteString.EMPTY);
    }

    public CSBRecentMessageResponseBody(Integer num, Integer num2, Integer num3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.csb_biz_id = num;
        this.csb_inbox_type = num2;
        this.has_csb_message = num3;
    }
}
