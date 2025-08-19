package com.bytedance.platform.aio.router.param.model;

import X.C07WH;
import X.C21140017hL;
import X.InterfaceC21140217hN;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AioPropertyInfoSerialImpl extends SerializableObjectBase<InterfaceC21140217hN> implements InterfaceC21140217hN, C07WH {
    public final String type;
    public final String valueFrom;

    public String getType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21140217hN.LLLZL.getClass();
        return (String) dataNode.get(C21140017hL.LIZJ, "");
    }

    @Override // X.InterfaceC21139317hE
    public String getValueFrom() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21140217hN.LLLZL.getClass();
        return (String) dataNode.get(C21140017hL.LIZIZ, "");
    }
}
