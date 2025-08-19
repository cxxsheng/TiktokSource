package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.InterfaceC21255417zx;
import com.bytedance.live.livelink.kmp.impl.base.params.model.RtcMixParam;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class RtcMixParamSerialImpl extends SerializableObjectBase<RtcMixParam> implements RtcMixParam, C07WH {
    public final InterfaceC21255417zx mixVideoParamServer;
    public CachedModelProperty<InterfaceC21255417zx> mixVideoParamServerDelegate;
    public final String taskId;
    public final int videoBitrateKbps;

    public InterfaceC21255417zx getMixVideoParamServer() {
        return this.mixVideoParamServerDelegate.getValue();
    }

    public RtcMixParamSerialImpl() {
        RtcMixParam.LLLLZLLIL.getClass();
        this.mixVideoParamServerDelegate = new CachedModelProperty<>(getDataNode(), RtcMixParam.Companion.LIZLLL, null);
    }

    public String getTaskId() {
        FlexDataNode dataNode = getDataNode();
        RtcMixParam.LLLLZLLIL.getClass();
        return (String) dataNode.get(RtcMixParam.Companion.LIZJ, "");
    }

    public int getVideoBitrateKbps() {
        FlexDataNode dataNode = getDataNode();
        RtcMixParam.LLLLZLLIL.getClass();
        return ((Integer) dataNode.get(RtcMixParam.Companion.LIZIZ, 0)).intValue();
    }
}
