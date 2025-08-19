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
public final class ExtVersion extends Message<ExtVersion, Builder> {
    public static final ProtoAdapter<ExtVersion> ADAPTER = new ProtoAdapter_ExtVersion();
    public static final Long DEFAULT_VERSION = 0L;
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 1)
    public final String key;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", tag = 2)
    public final Long version;

    public static final class ProtoAdapter_ExtVersion extends ProtoAdapter<ExtVersion> {
        public ProtoAdapter_ExtVersion() {
            super(FieldEncoding.LENGTH_DELIMITED, ExtVersion.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ExtVersion redact(ExtVersion extVersion) {
            Builder builderNewBuilder = extVersion.newBuilder();
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ExtVersion extVersion) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, extVersion.key) + ProtoAdapter.INT64.encodedSizeWithTag(2, extVersion.version) + extVersion.unknownFields().size();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ExtVersion decode(ProtoReader protoReader) {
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
                            builder.version(ProtoAdapter.INT64.decode(protoReader));
                        }
                    } else {
                        builder.key(ProtoAdapter.STRING.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ExtVersion extVersion) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, extVersion.key);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, extVersion.version);
            protoWriter.writeBytes(extVersion.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ExtVersion, Builder> {
        public String key;
        public Long version;

        @Override // com.squareup.wire.Message.Builder
        public ExtVersion build() {
            return new ExtVersion(this.key, this.version, buildUnknownFields());
        }

        public Builder key(String str) {
            this.key = str;
            return this;
        }

        public Builder version(Long l) {
            this.version = l;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.key = this.key;
        builder.version = this.version;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            String str = this.key;
            int iHashCode3 = 0;
            if (str != null) {
                iHashCode = str.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            Long l = this.version;
            if (l != null) {
                iHashCode3 = l.hashCode();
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
        if (this.key != null) {
            sb.append(", key=");
            sb.append(this.key);
        }
        if (this.version != null) {
            sb.append(", version=");
            sb.append(this.version);
        }
        sb.replace(0, 2, "ExtVersion{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ExtVersion)) {
            return false;
        }
        ExtVersion extVersion = (ExtVersion) obj;
        if (unknownFields().equals(extVersion.unknownFields()) && Internal.equals(this.key, extVersion.key) && Internal.equals(this.version, extVersion.version)) {
            return true;
        }
        return false;
    }

    public ExtVersion(String str, Long l) {
        this(str, l, ByteString.EMPTY);
    }

    public ExtVersion(String str, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.key = str;
        this.version = l;
    }
}
