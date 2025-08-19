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
public final class GetConfigsResponseBody extends Message<GetConfigsResponseBody, Builder> {
    public static final ProtoAdapter<GetConfigsResponseBody> ADAPTER = new ProtoAdapter_GetConfigsResponseBody();
    public static final Integer DEFAULT_VERSION = 0;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.Config#ADAPTER", label = WireField.Label.REPEATED, tag = 2)
    public final List<Config> configs;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", tag = 1)
    public final Integer version;

    public static final class ProtoAdapter_GetConfigsResponseBody extends ProtoAdapter<GetConfigsResponseBody> {
        public ProtoAdapter_GetConfigsResponseBody() {
            super(FieldEncoding.LENGTH_DELIMITED, GetConfigsResponseBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public GetConfigsResponseBody redact(GetConfigsResponseBody getConfigsResponseBody) {
            Builder builderNewBuilder = getConfigsResponseBody.newBuilder();
            Internal.redactElements(builderNewBuilder.configs, Config.ADAPTER);
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(GetConfigsResponseBody getConfigsResponseBody) {
            return ProtoAdapter.INT32.encodedSizeWithTag(1, getConfigsResponseBody.version) + Config.ADAPTER.asRepeated().encodedSizeWithTag(2, getConfigsResponseBody.configs) + getConfigsResponseBody.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public GetConfigsResponseBody decode(ProtoReader protoReader) {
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
                            builder.configs.add(Config.ADAPTER.decode(protoReader));
                        }
                    } else {
                        builder.version(ProtoAdapter.INT32.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, GetConfigsResponseBody getConfigsResponseBody) {
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 1, getConfigsResponseBody.version);
            Config.ADAPTER.asRepeated().encodeWithTag(protoWriter, 2, getConfigsResponseBody.configs);
            protoWriter.writeBytes(getConfigsResponseBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<GetConfigsResponseBody, Builder> {
        public List<Config> configs = Internal.newMutableList();
        public Integer version;

        @Override // com.squareup.wire.Message.Builder
        public GetConfigsResponseBody build() {
            return new GetConfigsResponseBody(this.version, this.configs, buildUnknownFields());
        }

        public Builder version(Integer num) {
            this.version = num;
            return this;
        }

        public Builder configs(List<Config> list) {
            Internal.checkElementsNotNull(list);
            this.configs = list;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.version = this.version;
        builder.configs = Internal.copyOf("configs", this.configs);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            Integer num = this.version;
            if (num != null) {
                iHashCode = num.hashCode();
            } else {
                iHashCode = 0;
            }
            int iHashCode3 = ((iHashCode2 + iHashCode) * 37) + this.configs.hashCode();
            this.hashCode = iHashCode3;
            return iHashCode3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        if (!this.configs.isEmpty()) {
            sb.append(", configs=");
            sb.append(this.configs);
        }
        sb.replace(0, 2, "GetConfigsResponseBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GetConfigsResponseBody)) {
            return false;
        }
        GetConfigsResponseBody getConfigsResponseBody = (GetConfigsResponseBody) obj;
        if (unknownFields().equals(getConfigsResponseBody.unknownFields()) && Internal.equals(this.version, getConfigsResponseBody.version) && this.configs.equals(getConfigsResponseBody.configs)) {
            return true;
        }
        return false;
    }

    public GetConfigsResponseBody(Integer num, List<Config> list) {
        this(num, list, ByteString.EMPTY);
    }

    public GetConfigsResponseBody(Integer num, List<Config> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.version = num;
        this.configs = Internal.immutableCopyOf("configs", list);
    }
}
