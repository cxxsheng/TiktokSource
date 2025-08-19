package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21219217u7;
import X.InterfaceC21219317u8;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PluginInfoModelSerialImpl extends SerializableObjectBase<InterfaceC21219317u8> implements InterfaceC21219317u8, C07WH {
    public Map<String, String> itemPotentialValueHint;
    public long pluginId;

    @Override // X.InterfaceC21219317u8
    public Map<String, String> getItemPotentialValueHint() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219317u8.LLLLLLLZIL.getClass();
        return (Map) dataNode.get(C21219217u7.LIZJ, linkedHashMap);
    }

    @Override // X.InterfaceC21219317u8
    public long getPluginId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219317u8.LLLLLLLZIL.getClass();
        return ((Long) dataNode.get(C21219217u7.LIZIZ, 0L)).longValue();
    }

    public void setItemPotentialValueHint(Map<String, String> map) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219317u8.LLLLLLLZIL.getClass();
        dataNode.set(C21219217u7.LIZJ, map);
    }

    public void setPluginId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219317u8.LLLLLLLZIL.getClass();
        dataNode.set(C21219217u7.LIZIZ, Long.valueOf(j));
    }
}
