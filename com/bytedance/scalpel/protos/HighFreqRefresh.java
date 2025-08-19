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
public final class HighFreqRefresh extends Message<HighFreqRefresh, Builder> {
    public static final ProtoAdapter<HighFreqRefresh> ADAPTER = new ProtoAdapter_HighFreqRefresh();
    public static final long serialVersionUID = 0;

    @SerializedName("background")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 11)
    public Boolean background;

    @SerializedName("container_res_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 7)
    public Integer containerResId;

    @SerializedName("container_view")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 6)
    public String containerView;

    @SerializedName("context")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 12)
    public String context;

    @SerializedName("custom_list")
    @WireField(adapter = "com.bytedance.scalpel.protos.CustomInfo#ADAPTER", label = WireField.Label.REPEATED, tag = 14)
    public List<CustomInfo> customList;

    @SerializedName("invoke_count")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 8)
    public Integer invokeCount;

    @SerializedName("is_in_layout")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 10)
    public Boolean isInLayout;

    @SerializedName("is_shown")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#BOOL", label = WireField.Label.REQUIRED, tag = 9)
    public Boolean isShown;

    @SerializedName("page")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 13)
    public String page;

    @SerializedName("refresh_type")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 2)
    public Integer refreshType;

    @SerializedName("report_time")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT64", label = WireField.Label.REQUIRED, tag = 1)
    public Long reportTime;

    @SerializedName("stack_trace")
    @WireField(adapter = "com.bytedance.scalpel.protos.MethodStack#ADAPTER", label = WireField.Label.REQUIRED, tag = 3)
    public MethodStack stackTrace;

    @SerializedName("target_res_id")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#INT32", label = WireField.Label.REQUIRED, tag = 5)
    public Integer targetResId;

    @SerializedName("target_view")
    @WireField(adapter = "com.squareup.wire.ProtoAdapter#STRING", label = WireField.Label.REQUIRED, tag = 4)
    public String targetView;

    public static final class ProtoAdapter_HighFreqRefresh extends ProtoAdapter<HighFreqRefresh> {
        public ProtoAdapter_HighFreqRefresh() {
            super(FieldEncoding.LENGTH_DELIMITED, HighFreqRefresh.class);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // com.squareup.wire.ProtoAdapter
        public HighFreqRefresh decode(ProtoReader protoReader) {
            return new Builder().build();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public int encodedSize(HighFreqRefresh highFreqRefresh) {
            int iEncodedSizeWithTag = ProtoAdapter.INT64.encodedSizeWithTag(1, highFreqRefresh.reportTime);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            int iEncodedSizeWithTag2 = iEncodedSizeWithTag + protoAdapter.encodedSizeWithTag(2, highFreqRefresh.refreshType) + MethodStack.ADAPTER.encodedSizeWithTag(3, highFreqRefresh.stackTrace);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            int iEncodedSizeWithTag3 = iEncodedSizeWithTag2 + protoAdapter2.encodedSizeWithTag(4, highFreqRefresh.targetView) + protoAdapter.encodedSizeWithTag(5, highFreqRefresh.targetResId) + protoAdapter2.encodedSizeWithTag(6, highFreqRefresh.containerView) + protoAdapter.encodedSizeWithTag(7, highFreqRefresh.containerResId) + protoAdapter.encodedSizeWithTag(8, highFreqRefresh.invokeCount);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            return iEncodedSizeWithTag3 + protoAdapter3.encodedSizeWithTag(9, highFreqRefresh.isShown) + protoAdapter3.encodedSizeWithTag(10, highFreqRefresh.isInLayout) + protoAdapter3.encodedSizeWithTag(11, highFreqRefresh.background) + protoAdapter2.encodedSizeWithTag(12, highFreqRefresh.context) + protoAdapter2.encodedSizeWithTag(13, highFreqRefresh.page) + CustomInfo.ADAPTER.asRepeated().encodedSizeWithTag(14, highFreqRefresh.customList) + highFreqRefresh.unknownFields().size();
        }

        @Override // com.squareup.wire.ProtoAdapter
        public void encode(ProtoWriter protoWriter, HighFreqRefresh highFreqRefresh) {
            ProtoAdapter.INT64.encodeWithTag(protoWriter, 1, highFreqRefresh.reportTime);
            ProtoAdapter<Integer> protoAdapter = ProtoAdapter.INT32;
            protoAdapter.encodeWithTag(protoWriter, 2, highFreqRefresh.refreshType);
            MethodStack.ADAPTER.encodeWithTag(protoWriter, 3, highFreqRefresh.stackTrace);
            ProtoAdapter<String> protoAdapter2 = ProtoAdapter.STRING;
            protoAdapter2.encodeWithTag(protoWriter, 4, highFreqRefresh.targetView);
            protoAdapter.encodeWithTag(protoWriter, 5, highFreqRefresh.targetResId);
            protoAdapter2.encodeWithTag(protoWriter, 6, highFreqRefresh.containerView);
            protoAdapter.encodeWithTag(protoWriter, 7, highFreqRefresh.containerResId);
            protoAdapter.encodeWithTag(protoWriter, 8, highFreqRefresh.invokeCount);
            ProtoAdapter<Boolean> protoAdapter3 = ProtoAdapter.BOOL;
            protoAdapter3.encodeWithTag(protoWriter, 9, highFreqRefresh.isShown);
            protoAdapter3.encodeWithTag(protoWriter, 10, highFreqRefresh.isInLayout);
            protoAdapter3.encodeWithTag(protoWriter, 11, highFreqRefresh.background);
            protoAdapter2.encodeWithTag(protoWriter, 12, highFreqRefresh.context);
            protoAdapter2.encodeWithTag(protoWriter, 13, highFreqRefresh.page);
            CustomInfo.ADAPTER.asRepeated().encodeWithTag(protoWriter, 14, highFreqRefresh.customList);
            protoWriter.writeBytes(highFreqRefresh.unknownFields());
        }
    }

    @Override // com.squareup.wire.Message
    public Builder newBuilder() {
        Builder builder = new Builder();
        builder.report_time = this.reportTime;
        builder.refresh_type = this.refreshType;
        builder.stack_trace = this.stackTrace;
        builder.target_view = this.targetView;
        builder.target_res_id = this.targetResId;
        builder.container_view = this.containerView;
        builder.container_res_id = this.containerResId;
        builder.invoke_count = this.invokeCount;
        builder.is_shown = this.isShown;
        builder.is_in_layout = this.isInLayout;
        builder.background = this.background;
        builder.context = this.context;
        builder.page = this.page;
        builder.custom_list = Internal.copyOf("customList", this.customList);
        builder.addUnknownFields(unknownFields());
        return builder;
    }

    public static final class Builder extends Message.Builder<HighFreqRefresh, Builder> {
        public Boolean background;
        public Integer container_res_id;
        public String container_view;
        public String context;
        public List<CustomInfo> custom_list = Internal.newMutableList();
        public Integer invoke_count;
        public Boolean is_in_layout;
        public Boolean is_shown;
        public String page;
        public Integer refresh_type;
        public Long report_time;
        public MethodStack stack_trace;
        public Integer target_res_id;
        public String target_view;

        @Override // com.squareup.wire.Message.Builder
        public HighFreqRefresh build() {
            Long l = this.report_time;
            if (l != null && this.refresh_type != null && this.stack_trace != null && this.target_view != null && this.target_res_id != null && this.container_view != null && this.container_res_id != null && this.invoke_count != null && this.is_shown != null && this.is_in_layout != null && this.background != null && this.context != null && this.page != null) {
                return new HighFreqRefresh(this.report_time, this.refresh_type, this.stack_trace, this.target_view, this.target_res_id, this.container_view, this.container_res_id, this.invoke_count, this.is_shown, this.is_in_layout, this.background, this.context, this.page, this.custom_list, buildUnknownFields());
            }
            throw Internal.missingRequiredFields(l, "report_time", this.refresh_type, "refresh_type", this.stack_trace, "stack_trace", this.target_view, "target_view", this.target_res_id, "target_res_id", this.container_view, "container_view", this.container_res_id, "container_res_id", this.invoke_count, "invoke_count", this.is_shown, "is_shown", this.is_in_layout, "is_in_layout", this.background, "background", this.context, "context", this.page, "page");
        }
    }

    public HighFreqRefresh(Long l, Integer num, MethodStack methodStack, String str, Integer num2, String str2, Integer num3, Integer num4, Boolean bool, Boolean bool2, Boolean bool3, String str3, String str4, List<CustomInfo> list, ByteString byteString) {
        super(ADAPTER, byteString);
        this.reportTime = l;
        this.refreshType = num;
        this.stackTrace = methodStack;
        this.targetView = str;
        this.targetResId = num2;
        this.containerView = str2;
        this.containerResId = num3;
        this.invokeCount = num4;
        this.isShown = bool;
        this.isInLayout = bool2;
        this.background = bool3;
        this.context = str3;
        this.page = str4;
        this.customList = Internal.immutableCopyOf("customList", list);
    }
}
