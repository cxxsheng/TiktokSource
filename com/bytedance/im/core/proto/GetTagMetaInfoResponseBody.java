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
public final class GetTagMetaInfoResponseBody extends Message<GetTagMetaInfoResponseBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.TagMetaInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 1)
    public final List<TagMetaInfo> tag_meta_info_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 4)
    public final Long user_conv_custom_tag_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public final Long user_conv_tag_limit;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 5)
    public final Long user_custom_tag_meta_info_limit;

    @WireField(adapter = "com.bytedance.im.core.proto.TagMetaInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public final List<TagMetaInfo> user_custom_tag_meta_info_list;
    public static final ProtoAdapter<GetTagMetaInfoResponseBody> ADAPTER = new ProtoAdapter_GetTagMetaInfoResponseBody();
    public static final Long DEFAULT_USER_CONV_TAG_LIMIT = 0L;
    public static final Long DEFAULT_USER_CONV_CUSTOM_TAG_LIMIT = 0L;
    public static final Long DEFAULT_USER_CUSTOM_TAG_META_INFO_LIMIT = 0L;

    public static final class ProtoAdapter_GetTagMetaInfoResponseBody extends ProtoAdapter<GetTagMetaInfoResponseBody> {
        public ProtoAdapter_GetTagMetaInfoResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetTagMetaInfoResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetTagMetaInfoResponseBody redact(GetTagMetaInfoResponseBody getTagMetaInfoResponseBody) {
            Builder builderNewBuilder = getTagMetaInfoResponseBody.newBuilder();
            List<TagMetaInfo> list = builderNewBuilder.tag_meta_info_list;
            ProtoAdapter<TagMetaInfo> protoAdapter = TagMetaInfo.ADAPTER;
            Internal.redactElements(list, protoAdapter);
            Internal.redactElements(builderNewBuilder.user_custom_tag_meta_info_list, protoAdapter);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetTagMetaInfoResponseBody getTagMetaInfoResponseBody) {
            ProtoAdapter<TagMetaInfo> protoAdapter = TagMetaInfo.ADAPTER;
            int iEncodedSizeWithTag = protoAdapter.asRepeated().encodedSizeWithTag(1, getTagMetaInfoResponseBody.tag_meta_info_list);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, getTagMetaInfoResponseBody.user_conv_tag_limit) + protoAdapter.asRepeated().encodedSizeWithTag(3, getTagMetaInfoResponseBody.user_custom_tag_meta_info_list) + protoAdapter2.encodedSizeWithTag(4, getTagMetaInfoResponseBody.user_conv_custom_tag_limit) + protoAdapter2.encodedSizeWithTag(5, getTagMetaInfoResponseBody.user_custom_tag_meta_info_limit) + getTagMetaInfoResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetTagMetaInfoResponseBody decode(ProtoReader protoReader) {
            Builder builder = new Builder();
            long jBeginMessage = protoReader.beginMessage();
            while (true) {
                int iNextTag = protoReader.nextTag();
                if (iNextTag != -1) {
                    if (iNextTag != 1) {
                        if (iNextTag != 2) {
                            if (iNextTag != 3) {
                                if (iNextTag != 4) {
                                    if (iNextTag != 5) {
                                        FieldEncoding fieldEncodingPeekFieldEncoding = protoReader.peekFieldEncoding();
                                        builder.addUnknownField(iNextTag, fieldEncodingPeekFieldEncoding, fieldEncodingPeekFieldEncoding.rawProtoAdapter().decode(protoReader));
                                    } else {
                                        builder.user_custom_tag_meta_info_limit(ProtoAdapter.INT64.decode(protoReader));
                                    }
                                } else {
                                    builder.user_conv_custom_tag_limit(ProtoAdapter.INT64.decode(protoReader));
                                }
                            } else {
                                builder.user_custom_tag_meta_info_list.add(TagMetaInfo.ADAPTER.decode(protoReader));
                            }
                        } else {
                            builder.user_conv_tag_limit(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.tag_meta_info_list.add(TagMetaInfo.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetTagMetaInfoResponseBody getTagMetaInfoResponseBody) {
            ProtoAdapter<TagMetaInfo> protoAdapter = TagMetaInfo.ADAPTER;
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 1, getTagMetaInfoResponseBody.tag_meta_info_list);
            ProtoAdapter<Long> protoAdapter2 = ProtoAdapter.INT64;
            protoAdapter2.encodeWithTag(protoWriter, 2, getTagMetaInfoResponseBody.user_conv_tag_limit);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, getTagMetaInfoResponseBody.user_custom_tag_meta_info_list);
            protoAdapter2.encodeWithTag(protoWriter, 4, getTagMetaInfoResponseBody.user_conv_custom_tag_limit);
            protoAdapter2.encodeWithTag(protoWriter, 5, getTagMetaInfoResponseBody.user_custom_tag_meta_info_limit);
            protoWriter.writeBytes(getTagMetaInfoResponseBody.unknownFields());
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((((((((unknownFields().hashCode() * 37) + this.tag_meta_info_list.hashCode()) * 37) + this.user_conv_tag_limit.hashCode()) * 37) + this.user_custom_tag_meta_info_list.hashCode()) * 37) + this.user_conv_custom_tag_limit.hashCode()) * 37) + this.user_custom_tag_meta_info_limit.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.tag_meta_info_list = Internal.copyOf("tag_meta_info_list", this.tag_meta_info_list);
        builder.user_conv_tag_limit = this.user_conv_tag_limit;
        builder.user_custom_tag_meta_info_list = Internal.copyOf("user_custom_tag_meta_info_list", this.user_custom_tag_meta_info_list);
        builder.user_conv_custom_tag_limit = this.user_conv_custom_tag_limit;
        builder.user_custom_tag_meta_info_limit = this.user_custom_tag_meta_info_limit;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<GetTagMetaInfoResponseBody, Builder> {
        public Long user_conv_custom_tag_limit;
        public Long user_conv_tag_limit;
        public Long user_custom_tag_meta_info_limit;
        public List<TagMetaInfo> tag_meta_info_list = Internal.newMutableList();
        public List<TagMetaInfo> user_custom_tag_meta_info_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetTagMetaInfoResponseBody build() {
            Long l = this.user_conv_tag_limit;
            if (l != null && this.user_conv_custom_tag_limit != null && this.user_custom_tag_meta_info_limit != null) {
                return new GetTagMetaInfoResponseBody(this.tag_meta_info_list, this.user_conv_tag_limit, this.user_custom_tag_meta_info_list, this.user_conv_custom_tag_limit, this.user_custom_tag_meta_info_limit, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_conv_tag_limit", this.user_conv_custom_tag_limit, "user_conv_custom_tag_limit", this.user_custom_tag_meta_info_limit, "user_custom_tag_meta_info_limit");
        }

        public Builder user_conv_custom_tag_limit(Long l) {
            this.user_conv_custom_tag_limit = l;
            return this;
        }

        public Builder user_conv_tag_limit(Long l) {
            this.user_conv_tag_limit = l;
            return this;
        }

        public Builder user_custom_tag_meta_info_limit(Long l) {
            this.user_custom_tag_meta_info_limit = l;
            return this;
        }

        public Builder tag_meta_info_list(List<TagMetaInfo> list) {
            Internal.checkElementsNotNull(list);
            this.tag_meta_info_list = list;
            return this;
        }

        public Builder user_custom_tag_meta_info_list(List<TagMetaInfo> list) {
            Internal.checkElementsNotNull(list);
            this.user_custom_tag_meta_info_list = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (!this.tag_meta_info_list.isEmpty()) {
            sb.append(", tag_meta_info_list=");
            sb.append(this.tag_meta_info_list);
        }
        sb.append(", user_conv_tag_limit=");
        sb.append(this.user_conv_tag_limit);
        if (!this.user_custom_tag_meta_info_list.isEmpty()) {
            sb.append(", user_custom_tag_meta_info_list=");
            sb.append(this.user_custom_tag_meta_info_list);
        }
        sb.append(", user_conv_custom_tag_limit=");
        sb.append(this.user_conv_custom_tag_limit);
        sb.append(", user_custom_tag_meta_info_limit=");
        sb.append(this.user_custom_tag_meta_info_limit);
        sb.replace(0, 2, "GetTagMetaInfoResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetTagMetaInfoResponseBody)) {
            return false;
        }
        GetTagMetaInfoResponseBody getTagMetaInfoResponseBody = (GetTagMetaInfoResponseBody) obj;
        if (unknownFields().equals(getTagMetaInfoResponseBody.unknownFields()) && this.tag_meta_info_list.equals(getTagMetaInfoResponseBody.tag_meta_info_list) && this.user_conv_tag_limit.equals(getTagMetaInfoResponseBody.user_conv_tag_limit) && this.user_custom_tag_meta_info_list.equals(getTagMetaInfoResponseBody.user_custom_tag_meta_info_list) && this.user_conv_custom_tag_limit.equals(getTagMetaInfoResponseBody.user_conv_custom_tag_limit) && this.user_custom_tag_meta_info_limit.equals(getTagMetaInfoResponseBody.user_custom_tag_meta_info_limit)) {
            return true;
        }
        return false;
    }

    public GetTagMetaInfoResponseBody(List<TagMetaInfo> list, Long l, List<TagMetaInfo> list2, Long l2, Long l3) {
        this(list, l, list2, l2, l3, ByteString.EMPTY);
    }

    public GetTagMetaInfoResponseBody(List<TagMetaInfo> list, Long l, List<TagMetaInfo> list2, Long l2, Long l3, ByteString byteString) {
        super(ADAPTER, byteString);
        this.tag_meta_info_list = Internal.immutableCopyOf("tag_meta_info_list", list);
        this.user_conv_tag_limit = l;
        this.user_custom_tag_meta_info_list = Internal.immutableCopyOf("user_custom_tag_meta_info_list", list2);
        this.user_conv_custom_tag_limit = l2;
        this.user_custom_tag_meta_info_limit = l3;
    }
}
