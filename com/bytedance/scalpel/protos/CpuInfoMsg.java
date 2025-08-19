package com.bytedance.scalpel.protos;

import com.bytedance.scene.Scene;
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
public final class CpuInfoMsg extends Message<CpuInfoMsg, Builder> {
    public static final ProtoAdapter<CpuInfoMsg> ADAPTER = new ProtoAdapter_CpuInfoMsg();
    public static final long serialVersionUID = 0;

    @SerializedName("freq_infos")
    @WireField(adapter = "com.bytedance.scalpel.protos.ClusterFreqInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public List<ClusterFreqInfo> freqInfos;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
    public String scene;

    @SerializedName("speed")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 2)
    public Integer speed;

    @SerializedName("system_usage")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 6)
    public Integer systemUsage;

    @SerializedName("thread_infos")
    @WireField(adapter = "com.bytedance.scalpel.protos.CpuInfoMsg$ThreadCpuInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 3)
    public List<ThreadCpuInfo> threadInfos;

    @SerializedName("time_stamp_range")
    @WireField(adapter = "com.bytedance.scalpel.protos.TimeStampRange#ADAPTER", tag = 100)
    public TimeStampRange timeStampRange;

    @SerializedName("usage")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", label = WireField.Label.REQUIRED, tag = 1)
    public Integer usage;

    public static final class ThreadCpuInfo extends Message<ThreadCpuInfo, Builder> {
        public static final ProtoAdapter<ThreadCpuInfo> ADAPTER = new ProtoAdapter_ThreadCpuInfo();
        public static final long serialVersionUID = 0;

        @SerializedName("speed")
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 2)
        public Integer speed;

        @SerializedName("thread_id")
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 3)
        public Integer threadId;

        @SerializedName("thread_name")
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", tag = 4)
        public String threadName;

        @SerializedName("usage")
        @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 1)
        public Integer usage;

        public static final class ProtoAdapter_ThreadCpuInfo extends ProtoAdapter<ThreadCpuInfo> {
            public ProtoAdapter_ThreadCpuInfo() {
                super(FieldEncoding.LENGTH_DELIMITED, ThreadCpuInfo.class);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // com.squareup.wire.ProtoAdapter
            public ThreadCpuInfo decode(ProtoReader protoReader) {
                return new Builder().build();
            }

            @Override // com.squareup.wire.ProtoAdapter
            public int encodedSize(ThreadCpuInfo threadCpuInfo) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
                return protoAdapter.encodedSizeWithTag(1, threadCpuInfo.usage) + protoAdapter.encodedSizeWithTag(2, threadCpuInfo.speed) + protoAdapter.encodedSizeWithTag(3, threadCpuInfo.threadId) + ProtoAdapter.STRING.encodedSizeWithTag(4, threadCpuInfo.threadName) + threadCpuInfo.unknownFields().size();
            }

            @Override // com.squareup.wire.ProtoAdapter
            public void encode(ProtoWriter protoWriter, ThreadCpuInfo threadCpuInfo) {
                ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
                protoAdapter.encodeWithTag(protoWriter, 1, threadCpuInfo.usage);
                protoAdapter.encodeWithTag(protoWriter, 2, threadCpuInfo.speed);
                protoAdapter.encodeWithTag(protoWriter, 3, threadCpuInfo.threadId);
                ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, threadCpuInfo.threadName);
                protoWriter.writeBytes(threadCpuInfo.unknownFields());
            }
        }

        public static final class Builder extends Message.Builder<ThreadCpuInfo, Builder> {
            public Integer speed;
            public Integer thread_id;
            public String thread_name;
            public Integer usage;

            @Override // com.squareup.wire.Message.Builder
            public ThreadCpuInfo build() {
                return new ThreadCpuInfo(this.usage, this.speed, this.thread_id, this.thread_name, buildUnknownFields());
            }
        }

        @Override // com.squareup.wire.Message
        public Builder newBuilder() {
            Builder builder = new Builder();
            builder.usage = this.usage;
            builder.speed = this.speed;
            builder.thread_id = this.threadId;
            builder.thread_name = this.threadName;
            builder.addUnknownFields(unknownFields());
            return builder;
        }

        public ThreadCpuInfo(Integer num, Integer num2, Integer num3, String str, ByteString byteString) {
            super(ADAPTER, byteString);
            this.usage = num;
            this.speed = num2;
            this.threadId = num3;
            this.threadName = str;
        }
    }

    public static final class ProtoAdapter_CpuInfoMsg extends ProtoAdapter<CpuInfoMsg> {
        public ProtoAdapter_CpuInfoMsg() {
            super(FieldEncoding.LENGTH_DELIMITED, CpuInfoMsg.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public CpuInfoMsg decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(CpuInfoMsg cpuInfoMsg) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            return protoAdapter.encodedSizeWithTag(1, cpuInfoMsg.usage) + protoAdapter.encodedSizeWithTag(2, cpuInfoMsg.speed) + ThreadCpuInfo.ADAPTER.asRepeated().encodedSizeWithTag(3, cpuInfoMsg.threadInfos) + ProtoAdapter.STRING.encodedSizeWithTag(4, cpuInfoMsg.scene) + ClusterFreqInfo.ADAPTER.asRepeated().encodedSizeWithTag(5, cpuInfoMsg.freqInfos) + protoAdapter.encodedSizeWithTag(6, cpuInfoMsg.systemUsage) + TimeStampRange.ADAPTER.encodedSizeWithTag(100, cpuInfoMsg.timeStampRange) + cpuInfoMsg.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, CpuInfoMsg cpuInfoMsg) {
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.UINT32;
            protoAdapter.encodeWithTag(protoWriter, 1, cpuInfoMsg.usage);
            protoAdapter.encodeWithTag(protoWriter, 2, cpuInfoMsg.speed);
            ThreadCpuInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 3, cpuInfoMsg.threadInfos);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 4, cpuInfoMsg.scene);
            ClusterFreqInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, cpuInfoMsg.freqInfos);
            protoAdapter.encodeWithTag(protoWriter, 6, cpuInfoMsg.systemUsage);
            TimeStampRange.ADAPTER.encodeWithTag(protoWriter, 100, cpuInfoMsg.timeStampRange);
            protoWriter.writeBytes(cpuInfoMsg.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<CpuInfoMsg, Builder> {
        public String scene;
        public Integer speed;
        public Integer system_usage;
        public TimeStampRange time_stamp_range;
        public Integer usage;
        public List<ThreadCpuInfo> thread_infos = Internal.newMutableList();
        public List<ClusterFreqInfo> freq_infos = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public CpuInfoMsg build() {
            Integer num = this.usage;
            if (num != null && this.speed != null) {
                return new CpuInfoMsg(this.usage, this.speed, this.thread_infos, this.scene, this.freq_infos, this.system_usage, this.time_stamp_range, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(num, "usage", this.speed, "speed");
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.usage = this.usage;
        builder.speed = this.speed;
        builder.thread_infos = Internal.copyOf("threadInfos", this.threadInfos);
        builder.scene = this.scene;
        builder.freq_infos = Internal.copyOf("freqInfos", this.freqInfos);
        builder.system_usage = this.systemUsage;
        builder.time_stamp_range = this.timeStampRange;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public CpuInfoMsg(Integer num, Integer num2, List<ThreadCpuInfo> list, String str, List<ClusterFreqInfo> list2, Integer num3, TimeStampRange timeStampRange, ByteString byteString) {
        super(ADAPTER, byteString);
        this.usage = num;
        this.speed = num2;
        this.threadInfos = Internal.immutableCopyOf("threadInfos", list);
        this.scene = str;
        this.freqInfos = Internal.immutableCopyOf("freqInfos", list2);
        this.systemUsage = num3;
        this.timeStampRange = timeStampRange;
    }
}
