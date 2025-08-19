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
public final class MarkMsgUnreadCountReportResponseBody extends Message<MarkMsgUnreadCountReportResponseBody, Builder> {
    public static final ProtoAdapter<MarkMsgUnreadCountReportResponseBody> ADAPTER = new ProtoAdapter_MarkMsgUnreadCountReportResponseBody();
    public static final Boolean DEFAULT_SET_TOTAL_STATUS = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> failed_tag_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean set_total_status;

    public static final class ProtoAdapter_MarkMsgUnreadCountReportResponseBody extends ProtoAdapter<MarkMsgUnreadCountReportResponseBody> {
        public ProtoAdapter_MarkMsgUnreadCountReportResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, MarkMsgUnreadCountReportResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgUnreadCountReportResponseBody redact(MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody) {
            Builder builderNewBuilder = markMsgUnreadCountReportResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, markMsgUnreadCountReportResponseBody.set_total_status) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, markMsgUnreadCountReportResponseBody.failed_tag_list) + markMsgUnreadCountReportResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MarkMsgUnreadCountReportResponseBody decode(ProtoReader protoReader) {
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
                            builder.failed_tag_list.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.set_total_status(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, markMsgUnreadCountReportResponseBody.set_total_status);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, markMsgUnreadCountReportResponseBody.failed_tag_list);
            protoWriter.writeBytes(markMsgUnreadCountReportResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<MarkMsgUnreadCountReportResponseBody, Builder> {
        public List<Long> failed_tag_list = Internal.newMutableList();
        public Boolean set_total_status;

        @Override // com.squareup.wire.Message.Builder
        public MarkMsgUnreadCountReportResponseBody build() {
            return new MarkMsgUnreadCountReportResponseBody(this.set_total_status, this.failed_tag_list, buildUnknownFields());
        }

        public Builder set_total_status(Boolean bool) {
            this.set_total_status = bool;
            return this;
        }

        public Builder failed_tag_list(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_tag_list = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.set_total_status = this.set_total_status;
        builder.failed_tag_list = Internal.copyOf("failed_tag_list", this.failed_tag_list);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Boolean bool = this.set_total_status;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.failed_tag_list.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.set_total_status != null) {
            sb.append(", set_total_status=");
            sb.append(this.set_total_status);
        }
        if (!this.failed_tag_list.isEmpty()) {
            sb.append(", failed_tag_list=");
            sb.append(this.failed_tag_list);
        }
        sb.replace(0, 2, "MarkMsgUnreadCountReportResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof MarkMsgUnreadCountReportResponseBody)) {
            return false;
        }
        MarkMsgUnreadCountReportResponseBody markMsgUnreadCountReportResponseBody = (MarkMsgUnreadCountReportResponseBody) obj;
        if (unknownFields().equals(markMsgUnreadCountReportResponseBody.unknownFields()) && Internal.equals(this.set_total_status, markMsgUnreadCountReportResponseBody.set_total_status) && this.failed_tag_list.equals(markMsgUnreadCountReportResponseBody.failed_tag_list)) {
            return true;
        }
        return false;
    }

    public MarkMsgUnreadCountReportResponseBody(Boolean bool, List<Long> list) {
        this(bool, list, ByteString.EMPTY);
    }

    public MarkMsgUnreadCountReportResponseBody(Boolean bool, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.set_total_status = bool;
        this.failed_tag_list = Internal.immutableCopyOf("failed_tag_list", list);
    }
}
