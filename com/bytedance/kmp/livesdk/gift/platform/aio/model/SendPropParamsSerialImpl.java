package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21217717ts;
import X.InterfaceC21218117tw;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SendPropParamsSerialImpl extends SerializableObjectBase<InterfaceC21218117tw> implements InterfaceC21218117tw, C07WH {
    public final Boolean isProp;
    public final Long propDefId;
    public final String refId;

    @Override // X.InterfaceC21218117tw
    public Long getPropDefId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218117tw.LLLLLZ.getClass();
        return (Long) dataNode.get(C21217717ts.LIZLLL, null);
    }

    @Override // X.InterfaceC21218117tw
    public String getRefId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218117tw.LLLLLZ.getClass();
        return (String) dataNode.get(C21217717ts.LIZJ, null);
    }

    @Override // X.InterfaceC21218117tw
    public Boolean isProp() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21218117tw.LLLLLZ.getClass();
        return (Boolean) dataNode.get(C21217717ts.LIZIZ, null);
    }
}
