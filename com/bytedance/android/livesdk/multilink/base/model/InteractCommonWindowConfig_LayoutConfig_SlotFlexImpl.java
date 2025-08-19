package com.bytedance.android.livesdk.multilink.base.model;

import X.C07WH;
import X.C0A2O;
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
public class InteractCommonWindowConfig_LayoutConfig_SlotFlexImpl extends FlexModelBase<InteractCommonWindowConfig$LayoutConfig.Slot> implements InteractCommonWindowConfig$LayoutConfig.Slot, C07WH {
    public double h;
    public boolean need_UI;
    public int p;
    public double w;
    public double x;
    public double y;

    public InteractCommonWindowConfig_LayoutConfig_SlotFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(InteractCommonWindowConfig$LayoutConfig.Slot.class));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public double getH() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        return ((Double) dataNode.get(C0A2O.LJFF, Double.valueOf(0.0d))).doubleValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public boolean getNeed_UI() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        return ((Boolean) dataNode.get(C0A2O.LJI, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public int getP() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        return ((Integer) dataNode.get(C0A2O.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public double getW() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        return ((Double) dataNode.get(C0A2O.LJ, Double.valueOf(0.0d))).doubleValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public double getX() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        return ((Double) dataNode.get(C0A2O.LIZJ, Double.valueOf(0.0d))).doubleValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public double getY() {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        return ((Double) dataNode.get(C0A2O.LIZLLL, Double.valueOf(0.0d))).doubleValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractCommonWindowConfig_LayoutConfig_SlotFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.initWith(reader, C0A2O.LJII);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public void setH(double d) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.set(C0A2O.LJFF, Double.valueOf(d));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public void setNeed_UI(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.set(C0A2O.LJI, Boolean.valueOf(z));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public void setP(int i) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.set(C0A2O.LIZIZ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public void setW(double d) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.set(C0A2O.LJ, Double.valueOf(d));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public void setX(double d) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.set(C0A2O.LIZJ, Double.valueOf(d));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public void setY(double d) {
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Slot.Companion.getClass();
        dataNode.set(C0A2O.LIZLLL, Double.valueOf(d));
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public float getH(Integer num) {
        float h;
        float fIntValue;
        if (num != null && num.intValue() != 0) {
            num.intValue();
            h = (float) getH();
            fIntValue = num.intValue();
        } else {
            h = (float) getH();
            fIntValue = 640.0f;
        }
        return h / fIntValue;
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public float getW(Integer num) {
        float w;
        float fIntValue;
        if (num != null && num.intValue() != 0) {
            num.intValue();
            w = (float) getW();
            fIntValue = num.intValue();
        } else {
            w = (float) getW();
            fIntValue = 360.0f;
        }
        return w / fIntValue;
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public float getX(Integer num) {
        float x;
        float fIntValue;
        if (num != null && num.intValue() != 0) {
            num.intValue();
            x = (float) getX();
            fIntValue = num.intValue();
        } else {
            x = (float) getX();
            fIntValue = 360.0f;
        }
        return x / fIntValue;
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig.Slot
    public float getY(Integer num) {
        float y;
        float fIntValue;
        if (num != null && num.intValue() != 0) {
            num.intValue();
            y = (float) getY();
            fIntValue = num.intValue();
        } else {
            y = (float) getY();
            fIntValue = 640.0f;
        }
        return y / fIntValue;
    }
}
