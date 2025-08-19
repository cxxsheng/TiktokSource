package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.C21254917zs;
import X.InterfaceC21255017zt;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class MixOnClientSerialImpl extends SerializableObjectBase<InterfaceC21255017zt> implements InterfaceC21255017zt, C07WH {

    /* renamed from: byte, reason: not valid java name */
    public final Map<String, Integer> f20byte;
    public final boolean checkMixTypeOnSwitchMode;

    public Map<String, Integer> getByte() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255017zt.LLLLZI.getClass();
        return (Map) dataNode.get(C21254917zs.LIZIZ, linkedHashMap);
    }

    public boolean getCheckMixTypeOnSwitchMode() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255017zt.LLLLZI.getClass();
        return ((Boolean) dataNode.get(C21254917zs.LIZJ, Boolean.FALSE)).booleanValue();
    }
}
