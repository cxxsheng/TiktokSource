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
public final class GetSubConversationListRequestParam extends Message<GetSubConversationListRequestParam, Builder> {
    public static final ProtoAdapter<GetSubConversationListRequestParam> ADAPTER = new ProtoAdapter_GetSubConversationListRequestParam();
    public static final Long DEFAULT_CON_SHORT_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REPEATED, tag = 4)
    public final List<String> biz_roles;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String con_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 1)
    public final Long con_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REPEATED, tag = 3)
    public final List<Long> sub_con_short_ids;

    public static final class ProtoAdapter_GetSubConversationListRequestParam extends ProtoAdapter<GetSubConversationListRequestParam> {
        public ProtoAdapter_GetSubConversationListRequestParam() {
            super(FieldEncoding.LENGTH_DELIMITED, GetSubConversationListRequestParam.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationListRequestParam redact(GetSubConversationListRequestParam getSubConversationListRequestParam) {
            Builder builderNewBuilder = getSubConversationListRequestParam.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetSubConversationListRequestParam getSubConversationListRequestParam) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            int iEncodedSizeWithTag = protoAdapter.encodedSizeWithTag(1, getSubConversationListRequestParam.con_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag + protoAdapter2.encodedSizeWithTag(2, getSubConversationListRequestParam.con_id) + protoAdapter.asRepeated().encodedSizeWithTag(3, getSubConversationListRequestParam.sub_con_short_ids) + protoAdapter2.asRepeated().encodedSizeWithTag(4, getSubConversationListRequestParam.biz_roles) + getSubConversationListRequestParam.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetSubConversationListRequestParam decode(ProtoReader protoReader) {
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
                                    builder.biz_roles.add(ProtoAdapter.STRING.decode(protoReader));
                                }
                            } else {
                                builder.sub_con_short_ids.add(ProtoAdapter.INT64.decode(protoReader));
                            }
                        } else {
                            builder.con_id(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.con_short_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetSubConversationListRequestParam getSubConversationListRequestParam) {
            ProtoAdapter<Long> protoAdapter = ProtoAdapter.INT64;
            protoAdapter.encodeWithTag(protoWriter, 1, getSubConversationListRequestParam.con_short_id);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 2, getSubConversationListRequestParam.con_id);
            protoAdapter.asRepeated().encodeWithTag(protoWriter, 3, getSubConversationListRequestParam.sub_con_short_ids);
            protoAdapter2.asRepeated().encodeWithTag(protoWriter, 4, getSubConversationListRequestParam.biz_roles);
            protoWriter.writeBytes(getSubConversationListRequestParam.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetSubConversationListRequestParam, Builder> {
        public String con_id;
        public Long con_short_id;
        public List<Long> sub_con_short_ids = Internal.newMutableList();
        public List<String> biz_roles = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public GetSubConversationListRequestParam build() {
            return new GetSubConversationListRequestParam(this.con_short_id, this.con_id, this.sub_con_short_ids, this.biz_roles, buildUnknownFields());
        }

        public Builder con_id(String str) {
            this.con_id = str;
            return this;
        }

        public Builder con_short_id(Long l) {
            this.con_short_id = l;
            return this;
        }

        public Builder biz_roles(List<String> list) {
            Internal.checkElementsNotNull(list);
            this.biz_roles = list;
            return this;
        }

        public Builder sub_con_short_ids(List<Long> list) {
            Internal.checkElementsNotNull(list);
            this.sub_con_short_ids = list;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Long l = this.con_short_id;
            int iHashCode3 = 0;
            if (l != null) {
                iHashCode = l.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.con_id;
            if (str != null) {
                iHashCode3 = str.hashCode();
            }
            int iHashCode4 = ((((i2 + iHashCode3) * 37) + this.sub_con_short_ids.hashCode()) * 37) + this.biz_roles.hashCode();
            this.hashCode = iHashCode4;
            return iHashCode4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.con_short_id = this.con_short_id;
        builder.con_id = this.con_id;
        builder.sub_con_short_ids = Internal.copyOf("sub_con_short_ids", this.sub_con_short_ids);
        builder.biz_roles = Internal.copyOf("biz_roles", this.biz_roles);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.con_short_id != null) {
            sb.append(", con_short_id=");
            sb.append(this.con_short_id);
        }
        if (this.con_id != null) {
            sb.append(", con_id=");
            sb.append(this.con_id);
        }
        if (!this.sub_con_short_ids.isEmpty()) {
            sb.append(", sub_con_short_ids=");
            sb.append(this.sub_con_short_ids);
        }
        if (!this.biz_roles.isEmpty()) {
            sb.append(", biz_roles=");
            sb.append(this.biz_roles);
        }
        sb.replace(0, 2, "GetSubConversationListRequestParam{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetSubConversationListRequestParam)) {
            return false;
        }
        GetSubConversationListRequestParam getSubConversationListRequestParam = (GetSubConversationListRequestParam) obj;
        if (unknownFields().equals(getSubConversationListRequestParam.unknownFields()) && Internal.equals(this.con_short_id, getSubConversationListRequestParam.con_short_id) && Internal.equals(this.con_id, getSubConversationListRequestParam.con_id) && this.sub_con_short_ids.equals(getSubConversationListRequestParam.sub_con_short_ids) && this.biz_roles.equals(getSubConversationListRequestParam.biz_roles)) {
            return true;
        }
        return false;
    }

    public GetSubConversationListRequestParam(Long l, String str, List<Long> list, List<String> list2) {
        this(l, str, list, list2, ByteString.EMPTY);
    }

    public GetSubConversationListRequestParam(Long l, String str, List<Long> list, List<String> list2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.con_short_id = l;
        this.con_id = str;
        this.sub_con_short_ids = Internal.immutableCopyOf("sub_con_short_ids", list);
        this.biz_roles = Internal.immutableCopyOf("biz_roles", list2);
    }
}
