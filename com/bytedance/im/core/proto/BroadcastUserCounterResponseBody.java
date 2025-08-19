package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class BroadcastUserCounterResponseBody extends Message<BroadcastUserCounterResponseBody, Builder> {
    public static final ProtoAdapter<BroadcastUserCounterResponseBody> ADAPTER = new ProtoAdapter_BroadcastUserCounterResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.BroadcastUserInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<BroadcastUserInfo> infos;

    public static final class ProtoAdapter_BroadcastUserCounterResponseBody extends ProtoAdapter<BroadcastUserCounterResponseBody> {
        public ProtoAdapter_BroadcastUserCounterResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, BroadcastUserCounterResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BroadcastUserCounterResponseBody broadcastUserCounterResponseBody) {
            return BroadcastUserInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, broadcastUserCounterResponseBody.infos) + broadcastUserCounterResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastUserCounterResponseBody redact(BroadcastUserCounterResponseBody broadcastUserCounterResponseBody) {
            Builder builderNewBuilder = broadcastUserCounterResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.infos, BroadcastUserInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BroadcastUserCounterResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.infos.add(BroadcastUserInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BroadcastUserCounterResponseBody broadcastUserCounterResponseBody) {
            BroadcastUserInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, broadcastUserCounterResponseBody.infos);
            protoWriter.writeBytes(broadcastUserCounterResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<BroadcastUserCounterResponseBody, Builder> {
        public List<BroadcastUserInfo> infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public BroadcastUserCounterResponseBody build() {
            return new BroadcastUserCounterResponseBody(this.infos, buildUnknownFields());
        }

        public Builder infos(List<BroadcastUserInfo> list) {
            Internal.checkElementsNotNull(list);
            this.infos = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.infos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.infos = Internal.copyOf("infos", this.infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.infos.isEmpty()) {
            sb.append(", infos=");
            sb.append(this.infos);
        }
        sb.replace(0, 2, "BroadcastUserCounterResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public BroadcastUserCounterResponseBody(List<BroadcastUserInfo> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BroadcastUserCounterResponseBody)) {
            return false;
        }
        BroadcastUserCounterResponseBody broadcastUserCounterResponseBody = (BroadcastUserCounterResponseBody) obj;
        if (unknownFields().equals(broadcastUserCounterResponseBody.unknownFields()) && this.infos.equals(broadcastUserCounterResponseBody.infos)) {
            return true;
        }
        return false;
    }

    public BroadcastUserCounterResponseBody(List<BroadcastUserInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.infos = Internal.immutableCopyOf("infos", list);
    }
}
