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
public final class SendFriendApplyResponseBody extends Message<SendFriendApplyResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String apply_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 4)
    public final Long index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer status;
    public static final ProtoAdapter<SendFriendApplyResponseBody> ADAPTER = new ProtoAdapter_SendFriendApplyResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;
    public static final Long DEFAULT_INDEX = 0L;

    public static final class ProtoAdapter_SendFriendApplyResponseBody extends ProtoAdapter<SendFriendApplyResponseBody> {
        public ProtoAdapter_SendFriendApplyResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, SendFriendApplyResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public SendFriendApplyResponseBody redact(SendFriendApplyResponseBody sendFriendApplyResponseBody) {
            Builder builderNewBuilder = sendFriendApplyResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(SendFriendApplyResponseBody sendFriendApplyResponseBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT32.encodedSizeWithTag(1, sendFriendApplyResponseBody.status);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, sendFriendApplyResponseBody.check_code);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, sendFriendApplyResponseBody.check_message) + protoAdapter.encodedSizeWithTag(4, sendFriendApplyResponseBody.index) + protoAdapter2.encodedSizeWithTag(5, sendFriendApplyResponseBody.apply_id) + sendFriendApplyResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public SendFriendApplyResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.apply_id(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.index(ProtoAdapter.INT64.decode(protoReader));
                                }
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
        public void encode(ProtoWriter protoWriter, SendFriendApplyResponseBody sendFriendApplyResponseBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, sendFriendApplyResponseBody.status);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 2, sendFriendApplyResponseBody.check_code);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, sendFriendApplyResponseBody.check_message);
            protoAdapter.encodeWithTag(protoWriter, 4, sendFriendApplyResponseBody.index);
            protoAdapter2.encodeWithTag(protoWriter, 5, sendFriendApplyResponseBody.apply_id);
            protoWriter.writeBytes(sendFriendApplyResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<SendFriendApplyResponseBody, Builder> {
        public String apply_id;
        public Long check_code;
        public String check_message;
        public Long index;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public SendFriendApplyResponseBody build() {
            return new SendFriendApplyResponseBody(this.status, this.check_code, this.check_message, this.index, this.apply_id, buildUnknownFields());
        }

        public Builder apply_id(String str) {
            this.apply_id = str;
            return this;
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder index(Long l) {
            this.index = l;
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
        builder.index = this.index;
        builder.apply_id = this.apply_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode5 = unknownFields().hashCode() * 37;
            Integer num = this.status;
            int iHashCode6 = 0;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode5 + iHashCode) * 37;
            Long l = this.check_code;
            if (l != null) {
                iHashCode2 = l.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str = this.check_message;
            if (str != null) {
                iHashCode3 = str.hashCode();
            } else {
                iHashCode3 = 0;
            }
            int i4 = (i3 + iHashCode3) * 37;
            Long l2 = this.index;
            if (l2 != null) {
                iHashCode4 = l2.hashCode();
            } else {
                iHashCode4 = 0;
            }
            int i5 = (i4 + iHashCode4) * 37;
            String str2 = this.apply_id;
            if (str2 != null) {
                iHashCode6 = str2.hashCode();
            }
            int i6 = i5 + iHashCode6;
            this.hashCode = i6;
            return i6;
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
        if (this.index != null) {
            sb.append(", index=");
            sb.append(this.index);
        }
        if (this.apply_id != null) {
            sb.append(", apply_id=");
            sb.append(this.apply_id);
        }
        sb.replace(0, 2, "SendFriendApplyResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof SendFriendApplyResponseBody)) {
            return false;
        }
        SendFriendApplyResponseBody sendFriendApplyResponseBody = (SendFriendApplyResponseBody) obj;
        if (unknownFields().equals(sendFriendApplyResponseBody.unknownFields()) && Internal.equals(this.status, sendFriendApplyResponseBody.status) && Internal.equals(this.check_code, sendFriendApplyResponseBody.check_code) && Internal.equals(this.check_message, sendFriendApplyResponseBody.check_message) && Internal.equals(this.index, sendFriendApplyResponseBody.index) && Internal.equals(this.apply_id, sendFriendApplyResponseBody.apply_id)) {
            return true;
        }
        return false;
    }

    public SendFriendApplyResponseBody(Integer num, Long l, String str, Long l2, String str2) {
        this(num, l, str, l2, str2, ByteString.EMPTY);
    }

    public SendFriendApplyResponseBody(Integer num, Long l, String str, Long l2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.status = num;
        this.check_code = l;
        this.check_message = str;
        this.index = l2;
        this.apply_id = str2;
    }
}
