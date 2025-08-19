package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.InterfaceC21255417zx;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcPerformanceProfiles;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RtcPerformanceProfilesSerialImpl extends SerializableObjectBase<RtcPerformanceProfiles> implements RtcPerformanceProfiles, C07WH {
    public final InterfaceC21255417zx rtcPerformanceLow;
    public CachedModelProperty<InterfaceC21255417zx> rtcPerformanceLowDelegate;

    public InterfaceC21255417zx getRtcPerformanceLow() {
        return this.rtcPerformanceLowDelegate.getValue();
    }

    public RtcPerformanceProfilesSerialImpl() {
        RtcPerformanceProfiles.LLLLZLLLI.getClass();
        this.rtcPerformanceLowDelegate = new CachedModelProperty<>(getDataNode(), RtcPerformanceProfiles.Companion.LIZIZ, null);
    }
}
