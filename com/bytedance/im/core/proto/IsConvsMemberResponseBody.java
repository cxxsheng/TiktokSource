package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class IsConvsMemberResponseBody extends Message<IsConvsMemberResponseBody, Builder> {
    public static final ProtoAdapter<IsConvsMemberResponseBody> ADAPTER = new ProtoAdapter_IsConvsMemberResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", keyAdapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Map<Long, Boolean> is_member_map;

    public static final class Builder extends Message.Builder<IsConvsMemberResponseBody, Builder> {
        public Map<Long, Boolean> is_member_map = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public IsConvsMemberResponseBody build() {
            return new IsConvsMemberResponseBody(this.is_member_map, buildUnknownFields());
        }

        public Builder is_member_map(Map<Long, Boolean> map) {
            Internal.checkElementsNotNull(map);
            this.is_member_map = map;
            return this;
        }
    }

    public static final class ProtoAdapter_IsConvsMemberResponseBody extends ProtoAdapter<IsConvsMemberResponseBody> {
        public final ProtoAdapter<Map<Long, Boolean>> is_member_map;

        public ProtoAdapter_IsConvsMemberResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, IsConvsMemberResponseBody.class);
            this.is_member_map = ProtoAdapter.newMapAdapter(ProtoAdapter.INT64, ProtoAdapter.BOOL);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public IsConvsMemberResponseBody redact(IsConvsMemberResponseBody isConvsMemberResponseBody) {
            Builder builderNewBuilder = isConvsMemberResponseBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(IsConvsMemberResponseBody isConvsMemberResponseBody) {
            return this.is_member_map.encodedSizeWithTag(1, isConvsMemberResponseBody.is_member_map) + isConvsMemberResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public IsConvsMemberResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                    } else {
                        builder.is_member_map.putAll(this.is_member_map.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, IsConvsMemberResponseBody isConvsMemberResponseBody) {
            this.is_member_map.encodeWithTag(protoWriter, 1, isConvsMemberResponseBody.is_member_map);
            protoWriter.writeBytes(isConvsMemberResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (unknownFields().hashCode() * 37) + this.is_member_map.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.is_member_map = Internal.copyOf("is_member_map", this.is_member_map);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.is_member_map.isEmpty()) {
            sb.append(", is_member_map=");
            sb.append(this.is_member_map);
        }
        sb.replace(0, 2, "IsConvsMemberResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public IsConvsMemberResponseBody(Map<Long, Boolean> map) {
        this(map, ByteString.EMPTY);
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof IsConvsMemberResponseBody)) {
            return false;
        }
        IsConvsMemberResponseBody isConvsMemberResponseBody = (IsConvsMemberResponseBody) obj;
        if (unknownFields().equals(isConvsMemberResponseBody.unknownFields()) && this.is_member_map.equals(isConvsMemberResponseBody.is_member_map)) {
            return true;
        }
        return false;
    }

    public IsConvsMemberResponseBody(Map<Long, Boolean> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.is_member_map = Internal.immutableCopyOf("is_member_map", map);
    }
}
