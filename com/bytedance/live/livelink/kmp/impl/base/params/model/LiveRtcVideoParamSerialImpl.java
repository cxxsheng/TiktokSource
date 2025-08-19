package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.InterfaceC21255417zx;
import com.bytedance.live.livelink.kmp.impl.base.params.model.LiveRtcVideoParam;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LiveRtcVideoParamSerialImpl extends SerializableObjectBase<LiveRtcVideoParam> implements LiveRtcVideoParam, C07WH {
    public final RtcMixParam rtcMixParam;
    public CachedModelProperty<RtcMixParam> rtcMixParamDelegate;
    public final RtcPerformanceProfiles rtcPerformanceProfiles;
    public CachedModelProperty<RtcPerformanceProfiles> rtcPerformanceProfilesDelegate;
    public final InterfaceC21255417zx rtcVideoParam1v1Client;
    public CachedModelProperty<InterfaceC21255417zx> rtcVideoParam1v1ClientDelegate;
    public final InterfaceC21255417zx rtcVideoParam1v1Server;
    public CachedModelProperty<InterfaceC21255417zx> rtcVideoParam1v1ServerDelegate;
    public final int rtcVideoParamMode;
    public final InterfaceC21255417zx rtcVideoParamServerDefine;
    public CachedModelProperty<InterfaceC21255417zx> rtcVideoParamServerDefineDelegate;

    public RtcMixParam getRtcMixParam() {
        return this.rtcMixParamDelegate.getValue();
    }

    public RtcPerformanceProfiles getRtcPerformanceProfiles() {
        return this.rtcPerformanceProfilesDelegate.getValue();
    }

    public InterfaceC21255417zx getRtcVideoParam1v1Client() {
        return this.rtcVideoParam1v1ClientDelegate.getValue();
    }

    public InterfaceC21255417zx getRtcVideoParam1v1Server() {
        return this.rtcVideoParam1v1ServerDelegate.getValue();
    }

    public InterfaceC21255417zx getRtcVideoParamServerDefine() {
        return this.rtcVideoParamServerDefineDelegate.getValue();
    }

    public int getRtcVideoParamMode() {
        FlexDataNode dataNode = getDataNode();
        LiveRtcVideoParam.LLLLZ.getClass();
        return ((Integer) dataNode.get(LiveRtcVideoParam.Companion.LIZIZ, 0)).intValue();
    }

    public LiveRtcVideoParamSerialImpl() {
        LiveRtcVideoParam.LLLLZ.getClass();
        this.rtcVideoParamServerDefineDelegate = new CachedModelProperty<>(getDataNode(), LiveRtcVideoParam.Companion.LIZJ, null);
        this.rtcVideoParam1v1ClientDelegate = new CachedModelProperty<>(getDataNode(), LiveRtcVideoParam.Companion.LIZLLL, null);
        this.rtcVideoParam1v1ServerDelegate = new CachedModelProperty<>(getDataNode(), LiveRtcVideoParam.Companion.LJ, null);
        this.rtcMixParamDelegate = new CachedModelProperty<>(getDataNode(), LiveRtcVideoParam.Companion.LJFF, null);
        this.rtcPerformanceProfilesDelegate = new CachedModelProperty<>(getDataNode(), LiveRtcVideoParam.Companion.LJI, null);
    }
}
