package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class CheckInBlockListResponseBody extends Message<CheckInBlockListResponseBody, Builder> {
    public static final ProtoAdapter<CheckInBlockListResponseBody> ADAPTER = new ProtoAdapter_CheckInBlockListResponseBody();
    public static final Boolean DEFAULT_IN_BLOCKLIST = Boolean.FALSE;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", tag = 1)
    public final Boolean in_blocklist;

    public static final class ProtoAdapter_CheckInBlockListResponseBody extends ProtoAdapter<CheckInBlockListResponseBody> {
        public ProtoAdapter_CheckInBlockListResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckInBlockListResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CheckInBlockListResponseBody redact(CheckInBlockListResponseBody checkInBlockListResponseBody) {
            Builder builderNewBuilder = checkInBlockListResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CheckInBlockListResponseBody checkInBlockListResponseBody) {
            return ProtoAdapter.BOOL.encodedSizeWithTag(1, checkInBlockListResponseBody.in_blocklist) + checkInBlockListResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CheckInBlockListResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.in_blocklist(ProtoAdapter.BOOL.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CheckInBlockListResponseBody checkInBlockListResponseBody) {
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 1, checkInBlockListResponseBody.in_blocklist);
            protoWriter.writeBytes(checkInBlockListResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CheckInBlockListResponseBody, Builder> {
        public Boolean in_blocklist;

        @Override // com.squareup.wire.Message.Builder
        public CheckInBlockListResponseBody build() {
            return new CheckInBlockListResponseBody(this.in_blocklist, buildUnknownFields());
        }

        public Builder in_blocklist(Boolean bool) {
            this.in_blocklist = bool;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Boolean bool = this.in_blocklist;
            if (bool != null) {
                iHashCode = bool.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.in_blocklist = this.in_blocklist;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.in_blocklist != null) {
            sb.append(", in_blocklist=");
            sb.append(this.in_blocklist);
        }
        sb.replace(0, 2, "CheckInBlockListResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public CheckInBlockListResponseBody(Boolean bool) {
        this(bool, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckInBlockListResponseBody)) {
            return false;
        }
        CheckInBlockListResponseBody checkInBlockListResponseBody = (CheckInBlockListResponseBody) obj;
        if (unknownFields().equals(checkInBlockListResponseBody.unknownFields()) && Internal.equals(this.in_blocklist, checkInBlockListResponseBody.in_blocklist)) {
            return true;
        }
        return false;
    }

    public CheckInBlockListResponseBody(Boolean bool, ByteString byteString) {
        super(ADAPTER, byteString);
        this.in_blocklist = bool;
    }
}
