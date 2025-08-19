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
public final class ManageTagMetaInfoResponseBody extends Message<ManageTagMetaInfoResponseBody, Builder> {
    public static final ProtoAdapter<ManageTagMetaInfoResponseBody> ADAPTER = new ProtoAdapter_ManageTagMetaInfoResponseBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AddUserCustomTagMetaInfoResult#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<AddUserCustomTagMetaInfoResult> add_results;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> delete_failed_tag_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> update_failed_tag_ids;

    public static final class ProtoAdapter_ManageTagMetaInfoResponseBody extends ProtoAdapter<ManageTagMetaInfoResponseBody> {
        public ProtoAdapter_ManageTagMetaInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ManageTagMetaInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ManageTagMetaInfoResponseBody redact(ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody) {
            Builder builderNewBuilder = manageTagMetaInfoResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.add_results, AddUserCustomTagMetaInfoResult.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody) {
            int iEncodedSizeWithTag = AddUserCustomTagMetaInfoResult.ADAPTER.asRepeated().encodedSizeWithTag(1, manageTagMetaInfoResponseBody.add_results);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter.asRepeated().encodedSizeWithTag(2, manageTagMetaInfoResponseBody.delete_failed_tag_ids) + protoAdapter.asRepeated().encodedSizeWithTag(3, manageTagMetaInfoResponseBody.update_failed_tag_ids) + manageTagMetaInfoResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ManageTagMetaInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                            } else {
                                builder.update_failed_tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.delete_failed_tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.add_results.add(AddUserCustomTagMetaInfoResult.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody) {
            AddUserCustomTagMetaInfoResult.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, manageTagMetaInfoResponseBody.add_results);
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 2, manageTagMetaInfoResponseBody.delete_failed_tag_ids);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, manageTagMetaInfoResponseBody.update_failed_tag_ids);
            protoWriter.writeBytes(manageTagMetaInfoResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ManageTagMetaInfoResponseBody, Builder> {
        public List<AddUserCustomTagMetaInfoResult> add_results = Internal.newMutableList();
        public List<Long> delete_failed_tag_ids = Internal.newMutableList();
        public List<Long> update_failed_tag_ids = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ManageTagMetaInfoResponseBody build() {
            return new ManageTagMetaInfoResponseBody(this.add_results, this.delete_failed_tag_ids, this.update_failed_tag_ids, buildUnknownFields());
        }

        public Builder add_results(List<AddUserCustomTagMetaInfoResult> list) {
            Internal.checkElementsNotNull(list);
            this.add_results = list;
            return this;
        }

        public Builder delete_failed_tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.delete_failed_tag_ids = list;
            return this;
        }

        public Builder update_failed_tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.update_failed_tag_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.add_results.hashCode()) * 37) + this.delete_failed_tag_ids.hashCode()) * 37) + this.update_failed_tag_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.add_results = Internal.copyOf("add_results", this.add_results);
        builder.delete_failed_tag_ids = Internal.copyOf("delete_failed_tag_ids", this.delete_failed_tag_ids);
        builder.update_failed_tag_ids = Internal.copyOf("update_failed_tag_ids", this.update_failed_tag_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.add_results.isEmpty()) {
            sb.append(", add_results=");
            sb.append(this.add_results);
        }
        if (!this.delete_failed_tag_ids.isEmpty()) {
            sb.append(", delete_failed_tag_ids=");
            sb.append(this.delete_failed_tag_ids);
        }
        if (!this.update_failed_tag_ids.isEmpty()) {
            sb.append(", update_failed_tag_ids=");
            sb.append(this.update_failed_tag_ids);
        }
        sb.replace(0, 2, "ManageTagMetaInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ManageTagMetaInfoResponseBody)) {
            return false;
        }
        ManageTagMetaInfoResponseBody manageTagMetaInfoResponseBody = (ManageTagMetaInfoResponseBody) obj;
        if (unknownFields().equals(manageTagMetaInfoResponseBody.unknownFields()) && this.add_results.equals(manageTagMetaInfoResponseBody.add_results) && this.delete_failed_tag_ids.equals(manageTagMetaInfoResponseBody.delete_failed_tag_ids) && this.update_failed_tag_ids.equals(manageTagMetaInfoResponseBody.update_failed_tag_ids)) {
            return true;
        }
        return false;
    }

    public ManageTagMetaInfoResponseBody(List<AddUserCustomTagMetaInfoResult> list, List<Long> list2, List<Long> list3) {
        this(list, list2, list3, ByteString.EMPTY);
    }

    public ManageTagMetaInfoResponseBody(List<AddUserCustomTagMetaInfoResult> list, List<Long> list2, List<Long> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.add_results = Internal.immutableCopyOf("add_results", list);
        this.delete_failed_tag_ids = Internal.immutableCopyOf("delete_failed_tag_ids", list2);
        this.update_failed_tag_ids = Internal.immutableCopyOf("update_failed_tag_ids", list3);
    }
}
