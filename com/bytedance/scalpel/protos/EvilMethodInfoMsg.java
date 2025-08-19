package com.bytedance.scalpel.protos;

import com.google.gson.annotations.SerializedName;
import com.squareup.wire.FieldEncoding;
import com.squareup.wire.Message;
import com.squareup.wire.ProtoAdapter;
import com.squareup.wire.ProtoReader;
import com.squareup.wire.ProtoWriter;
import com.squareup.wire.WireField;
import com.squareup.wire.internal.Internal;
import java.util.List;
import okio.ByteString;

/* loaded from: classes21.dex */
public final class EvilMethodInfoMsg extends Message<EvilMethodInfoMsg, Builder> {
    public static final ProtoAdapter<EvilMethodInfoMsg> ADAPTER = new ProtoAdapter_EvilMethodInfoMsg();
    public static final long serialVersionUID = 0;

    @SerializedName("methods")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT64", label = WireField.Label.REPEATED, tag = 1)
    public List<Long> methods;

    @SerializedName("time_base")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 2)
    public Long timeBase;

    public static final class ProtoAdapter_EvilMethodInfoMsg extends ProtoAdapter<EvilMethodInfoMsg> {
        public ProtoAdapter_EvilMethodInfoMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, EvilMethodInfoMsg.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public EvilMethodInfoMsg decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(EvilMethodInfoMsg evilMethodInfoMsg) {
            return ProtoAdapter.UINT64.asRepeated().encodedSizeWithTag(1, evilMethodInfoMsg.methods) + ProtoAdapter.INT64.encodedSizeWithTag(2, evilMethodInfoMsg.timeBase) + evilMethodInfoMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, EvilMethodInfoMsg evilMethodInfoMsg) {
            ProtoAdapter.UINT64.asRepeated().encodeWithTag(protoWriter, 1, evilMethodInfoMsg.methods);
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 2, evilMethodInfoMsg.timeBase);
            protoWriter.writeBytes(evilMethodInfoMsg.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.methods = Internal.copyOf("methods", this.methods);
        builder.time_base = this.timeBase;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<EvilMethodInfoMsg, Builder> {
        public List<Long> methods = Internal.newMutableList();
        public Long time_base;

        @Override // com.squareup.wire.Message.Builder
        public EvilMethodInfoMsg build() {
            Long l = this.time_base;
            if (l != null) {
                return new EvilMethodInfoMsg(this.methods, this.time_base, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "time_base");
        }
    }

    public EvilMethodInfoMsg(List<Long> list, Long l, ByteString byteString) {
        super(ADAPTER, byteString);
        this.methods = Internal.immutableCopyOf("methods", list);
        this.timeBase = l;
    }
}
