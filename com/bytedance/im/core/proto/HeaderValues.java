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
public final class HeaderValues extends Message<HeaderValues, Builder> {
    public static final ProtoAdapter<HeaderValues> ADAPTER = new ProtoAdapter_HeaderValues();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> values;

    public static final class ProtoAdapter_HeaderValues extends ProtoAdapter<HeaderValues> {
        public ProtoAdapter_HeaderValues() {
            super(FieldEncoding.LENGTH_DELIMITED, HeaderValues.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public HeaderValues redact(HeaderValues headerValues) {
            Builder builderNewBuilder = headerValues.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HeaderValues headerValues) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, headerValues.values) + headerValues.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HeaderValues decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.values.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HeaderValues headerValues) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, headerValues.values);
            protoWriter.writeBytes(headerValues.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<HeaderValues, Builder> {
        public List<String> values = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public HeaderValues build() {
            return new HeaderValues(this.values, buildUnknownFields());
        }

        public Builder values(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.values = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.values.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.values = Internal.copyOf("values", this.values);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.values.isEmpty()) {
            sb.append(", values=");
            sb.append(this.values);
        }
        sb.replace(0, 2, "HeaderValues{");
        sb.append('}');
        return sb.toString();
    }

    public HeaderValues(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof HeaderValues)) {
            return false;
        }
        HeaderValues headerValues = (HeaderValues) obj;
        if (unknownFields().equals(headerValues.unknownFields()) && this.values.equals(headerValues.values)) {
            return true;
        }
        return false;
    }

    public HeaderValues(List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.values = Internal.immutableCopyOf("values", list);
    }
}
