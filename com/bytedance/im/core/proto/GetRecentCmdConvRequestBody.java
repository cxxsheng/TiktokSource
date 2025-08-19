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
public final class GetRecentCmdConvRequestBody extends Message<GetRecentCmdConvRequestBody, Builder> {
    public static final ProtoAdapter<GetRecentCmdConvRequestBody> ADAPTER = new ProtoAdapter_GetRecentCmdConvRequestBody();
    public static final Long DEFAULT_CMD_MESSAGE_CONV_VERSION = 0L;
    public static final Boolean DEFAULT_REVERSE = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long cmd_message_conv_version;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 2)
    public final Boolean reverse;

    public static final class ProtoAdapter_GetRecentCmdConvRequestBody extends ProtoAdapter<GetRecentCmdConvRequestBody> {
        public ProtoAdapter_GetRecentCmdConvRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetRecentCmdConvRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentCmdConvRequestBody redact(GetRecentCmdConvRequestBody getRecentCmdConvRequestBody) {
            Builder builderNewBuilder = getRecentCmdConvRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetRecentCmdConvRequestBody getRecentCmdConvRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getRecentCmdConvRequestBody.cmd_message_conv_version) + ProtoAdapter.BOOL.encodedSizeWithTag(2, getRecentCmdConvRequestBody.reverse) + getRecentCmdConvRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetRecentCmdConvRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                            builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                        } else {
                            builder.reverse(ProtoAdapter.BOOL.decode(protoReader));
                        }
                    } else {
                        builder.cmd_message_conv_version(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetRecentCmdConvRequestBody getRecentCmdConvRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getRecentCmdConvRequestBody.cmd_message_conv_version);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, getRecentCmdConvRequestBody.reverse);
            protoWriter.writeBytes(getRecentCmdConvRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetRecentCmdConvRequestBody, Builder> {
        public Long cmd_message_conv_version;
        public Boolean reverse;

        @Override // com.squareup.wire.Message.Builder
        public GetRecentCmdConvRequestBody build() {
            return new GetRecentCmdConvRequestBody(this.cmd_message_conv_version, this.reverse, buildUnknownFields());
        }

        public Builder cmd_message_conv_version(Long l) {
            this.cmd_message_conv_version = l;
            return this;
        }

        public Builder reverse(Boolean bool) {
            this.reverse = bool;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.cmd_message_conv_version = this.cmd_message_conv_version;
        builder.reverse = this.reverse;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.cmd_message_conv_version;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Boolean bool = this.reverse;
            if (bool != null) {
                iHashCode3 = bool.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.cmd_message_conv_version != null) {
            sb.append(", cmd_message_conv_version=");
            sb.append(this.cmd_message_conv_version);
        }
        if (this.reverse != null) {
            sb.append(", reverse=");
            sb.append(this.reverse);
        }
        sb.replace(0, 2, "GetRecentCmdConvRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetRecentCmdConvRequestBody)) {
            return false;
        }
        GetRecentCmdConvRequestBody getRecentCmdConvRequestBody = (GetRecentCmdConvRequestBody) obj;
        if (unknownFields().equals(getRecentCmdConvRequestBody.unknownFields()) && Internal.equals(this.cmd_message_conv_version, getRecentCmdConvRequestBody.cmd_message_conv_version) && Internal.equals(this.reverse, getRecentCmdConvRequestBody.reverse)) {
            return true;
        }
        return false;
    }

    public GetRecentCmdConvRequestBody(Long l, Boolean bool) {
        this(l, bool, ByteString.EMPTY);
    }

    public GetRecentCmdConvRequestBody(Long l, Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.cmd_message_conv_version = l;
        this.reverse = bool;
    }
}
