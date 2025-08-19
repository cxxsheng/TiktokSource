package com.ss.android.ugc.aweme.hamlet.impl.message;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.ss.ugc.live.sdk.message.wrsc.data.Common;
import okio.ByteString;

/* loaded from: classes49.dex */
public final class HamletMessage extends Message<HamletMessage, Builder> {
    public static final ProtoAdapter<HamletMessage> ADAPTER = new ProtoAdapter_HamletMessage();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.android.livesdk.message.proto.Common#ADAPTER", tag = 1)
    public final Common common;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String content;

    public static final class ProtoAdapter_HamletMessage extends ProtoAdapter<HamletMessage> {
        public ProtoAdapter_HamletMessage() {
            super(FieldEncoding.LENGTH_DELIMITED, HamletMessage.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HamletMessage hamletMessage) {
            return Common.ADAPTER.encodedSizeWithTag(1, hamletMessage.common) + ProtoAdapter.STRING.encodedSizeWithTag(2, hamletMessage.content) + hamletMessage.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public HamletMessage redact(HamletMessage hamletMessage) {
            Builder builderNewBuilder = hamletMessage.newBuilder();
            Common common = builderNewBuilder.common;
            if (common != null) {
                builderNewBuilder.common = Common.ADAPTER.redact(common);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HamletMessage decode(ProtoReader protoReader) {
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
                            builder.content(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, HamletMessage hamletMessage) {
            Common.ADAPTER.encodeWithTag(protoWriter, 1, hamletMessage.common);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, hamletMessage.content);
            protoWriter.writeBytes(hamletMessage.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<HamletMessage, Builder> {
        public Common common;
        public String content;

        @Override // com.squareup.wire.Message.Builder
        public HamletMessage build() {
            return new HamletMessage(this.common, this.content, buildUnknownFields());
        }

        public Builder common(Common common) {
            this.common = common;
            return this;
        }

        public Builder content(String str) {
            this.content = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.common = this.common;
        builder.content = this.content;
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
            String str = this.content;
            if (str != null) {
                iHashCode3 = str.hashCode();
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
        if (this.content != null) {
            sb.append(", content=");
            sb.append(this.content);
        }
        sb.replace(0, 2, "HamletMessage{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HamletMessage)) {
            return false;
        }
        HamletMessage hamletMessage = (HamletMessage) obj;
        if (unknownFields().equals(hamletMessage.unknownFields()) && Internal.equals(this.common, hamletMessage.common) && Internal.equals(this.content, hamletMessage.content)) {
            return true;
        }
        return false;
    }

    public HamletMessage(Common common, String str) {
        this(common, str, ByteString.EMPTY);
    }

    public HamletMessage(Common common, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.common = common;
        this.content = str;
    }
}
