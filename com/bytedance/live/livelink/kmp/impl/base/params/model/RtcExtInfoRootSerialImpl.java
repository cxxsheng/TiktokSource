package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.InterfaceC21255317zw;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcExtInfoRoot;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RtcExtInfoRootSerialImpl extends SerializableObjectBase<RtcExtInfoRoot> implements RtcExtInfoRoot, C07WH {
    public final InterfaceC21255317zw liveRtcEngineConfig;
    public CachedModelProperty<InterfaceC21255317zw> liveRtcEngineConfigDelegate;
    public final LiveRtcVideoParam liveRtcVideoParam;
    public CachedModelProperty<LiveRtcVideoParam> liveRtcVideoParamDelegate;
    public final String rtcBusinessId;

    public InterfaceC21255317zw getLiveRtcEngineConfig() {
        return this.liveRtcEngineConfigDelegate.getValue();
    }

    public LiveRtcVideoParam getLiveRtcVideoParam() {
        return this.liveRtcVideoParamDelegate.getValue();
    }

    public String getRtcBusinessId() {
        FlexDataNode dataNode = getDataNode();
        RtcExtInfoRoot.LLLLZLL.getClass();
        return (String) dataNode.get(RtcExtInfoRoot.Companion.LIZIZ, "");
    }

    public RtcExtInfoRootSerialImpl() {
        RtcExtInfoRoot.LLLLZLL.getClass();
        this.liveRtcEngineConfigDelegate = new CachedModelProperty<>(getDataNode(), RtcExtInfoRoot.Companion.LIZJ, null);
        this.liveRtcVideoParamDelegate = new CachedModelProperty<>(getDataNode(), RtcExtInfoRoot.Companion.LIZLLL, null);
    }
}
