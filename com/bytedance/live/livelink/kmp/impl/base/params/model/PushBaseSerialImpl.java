package com.bytedance.live.livelink.kmp.impl.base.params.model;

import X.C07WH;
import X.InterfaceC21255017zt;
import com.bytedance.live.livelink.kmp.impl.base.params.model.PushBase;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PushBaseSerialImpl extends SerializableObjectBase<PushBase> implements PushBase, C07WH {
    public final int defaultBitrate;
    public final int fps;
    public final int height;
    public final InterfaceC21255017zt mixOnClient;
    public CachedModelProperty<InterfaceC21255017zt> mixOnClientDelegate;
    public final int width;

    public InterfaceC21255017zt getMixOnClient() {
        return this.mixOnClientDelegate.getValue();
    }

    public PushBaseSerialImpl() {
        PushBase.LLLLZIL.getClass();
        this.mixOnClientDelegate = new CachedModelProperty<>(getDataNode(), PushBase.Companion.LIZIZ, null);
    }

    public int getDefaultBitrate() {
        FlexDataNode dataNode = getDataNode();
        PushBase.LLLLZIL.getClass();
        return ((Integer) dataNode.get(PushBase.Companion.LJ, 0)).intValue();
    }

    public int getFps() {
        FlexDataNode dataNode = getDataNode();
        PushBase.LLLLZIL.getClass();
        return ((Integer) dataNode.get(PushBase.Companion.LJFF, 0)).intValue();
    }

    public int getHeight() {
        FlexDataNode dataNode = getDataNode();
        PushBase.LLLLZIL.getClass();
        return ((Integer) dataNode.get(PushBase.Companion.LIZLLL, 0)).intValue();
    }

    public int getWidth() {
        FlexDataNode dataNode = getDataNode();
        PushBase.LLLLZIL.getClass();
        return ((Integer) dataNode.get(PushBase.Companion.LIZJ, 0)).intValue();
    }
}
