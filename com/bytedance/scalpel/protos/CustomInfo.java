package com.bytedance.scalpel.protos;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import com.xiaomi.mipush.sdk.MiPushMessage;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class CustomInfo extends Message<CustomInfo, Builder> {
    public static final ProtoAdapter<CustomInfo> ADAPTER = new ProtoAdapter_CustomInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("body")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String body;

    @SerializedName(MiPushMessage.KEY_TITLE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String title;

    public static final class ProtoAdapter_CustomInfo extends ProtoAdapter<CustomInfo> {
        public ProtoAdapter_CustomInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, CustomInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CustomInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CustomInfo customInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            return protoAdapter.encodedSizeWithTag(1, customInfo.title) + protoAdapter.encodedSizeWithTag(2, customInfo.body) + customInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CustomInfo customInfo) {
            ProtoAdapter<String> protoAdapter = ProtoAdapter.STRING;
            protoAdapter.encodeWithTag(protoWriter, 1, customInfo.title);
            protoAdapter.encodeWithTag(protoWriter, 2, customInfo.body);
            protoWriter.writeBytes(customInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.title = this.title;
        builder.body = this.body;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<CustomInfo, Builder> {
        public String body;
        public String title;

        @Override // com.squareup.wire.Message.Builder
        public CustomInfo build() {
            String str = this.title;
            if (str != null && this.body != null) {
                return new CustomInfo(this.title, this.body, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, MiPushMessage.KEY_TITLE, this.body, "body");
        }
    }

    public CustomInfo(String str, String str2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.title = str;
        this.body = str2;
    }
}
