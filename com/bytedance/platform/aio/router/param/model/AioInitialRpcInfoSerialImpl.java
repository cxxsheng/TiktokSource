package com.bytedance.platform.aio.router.param.model;

import X.C07WH;
import X.C21139617hH;
import X.InterfaceC21139417hF;
import X.InterfaceC21139517hG;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AioInitialRpcInfoSerialImpl extends SerializableObjectBase<InterfaceC21139417hF> implements InterfaceC21139417hF, C07WH {
    public final String id;
    public final List<InterfaceC21139517hG> paramNames;

    @Override // X.InterfaceC21139417hF
    public String getId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139417hF.LLLZIL.getClass();
        return (String) dataNode.get(C21139617hH.LIZIZ, "");
    }

    @Override // X.InterfaceC21139417hF
    public List<InterfaceC21139517hG> getParamNames() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21139417hF.LLLZIL.getClass();
        return (List) dataNode.get(C21139617hH.LIZJ, arrayList);
    }
}
