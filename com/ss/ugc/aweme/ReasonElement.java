package com.ss.ugc.aweme;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Objects;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReasonElement extends Message<ReasonElement, Builder> {
    public static final ProtoAdapter<ReasonElement> ADAPTER = new ProtoAdapter_ReasonElement();
    public static final long serialVersionUID = 0;

    @SerializedName("image")
    @WireField(adapter = "com.ss.ugc.aweme.ReasonImageInfo#ADAPTER", tag = 2)
    public ReasonImageInfo image;

    @SerializedName("text")
    @WireField(adapter = "com.ss.ugc.aweme.ReasonTextInfo#ADAPTER", tag = 1)
    public ReasonTextInfo text;

    public static final class ProtoAdapter_ReasonElement extends ProtoAdapter<ReasonElement> {
        public ProtoAdapter_ReasonElement() {
            super(FieldEncoding.LENGTH_DELIMITED, ReasonElement.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReasonElement reasonElement) {
            return ReasonTextInfo.ADAPTER.encodedSizeWithTag(1, reasonElement.text) + ReasonImageInfo.ADAPTER.encodedSizeWithTag(2, reasonElement.image) + reasonElement.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReasonElement decode(ProtoReader protoReader) {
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
                            builder.image(ReasonImageInfo.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.text(ReasonTextInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReasonElement reasonElement) {
            ReasonTextInfo.ADAPTER.encodeWithTag(protoWriter, 1, reasonElement.text);
            ReasonImageInfo.ADAPTER.encodeWithTag(protoWriter, 2, reasonElement.image);
            protoWriter.writeBytes(reasonElement.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReasonElement, Builder> {
        public ReasonImageInfo image;
        public ReasonTextInfo text;

        @Override // com.squareup.wire.Message.Builder
        public ReasonElement build() {
            return new ReasonElement(this.text, this.image, buildUnknownFields());
        }

        public Builder image(ReasonImageInfo reasonImageInfo) {
            this.image = reasonImageInfo;
            return this;
        }

        public Builder text(ReasonTextInfo reasonTextInfo) {
            this.text = reasonTextInfo;
            return this;
        }
    }

    public ReasonElement() {
        super(ADAPTER, ByteString.EMPTY);
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.text = this.text;
        builder.image = this.image;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = unknownFields().hashCode() + Objects.hash(this.text, this.image);
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.text != null) {
            sb.append(", text=");
            sb.append(this.text);
        }
        if (this.image != null) {
            sb.append(", image=");
            sb.append(this.image);
        }
        sb.replace(0, 2, "ReasonElement{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReasonElement)) {
            return false;
        }
        ReasonElement reasonElement = (ReasonElement) obj;
        if (unknownFields().equals(reasonElement.unknownFields()) && Internal.equals(this.text, reasonElement.text) && Internal.equals(this.image, reasonElement.image)) {
            return true;
        }
        return false;
    }

    public ReasonElement(ReasonTextInfo reasonTextInfo, ReasonImageInfo reasonImageInfo) {
        this(reasonTextInfo, reasonImageInfo, ByteString.EMPTY);
    }

    public ReasonElement(ReasonTextInfo reasonTextInfo, ReasonImageInfo reasonImageInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.text = reasonTextInfo;
        this.image = reasonImageInfo;
    }
}
