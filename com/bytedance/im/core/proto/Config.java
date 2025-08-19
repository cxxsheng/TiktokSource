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
public final class Config extends Message<Config, Builder> {
    public static final ProtoAdapter<Config> ADAPTER = new ProtoAdapter_Config();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String conf_name;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String conf_value;

    public static final class ProtoAdapter_Config extends ProtoAdapter<Config> {
        public ProtoAdapter_Config() {
            super(FieldEncoding.LENGTH_DELIMITED, Config.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public Config redact(Config config) {
            Builder builderNewBuilder = config.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(Config config) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, config.conf_name) + protoAdapter.encodedSizeWithTag(2, config.conf_value) + config.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public Config decode(ProtoReader protoReader) {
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
                            builder.conf_value(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.conf_name(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, Config config) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, config.conf_name);
            protoAdapter.encodeWithTag(protoWriter, 2, config.conf_value);
            protoWriter.writeBytes(config.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<Config, Builder> {
        public String conf_name;
        public String conf_value;

        @Override // com.squareup.wire.Message.Builder
        public Config build() {
            return new Config(this.conf_name, this.conf_value, buildUnknownFields());
        }

        public Builder conf_name(String str) {
            this.conf_name = str;
            return this;
        }

        public Builder conf_value(String str) {
            this.conf_value = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.conf_name = this.conf_name;
        builder.conf_value = this.conf_value;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.conf_name;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str2 = this.conf_value;
            if (str2 != null) {
                iHashCode3 = str2.hashCode();
            }
            int i3 = i2 + iHashCode3;
            this.hashCode = i3;
            return i3;
        }
        return i;
    }

    @Override // com.squareup.wire.Message
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if (this.conf_name != null) {
            sb.append(", conf_name=");
            sb.append(this.conf_name);
        }
        if (this.conf_value != null) {
            sb.append(", conf_value=");
            sb.append(this.conf_value);
        }
        sb.replace(0, 2, "Config{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Config)) {
            return false;
        }
        Config config = (Config) obj;
        if (unknownFields().equals(config.unknownFields()) && Internal.equals(this.conf_name, config.conf_name) && Internal.equals(this.conf_value, config.conf_value)) {
            return true;
        }
        return false;
    }

    public Config(String str, String str2) {
        this(str, str2, ByteString.EMPTY);
    }

    public Config(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.conf_name = str;
        this.conf_value = str2;
    }
}
