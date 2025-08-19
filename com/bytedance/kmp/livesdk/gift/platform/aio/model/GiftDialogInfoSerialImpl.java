package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21219417u9;
import X.InterfaceC21219517uA;
import X.InterfaceC21220717uM;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftDialogInfoSerialImpl extends SerializableObjectBase<InterfaceC21219517uA> implements InterfaceC21219517uA, C07WH {
    public Map<String, String> logExtra;
    public List<? extends InterfaceC21220717uM> pageList;

    public Map<String, String> getLogExtra() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219517uA.LLLLLLL.getClass();
        return (Map) dataNode.get(C21219417u9.LIZJ, linkedHashMap);
    }

    @Override // X.InterfaceC21219517uA
    public List<InterfaceC21220717uM> getPageList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219517uA.LLLLLLL.getClass();
        return (List) dataNode.get(C21219417u9.LIZIZ, arrayList);
    }

    @Override // X.InterfaceC21219517uA
    public void setLogExtra(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219517uA.LLLLLLL.getClass();
        dataNode.set(C21219417u9.LIZJ, map);
    }

    @Override // X.InterfaceC21219517uA
    public void setPageList(List<? extends InterfaceC21220717uM> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219517uA.LLLLLLL.getClass();
        dataNode.set(C21219417u9.LIZIZ, value);
    }
}
