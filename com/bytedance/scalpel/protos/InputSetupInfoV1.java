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
public final class InputSetupInfoV1 extends Message<InputSetupInfoV1, Builder> {
    public static final ProtoAdapter<InputSetupInfoV1> ADAPTER = new ProtoAdapter_InputSetupInfoV1();
    public static final long serialVersionUID = 0;

    @SerializedName("custom_list")
    @WireField(adapter = "com.bytedance.scalpel.protos.CustomInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 6)
    public List<CustomInfo> customList;

    @SerializedName("evil_methods")
    @WireField(adapter = "com.bytedance.scalpel.protos.EvilMethodInfoMsg#ADAPTER", label = WireField.Label.REQUIRED, tag = 1)
    public EvilMethodInfoMsg evilMethods;

    @SerializedName("input_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#UINT32", tag = 3)
    public Integer inputType;

    @SerializedName("method_mapping")
    @WireField(adapter = "com.bytedance.scalpel.protos.MethodMapping#ADAPTER", label = WireField.Label.REPEATED, tag = 4)
    public List<MethodMapping> methodMapping;

    @SerializedName("method_stack_list")
    @WireField(adapter = "com.bytedance.scalpel.protos.MethodStack#ADAPTER", label = WireField.Label.REPEATED, tag = 5)
    public List<MethodStack> methodStackList;

    @SerializedName("performance_info")
    @WireField(adapter = "com.bytedance.scalpel.protos.PerformanceInfo#ADAPTER", tag = 7)
    public PerformanceInfo performanceInfo;

    @SerializedName(Scene.SCENE_SERVICE)
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 2)
    public String scene;

    @SerializedName("time_info")
    @WireField(adapter = "com.bytedance.scalpel.protos.TimeInfo#ADAPTER", tag = 8)
    public TimeInfo timeInfo;

    @SerializedName("time_stamp_range")
    @WireField(adapter = "com.bytedance.scalpel.protos.TimeStampRange#ADAPTER", tag = 100)
    public TimeStampRange timeStampRange;

    public static final class ProtoAdapter_InputSetupInfoV1 extends ProtoAdapter<InputSetupInfoV1> {
        public ProtoAdapter_InputSetupInfoV1() {
            super(FieldEncoding.LENGTH_DELIMITED, InputSetupInfoV1.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public InputSetupInfoV1 decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(InputSetupInfoV1 inputSetupInfoV1) {
            return EvilMethodInfoMsg.ADAPTER.encodedSizeWithTag(1, inputSetupInfoV1.evilMethods) + ProtoAdapter.STRING.encodedSizeWithTag(2, inputSetupInfoV1.scene) + ProtoAdapter.UINT32.encodedSizeWithTag(3, inputSetupInfoV1.inputType) + MethodMapping.ADAPTER.asRepeated().encodedSizeWithTag(4, inputSetupInfoV1.methodMapping) + MethodStack.ADAPTER.asRepeated().encodedSizeWithTag(5, inputSetupInfoV1.methodStackList) + CustomInfo.ADAPTER.asRepeated().encodedSizeWithTag(6, inputSetupInfoV1.customList) + PerformanceInfo.ADAPTER.encodedSizeWithTag(7, inputSetupInfoV1.performanceInfo) + TimeInfo.ADAPTER.encodedSizeWithTag(8, inputSetupInfoV1.timeInfo) + TimeStampRange.ADAPTER.encodedSizeWithTag(100, inputSetupInfoV1.timeStampRange) + inputSetupInfoV1.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, InputSetupInfoV1 inputSetupInfoV1) {
            EvilMethodInfoMsg.ADAPTER.encodeWithTag(protoWriter, 1, inputSetupInfoV1.evilMethods);
            ProtoAdapter.STRING.encodeWithTag(protoWriter, 2, inputSetupInfoV1.scene);
            ProtoAdapter.UINT32.encodeWithTag(protoWriter, 3, inputSetupInfoV1.inputType);
            MethodMapping.ADAPTER.asRepeated().encodeWithTag(protoWriter, 4, inputSetupInfoV1.methodMapping);
            MethodStack.ADAPTER.asRepeated().encodeWithTag(protoWriter, 5, inputSetupInfoV1.methodStackList);
            CustomInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 6, inputSetupInfoV1.customList);
            PerformanceInfo.ADAPTER.encodeWithTag(protoWriter, 7, inputSetupInfoV1.performanceInfo);
            TimeInfo.ADAPTER.encodeWithTag(protoWriter, 8, inputSetupInfoV1.timeInfo);
            TimeStampRange.ADAPTER.encodeWithTag(protoWriter, 100, inputSetupInfoV1.timeStampRange);
            protoWriter.writeBytes(inputSetupInfoV1.unknownFields());
        }
    }

    public static final class Builder extends Message.Builder<InputSetupInfoV1, Builder> {
        public EvilMethodInfoMsg evil_methods;
        public Integer input_type;
        public PerformanceInfo performance_info;
        public String scene;
        public TimeInfo time_info;
        public TimeStampRange time_stamp_range;
        public List<MethodMapping> method_mapping = Internal.newMutableList();
        public List<MethodStack> method_stack_list = Internal.newMutableList();
        public List<CustomInfo> custom_list = Internal.newMutableList();

        @Override // com.squareup.wire.Message.Builder
        public InputSetupInfoV1 build() {
            EvilMethodInfoMsg evilMethodInfoMsg = this.evil_methods;
            if (evilMethodInfoMsg != null && this.scene != null) {
                return new InputSetupInfoV1(this.evil_methods, this.scene, this.input_type, this.method_mapping, this.method_stack_list, this.custom_list, this.performance_info, this.time_info, this.time_stamp_range, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(evilMethodInfoMsg, "evil_methods", this.scene, Scene.SCENE_SERVICE);
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.evil_methods = this.evilMethods;
        builder.scene = this.scene;
        builder.input_type = this.inputType;
        builder.method_mapping = Internal.copyOf("methodMapping", this.methodMapping);
        builder.method_stack_list = Internal.copyOf("methodStackList", this.methodStackList);
        builder.custom_list = Internal.copyOf("customList", this.customList);
        builder.performance_info = this.performanceInfo;
        builder.time_info = this.timeInfo;
        builder.time_stamp_range = this.timeStampRange;
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public InputSetupInfoV1(EvilMethodInfoMsg evilMethodInfoMsg, String str, Integer num, List<MethodMapping> list, List<MethodStack> list2, List<CustomInfo> list3, PerformanceInfo performanceInfo, TimeInfo timeInfo, TimeStampRange timeStampRange, ByteString byteString) {
        super(ADAPTER, byteString);
        this.evilMethods = evilMethodInfoMsg;
        this.scene = str;
        this.inputType = num;
        this.methodMapping = Internal.immutableCopyOf("methodMapping", list);
        this.methodStackList = Internal.immutableCopyOf("methodStackList", list2);
        this.customList = Internal.immutableCopyOf("customList", list3);
        this.performanceInfo = performanceInfo;
        this.timeInfo = timeInfo;
        this.timeStampRange = timeStampRange;
    }
}
