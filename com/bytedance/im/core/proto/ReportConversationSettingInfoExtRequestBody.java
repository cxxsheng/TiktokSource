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
public final class ReportConversationSettingInfoExtRequestBody extends Message<ReportConversationSettingInfoExtRequestBody, Builder> {
    public static final ProtoAdapter<ReportConversationSettingInfoExtRequestBody> ADAPTER = new ProtoAdapter_ReportConversationSettingInfoExtRequestBody();
    public static final Long DEFAULT_CONV_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long conv_short_id;

    @WireField(adapter = "com.bytedance.im.core.proto.ExtVersion#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<ExtVersion> ext_version;

    public static final class ProtoAdapter_ReportConversationSettingInfoExtRequestBody extends ProtoAdapter<ReportConversationSettingInfoExtRequestBody> {
        public ProtoAdapter_ReportConversationSettingInfoExtRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ReportConversationSettingInfoExtRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ReportConversationSettingInfoExtRequestBody redact(ReportConversationSettingInfoExtRequestBody reportConversationSettingInfoExtRequestBody) {
            Builder builderNewBuilder = reportConversationSettingInfoExtRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.ext_version, ExtVersion.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ReportConversationSettingInfoExtRequestBody reportConversationSettingInfoExtRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, reportConversationSettingInfoExtRequestBody.conv_short_id) + ExtVersion.ADAPTER.asRepeated().encodedSizeWithTag(2, reportConversationSettingInfoExtRequestBody.ext_version) + reportConversationSettingInfoExtRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ReportConversationSettingInfoExtRequestBody decode(ProtoReader protoReader) {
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
                            builder.ext_version.add(ExtVersion.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.conv_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ReportConversationSettingInfoExtRequestBody reportConversationSettingInfoExtRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, reportConversationSettingInfoExtRequestBody.conv_short_id);
            ExtVersion.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, reportConversationSettingInfoExtRequestBody.ext_version);
            protoWriter.writeBytes(reportConversationSettingInfoExtRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ReportConversationSettingInfoExtRequestBody, Builder> {
        public Long conv_short_id;
        public List<ExtVersion> ext_version = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ReportConversationSettingInfoExtRequestBody build() {
            return new ReportConversationSettingInfoExtRequestBody(this.conv_short_id, this.ext_version, buildUnknownFields());
        }

        public Builder conv_short_id(Long l) {
            this.conv_short_id = l;
            return this;
        }

        public Builder ext_version(List<ExtVersion> list) {
            Internal.checkElementsNotNull(list);
            this.ext_version = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conv_short_id = this.conv_short_id;
        builder.ext_version = Internal.copyOf("ext_version", this.ext_version);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.conv_short_id;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.ext_version.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conv_short_id != null) {
            sb.append(", conv_short_id=");
            sb.append(this.conv_short_id);
        }
        if (!this.ext_version.isEmpty()) {
            sb.append(", ext_version=");
            sb.append(this.ext_version);
        }
        sb.replace(0, 2, "ReportConversationSettingInfoExtRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReportConversationSettingInfoExtRequestBody)) {
            return false;
        }
        ReportConversationSettingInfoExtRequestBody reportConversationSettingInfoExtRequestBody = (ReportConversationSettingInfoExtRequestBody) obj;
        if (unknownFields().equals(reportConversationSettingInfoExtRequestBody.unknownFields()) && Internal.equals(this.conv_short_id, reportConversationSettingInfoExtRequestBody.conv_short_id) && this.ext_version.equals(reportConversationSettingInfoExtRequestBody.ext_version)) {
            return true;
        }
        return false;
    }

    public ReportConversationSettingInfoExtRequestBody(Long l, List<ExtVersion> list) {
        this(l, list, ByteString.EMPTY);
    }

    public ReportConversationSettingInfoExtRequestBody(Long l, List<ExtVersion> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conv_short_id = l;
        this.ext_version = Internal.immutableCopyOf("ext_version", list);
    }
}
