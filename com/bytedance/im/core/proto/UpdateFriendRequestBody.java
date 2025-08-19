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
public final class UpdateFriendRequestBody extends Message<UpdateFriendRequestBody, Builder> {
    public static final ProtoAdapter<UpdateFriendRequestBody> ADAPTER = new ProtoAdapter_UpdateFriendRequestBody();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final String alias;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;

    public static final class ProtoAdapter_UpdateFriendRequestBody extends ProtoAdapter<UpdateFriendRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_UpdateFriendRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, UpdateFriendRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendRequestBody redact(UpdateFriendRequestBody updateFriendRequestBody) {
            Builder builderNewBuilder = updateFriendRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(UpdateFriendRequestBody updateFriendRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, updateFriendRequestBody.user_id) + this.ext.encodedSizeWithTag(2, updateFriendRequestBody.ext) + ProtoAdapter.STRING.encodedSizeWithTag(3, updateFriendRequestBody.alias) + updateFriendRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public UpdateFriendRequestBody decode(ProtoReader protoReader) {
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
                                builder.alias(ProtoAdapter.STRING.decode(protoReader));
                            }
                        } else {
                            builder.ext.putAll(this.ext.decode(protoReader));
                        }
                    } else {
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, UpdateFriendRequestBody updateFriendRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, updateFriendRequestBody.user_id);
            this.ext.encodeWithTag(protoWriter, 2, updateFriendRequestBody.ext);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 3, updateFriendRequestBody.alias);
            protoWriter.writeBytes(updateFriendRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.alias = this.alias;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<UpdateFriendRequestBody, Builder> {
        public String alias;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public UpdateFriendRequestBody build() {
            Long l = this.user_id;
            if (l != null) {
                return new UpdateFriendRequestBody(this.user_id, this.ext, this.alias, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id");
        }

        public Builder alias(String str) {
            this.alias = str;
            return this;
        }

        public Builder user_id(Long l) {
            this.user_id = l;
            return this;
        }

        public Builder ext(Map<String, String> map) {
            Internal.checkElementsNotNull(map);
            this.ext = map;
            return this;
        }
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = ((((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37) + this.ext.hashCode()) * 37;
            String str = this.alias;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = iHashCode2 + iHashCode;
            this.hashCode = i2;
            return i2;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", user_id=");
        sb.append(this.user_id);
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        if (this.alias != null) {
            sb.append(", alias=");
            sb.append(this.alias);
        }
        sb.replace(0, 2, "UpdateFriendRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof UpdateFriendRequestBody)) {
            return false;
        }
        UpdateFriendRequestBody updateFriendRequestBody = (UpdateFriendRequestBody) obj;
        if (unknownFields().equals(updateFriendRequestBody.unknownFields()) && this.user_id.equals(updateFriendRequestBody.user_id) && this.ext.equals(updateFriendRequestBody.ext) && Internal.equals(this.alias, updateFriendRequestBody.alias)) {
            return true;
        }
        return false;
    }

    public UpdateFriendRequestBody(Long l, Map<String, String> map, String str) {
        this(l, map, str, ByteString.EMPTY);
    }

    public UpdateFriendRequestBody(Long l, Map<String, String> map, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.ext = Internal.immutableCopyOf("ext", map);
        this.alias = str;
    }
}
