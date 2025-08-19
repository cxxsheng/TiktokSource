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
public final class UpdateUserCustomTagMetaInfo extends Message<UpdateUserCustomTagMetaInfo, Builder> {
    public static final ProtoAdapter<UpdateUserCustomTagMetaInfo> ADAPTER = new ProtoAdapter_UpdateUserCustomTagMetaInfo();
    public static final Long DEFAULT_TAG_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> delete_ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String tag_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> upsert_ext;

    public static final class ProtoAdapter_UpdateUserCustomTagMetaInfo extends ProtoAdapter<UpdateUserCustomTagMetaInfo> {
        public final ProtoAdapter<Map<String, String>> delete_ext;
        public final ProtoAdapter<Map<String, String>> upsert_ext;

        public ProtoAdapter_UpdateUserCustomTagMetaInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateUserCustomTagMetaInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.upsert_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
            this.delete_ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateUserCustomTagMetaInfo redact(UpdateUserCustomTagMetaInfo updateUserCustomTagMetaInfo) {
            Builder builderNewBuilder = updateUserCustomTagMetaInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateUserCustomTagMetaInfo updateUserCustomTagMetaInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, updateUserCustomTagMetaInfo.tag_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, updateUserCustomTagMetaInfo.tag_name) + this.upsert_ext.encodedSizeWithTag(3, updateUserCustomTagMetaInfo.upsert_ext) + this.delete_ext.encodedSizeWithTag(4, updateUserCustomTagMetaInfo.delete_ext) + updateUserCustomTagMetaInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateUserCustomTagMetaInfo decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                    builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                } else {
                                    builder.delete_ext.putAll(this.delete_ext.decode(protoReader));
                                }
                            } else {
                                builder.upsert_ext.putAll(this.upsert_ext.decode(protoReader));
                            }
                        } else {
                            builder.tag_name(ProtoAdapter.STRING.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UpdateUserCustomTagMetaInfo updateUserCustomTagMetaInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, updateUserCustomTagMetaInfo.tag_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, updateUserCustomTagMetaInfo.tag_name);
            this.upsert_ext.encodeWithTag(protoWriter, 3, updateUserCustomTagMetaInfo.upsert_ext);
            this.delete_ext.encodeWithTag(protoWriter, 4, updateUserCustomTagMetaInfo.delete_ext);
            protoWriter.writeBytes(updateUserCustomTagMetaInfo.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateUserCustomTagMetaInfo, Builder> {
        public Long tag_id;
        public String tag_name;
        public Map<String, String> upsert_ext = Internal.newMutableMap();
        public Map<String, String> delete_ext = Internal.newMutableMap();

        @Override // com.squareup.wire.Message.Builder
        public UpdateUserCustomTagMetaInfo build() {
            Long l = this.tag_id;
            if (l != null) {
                return new UpdateUserCustomTagMetaInfo(this.tag_id, this.tag_name, this.upsert_ext, this.delete_ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "tag_id");
        }

        public Builder tag_id(Long l) {
            this.tag_id = l;
            return this;
        }

        public Builder tag_name(String str) {
            this.tag_name = str;
            return this;
        }

        public Builder delete_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.delete_ext = map;
            return this;
        }

        public Builder upsert_ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.upsert_ext = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.tag_id.hashCode()) * 37;
            String str = this.tag_name;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((((iHashCode2 + iHashCode) * 37) + this.upsert_ext.hashCode()) * 37) + this.delete_ext.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = this.tag_id;
        builder.tag_name = this.tag_name;
        builder.upsert_ext = Internal.copyOf("upsert_ext", this.upsert_ext);
        builder.delete_ext = Internal.copyOf("delete_ext", this.delete_ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_id=");
        sb.append(this.tag_id);
        if (this.tag_name != null) {
            sb.append(", tag_name=");
            sb.append(this.tag_name);
        }
        if (!this.upsert_ext.isEmpty()) {
            sb.append(", upsert_ext=");
            sb.append(this.upsert_ext);
        }
        if (!this.delete_ext.isEmpty()) {
            sb.append(", delete_ext=");
            sb.append(this.delete_ext);
        }
        sb.replace(0, 2, "UpdateUserCustomTagMetaInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateUserCustomTagMetaInfo)) {
            return false;
        }
        UpdateUserCustomTagMetaInfo updateUserCustomTagMetaInfo = (UpdateUserCustomTagMetaInfo) obj;
        if (unknownFields().equals(updateUserCustomTagMetaInfo.unknownFields()) && this.tag_id.equals(updateUserCustomTagMetaInfo.tag_id) && Internal.equals(this.tag_name, updateUserCustomTagMetaInfo.tag_name) && this.upsert_ext.equals(updateUserCustomTagMetaInfo.upsert_ext) && this.delete_ext.equals(updateUserCustomTagMetaInfo.delete_ext)) {
            return true;
        }
        return false;
    }

    public UpdateUserCustomTagMetaInfo(Long l, String str, Map<String, String> map, Map<String, String> map2) {
        this(l, str, map, map2, ByteString.EMPTY);
    }

    public UpdateUserCustomTagMetaInfo(Long l, String str, Map<String, String> map, Map<String, String> map2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_id = l;
        this.tag_name = str;
        this.upsert_ext = Internal.immutableCopyOf("upsert_ext", map);
        this.delete_ext = Internal.immutableCopyOf("delete_ext", map2);
    }
}
