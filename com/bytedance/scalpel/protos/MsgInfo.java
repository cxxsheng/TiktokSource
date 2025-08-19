package com.bytedance.scalpel.protos;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class MsgInfo extends Message<MsgInfo, Builder> {
    public static final ProtoAdapter<MsgInfo> ADAPTER = new ProtoAdapter_MsgInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String name;

    @SerializedName("time_info")
    @WireField(adapter = "com.bytedance.scalpel.protos.TimeInfo#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public TimeInfo timeInfo;

    @SerializedName("what")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public Integer what;

    public static final class ProtoAdapter_MsgInfo extends ProtoAdapter<MsgInfo> {
        public ProtoAdapter_MsgInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, MsgInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public MsgInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(MsgInfo msgInfo) {
            return ProtoAdapter.STRING.encodedSizeWithTag(1, msgInfo.name) + ProtoAdapter.INT32.encodedSizeWithTag(2, msgInfo.what) + TimeInfo.ADAPTER.encodedSizeWithTag(3, msgInfo.timeInfo) + msgInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, MsgInfo msgInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, msgInfo.name);
            ProtoAdapter.INT32.encodeWithTag(protoWriter, 2, msgInfo.what);
            TimeInfo.ADAPTER.encodeWithTag(protoWriter, 3, msgInfo.timeInfo);
            protoWriter.writeBytes(msgInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.what = this.what;
        builder.time_info = this.timeInfo;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<MsgInfo, Builder> {
        public String name;
        public TimeInfo time_info;
        public Integer what;

        @Override // com.squareup.wire.Message.Builder
        public MsgInfo build() {
            String str = this.name;
            if (str != null && this.what != null && this.time_info != null) {
                return new MsgInfo(this.name, this.what, this.time_info, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "name", this.what, "what", this.time_info, "time_info");
        }
    }

    public MsgInfo(String str, Integer num, TimeInfo timeInfo, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.what = num;
        this.timeInfo = timeInfo;
    }
}
