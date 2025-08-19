package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.C21255517zy;
import X.InterfaceC21255417zx;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class VideoParamSerialImpl extends SerializableObjectBase<InterfaceC21255417zx> implements InterfaceC21255417zx, C07WH {
    public final int bitrateKbps;
    public final int fps;
    public final int height;
    public final int width;

    public int getBitrateKbps() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255417zx.LLLZI.getClass();
        return ((Integer) dataNode.get(C21255517zy.LIZLLL, 0)).intValue();
    }

    public int getFps() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255417zx.LLLZI.getClass();
        return ((Integer) dataNode.get(C21255517zy.LJ, 0)).intValue();
    }

    public int getHeight() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255417zx.LLLZI.getClass();
        return ((Integer) dataNode.get(C21255517zy.LIZJ, 0)).intValue();
    }

    public int getWidth() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21255417zx.LLLZI.getClass();
        return ((Integer) dataNode.get(C21255517zy.LIZIZ, 0)).intValue();
    }
}
