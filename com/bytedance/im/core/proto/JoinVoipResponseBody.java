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
public final class JoinVoipResponseBody extends Message<JoinVoipResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 3)
    public final Long check_code;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final String check_message;

    @WireField(adapter = "com.bytedance.im.core.proto.VoipInfo#ADAPTER", tag = 1)
    public final VoipInfo info;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer status;
    public static final ProtoAdapter<JoinVoipResponseBody> ADAPTER = new ProtoAdapter_JoinVoipResponseBody();
    public static final Integer DEFAULT_STATUS = 0;
    public static final Long DEFAULT_CHECK_CODE = 0L;

    public static final class ProtoAdapter_JoinVoipResponseBody extends ProtoAdapter<JoinVoipResponseBody> {
        public ProtoAdapter_JoinVoipResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, JoinVoipResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public JoinVoipResponseBody redact(JoinVoipResponseBody joinVoipResponseBody) {
            Builder builderNewBuilder = joinVoipResponseBody.newBuilder();
            VoipInfo voipInfo = builderNewBuilder.info;
            if (voipInfo != null) {
                builderNewBuilder.info = VoipInfo.ADAPTER.redact(voipInfo);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(JoinVoipResponseBody joinVoipResponseBody) {
            return VoipInfo.ADAPTER.encodedSizeWithTag(1, joinVoipResponseBody.info) + ProtoAdapter.INT32.encodedSizeWithTag(2, joinVoipResponseBody.status) + ProtoAdapter.INT64.encodedSizeWithTag(3, joinVoipResponseBody.check_code) + ProtoAdapter.STRING.encodedSizeWithTag(4, joinVoipResponseBody.check_message) + joinVoipResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public JoinVoipResponseBody decode(ProtoReader protoReader) {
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
                        builder.info(VoipInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, JoinVoipResponseBody joinVoipResponseBody) {
            VoipInfo.ADAPTER.encodeWithTag(protoWriter, 1, joinVoipResponseBody.info);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, joinVoipResponseBody.status);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 3, joinVoipResponseBody.check_code);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, joinVoipResponseBody.check_message);
            protoWriter.writeBytes(joinVoipResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<JoinVoipResponseBody, Builder> {
        public Long check_code;
        public String check_message;
        public VoipInfo info;
        public Integer status;

        @Override // com.squareup.wire.Message.Builder
        public JoinVoipResponseBody build() {
            return new JoinVoipResponseBody(this.info, this.status, this.check_code, this.check_message, buildUnknownFields());
        }

        public Builder check_code(Long l) {
            this.check_code = l;
            return this;
        }

        public Builder check_message(String str) {
            this.check_message = str;
            return this;
        }

        public Builder info(VoipInfo voipInfo) {
            this.info = voipInfo;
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
        builder.info = this.info;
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
            VoipInfo voipInfo = this.info;
            int iHashCode5 = 0;
            if (voipInfo != null) {
                iHashCode = voipInfo.hashCode();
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
        if (this.info != null) {
            sb.append(", info=");
            sb.append(this.info);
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
        sb.replace(0, 2, "JoinVoipResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JoinVoipResponseBody)) {
            return false;
        }
        JoinVoipResponseBody joinVoipResponseBody = (JoinVoipResponseBody) obj;
        if (unknownFields().equals(joinVoipResponseBody.unknownFields()) && Internal.equals(this.info, joinVoipResponseBody.info) && Internal.equals(this.status, joinVoipResponseBody.status) && Internal.equals(this.check_code, joinVoipResponseBody.check_code) && Internal.equals(this.check_message, joinVoipResponseBody.check_message)) {
            return true;
        }
        return false;
    }

    public JoinVoipResponseBody(VoipInfo voipInfo, Integer num, Long l, String str) {
        this(voipInfo, num, l, str, ByteString.EMPTY);
    }

    public JoinVoipResponseBody(VoipInfo voipInfo, Integer num, Long l, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.info = voipInfo;
        this.status = num;
        this.check_code = l;
        this.check_message = str;
    }
}
