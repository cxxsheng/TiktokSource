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
public final class AddUserCustomTagMetaInfoResult extends Message<AddUserCustomTagMetaInfoResult, Builder> {
    public static final ProtoAdapter<AddUserCustomTagMetaInfoResult> ADAPTER = new ProtoAdapter_AddUserCustomTagMetaInfoResult();
    public static final Long DEFAULT_TAG_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> failed_conversation_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long tag_id;

    public static final class ProtoAdapter_AddUserCustomTagMetaInfoResult extends ProtoAdapter<AddUserCustomTagMetaInfoResult> {
        public ProtoAdapter_AddUserCustomTagMetaInfoResult() {
            super(FieldEncoding.LENGTH_DELIMITED, AddUserCustomTagMetaInfoResult.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AddUserCustomTagMetaInfoResult redact(AddUserCustomTagMetaInfoResult addUserCustomTagMetaInfoResult) {
            Builder builderNewBuilder = addUserCustomTagMetaInfoResult.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AddUserCustomTagMetaInfoResult addUserCustomTagMetaInfoResult) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return protoAdapter.encodedSizeWithTag(1, addUserCustomTagMetaInfoResult.tag_id) + protoAdapter.asRepeated().encodedSizeWithTag(2, addUserCustomTagMetaInfoResult.failed_conversation_ids) + addUserCustomTagMetaInfoResult.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AddUserCustomTagMetaInfoResult decode(ProtoReader protoReader) {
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
                            builder.failed_conversation_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.tag_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AddUserCustomTagMetaInfoResult addUserCustomTagMetaInfoResult) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, addUserCustomTagMetaInfoResult.tag_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, addUserCustomTagMetaInfoResult.failed_conversation_ids);
            protoWriter.writeBytes(addUserCustomTagMetaInfoResult.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = this.tag_id;
        builder.failed_conversation_ids = Internal.copyOf("failed_conversation_ids", this.failed_conversation_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<AddUserCustomTagMetaInfoResult, Builder> {
        public List<Long> failed_conversation_ids = Internal.newMutableList();
        public Long tag_id;

        @Override // com.squareup.wire.Message.Builder
        public AddUserCustomTagMetaInfoResult build() {
            Long l = this.tag_id;
            if (l != null) {
                return new AddUserCustomTagMetaInfoResult(this.tag_id, this.failed_conversation_ids, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "tag_id");
        }

        public Builder tag_id(Long l) {
            this.tag_id = l;
            return this;
        }

        public Builder failed_conversation_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.failed_conversation_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.tag_id.hashCode()) * 37) + this.failed_conversation_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_id=");
        sb.append(this.tag_id);
        if (!this.failed_conversation_ids.isEmpty()) {
            sb.append(", failed_conversation_ids=");
            sb.append(this.failed_conversation_ids);
        }
        sb.replace(0, 2, "AddUserCustomTagMetaInfoResult{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddUserCustomTagMetaInfoResult)) {
            return false;
        }
        AddUserCustomTagMetaInfoResult addUserCustomTagMetaInfoResult = (AddUserCustomTagMetaInfoResult) obj;
        if (unknownFields().equals(addUserCustomTagMetaInfoResult.unknownFields()) && this.tag_id.equals(addUserCustomTagMetaInfoResult.tag_id) && this.failed_conversation_ids.equals(addUserCustomTagMetaInfoResult.failed_conversation_ids)) {
            return true;
        }
        return false;
    }

    public AddUserCustomTagMetaInfoResult(Long l, List<Long> list) {
        this(l, list, ByteString.EMPTY);
    }

    public AddUserCustomTagMetaInfoResult(Long l, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_id = l;
        this.failed_conversation_ids = Internal.immutableCopyOf("failed_conversation_ids", list);
    }
}
