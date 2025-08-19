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
public final class BlackInfo extends Message<BlackInfo, Builder> {
    public static final ProtoAdapter<BlackInfo> ADAPTER = new ProtoAdapter_BlackInfo();
    public static final Long DEFAULT_USER_ID = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", keyAdapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final Map<String, String> ext;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public final Long user_id;

    public static final class ProtoAdapter_BlackInfo extends ProtoAdapter<BlackInfo> {
        public final ProtoAdapter<Map<String, String>> ext;

        public ProtoAdapter_BlackInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, BlackInfo.class);
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            this.ext = ProtoAdapter.newMapAdapter(protoAdapter, protoAdapter);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public BlackInfo redact(BlackInfo blackInfo) {
            Builder builderNewBuilder = blackInfo.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(BlackInfo blackInfo) {
            return ProtoAdapter.INT64.encodedSizeWithTag(1, blackInfo.user_id) + this.ext.encodedSizeWithTag(2, blackInfo.ext) + blackInfo.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public BlackInfo decode(ProtoReader protoReader) {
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
                        builder.user_id(ProtoAdapter.INT64.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, BlackInfo blackInfo) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, blackInfo.user_id);
            this.ext.encodeWithTag(protoWriter, 2, blackInfo.ext);
            protoWriter.writeBytes(blackInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.user_id = this.user_id;
        builder.ext = Internal.copyOf("ext", this.ext);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<BlackInfo, Builder> {
        public Map<String, String> ext = Internal.newMutableMap();
        public Long user_id;

        @Override // com.squareup.wire.Message.Builder
        public BlackInfo build() {
            Long l = this.user_id;
            if (l != null) {
                return new BlackInfo(this.user_id, this.ext, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "user_id");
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
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode = (((unknownFields().hashCode() * 37) + this.user_id.hashCode()) * 37) + this.ext.hashCode();
            this.hashCode = iHashCode;
            return iHashCode;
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
        sb.replace(0, 2, "BlackInfo{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof BlackInfo)) {
            return false;
        }
        BlackInfo blackInfo = (BlackInfo) obj;
        if (unknownFields().equals(blackInfo.unknownFields()) && this.user_id.equals(blackInfo.user_id) && this.ext.equals(blackInfo.ext)) {
            return true;
        }
        return false;
    }

    public BlackInfo(Long l, Map<String, String> map) {
        this(l, map, ByteString.EMPTY);
    }

    public BlackInfo(Long l, Map<String, String> map, ByteString byteString) {
        super(ADAPTER, byteString);
        this.user_id = l;
        this.ext = Internal.immutableCopyOf("ext", map);
    }
}
