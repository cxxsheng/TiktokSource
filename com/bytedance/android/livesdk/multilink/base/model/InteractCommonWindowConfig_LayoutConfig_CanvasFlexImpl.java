package com.bytedance.android.livesdk.multilink.base.model;

import X.C07WH;
import X.C0A2N;
import com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class InteractCommonWindowConfig_LayoutConfig_CanvasFlexImpl extends FlexModelBase<InteractCommonWindowConfig$LayoutConfig.Canvas> implements InteractCommonWindowConfig$LayoutConfig.Canvas, C07WH {
    public int height;
    public int width;

    public InteractCommonWindowConfig_LayoutConfig_CanvasFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(InteractCommonWindowConfig$LayoutConfig.Canvas.class));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Canvas
    public int getHeight() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Canvas.Companion.getClass();
        return ((Integer) dataNode.get(C0A2N.LIZJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Canvas
    public int getWidth() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Canvas.Companion.getClass();
        return ((Integer) dataNode.get(C0A2N.LIZIZ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractCommonWindowConfig_LayoutConfig_CanvasFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Canvas.Companion.getClass();
        dataNode.initWith(reader, C0A2N.LIZLLL);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Canvas
    public void setHeight(int i) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Canvas.Companion.getClass();
        dataNode.set(C0A2N.LIZJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Canvas
    public void setWidth(int i) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Canvas.Companion.getClass();
        dataNode.set(C0A2N.LIZIZ, Integer.valueOf(i));
    }
}
