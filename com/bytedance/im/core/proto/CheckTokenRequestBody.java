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
public final class CheckTokenRequestBody extends Message<CheckTokenRequestBody, Builder> {
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 2)
    public final Integer app_id;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 3)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long uid;
    public static final ProtoAdapter<CheckTokenRequestBody> ADAPTER = new ProtoAdapter_CheckTokenRequestBody();
    public static final Long DEFAULT_UID = 0L;
    public static final Integer DEFAULT_APP_ID = 0;

    public static final class ProtoAdapter_CheckTokenRequestBody extends ProtoAdapter<CheckTokenRequestBody> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_CheckTokenRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, CheckTokenRequestBody.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public CheckTokenRequestBody redact(CheckTokenRequestBody checkTokenRequestBody) {
            Builder builderNewBuilder = checkTokenRequestBody.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CheckTokenRequestBody checkTokenRequestBody) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, checkTokenRequestBody.uid) + ProtoAdapter.INT32.encodedSizeWithTag(2, checkTokenRequestBody.app_id) + this.ext.encodedSizeWithTag(3, checkTokenRequestBody.ext) + checkTokenRequestBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CheckTokenRequestBody decode(ProtoReader protoReader) {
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
                                builder.ext.putAll(this.ext.decode(protoReader));
                            }
                        } else {
                            builder.app_id(ProtoAdapter.INT32.decode(protoReader));
                        }
                    } else {
                        builder.uid(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CheckTokenRequestBody checkTokenRequestBody) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, checkTokenRequestBody.uid);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, checkTokenRequestBody.app_id);
            this.ext.encodeWithTag(protoWriter, 3, checkTokenRequestBody.ext);
            protoWriter.writeBytes(checkTokenRequestBody.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.uid = this.uid;
        builder.app_id = this.app_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<CheckTokenRequestBody, Builder> {
        public Integer app_id;
        public Map<String, String> ext = Internal.newMutableMap();
        public Long uid;

        @Override // com.squareup.wire.Message.Builder
        public CheckTokenRequestBody build() {
            Long l = this.uid;
            if (l != null) {
                return new CheckTokenRequestBody(this.uid, this.app_id, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "uid");
        }

        public Builder app_id(Integer num) {
            this.app_id = num;
            return this;
        }

        public Builder uid(Long l) {
            this.uid = l;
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
            int iHashCode2 = ((unknownFields().hashCode() * 37) + this.uid.hashCode()) * 37;
            Integer num = this.app_id;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(", uid=");
        sb.append(this.uid);
        if (this.app_id != null) {
            sb.append(", app_id=");
            sb.append(this.app_id);
        }
        if (!this.ext.isEmpty()) {
            sb.append(", ext=");
            sb.append(this.ext);
        }
        sb.replace(0, 2, "CheckTokenRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof CheckTokenRequestBody)) {
            return false;
        }
        CheckTokenRequestBody checkTokenRequestBody = (CheckTokenRequestBody) obj;
        if (unknownFields().equals(checkTokenRequestBody.unknownFields()) && this.uid.equals(checkTokenRequestBody.uid) && Internal.equals(this.app_id, checkTokenRequestBody.app_id) && this.ext.equals(checkTokenRequestBody.ext)) {
            return true;
        }
        return false;
    }

    public CheckTokenRequestBody(Long l, Integer num, Map<String, String> map) {
        this(l, num, map, ByteString.EMPTY);
    }

    public CheckTokenRequestBody(Long l, Integer num, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.uid = l;
        this.app_id = num;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
