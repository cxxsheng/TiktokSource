package com.bytedance.platform.aio.router.param.model;

import X.C07WH;
import X.C21139817hJ;
import X.InterfaceC21139417hF;
import X.InterfaceC21140117hM;
import X.InterfaceC21140217hN;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class AioInitialModelSerialImpl extends SerializableObjectBase<InterfaceC21140117hM> implements InterfaceC21140117hM, C07WH {
    public final Map<String, InterfaceC21140217hN> constants;
    public final Map<String, InterfaceC21139417hF> rpcs;

    @Override // X.InterfaceC21140117hM
    public Map<String, InterfaceC21140217hN> getConstants() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21140117hM.LLLZIIL.getClass();
        return (Map) dataNode.get(C21139817hJ.LIZJ, linkedHashMap);
    }

    @Override // X.InterfaceC21140117hM
    public Map<String, InterfaceC21139417hF> getRpcs() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21140117hM.LLLZIIL.getClass();
        return (Map) dataNode.get(C21139817hJ.LIZIZ, linkedHashMap);
    }
}
