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
public final class SendConversationApplyResponseBody extends Message<SendConversationApplyResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;
    public static final ProtoAdapter<SendConversationApplyResponseBody> ADAPTER = new ProtoAdapter_SendConversationApplyResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_SendConversationApplyResponseBody extends ProtoAdapter<SendConversationApplyResponseBody> {
        public ProtoAdapter_SendConversationApplyResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendConversationApplyResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendConversationApplyResponseBody redact(SendConversationApplyResponseBody sendConversationApplyResponseBody) {
            Builder builderNewBuilder = sendConversationApplyResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendConversationApplyResponseBody sendConversationApplyResponseBody) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, sendConversationApplyResponseBody.status) + ProtoAdapter.INT64.encodedSizeWithTag(2, sendConversationApplyResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(3, sendConversationApplyResponseBody.check_message) + sendConversationApplyResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendConversationApplyResponseBody decode(ProtoReader protoReader) {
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
                                builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.status(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, SendConversationApplyResponseBody sendConversationApplyResponseBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, sendConversationApplyResponseBody.status);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, sendConversationApplyResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, sendConversationApplyResponseBody.check_message);
            protoWriter.writeBytes(sendConversationApplyResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SendConversationApplyResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public SendConversationApplyResponseBody build() {
            return new SendConversationApplyResponseBody(this.status, this.check_code, this.check_message, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.status = this.status;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Integer num = this.status;
            int iHashCode4 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode4 = str.hashCode();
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
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        sb.replace(0, 2, "SendConversationApplyResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendConversationApplyResponseBody)) {
            return false;
        }
        SendConversationApplyResponseBody sendConversationApplyResponseBody = (SendConversationApplyResponseBody) obj;
        if (unknownFields().equals(sendConversationApplyResponseBody.unknownFields()) && Internal.equals(this.status, sendConversationApplyResponseBody.status) && Internal.equals(this.check_code, sendConversationApplyResponseBody.check_code) && Internal.equals(this.check_message, sendConversationApplyResponseBody.check_message)) {
            return true;
        }
        return false;
    }

    public SendConversationApplyResponseBody(Integer num, Long l, String str) {
        this(num, l, str, ByteString.EMPTY);
    }

    public SendConversationApplyResponseBody(Integer num, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num;
        this.check_code = l;
        this.check_message = str;
    }
}
