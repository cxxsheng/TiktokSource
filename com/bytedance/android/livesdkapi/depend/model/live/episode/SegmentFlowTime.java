package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class SegmentFlowTime extends FlexModelBase<ISegmentFlowTime> implements ISegmentFlowTime {

    @SerializedName("end_offset")
    public long endOffset;

    @SerializedName("start_offset")
    public long startOffset;

    @SerializedName("start_offset_flow_time")
    public long startOffsetFlowTime;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ISegmentFlowTime
    public long getEndOffset() {
        return this.endOffset;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ISegmentFlowTime
    public long getStartOffset() {
        return this.startOffset;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ISegmentFlowTime
    public long getStartOffsetFlowTime() {
        return this.startOffsetFlowTime;
    }

    public SegmentFlowTime() {
        super(ISegmentFlowTime.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ISegmentFlowTime
    public void setEndOffset(long j) {
        this.endOffset = j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ISegmentFlowTime
    public void setStartOffset(long j) {
        this.startOffset = j;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.ISegmentFlowTime
    public void setStartOffsetFlowTime(long j) {
        this.startOffsetFlowTime = j;
    }
}
