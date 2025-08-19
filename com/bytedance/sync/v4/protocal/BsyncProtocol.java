package com.bytedance.sync.v4.protocal;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BsyncProtocol extends Message<BsyncProtocol, Builder> {
    public static final ProtoAdapter<BsyncProtocol> ADAPTER = new ProtoAdapter_BsyncProtocol();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.BsyncHeader#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public final BsyncHeader header;

    @WireField(adapter = "com.bytedance.sync.v4.protocal.BsyncTopic#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<BsyncTopic> topics;

    public static final class ProtoAdapter_BsyncProtocol extends ProtoAdapter<BsyncProtocol> {
        public ProtoAdapter_BsyncProtocol() {
            super(FieldEncoding.LENGTH_DELIMITED, BsyncProtocol.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BsyncProtocol redact(BsyncProtocol bsyncProtocol) {
            Builder builderNewBuilder = bsyncProtocol.newBuilder();
            builderNewBuilder.header = BsyncHeader.ADAPTER.redact(builderNewBuilder.header);
            Internal.redactElements(builderNewBuilder.topics, BsyncTopic.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BsyncProtocol bsyncProtocol) {
            return BsyncHeader.ADAPTER.encodedSizeWithTag(1, bsyncProtocol.header) + BsyncTopic.ADAPTER.asRepeated().encodedSizeWithTag(2, bsyncProtocol.topics) + bsyncProtocol.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BsyncProtocol decode(ProtoReader protoReader) {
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
                            builder.topics.add(BsyncTopic.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.header(BsyncHeader.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BsyncProtocol bsyncProtocol) {
            BsyncHeader.ADAPTER.encodeWithTag(protoWriter, 1, bsyncProtocol.header);
            BsyncTopic.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, bsyncProtocol.topics);
            protoWriter.writeBytes(bsyncProtocol.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.header = this.header;
        builder.topics = Internal.copyOf(Constants.EXTRA_KEY_TOPICS, this.topics);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<BsyncProtocol, Builder> {
        public BsyncHeader header;
        public List<BsyncTopic> topics = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BsyncProtocol build() {
            BsyncHeader bsyncHeader = this.header;
            if (bsyncHeader != null) {
                return new BsyncProtocol(this.header, this.topics, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(bsyncHeader, "header");
        }

        public Builder header(BsyncHeader bsyncHeader) {
            this.header = bsyncHeader;
            return this;
        }

        public Builder topics(List<BsyncTopic> list) {
            Internal.checkElementsNotNull(list);
            this.topics = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.header.hashCode()) * 37) + this.topics.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", header=");
        sb.append(this.header);
        if (!this.topics.isEmpty()) {
            sb.append(", topics=");
            sb.append(this.topics);
        }
        sb.replace(0, 2, "BsyncProtocol{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BsyncProtocol)) {
            return false;
        }
        BsyncProtocol bsyncProtocol = (BsyncProtocol) obj;
        if (unknownFields().equals(bsyncProtocol.unknownFields()) && this.header.equals(bsyncProtocol.header) && this.topics.equals(bsyncProtocol.topics)) {
            return true;
        }
        return false;
    }

    public BsyncProtocol(BsyncHeader bsyncHeader, List<BsyncTopic> list) {
        this(bsyncHeader, list, ByteString.EMPTY);
    }

    public BsyncProtocol(BsyncHeader bsyncHeader, List<BsyncTopic> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.header = bsyncHeader;
        this.topics = Internal.immutableCopyOf(Constants.EXTRA_KEY_TOPICS, list);
    }
}
