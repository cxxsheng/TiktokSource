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
public final class GetTotalUnreadCountResponseBody extends Message<GetTotalUnreadCountResponseBody, Builder> {
    public static final ProtoAdapter<GetTotalUnreadCountResponseBody> ADAPTER = new ProtoAdapter_GetTotalUnreadCountResponseBody();
    public static final Long DEFAULT_TOTALCOUNT = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long TotalCount;

    public static final class ProtoAdapter_GetTotalUnreadCountResponseBody extends ProtoAdapter<GetTotalUnreadCountResponseBody> {
        public ProtoAdapter_GetTotalUnreadCountResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetTotalUnreadCountResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetTotalUnreadCountResponseBody redact(GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody) {
            Builder builderNewBuilder = getTotalUnreadCountResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getTotalUnreadCountResponseBody.TotalCount) + getTotalUnreadCountResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetTotalUnreadCountResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.TotalCount(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getTotalUnreadCountResponseBody.TotalCount);
            protoWriter.writeBytes(getTotalUnreadCountResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetTotalUnreadCountResponseBody, Builder> {
        public Long TotalCount;

        @Override // com.squareup.wire.Message.Builder
        public GetTotalUnreadCountResponseBody build() {
            Long l = this.TotalCount;
            if (l != null) {
                return new GetTotalUnreadCountResponseBody(this.TotalCount, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "TotalCount");
        }

        public Builder TotalCount(Long l) {
            this.TotalCount = l;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.TotalCount.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.TotalCount = this.TotalCount;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", TotalCount=");
        sb.append(this.TotalCount);
        sb.replace(0, 2, "GetTotalUnreadCountResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public GetTotalUnreadCountResponseBody(Long l) {
        this(l, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetTotalUnreadCountResponseBody)) {
            return false;
        }
        GetTotalUnreadCountResponseBody getTotalUnreadCountResponseBody = (GetTotalUnreadCountResponseBody) obj;
        if (unknownFields().equals(getTotalUnreadCountResponseBody.unknownFields()) && this.TotalCount.equals(getTotalUnreadCountResponseBody.TotalCount)) {
            return true;
        }
        return false;
    }

    public GetTotalUnreadCountResponseBody(Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.TotalCount = l;
    }
}
