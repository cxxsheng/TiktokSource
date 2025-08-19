package com.bytedance.ug.sdk.luckydog.link.pb;

import android.os.Parcelable;
import com.squareup.wire.AndroidMessage;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class WebcastFireworkMultiMessage extends AndroidMessage<WebcastFireworkMultiMessage, Builder> {
    public static final ProtoAdapter<WebcastFireworkMultiMessage> ADAPTER;
    public static final Parcelable.Creator<WebcastFireworkMultiMessage> CREATOR;
    public static final ByteString DEFAULT_BIZMSG;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString bizMsg;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.Common#ADAPTER", tag = 1)
    public final Common common;

    public static final class ProtoAdapter_WebcastFireworkMultiMessage extends ProtoAdapter<WebcastFireworkMultiMessage> {
        public ProtoAdapter_WebcastFireworkMultiMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, WebcastFireworkMultiMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WebcastFireworkMultiMessage webcastFireworkMultiMessage) {
            return Common.ADAPTER.encodedSizeWithTag(1, webcastFireworkMultiMessage.common) + ProtoAdapter.BYTES.encodedSizeWithTag(2, webcastFireworkMultiMessage.bizMsg) + webcastFireworkMultiMessage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public WebcastFireworkMultiMessage redact(WebcastFireworkMultiMessage webcastFireworkMultiMessage) {
            Builder builderNewBuilder = webcastFireworkMultiMessage.newBuilder();
            Common common = builderNewBuilder.common;
            if (common != null) {
                builderNewBuilder.common = Common.ADAPTER.redact(common);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WebcastFireworkMultiMessage decode(ProtoReader protoReader) {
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
                            builder.bizMsg(ProtoAdapter.BYTES.decode(protoReader));
                        }
                    } else {
                        builder.common(Common.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, WebcastFireworkMultiMessage webcastFireworkMultiMessage) {
            Common.ADAPTER.encodeWithTag(protoWriter, 1, webcastFireworkMultiMessage.common);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 2, webcastFireworkMultiMessage.bizMsg);
            protoWriter.writeBytes(webcastFireworkMultiMessage.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<WebcastFireworkMultiMessage, Builder> {
        public ByteString bizMsg = ByteString.EMPTY;
        public Common common;

        @Override // com.squareup.wire.Message.Builder
        public WebcastFireworkMultiMessage build() {
            return new WebcastFireworkMultiMessage(this.common, this.bizMsg, buildUnknownFields());
        }

        public Builder bizMsg(ByteString byteString) {
            this.bizMsg = byteString;
            return this;
        }

        public Builder common(Common common) {
            this.common = common;
            return this;
        }
    }

    static {
        ProtoAdapter_WebcastFireworkMultiMessage protoAdapter_WebcastFireworkMultiMessage = new ProtoAdapter_WebcastFireworkMultiMessage();
        ADAPTER = protoAdapter_WebcastFireworkMultiMessage;
        CREATOR = AndroidMessage.newCreator(protoAdapter_WebcastFireworkMultiMessage);
        DEFAULT_BIZMSG = ByteString.EMPTY;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.common = this.common;
        builder.bizMsg = this.bizMsg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Common common = this.common;
            int iHashCode3 = 0;
            if (common != null) {
                iHashCode = common.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            ByteString byteString = this.bizMsg;
            if (byteString != null) {
                iHashCode3 = byteString.hashCode();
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
        if (this.common != null) {
            sb.append(", common=");
            sb.append(this.common);
        }
        sb.replace(0, 2, "WebcastFireworkMultiMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebcastFireworkMultiMessage)) {
            return false;
        }
        WebcastFireworkMultiMessage webcastFireworkMultiMessage = (WebcastFireworkMultiMessage) obj;
        if (unknownFields().equals(webcastFireworkMultiMessage.unknownFields()) && Internal.equals(this.common, webcastFireworkMultiMessage.common) && Internal.equals(this.bizMsg, webcastFireworkMultiMessage.bizMsg)) {
            return true;
        }
        return false;
    }

    public WebcastFireworkMultiMessage(Common common, ByteString byteString) {
        this(common, byteString, ByteString.EMPTY);
    }

    public WebcastFireworkMultiMessage(Common common, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.common = common;
        this.bizMsg = byteString;
    }
}
