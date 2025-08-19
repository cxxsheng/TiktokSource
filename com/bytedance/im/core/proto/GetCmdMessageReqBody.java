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
public final class GetCmdMessageReqBody extends Message<GetCmdMessageReqBody, Builder> {
    public static final ProtoAdapter<GetCmdMessageReqBody> ADAPTER = new ProtoAdapter_GetCmdMessageReqBody();
    public static final Long DEFAULT_CMD_INDEX = 0L;
    public static final Integer DEFAULT_NEW_USER = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long cmd_index;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 3)
    public final Integer new_user;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String source;

    public static final class ProtoAdapter_GetCmdMessageReqBody extends ProtoAdapter<GetCmdMessageReqBody> {
        public ProtoAdapter_GetCmdMessageReqBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetCmdMessageReqBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageReqBody redact(GetCmdMessageReqBody getCmdMessageReqBody) {
            Builder builderNewBuilder = getCmdMessageReqBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetCmdMessageReqBody getCmdMessageReqBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getCmdMessageReqBody.cmd_index) + ProtoAdapter.STRING.encodedSizeWithTag(2, getCmdMessageReqBody.source) + ProtoAdapter.INT32.encodedSizeWithTag(3, getCmdMessageReqBody.new_user) + getCmdMessageReqBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetCmdMessageReqBody decode(ProtoReader protoReader) {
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
                                builder.new_user(ProtoAdapter.INT32.decode(protoReader));
                            }
                        } else {
                            builder.source(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.cmd_index(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetCmdMessageReqBody getCmdMessageReqBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getCmdMessageReqBody.cmd_index);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, getCmdMessageReqBody.source);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, getCmdMessageReqBody.new_user);
            protoWriter.writeBytes(getCmdMessageReqBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd_index = this.cmd_index;
        builder.source = this.source;
        builder.new_user = this.new_user;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetCmdMessageReqBody, Builder> {
        public Long cmd_index;
        public Integer new_user;
        public String source;

        @Override // com.squareup.wire.Message.Builder
        public GetCmdMessageReqBody build() {
            Long l = this.cmd_index;
            if (l != null && this.source != null) {
                return new GetCmdMessageReqBody(this.cmd_index, this.source, this.new_user, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "cmd_index", this.source, "source");
        }

        public Builder cmd_index(Long l) {
            this.cmd_index = l;
            return this;
        }

        public Builder new_user(Integer num) {
            this.new_user = num;
            return this;
        }

        public Builder source(String str) {
            this.source = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.cmd_index.hashCode()) * 37) + this.source.hashCode()) * 37;
            Integer num = this.new_user;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", cmd_index=");
        sb.append(this.cmd_index);
        sb.append(", source=");
        sb.append(this.source);
        if (this.new_user != null) {
            sb.append(", new_user=");
            sb.append(this.new_user);
        }
        sb.replace(0, 2, "GetCmdMessageReqBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetCmdMessageReqBody)) {
            return false;
        }
        GetCmdMessageReqBody getCmdMessageReqBody = (GetCmdMessageReqBody) obj;
        if (unknownFields().equals(getCmdMessageReqBody.unknownFields()) && this.cmd_index.equals(getCmdMessageReqBody.cmd_index) && this.source.equals(getCmdMessageReqBody.source) && Internal.equals(this.new_user, getCmdMessageReqBody.new_user)) {
            return true;
        }
        return false;
    }

    public GetCmdMessageReqBody(Long l, String str, Integer num) {
        this(l, str, num, ByteString.EMPTY);
    }

    public GetCmdMessageReqBody(Long l, String str, Integer num, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd_index = l;
        this.source = str;
        this.new_user = num;
    }
}
