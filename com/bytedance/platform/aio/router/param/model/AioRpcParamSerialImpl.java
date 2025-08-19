package com.bytedance.platform.aio.router.param.model;

import X.C07WH;
import X.C21139917hK;
import X.InterfaceC21139517hG;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AioRpcParamSerialImpl extends SerializableObjectBase<InterfaceC21139517hG> implements InterfaceC21139517hG, C07WH {
    public String rpcName;
    public final String source;
    public final String type;
    public final String valueFrom;

    @Override // X.InterfaceC21139517hG
    public String getRpcName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139517hG.LLLZLL.getClass();
        return (String) dataNode.get(C21139917hK.LIZIZ, "");
    }

    @Override // X.InterfaceC21139517hG
    public String getSource() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139517hG.LLLZLL.getClass();
        return (String) dataNode.get(C21139917hK.LIZJ, "");
    }

    public String getType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139517hG.LLLZLL.getClass();
        return (String) dataNode.get(C21139917hK.LJ, "");
    }

    @Override // X.InterfaceC21139317hE
    public String getValueFrom() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139517hG.LLLZLL.getClass();
        return (String) dataNode.get(C21139917hK.LIZLLL, "");
    }

    public void setRpcName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139517hG.LLLZLL.getClass();
        dataNode.set(C21139917hK.LIZIZ, value);
    }
}
