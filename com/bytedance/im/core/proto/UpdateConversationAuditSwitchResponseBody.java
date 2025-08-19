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
public final class UpdateConversationAuditSwitchResponseBody extends Message<UpdateConversationAuditSwitchResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String check_message;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean switch_status;
    public static final ProtoAdapter<UpdateConversationAuditSwitchResponseBody> ADAPTER = new ProtoAdapter_UpdateConversationAuditSwitchResponseBody();
    public static final Boolean DEFAULT_SWITCH_STATUS = Boolean.FALSE;
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_UpdateConversationAuditSwitchResponseBody extends ProtoAdapter<UpdateConversationAuditSwitchResponseBody> {
        public ProtoAdapter_UpdateConversationAuditSwitchResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateConversationAuditSwitchResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationAuditSwitchResponseBody redact(UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody) {
            Builder builderNewBuilder = updateConversationAuditSwitchResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, updateConversationAuditSwitchResponseBody.switch_status) + ProtoAdapter.INT32.encodedSizeWithTag(2, updateConversationAuditSwitchResponseBody.status) + ProtoAdapter.INT64.encodedSizeWithTag(3, updateConversationAuditSwitchResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(4, updateConversationAuditSwitchResponseBody.check_message) + updateConversationAuditSwitchResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateConversationAuditSwitchResponseBody decode(ProtoReader protoReader) {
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
                            builder.status(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.switch_status(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, updateConversationAuditSwitchResponseBody.switch_status);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, updateConversationAuditSwitchResponseBody.status);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, updateConversationAuditSwitchResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, updateConversationAuditSwitchResponseBody.check_message);
            protoWriter.writeBytes(updateConversationAuditSwitchResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateConversationAuditSwitchResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public Integer status;
        public Boolean switch_status;

        @Override // com.squareup.wire.Message.Builder
        public UpdateConversationAuditSwitchResponseBody build() {
            return new UpdateConversationAuditSwitchResponseBody(this.switch_status, this.status, this.check_code, this.check_message, buildUnknownFields());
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

        public Builder switch_status(Boolean bool) {
            this.switch_status = bool;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.switch_status = this.switch_status;
        builder.status = this.status;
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
            Boolean bool = this.switch_status;
            int iHashCode5 = 0;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode4 + iHashCode) * 37;
            Integer num = this.status;
            if (num != null) {
                iHashCode2 = num.hashCode();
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
            String str = this.check_message;
            if (str != null) {
                iHashCode5 = str.hashCode();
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
        if (this.switch_status != null) {
            sb.append(", switch_status=");
            sb.append(this.switch_status);
        }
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
        sb.replace(0, 2, "UpdateConversationAuditSwitchResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateConversationAuditSwitchResponseBody)) {
            return false;
        }
        UpdateConversationAuditSwitchResponseBody updateConversationAuditSwitchResponseBody = (UpdateConversationAuditSwitchResponseBody) obj;
        if (unknownFields().equals(updateConversationAuditSwitchResponseBody.unknownFields()) && Internal.equals(this.switch_status, updateConversationAuditSwitchResponseBody.switch_status) && Internal.equals(this.status, updateConversationAuditSwitchResponseBody.status) && Internal.equals(this.check_code, updateConversationAuditSwitchResponseBody.check_code) && Internal.equals(this.check_message, updateConversationAuditSwitchResponseBody.check_message)) {
            return true;
        }
        return false;
    }

    public UpdateConversationAuditSwitchResponseBody(Boolean bool, Integer num, Long l, String str) {
        this(bool, num, l, str, ByteString.EMPTY);
    }

    public UpdateConversationAuditSwitchResponseBody(Boolean bool, Integer num, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.switch_status = bool;
        this.status = num;
        this.check_code = l;
        this.check_message = str;
    }
}
