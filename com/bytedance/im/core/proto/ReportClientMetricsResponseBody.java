package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class ReportClientMetricsResponseBody extends Message<ReportClientMetricsResponseBody, Builder> {
    public static final ProtoAdapter<ReportClientMetricsResponseBody> ADAPTER = new ProtoAdapter_ReportClientMetricsResponseBody();
    public static final long serialVersionUID = 0;

    public static final class ProtoAdapter_ReportClientMetricsResponseBody extends ProtoAdapter<ReportClientMetricsResponseBody> {
        public ProtoAdapter_ReportClientMetricsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ReportClientMetricsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReportClientMetricsResponseBody reportClientMetricsResponseBody) {
            return reportClientMetricsResponseBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReportClientMetricsResponseBody redact(ReportClientMetricsResponseBody reportClientMetricsResponseBody) {
            Builder builderNewBuilder = reportClientMetricsResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReportClientMetricsResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReportClientMetricsResponseBody reportClientMetricsResponseBody) {
            protoWriter.writeBytes(reportClientMetricsResponseBody.unknownFields());
        }
    }

    public ReportClientMetricsResponseBody() {
        this(ByteString.EMPTY);
    }

    public static final class Builder extends Message.Builder<ReportClientMetricsResponseBody, Builder> {
        @Override // com.squareup.wire.Message.Builder
        public ReportClientMetricsResponseBody build() {
            return new ReportClientMetricsResponseBody(buildUnknownFields());
        }
    }

    public int hashCode() {
        return unknownFields().hashCode();
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.replace(0, 2, "ReportClientMetricsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        return obj instanceof ReportClientMetricsResponseBody;
    }

    public ReportClientMetricsResponseBody(ByteString byteString) {
        super(ADAPTER, byteString);
    }
}
