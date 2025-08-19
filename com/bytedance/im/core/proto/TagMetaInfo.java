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
public final class TagMetaInfo extends Message<TagMetaInfo, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 3)
    public final Integer status;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long tag_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public final String tag_name;
    public static final ProtoAdapter<TagMetaInfo> ADAPTER = new ProtoAdapter_TagMetaInfo();
    public static final Long DEFAULT_TAG_ID = 0L;
    public static final Integer DEFAULT_STATUS = 0;

    public static final class ProtoAdapter_TagMetaInfo extends ProtoAdapter<TagMetaInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_TagMetaInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, TagMetaInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public TagMetaInfo redact(TagMetaInfo tagMetaInfo) {
            Builder builderNewBuilder = tagMetaInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(TagMetaInfo tagMetaInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, tagMetaInfo.tag_id) + ProtoAdapter.STRING.encodedSizeWithTag(2, tagMetaInfo.tag_name) + ProtoAdapter.INT32.encodedSizeWithTag(3, tagMetaInfo.status) + this.ext.encodedSizeWithTag(4, tagMetaInfo.ext) + tagMetaInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public TagMetaInfo decode(ProtoReader protoReader) {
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
                                    builder.ext.putAll(this.ext.decode(protoReader));
                                }
                            } else {
                                builder.status(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, TagMetaInfo tagMetaInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, tagMetaInfo.tag_id);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, tagMetaInfo.tag_name);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 3, tagMetaInfo.status);
            this.ext.encodeWithTag(protoWriter, 4, tagMetaInfo.ext);
            protoWriter.writeBytes(tagMetaInfo.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((unknownFields().hashCode() * 37) + this.tag_id.hashCode()) * 37) + this.tag_name.hashCode()) * 37) + this.status.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_id = this.tag_id;
        builder.tag_name = this.tag_name;
        builder.status = this.status;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<TagMetaInfo, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Integer status;
        public Long tag_id;
        public String tag_name;

        @Override // com.squareup.wire.Message.Builder
        public TagMetaInfo build() {
            Long l = this.tag_id;
            if (l != null && this.tag_name != null && this.status != null) {
                return new TagMetaInfo(this.tag_id, this.tag_name, this.status, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "tag_id", this.tag_name, "tag_name", this.status, "status");
        }

        public Builder status(Integer num) {
            this.status = num;
            return this;
        }

        public Builder tag_id(Long l) {
            this.tag_id = l;
            return this;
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
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", tag_id=");
        sb.append(this.tag_id);
        sb.append(", tag_name=");
        sb.append(this.tag_name);
        sb.append(", status=");
        sb.append(this.status);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "TagMetaInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof TagMetaInfo)) {
            return false;
        }
        TagMetaInfo tagMetaInfo = (TagMetaInfo) obj;
        if (unknownFields().equals(tagMetaInfo.unknownFields()) && this.tag_id.equals(tagMetaInfo.tag_id) && this.tag_name.equals(tagMetaInfo.tag_name) && this.status.equals(tagMetaInfo.status) && this.ext.equals(tagMetaInfo.ext)) {
            return true;
        }
        return false;
    }

    public TagMetaInfo(Long l, String str, Integer num, Map<String, String> map) {
        this(l, str, num, map, ByteString.EMPTY);
    }

    public TagMetaInfo(Long l, String str, Integer num, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_id = l;
        this.tag_name = str;
        this.status = num;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
