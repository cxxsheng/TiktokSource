package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import java.util.Map;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class AddUserCustomTagMetaInfo extends Message<AddUserCustomTagMetaInfo, Builder> {
    public static final ProtoAdapter<AddUserCustomTagMetaInfo> ADAPTER = new ProtoAdapter_AddUserCustomTagMetaInfo();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> init_conv_short_ids;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public final String tag_name;

    public static final class ProtoAdapter_AddUserCustomTagMetaInfo extends ProtoAdapter<AddUserCustomTagMetaInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_AddUserCustomTagMetaInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, AddUserCustomTagMetaInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public AddUserCustomTagMetaInfo redact(AddUserCustomTagMetaInfo addUserCustomTagMetaInfo) {
            Builder builderNewBuilder = addUserCustomTagMetaInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(AddUserCustomTagMetaInfo addUserCustomTagMetaInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, addUserCustomTagMetaInfo.tag_name) + this.ext.encodedSizeWithTag(2, addUserCustomTagMetaInfo.ext) + ProtoAdapter.INT64.asRepeated().encodedSizeWithTag(3, addUserCustomTagMetaInfo.init_conv_short_ids) + addUserCustomTagMetaInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public AddUserCustomTagMetaInfo decode(ProtoReader protoReader) {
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
                                builder.init_conv_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.tag_name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, AddUserCustomTagMetaInfo addUserCustomTagMetaInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, addUserCustomTagMetaInfo.tag_name);
            this.ext.encodeWithTag(protoWriter, 2, addUserCustomTagMetaInfo.ext);
            ProtoAdapter.INT64.asRepeated().encodeWithTag(protoWriter, 3, addUserCustomTagMetaInfo.init_conv_short_ids);
            protoWriter.writeBytes(addUserCustomTagMetaInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<AddUserCustomTagMetaInfo, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public List<Long> init_conv_short_ids = Internal.newMutableList();
        public String tag_name;

        @Override // com.squareup.wire.Message.Builder
        public AddUserCustomTagMetaInfo build() {
            String str = this.tag_name;
            if (str != null) {
                return new AddUserCustomTagMetaInfo(this.tag_name, this.ext, this.init_conv_short_ids, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "tag_name");
        }

        public Builder tag_name(String str) {
            this.tag_name = str;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }

        public Builder init_conv_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.init_conv_short_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((unknownFields().hashCode() * 37) + this.tag_name.hashCode()) * 37) + this.ext.hashCode()) * 37) + this.init_conv_short_ids.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_name = this.tag_name;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.init_conv_short_ids = Internal.copyOf("init_conv_short_ids", this.init_conv_short_ids);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_name=");
        sb.append(this.tag_name);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (!this.init_conv_short_ids.isEmpty()) {
            sb.append(", init_conv_short_ids=");
            sb.append(this.init_conv_short_ids);
        }
        sb.replace(0, 2, "AddUserCustomTagMetaInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AddUserCustomTagMetaInfo)) {
            return false;
        }
        AddUserCustomTagMetaInfo addUserCustomTagMetaInfo = (AddUserCustomTagMetaInfo) obj;
        if (unknownFields().equals(addUserCustomTagMetaInfo.unknownFields()) && this.tag_name.equals(addUserCustomTagMetaInfo.tag_name) && this.ext.equals(addUserCustomTagMetaInfo.ext) && this.init_conv_short_ids.equals(addUserCustomTagMetaInfo.init_conv_short_ids)) {
            return true;
        }
        return false;
    }

    public AddUserCustomTagMetaInfo(String str, Map<String, String> map, List<Long> list) {
        this(str, map, list, ByteString.EMPTY);
    }

    public AddUserCustomTagMetaInfo(String str, Map<String, String> map, List<Long> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_name = str;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.init_conv_short_ids = Internal.immutableCopyOf("init_conv_short_ids", list);
    }
}
