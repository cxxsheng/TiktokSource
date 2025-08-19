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
public final class ChannelHeartBeatRequestBody extends Message<ChannelHeartBeatRequestBody, Builder> {
    public static final ProtoAdapter<ChannelHeartBeatRequestBody> ADAPTER = new ProtoAdapter_ChannelHeartBeatRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String channel_id;

    public static final class ProtoAdapter_ChannelHeartBeatRequestBody extends ProtoAdapter<ChannelHeartBeatRequestBody> {
        public ProtoAdapter_ChannelHeartBeatRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ChannelHeartBeatRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ChannelHeartBeatRequestBody redact(ChannelHeartBeatRequestBody channelHeartBeatRequestBody) {
            Builder builderNewBuilder = channelHeartBeatRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ChannelHeartBeatRequestBody channelHeartBeatRequestBody) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, channelHeartBeatRequestBody.channel_id) + channelHeartBeatRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ChannelHeartBeatRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.channel_id(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ChannelHeartBeatRequestBody channelHeartBeatRequestBody) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, channelHeartBeatRequestBody.channel_id);
            protoWriter.writeBytes(channelHeartBeatRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ChannelHeartBeatRequestBody, Builder> {
        public String channel_id;

        @Override // com.squareup.wire.Message.Builder
        public ChannelHeartBeatRequestBody build() {
            return new ChannelHeartBeatRequestBody(this.channel_id, buildUnknownFields());
        }

        public Builder channel_id(String str) {
            this.channel_id = str;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.channel_id;
            if (str != null) {
                iHashCode = str.hashCode();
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
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.channel_id = this.channel_id;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.channel_id != null) {
            sb.append(", channel_id=");
            sb.append(this.channel_id);
        }
        sb.replace(0, 2, "ChannelHeartBeatRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public ChannelHeartBeatRequestBody(String str) {
        this(str, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ChannelHeartBeatRequestBody)) {
            return false;
        }
        ChannelHeartBeatRequestBody channelHeartBeatRequestBody = (ChannelHeartBeatRequestBody) obj;
        if (unknownFields().equals(channelHeartBeatRequestBody.unknownFields()) && Internal.equals(this.channel_id, channelHeartBeatRequestBody.channel_id)) {
            return true;
        }
        return false;
    }

    public ChannelHeartBeatRequestBody(String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.channel_id = str;
    }
}
