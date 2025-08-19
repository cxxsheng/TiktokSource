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
public final class ManageTagMetaInfoRequestBody extends Message<ManageTagMetaInfoRequestBody, Builder> {
    public static final ProtoAdapter<ManageTagMetaInfoRequestBody> ADAPTER = new ProtoAdapter_ManageTagMetaInfoRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.AddUserCustomTagMetaInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<AddUserCustomTagMetaInfo> add_tag_meta_infos;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 2)
    public final List<Long> delete_tag_ids;

    @WireField(adapter = "com.bytedance.im.core.proto.UpdateUserCustomTagMetaInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<UpdateUserCustomTagMetaInfo> update_tag_meta_infos;

    public static final class ProtoAdapter_ManageTagMetaInfoRequestBody extends ProtoAdapter<ManageTagMetaInfoRequestBody> {
        public ProtoAdapter_ManageTagMetaInfoRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ManageTagMetaInfoRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ManageTagMetaInfoRequestBody redact(ManageTagMetaInfoRequestBody manageTagMetaInfoRequestBody) {
            Builder builderNewBuilder = manageTagMetaInfoRequestBody.newBuilder();
            Internal.redactElements(builderNewBuilder.add_tag_meta_infos, AddUserCustomTagMetaInfo.ADAPTER);
            Internal.redactElements(builderNewBuilder.update_tag_meta_infos, UpdateUserCustomTagMetaInfo.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ManageTagMetaInfoRequestBody manageTagMetaInfoRequestBody) {
            return AddUserCustomTagMetaInfo.ADAPTER.asRepeated().encodedSizeWithTag(1, manageTagMetaInfoRequestBody.add_tag_meta_infos) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(2, manageTagMetaInfoRequestBody.delete_tag_ids) + UpdateUserCustomTagMetaInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, manageTagMetaInfoRequestBody.update_tag_meta_infos) + manageTagMetaInfoRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ManageTagMetaInfoRequestBody decode(ProtoReader protoReader) {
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
                                builder.update_tag_meta_infos.add(UpdateUserCustomTagMetaInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.delete_tag_ids.add(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.add_tag_meta_infos.add(AddUserCustomTagMetaInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ManageTagMetaInfoRequestBody manageTagMetaInfoRequestBody) {
            AddUserCustomTagMetaInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 1, manageTagMetaInfoRequestBody.add_tag_meta_infos);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 2, manageTagMetaInfoRequestBody.delete_tag_ids);
            UpdateUserCustomTagMetaInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, manageTagMetaInfoRequestBody.update_tag_meta_infos);
            protoWriter.writeBytes(manageTagMetaInfoRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ManageTagMetaInfoRequestBody, Builder> {
        public List<AddUserCustomTagMetaInfo> add_tag_meta_infos = Internal.newMutableList();
        public List<Long> delete_tag_ids = Internal.newMutableList();
        public List<UpdateUserCustomTagMetaInfo> update_tag_meta_infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public ManageTagMetaInfoRequestBody build() {
            return new ManageTagMetaInfoRequestBody(this.add_tag_meta_infos, this.delete_tag_ids, this.update_tag_meta_infos, buildUnknownFields());
        }

        public Builder add_tag_meta_infos(List<AddUserCustomTagMetaInfo> list) {
            Internal.checkElementsNotNull(list);
            this.add_tag_meta_infos = list;
            return this;
        }

        public Builder delete_tag_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.delete_tag_ids = list;
            return this;
        }

        public Builder update_tag_meta_infos(List<UpdateUserCustomTagMetaInfo> list) {
            Internal.checkElementsNotNull(list);
            this.update_tag_meta_infos = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.add_tag_meta_infos.hashCode()) * 37) + this.delete_tag_ids.hashCode()) * 37) + this.update_tag_meta_infos.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.add_tag_meta_infos = Internal.copyOf("add_tag_meta_infos", this.add_tag_meta_infos);
        builder.delete_tag_ids = Internal.copyOf("delete_tag_ids", this.delete_tag_ids);
        builder.update_tag_meta_infos = Internal.copyOf("update_tag_meta_infos", this.update_tag_meta_infos);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.add_tag_meta_infos.isEmpty()) {
            sb.append(", add_tag_meta_infos=");
            sb.append(this.add_tag_meta_infos);
        }
        if (!this.delete_tag_ids.isEmpty()) {
            sb.append(", delete_tag_ids=");
            sb.append(this.delete_tag_ids);
        }
        if (!this.update_tag_meta_infos.isEmpty()) {
            sb.append(", update_tag_meta_infos=");
            sb.append(this.update_tag_meta_infos);
        }
        sb.replace(0, 2, "ManageTagMetaInfoRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ManageTagMetaInfoRequestBody)) {
            return false;
        }
        ManageTagMetaInfoRequestBody manageTagMetaInfoRequestBody = (ManageTagMetaInfoRequestBody) obj;
        if (unknownFields().equals(manageTagMetaInfoRequestBody.unknownFields()) && this.add_tag_meta_infos.equals(manageTagMetaInfoRequestBody.add_tag_meta_infos) && this.delete_tag_ids.equals(manageTagMetaInfoRequestBody.delete_tag_ids) && this.update_tag_meta_infos.equals(manageTagMetaInfoRequestBody.update_tag_meta_infos)) {
            return true;
        }
        return false;
    }

    public ManageTagMetaInfoRequestBody(List<AddUserCustomTagMetaInfo> list, List<Long> list2, List<UpdateUserCustomTagMetaInfo> list3) {
        this(list, list2, list3, ByteString.EMPTY);
    }

    public ManageTagMetaInfoRequestBody(List<AddUserCustomTagMetaInfo> list, List<Long> list2, List<UpdateUserCustomTagMetaInfo> list3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.add_tag_meta_infos = Internal.immutableCopyOf("add_tag_meta_infos", list);
        this.delete_tag_ids = Internal.immutableCopyOf("delete_tag_ids", list2);
        this.update_tag_meta_infos = Internal.immutableCopyOf("update_tag_meta_infos", list3);
    }
}
