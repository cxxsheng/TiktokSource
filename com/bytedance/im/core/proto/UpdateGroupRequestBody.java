package com.bytedance.im.core.proto;

import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes37.dex */
public final class UpdateGroupRequestBody extends Message<UpdateGroupRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long conversation_short_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 4)
    public final Integer group_feature_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 5)
    public final String group_feature_value;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public final Integer type;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String update_value;
    public static final ProtoAdapter<UpdateGroupRequestBody> ADAPTER = new ProtoAdapter_UpdateGroupRequestBody();
    public static final Long DEFAULT_CONVERSATION_SHORT_ID = 0L;
    public static final Integer DEFAULT_TYPE = 0;
    public static final Integer DEFAULT_GROUP_FEATURE_ID = 0;

    public static final class ProtoAdapter_UpdateGroupRequestBody extends ProtoAdapter<UpdateGroupRequestBody> {
        public ProtoAdapter_UpdateGroupRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateGroupRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateGroupRequestBody redact(UpdateGroupRequestBody updateGroupRequestBody) {
            Builder builderNewBuilder = updateGroupRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateGroupRequestBody updateGroupRequestBody) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, updateGroupRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, updateGroupRequestBody.type);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            return iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(3, updateGroupRequestBody.update_value) + protoAdapter.encodedSizeWithTag(4, updateGroupRequestBody.group_feature_id) + protoAdapter2.encodedSizeWithTag(5, updateGroupRequestBody.group_feature_value) + updateGroupRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateGroupRequestBody decode(ProtoReader protoReader) {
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
                                        builder.group_feature_value(ProtoAdapter.STRING.decode(protoReader));
                                    }
                                } else {
                                    builder.group_feature_id(ProtoAdapter.INT32.decode(protoReader));
                                }
                            } else {
                                builder.update_value(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.type(ProtoAdapter.INT32.decode(protoReader));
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
        public void encode(ProtoWriter protoWriter, UpdateGroupRequestBody updateGroupRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, updateGroupRequestBody.conversation_short_id);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, updateGroupRequestBody.type);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 3, updateGroupRequestBody.update_value);
            protoAdapter.encodeWithTag(protoWriter, 4, updateGroupRequestBody.group_feature_id);
            protoAdapter2.encodeWithTag(protoWriter, 5, updateGroupRequestBody.group_feature_value);
            protoWriter.writeBytes(updateGroupRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<UpdateGroupRequestBody, Builder> {
        public Long conversation_short_id;
        public Integer group_feature_id;
        public String group_feature_value;
        public Integer type;
        public String update_value;

        @Override // com.squareup.wire.Message.Builder
        public UpdateGroupRequestBody build() {
            Long l = this.conversation_short_id;
            if (l != null && this.type != null) {
                return new UpdateGroupRequestBody(this.conversation_short_id, this.type, this.update_value, this.group_feature_id, this.group_feature_value, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "conversation_short_id", this.type, "type");
        }

        public Builder conversation_short_id(Long l) {
            this.conversation_short_id = l;
            return this;
        }

        public Builder group_feature_id(Integer num) {
            this.group_feature_id = num;
            return this;
        }

        public Builder group_feature_value(String str) {
            this.group_feature_value = str;
            return this;
        }

        public Builder type(Integer num) {
            this.type = num;
            return this;
        }

        public Builder update_value(String str) {
            this.update_value = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conversation_short_id = this.conversation_short_id;
        builder.type = this.type;
        builder.update_value = this.update_value;
        builder.group_feature_id = this.group_feature_id;
        builder.group_feature_value = this.group_feature_value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode3 = ((((unknownFields().hashCode() * 37) + this.conversation_short_id.hashCode()) * 37) + this.type.hashCode()) * 37;
            String str = this.update_value;
            int iHashCode4 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode3 + iHashCode) * 37;
            Integer num = this.group_feature_id;
            if (num != null) {
                iHashCode2 = num.hashCode();
            } else {
                iHashCode2 = 0;
            }
            int i3 = (i2 + iHashCode2) * 37;
            String str2 = this.group_feature_value;
            if (str2 != null) {
                iHashCode4 = str2.hashCode();
            }
            int i4 = i3 + iHashCode4;
            this.hashCode = i4;
            return i4;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", conversation_short_id=");
        sb.append(this.conversation_short_id);
        sb.append(", type=");
        sb.append(this.type);
        if (this.update_value != null) {
            sb.append(", update_value=");
            sb.append(this.update_value);
        }
        if (this.group_feature_id != null) {
            sb.append(", group_feature_id=");
            sb.append(this.group_feature_id);
        }
        if (this.group_feature_value != null) {
            sb.append(", group_feature_value=");
            sb.append(this.group_feature_value);
        }
        sb.replace(0, 2, "UpdateGroupRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateGroupRequestBody)) {
            return false;
        }
        UpdateGroupRequestBody updateGroupRequestBody = (UpdateGroupRequestBody) obj;
        if (unknownFields().equals(updateGroupRequestBody.unknownFields()) && this.conversation_short_id.equals(updateGroupRequestBody.conversation_short_id) && this.type.equals(updateGroupRequestBody.type) && Internal.equals(this.update_value, updateGroupRequestBody.update_value) && Internal.equals(this.group_feature_id, updateGroupRequestBody.group_feature_id) && Internal.equals(this.group_feature_value, updateGroupRequestBody.group_feature_value)) {
            return true;
        }
        return false;
    }

    public UpdateGroupRequestBody(Long l, Integer num, String str, Integer num2, String str2) {
        this(l, num, str, num2, str2, ByteString.EMPTY);
    }

    public UpdateGroupRequestBody(Long l, Integer num, String str, Integer num2, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conversation_short_id = l;
        this.type = num;
        this.update_value = str;
        this.group_feature_id = num2;
        this.group_feature_value = str2;
    }
}
