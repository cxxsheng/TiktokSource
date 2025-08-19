package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.C21255217zv;
import X.InterfaceC21255317zw;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class LiveRtcEngineConfigSerialImpl extends SerializableObjectBase<InterfaceC21255317zw> implements InterfaceC21255317zw, C07WH {
    public final String rtcAppId;

    public String getRtcAppId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255317zw.LLLLLZL.getClass();
        return (String) dataNode.get(C21255217zv.LIZIZ, "");
    }
}
