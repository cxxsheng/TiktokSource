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
public final class JoinVoipRequestBody extends Message<JoinVoipRequestBody, Builder> {
    public static final ProtoAdapter<JoinVoipRequestBody> ADAPTER = new ProtoAdapter_JoinVoipRequestBody();
    public static final Long DEFAULT_CON_SHORT_ID = 0L;
    public static final Integer DEFAULT_GEN_TOKEN_TYPE = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String channel_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer gen_token_type;

    public static final class ProtoAdapter_JoinVoipRequestBody extends ProtoAdapter<JoinVoipRequestBody> {
        public ProtoAdapter_JoinVoipRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, JoinVoipRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public JoinVoipRequestBody redact(JoinVoipRequestBody joinVoipRequestBody) {
            Builder builderNewBuilder = joinVoipRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(JoinVoipRequestBody joinVoipRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, joinVoipRequestBody.con_short_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, joinVoipRequestBody.channel_id) + ProtoAdapter.INT32.encodedSizeWithTag(3, joinVoipRequestBody.gen_token_type) + joinVoipRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public JoinVoipRequestBody decode(ProtoReader protoReader) {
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
                                builder.gen_token_type(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.channel_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.con_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, JoinVoipRequestBody joinVoipRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, joinVoipRequestBody.con_short_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, joinVoipRequestBody.channel_id);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, joinVoipRequestBody.gen_token_type);
            protoWriter.writeBytes(joinVoipRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<JoinVoipRequestBody, Builder> {
        public String channel_id;
        public Long con_short_id;
        public Integer gen_token_type;

        @Override // com.squareup.wire.Message.Builder
        public JoinVoipRequestBody build() {
            return new JoinVoipRequestBody(this.con_short_id, this.channel_id, this.gen_token_type, buildUnknownFields());
        }

        public Builder channel_id(String str) {
            this.channel_id = str;
            return this;
        }

        public Builder con_short_id(Long l) {
            this.con_short_id = l;
            return this;
        }

        public Builder gen_token_type(Integer num) {
            this.gen_token_type = num;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.con_short_id = this.con_short_id;
        builder.channel_id = this.channel_id;
        builder.gen_token_type = this.gen_token_type;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = unknownFields().hashCode() * 37;
            Long l = this.con_short_id;
            int iHashCode4 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            String str = this.channel_id;
            if (str != null) {
                iHashCode2 = str.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            Integer num = this.gen_token_type;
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
        if (this.con_short_id != null) {
            sb.append(", con_short_id=");
            sb.append(this.con_short_id);
        }
        if (this.channel_id != null) {
            sb.append(", channel_id=");
            sb.append(this.channel_id);
        }
        if (this.gen_token_type != null) {
            sb.append(", gen_token_type=");
            sb.append(this.gen_token_type);
        }
        sb.replace(0, 2, "JoinVoipRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof JoinVoipRequestBody)) {
            return false;
        }
        JoinVoipRequestBody joinVoipRequestBody = (JoinVoipRequestBody) obj;
        if (unknownFields().equals(joinVoipRequestBody.unknownFields()) && Internal.equals(this.con_short_id, joinVoipRequestBody.con_short_id) && Internal.equals(this.channel_id, joinVoipRequestBody.channel_id) && Internal.equals(this.gen_token_type, joinVoipRequestBody.gen_token_type)) {
            return true;
        }
        return false;
    }

    public JoinVoipRequestBody(Long l, String str, Integer num) {
        this(l, str, num, ByteString.EMPTY);
    }

    public JoinVoipRequestBody(Long l, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.con_short_id = l;
        this.channel_id = str;
        this.gen_token_type = num;
    }
}
