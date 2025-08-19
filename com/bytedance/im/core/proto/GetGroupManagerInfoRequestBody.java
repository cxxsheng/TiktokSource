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
public final class GetGroupManagerInfoRequestBody extends Message<GetGroupManagerInfoRequestBody, Builder> {
    public static final ProtoAdapter<GetGroupManagerInfoRequestBody> ADAPTER = new ProtoAdapter_GetGroupManagerInfoRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REPEATED, tag = 2)
    public final List<Integer> types;

    public static final class ProtoAdapter_GetGroupManagerInfoRequestBody extends ProtoAdapter<GetGroupManagerInfoRequestBody> {
        public ProtoAdapter_GetGroupManagerInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetGroupManagerInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetGroupManagerInfoRequestBody redact(GetGroupManagerInfoRequestBody getGroupManagerInfoRequestBody) {
            Builder builderNewBuilder = getGroupManagerInfoRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetGroupManagerInfoRequestBody getGroupManagerInfoRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, getGroupManagerInfoRequestBody.conversation_short_id) + ProtoAdapter.INT32.asRepeated().encodedSizeWithTag(2, getGroupManagerInfoRequestBody.types) + getGroupManagerInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetGroupManagerInfoRequestBody decode(ProtoReader protoReader) {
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
                            builder.types.add(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.conversation_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetGroupManagerInfoRequestBody getGroupManagerInfoRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, getGroupManagerInfoRequestBody.conversation_short_id);
            ProtoAdapter.INT32.asRepeated().encodeWithTag(protoWriter, 2, getGroupManagerInfoRequestBody.types);
            protoWriter.writeBytes(getGroupManagerInfoRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.types = Internal.copyOf("types", this.types);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetGroupManagerInfoRequestBody, Builder> {
        public Long conversation_short_id;
        public List<Integer> types = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetGroupManagerInfoRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null) {
                return new GetGroupManagerInfoRequestBody(this.conversation_short_id, this.types, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder types(List<Integer> list) {
            Internal.checkElementsNotNull(list);
            this.types = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.types.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        if (!this.types.isEmpty()) {
            sb.append(", types=");
            sb.append(this.types);
        }
        sb.replace(0, 2, "GetGroupManagerInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetGroupManagerInfoRequestBody)) {
            return false;
        }
        GetGroupManagerInfoRequestBody getGroupManagerInfoRequestBody = (GetGroupManagerInfoRequestBody) obj;
        if (unknownFields().equals(getGroupManagerInfoRequestBody.unknownFields()) && this.conversation_short_id.equals(getGroupManagerInfoRequestBody.conversation_short_id) && this.types.equals(getGroupManagerInfoRequestBody.types)) {
            return true;
        }
        return false;
    }

    public GetGroupManagerInfoRequestBody(Long l, List<Integer> list) {
        this(l, list, ByteString.EMPTY);
    }

    public GetGroupManagerInfoRequestBody(Long l, List<Integer> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.types = Internal.immutableCopyOf("types", list);
    }
}
