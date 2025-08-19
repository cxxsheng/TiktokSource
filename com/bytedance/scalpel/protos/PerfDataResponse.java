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
public final class PerfDataResponse extends Message<PerfDataResponse, Builder> {
    public static final ProtoAdapter<PerfDataResponse> ADAPTER = new ProtoAdapter_PerfDataResponse();
    public static final long serialVersionUID = 0;

    @SerializedName("err_msg")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 2)
    public String errMsg;

    @SerializedName("res_code")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer resCode;

    public static final class ProtoAdapter_PerfDataResponse extends ProtoAdapter<PerfDataResponse> {
        public ProtoAdapter_PerfDataResponse() {
            super(FieldEncoding.LENGTH_DELIMITED, PerfDataResponse.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public PerfDataResponse decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(PerfDataResponse perfDataResponse) {
            return ProtoAdapter.UINT32.encodedSizeWithTag(1, perfDataResponse.resCode) + ProtoAdapter.STRING.encodedSizeWithTag(2, perfDataResponse.errMsg) + perfDataResponse.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, PerfDataResponse perfDataResponse) {
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 1, perfDataResponse.resCode);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, perfDataResponse.errMsg);
            protoWriter.writeBytes(perfDataResponse.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.res_code = this.resCode;
        builder.err_msg = this.errMsg;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<PerfDataResponse, Builder> {
        public String err_msg;
        public Integer res_code;

        @Override // com.squareup.wire.Message.Builder
        public PerfDataResponse build() {
            Integer num = this.res_code;
            if (num != null) {
                return new PerfDataResponse(this.res_code, this.err_msg, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "res_code");
        }
    }

    public PerfDataResponse(Integer num, String str, ByteString byteString) {
        super(ADAPTER, byteString);
        this.resCode = num;
        this.errMsg = str;
    }
}
