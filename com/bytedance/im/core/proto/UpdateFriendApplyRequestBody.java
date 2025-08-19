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
public final class UpdateFriendApplyRequestBody extends Message<UpdateFriendApplyRequestBody, Builder> {
    public static final ProtoAdapter<UpdateFriendApplyRequestBody> ADAPTER = new ProtoAdapter_UpdateFriendApplyRequestBody();
    public static final Long DEFAULT_FROM_USER_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long from_user_id;

    public static final class ProtoAdapter_UpdateFriendApplyRequestBody extends ProtoAdapter<UpdateFriendApplyRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_UpdateFriendApplyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateFriendApplyRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendApplyRequestBody redact(UpdateFriendApplyRequestBody updateFriendApplyRequestBody) {
            Builder builderNewBuilder = updateFriendApplyRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateFriendApplyRequestBody updateFriendApplyRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, updateFriendApplyRequestBody.from_user_id) + this.ext.encodedSizeWithTag(2, updateFriendApplyRequestBody.ext) + updateFriendApplyRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendApplyRequestBody decode(ProtoReader protoReader) {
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
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.from_user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateFriendApplyRequestBody updateFriendApplyRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, updateFriendApplyRequestBody.from_user_id);
            this.ext.encodeWithTag(protoWriter, 2, updateFriendApplyRequestBody.ext);
            protoWriter.writeBytes(updateFriendApplyRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.from_user_id = this.from_user_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<UpdateFriendApplyRequestBody, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Long from_user_id;

        @Override // com.squareup.wire.Message.Builder
        public UpdateFriendApplyRequestBody build() {
            Long l = this.from_user_id;
            if (l != null) {
                return new UpdateFriendApplyRequestBody(this.from_user_id, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "from_user_id");
        }

        public Builder from_user_id(Long l) {
            this.from_user_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.from_user_id.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", from_user_id=");
        sb.append(this.from_user_id);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "UpdateFriendApplyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateFriendApplyRequestBody)) {
            return false;
        }
        UpdateFriendApplyRequestBody updateFriendApplyRequestBody = (UpdateFriendApplyRequestBody) obj;
        if (unknownFields().equals(updateFriendApplyRequestBody.unknownFields()) && this.from_user_id.equals(updateFriendApplyRequestBody.from_user_id) && this.ext.equals(updateFriendApplyRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public UpdateFriendApplyRequestBody(Long l, Map<String, String> map) {
        this(l, map, ByteString.EMPTY);
    }

    public UpdateFriendApplyRequestBody(Long l, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.from_user_id = l;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
