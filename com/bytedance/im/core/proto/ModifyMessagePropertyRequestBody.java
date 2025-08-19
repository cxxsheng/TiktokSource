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
public final class ModifyMessagePropertyRequestBody extends Message<ModifyMessagePropertyRequestBody, Builder> {
    public static final ProtoAdapter<ModifyMessagePropertyRequestBody> ADAPTER = new ProtoAdapter_ModifyMessagePropertyRequestBody();
    public static final long serialVersionUID = 0;

    @WireField(adapter = "com.bytedance.im.core.proto.ModifyPropertyBody#ADAPTER", tag = 1)
    public final ModifyPropertyBody property_list;

    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public final String ticket;

    public static final class ProtoAdapter_ModifyMessagePropertyRequestBody extends ProtoAdapter<ModifyMessagePropertyRequestBody> {
        public ProtoAdapter_ModifyMessagePropertyRequestBody() {
            super(FieldEncoding.LENGTH_DELIMITED, ModifyMessagePropertyRequestBody.class);
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ModifyMessagePropertyRequestBody modifyMessagePropertyRequestBody) {
            return ModifyPropertyBody.ADAPTER.encodedSizeWithTag(1, modifyMessagePropertyRequestBody.property_list) + ProtoAdapter.STRING.encodedSizeWithTag(2, modifyMessagePropertyRequestBody.ticket) + modifyMessagePropertyRequestBody.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public ModifyMessagePropertyRequestBody redact(ModifyMessagePropertyRequestBody modifyMessagePropertyRequestBody) {
            Builder builderNewBuilder = modifyMessagePropertyRequestBody.newBuilder();
            ModifyPropertyBody modifyPropertyBody = builderNewBuilder.property_list;
            if (modifyPropertyBody != null) {
                builderNewBuilder.property_list = ModifyPropertyBody.ADAPTER.redact(modifyPropertyBody);
            }
            builderNewBuilder.clearUnknownFields();
            return builderNewBuilder.build();
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ModifyMessagePropertyRequestBody decode(ProtoReader protoReader) {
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
                            builder.ticket(ProtoAdapter.STRING.decode(protoReader));
                        }
                    } else {
                        builder.property_list(ModifyPropertyBody.ADAPTER.decode(protoReader));
                    }
                } else {
                    protoReader.endMessage(jBeginMessage);
                    return builder.build();
                }
            }
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ModifyMessagePropertyRequestBody modifyMessagePropertyRequestBody) {
            ModifyPropertyBody.ADAPTER.encodeWithTag(protoWriter, 1, modifyMessagePropertyRequestBody.property_list);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, modifyMessagePropertyRequestBody.ticket);
            protoWriter.writeBytes(modifyMessagePropertyRequestBody.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<ModifyMessagePropertyRequestBody, Builder> {
        public ModifyPropertyBody property_list;
        public String ticket;

        @Override // com.squareup.wire.Message.Builder
        public ModifyMessagePropertyRequestBody build() {
            return new ModifyMessagePropertyRequestBody(this.property_list, this.ticket, buildUnknownFields());
        }

        public Builder property_list(ModifyPropertyBody modifyPropertyBody) {
            this.property_list = modifyPropertyBody;
            return this;
        }

        public Builder ticket(String str) {
            this.ticket = str;
            return this;
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.property_list = this.property_list;
        builder.ticket = this.ticket;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public int hashCode() {
        int iHashCode;
        int i = this.hashCode;
        if (i == 0) {
            int iHashCode2 = unknownFields().hashCode() * 37;
            ModifyPropertyBody modifyPropertyBody = this.property_list;
            int iHashCode3 = 0;
            if (modifyPropertyBody != null) {
                iHashCode = modifyPropertyBody.hashCode();
            } else {
                iHashCode = 0;
            }
            int i2 = (iHashCode2 + iHashCode) * 37;
            String str = this.ticket;
            if (str != null) {
                iHashCode3 = str.hashCode();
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
        if (this.property_list != null) {
            sb.append(", property_list=");
            sb.append(this.property_list);
        }
        if (this.ticket != null) {
            sb.append(", ticket=");
            sb.append(this.ticket);
        }
        sb.replace(0, 2, "ModifyMessagePropertyRequestBody{");
        sb.append('}');
        return sb.toString();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ModifyMessagePropertyRequestBody)) {
            return false;
        }
        ModifyMessagePropertyRequestBody modifyMessagePropertyRequestBody = (ModifyMessagePropertyRequestBody) obj;
        if (unknownFields().equals(modifyMessagePropertyRequestBody.unknownFields()) && Internal.equals(this.property_list, modifyMessagePropertyRequestBody.property_list) && Internal.equals(this.ticket, modifyMessagePropertyRequestBody.ticket)) {
            return true;
        }
        return false;
    }

    public ModifyMessagePropertyRequestBody(ModifyPropertyBody modifyPropertyBody, String str) {
        this(modifyPropertyBody, str, ByteString.EMPTY);
    }

    public ModifyMessagePropertyRequestBody(ModifyPropertyBody modifyPropertyBody, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.property_list = modifyPropertyBody;
        this.ticket = str;
    }
}
