package com.bytedance.android.livesdkapi.depend.model.live.episode;

import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class VSFreeViewRange extends FlexModelBase<IVSFreeViewRange> implements IVSFreeViewRange {

    @SerializedName("end_time")
    public long endTime;

    @SerializedName("start_time")
    public long startTime;

    public VSFreeViewRange() {
        super(IVSFreeViewRange.class);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSFreeViewRange
    public long getEndTime() {
        return this.endTime * 1000;
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.episode.IVSFreeViewRange
    public long getStartTime() {
        return this.startTime * 1000;
    }
}
