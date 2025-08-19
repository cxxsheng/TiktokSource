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
public final class WebcastJackfruitMessage extends AndroidMessage<WebcastJackfruitMessage, Builder> {
    public static final ProtoAdapter<WebcastJackfruitMessage> ADAPTER;
    public static final Parcelable.Creator<WebcastJackfruitMessage> CREATOR;
    public static final ByteString DEFAULT_BIZMSG;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BYTES", tag = 2)
    public final ByteString bizMsg;

    @WireField(adapter = "com.ss.ugc.live.sdk.msg.Common#ADAPTER", tag = 1)
    public final Common common;

    public static final class ProtoAdapter_WebcastJackfruitMessage extends ProtoAdapter<WebcastJackfruitMessage> {
        public ProtoAdapter_WebcastJackfruitMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, WebcastJackfruitMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(WebcastJackfruitMessage webcastJackfruitMessage) {
            return Common.ADAPTER.encodedSizeWithTag(1, webcastJackfruitMessage.common) + ProtoAdapter.BYTES.encodedSizeWithTag(2, webcastJackfruitMessage.bizMsg) + webcastJackfruitMessage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public WebcastJackfruitMessage redact(WebcastJackfruitMessage webcastJackfruitMessage) {
            Builder builderNewBuilder = webcastJackfruitMessage.newBuilder();
            Common common = builderNewBuilder.common;
            if (common != null) {
                builderNewBuilder.common = Common.ADAPTER.redact(common);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public WebcastJackfruitMessage decode(ProtoReader protoReader) {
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
        public void encode(ProtoWriter protoWriter, WebcastJackfruitMessage webcastJackfruitMessage) {
            Common.ADAPTER.encodeWithTag(protoWriter, 1, webcastJackfruitMessage.common);
            ProtoAdapter.BYTES.encodeWithTag(protoWriter, 2, webcastJackfruitMessage.bizMsg);
            protoWriter.writeBytes(webcastJackfruitMessage.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<WebcastJackfruitMessage, Builder> {
        public ByteString bizMsg = ByteString.EMPTY;
        public Common common;

        @Override // com.squareup.wire.Message.Builder
        public WebcastJackfruitMessage build() {
            return new WebcastJackfruitMessage(this.common, this.bizMsg, buildUnknownFields());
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
        ProtoAdapter_WebcastJackfruitMessage protoAdapter_WebcastJackfruitMessage = new ProtoAdapter_WebcastJackfruitMessage();
        ADAPTER = protoAdapter_WebcastJackfruitMessage;
        CREATOR = AndroidMessage.newCreator(protoAdapter_WebcastJackfruitMessage);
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
        sb.replace(0, 2, "WebcastJackfruitMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WebcastJackfruitMessage)) {
            return false;
        }
        WebcastJackfruitMessage webcastJackfruitMessage = (WebcastJackfruitMessage) obj;
        if (unknownFields().equals(webcastJackfruitMessage.unknownFields()) && Internal.equals(this.common, webcastJackfruitMessage.common) && Internal.equals(this.bizMsg, webcastJackfruitMessage.bizMsg)) {
            return true;
        }
        return false;
    }

    public WebcastJackfruitMessage(Common common, ByteString byteString) {
        this(common, byteString, ByteString.EMPTY);
    }

    public WebcastJackfruitMessage(Common common, ByteString byteString, ByteString byteString2) {
        super(ADAPTER, byteString2);
        this.common = common;
        this.bizMsg = byteString;
    }
}
