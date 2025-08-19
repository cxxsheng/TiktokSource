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
public final class ConversationUpdateBotResponseBody extends Message<ConversationUpdateBotResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String extra_info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;
    public static final ProtoAdapter<ConversationUpdateBotResponseBody> ADAPTER = new ProtoAdapter_ConversationUpdateBotResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_ConversationUpdateBotResponseBody extends ProtoAdapter<ConversationUpdateBotResponseBody> {
        public ProtoAdapter_ConversationUpdateBotResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ConversationUpdateBotResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ConversationUpdateBotResponseBody redact(ConversationUpdateBotResponseBody conversationUpdateBotResponseBody) {
            Builder builderNewBuilder = conversationUpdateBotResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ConversationUpdateBotResponseBody conversationUpdateBotResponseBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, conversationUpdateBotResponseBody.status);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, conversationUpdateBotResponseBody.extra_info) + ProtoAdapter.INT64.encodedSizeWithTag(3, conversationUpdateBotResponseBody.check_code) + protoAdapter.encodedSizeWithTag(4, conversationUpdateBotResponseBody.check_message) + conversationUpdateBotResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ConversationUpdateBotResponseBody decode(ProtoReader protoReader) {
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
                                    builder.check_message(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.check_code(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.extra_info(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, ConversationUpdateBotResponseBody conversationUpdateBotResponseBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, conversationUpdateBotResponseBody.status);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 2, conversationUpdateBotResponseBody.extra_info);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, conversationUpdateBotResponseBody.check_code);
            protoAdapter.encodeWithTag(protoWriter, 4, conversationUpdateBotResponseBody.check_message);
            protoWriter.writeBytes(conversationUpdateBotResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ConversationUpdateBotResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public String extra_info;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public ConversationUpdateBotResponseBody build() {
            return new ConversationUpdateBotResponseBody(this.status, this.extra_info, this.check_code, this.check_message, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder extra_info(String str) {
            this.extra_info = str;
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
        builder.extra_info = this.extra_info;
        builder.check_code = this.check_code;
        builder.check_message = this.check_message;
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
            Integer num = this.status;
            int iHashCode5 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            String str = this.extra_info;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode3 = l.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            String str2 = this.check_message;
            if (str2 != null) {
                iHashCode5 = str2.hashCode();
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
        if (this.status != null) {
            sb.append(", status=");
            sb.append(this.status);
        }
        if (this.extra_info != null) {
            sb.append(", extra_info=");
            sb.append(this.extra_info);
        }
        if (this.check_code != null) {
            sb.append(", check_code=");
            sb.append(this.check_code);
        }
        if (this.check_message != null) {
            sb.append(", check_message=");
            sb.append(this.check_message);
        }
        sb.replace(0, 2, "ConversationUpdateBotResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConversationUpdateBotResponseBody)) {
            return false;
        }
        ConversationUpdateBotResponseBody conversationUpdateBotResponseBody = (ConversationUpdateBotResponseBody) obj;
        if (unknownFields().equals(conversationUpdateBotResponseBody.unknownFields()) && Internal.equals(this.status, conversationUpdateBotResponseBody.status) && Internal.equals(this.extra_info, conversationUpdateBotResponseBody.extra_info) && Internal.equals(this.check_code, conversationUpdateBotResponseBody.check_code) && Internal.equals(this.check_message, conversationUpdateBotResponseBody.check_message)) {
            return true;
        }
        return false;
    }

    public ConversationUpdateBotResponseBody(Integer num, String str, Long l, String str2) {
        this(num, str, l, str2, ByteString.EMPTY);
    }

    public ConversationUpdateBotResponseBody(Integer num, String str, Long l, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num;
        this.extra_info = str;
        this.check_code = l;
        this.check_message = str2;
    }
}
