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
public final class ReportConversationCoreInfoExtResponseBody extends Message<ReportConversationCoreInfoExtResponseBody, Builder> {
    public static final ProtoAdapter<ReportConversationCoreInfoExtResponseBody> ADAPTER = new ProtoAdapter_ReportConversationCoreInfoExtResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 1)
    public final List<String> not_match_ext_key;

    public static final class ProtoAdapter_ReportConversationCoreInfoExtResponseBody extends ProtoAdapter<ReportConversationCoreInfoExtResponseBody> {
        public ProtoAdapter_ReportConversationCoreInfoExtResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ReportConversationCoreInfoExtResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReportConversationCoreInfoExtResponseBody redact(ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody) {
            Builder builderNewBuilder = reportConversationCoreInfoExtResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody) {
            return ProtoAdapter.STRING.asRepeated().encodedSizeWithTag(1, reportConversationCoreInfoExtResponseBody.not_match_ext_key) + reportConversationCoreInfoExtResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReportConversationCoreInfoExtResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.not_match_ext_key.add(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody) {
            ProtoAdapter.STRING.asRepeated().encodeWithTag(protoWriter, 1, reportConversationCoreInfoExtResponseBody.not_match_ext_key);
            protoWriter.writeBytes(reportConversationCoreInfoExtResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReportConversationCoreInfoExtResponseBody, Builder> {
        public List<String> not_match_ext_key = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ReportConversationCoreInfoExtResponseBody build() {
            return new ReportConversationCoreInfoExtResponseBody(this.not_match_ext_key, buildUnknownFields());
        }

        public Builder not_match_ext_key(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.not_match_ext_key = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.not_match_ext_key.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.not_match_ext_key = Internal.copyOf("not_match_ext_key", this.not_match_ext_key);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.not_match_ext_key.isEmpty()) {
            sb.append(", not_match_ext_key=");
            sb.append(this.not_match_ext_key);
        }
        sb.replace(0, 2, "ReportConversationCoreInfoExtResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public ReportConversationCoreInfoExtResponseBody(List<String> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReportConversationCoreInfoExtResponseBody)) {
            return false;
        }
        ReportConversationCoreInfoExtResponseBody reportConversationCoreInfoExtResponseBody = (ReportConversationCoreInfoExtResponseBody) obj;
        if (unknownFields().equals(reportConversationCoreInfoExtResponseBody.unknownFields()) && this.not_match_ext_key.equals(reportConversationCoreInfoExtResponseBody.not_match_ext_key)) {
            return true;
        }
        return false;
    }

    public ReportConversationCoreInfoExtResponseBody(List<String> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.not_match_ext_key = Internal.immutableCopyOf("not_match_ext_key", list);
    }
}
