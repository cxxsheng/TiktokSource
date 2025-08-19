package com.bytedance.kmp.gamecp.base.settings;

import X.C07WH;
import X.C09VC;
import X.C09VQ;
import X.C09VR;
import X.C09VS;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class GameCPSettingFilterConfigSerialImpl extends SerializableObjectBase<C09VR> implements C09VR, C07WH {
    public final Map<String, C09VS> filterConfigMap;
    public final Map<String, C09VQ> filterRulesMap;

    public Map<String, C09VS> getFilterConfigMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        C09VR.LLLLLJIL.getClass();
        return (Map) dataNode.get(C09VC.LIZJ, linkedHashMap);
    }

    public Map<String, C09VQ> getFilterRulesMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        C09VR.LLLLLJIL.getClass();
        return (Map) dataNode.get(C09VC.LIZIZ, linkedHashMap);
    }
}
