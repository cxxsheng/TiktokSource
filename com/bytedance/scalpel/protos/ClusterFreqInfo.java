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
public final class ClusterFreqInfo extends Message<ClusterFreqInfo, Builder> {
    public static final ProtoAdapter<ClusterFreqInfo> ADAPTER = new ProtoAdapter_ClusterFreqInfo();
    public static final long serialVersionUID = 0;

    @SerializedName("isLockFreq")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 2)
    public Boolean islockfreq;

    @SerializedName("length")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 3)
    public Integer length;

    @SerializedName("name")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 1)
    public String name;

    @SerializedName("scalingCurFreqLevel")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 4)
    public Integer scalingcurfreqlevel;

    public static final class ProtoAdapter_ClusterFreqInfo extends ProtoAdapter<ClusterFreqInfo> {
        public ProtoAdapter_ClusterFreqInfo() {
            super(FieldEncoding.LENGTH_DELIMITED, ClusterFreqInfo.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public ClusterFreqInfo decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(ClusterFreqInfo clusterFreqInfo) {
            int iEncodedSizeWithTag = ProtoAdapter.STRING.encodedSizeWithTag(1, clusterFreqInfo.name) + ProtoAdapter.BOOL.encodedSizeWithTag(2, clusterFreqInfo.islockfreq);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            return iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(3, clusterFreqInfo.length) + protoAdapter.encodedSizeWithTag(4, clusterFreqInfo.scalingcurfreqlevel) + clusterFreqInfo.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, ClusterFreqInfo clusterFreqInfo) {
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 1, clusterFreqInfo.name);
            ProtoAdapter.BOOL.encodeWithTag(protoWriter, 2, clusterFreqInfo.islockfreq);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            protoAdapter.encodeWithTag(protoWriter, 3, clusterFreqInfo.length);
            protoAdapter.encodeWithTag(protoWriter, 4, clusterFreqInfo.scalingcurfreqlevel);
            protoWriter.writeBytes(clusterFreqInfo.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.name = this.name;
        builder.isLockFreq = this.islockfreq;
        builder.length = this.length;
        builder.scalingCurFreqLevel = this.scalingcurfreqlevel;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<ClusterFreqInfo, Builder> {
        public Boolean isLockFreq;
        public Integer length;
        public String name;
        public Integer scalingCurFreqLevel;

        @Override // com.squareup.wire.Message.Builder
        public ClusterFreqInfo build() {
            String str = this.name;
            if (str != null && this.isLockFreq != null) {
                return new ClusterFreqInfo(this.name, this.isLockFreq, this.length, this.scalingCurFreqLevel, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(str, "name", this.isLockFreq, "isLockFreq");
        }
    }

    public ClusterFreqInfo(String str, Boolean bool, Integer num, Integer num2, ByteString byteString) {
        super(ADAPTER, byteString);
        this.name = str;
        this.islockfreq = bool;
        this.length = num;
        this.scalingcurfreqlevel = num2;
    }
}
