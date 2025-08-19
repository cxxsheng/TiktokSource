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
public final class CheckMessagePerUserRequestBody extends Message<CheckMessagePerUserRequestBody, Builder> {
    public static final ProtoAdapter<CheckMessagePerUserRequestBody> ADAPTER = new ProtoAdapter_CheckMessagePerUserRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.InboxMessagesPerUser#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<InboxMessagesPerUser> checks;

    public static final class ProtoAdapter_CheckMessagePerUserRequestBody extends ProtoAdapter<CheckMessagePerUserRequestBody> {
        public ProtoAdapter_CheckMessagePerUserRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckMessagePerUserRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CheckMessagePerUserRequestBody checkMessagePerUserRequestBody) {
            return InboxMessagesPerUser.ADAPTER.asRepeated().encodedSizeWithTag(1, checkMessagePerUserRequestBody.checks) + checkMessagePerUserRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CheckMessagePerUserRequestBody redact(CheckMessagePerUserRequestBody checkMessagePerUserRequestBody) {
            Builder builderNewBuilder = checkMessagePerUserRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.checks, InboxMessagesPerUser.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CheckMessagePerUserRequestBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.checks.add(InboxMessagesPerUser.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CheckMessagePerUserRequestBody checkMessagePerUserRequestBody) {
            InboxMessagesPerUser.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, checkMessagePerUserRequestBody.checks);
            protoWriter.writeBytes(checkMessagePerUserRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CheckMessagePerUserRequestBody, Builder> {
        public List<InboxMessagesPerUser> checks = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CheckMessagePerUserRequestBody build() {
            return new CheckMessagePerUserRequestBody(this.checks, buildUnknownFields());
        }

        public Builder checks(List<InboxMessagesPerUser> list) {
            Internal.checkElementsNotNull(list);
            this.checks = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.checks.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.checks = Internal.copyOf("checks", this.checks);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.checks.isEmpty()) {
            sb.append(", checks=");
            sb.append(this.checks);
        }
        sb.replace(0, 2, "CheckMessagePerUserRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public CheckMessagePerUserRequestBody(List<InboxMessagesPerUser> list) {
        this(list, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckMessagePerUserRequestBody)) {
            return false;
        }
        CheckMessagePerUserRequestBody checkMessagePerUserRequestBody = (CheckMessagePerUserRequestBody) obj;
        if (unknownFields().equals(checkMessagePerUserRequestBody.unknownFields()) && this.checks.equals(checkMessagePerUserRequestBody.checks)) {
            return true;
        }
        return false;
    }

    public CheckMessagePerUserRequestBody(List<InboxMessagesPerUser> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.checks = Internal.immutableCopyOf("checks", list);
    }
}
