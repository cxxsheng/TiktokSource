package com.bytedance.android.livesdk.multilink.base.model;

import X.C07WH;
import com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class InteractCommonWindowConfig_LayoutConfigFlexImpl extends FlexModelBase<InteractCommonWindowConfig$LayoutConfig> implements InteractCommonWindowConfig$LayoutConfig, C07WH {
    public InteractCommonWindowConfig$LayoutConfig.Canvas canvas;
    public CachedModelProperty<InteractCommonWindowConfig$LayoutConfig.Canvas> canvasDelegate;
    public List<InteractCommonWindowConfig$LayoutConfig.Slot> slots;

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig
    public InteractCommonWindowConfig$LayoutConfig.Canvas getCanvas() {
        return this.canvasDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig
    public void setCanvas(InteractCommonWindowConfig$LayoutConfig.Canvas value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.canvasDelegate.setValue(value);
    }

    public InteractCommonWindowConfig_LayoutConfigFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(InteractCommonWindowConfig$LayoutConfig.class));
        InteractCommonWindowConfig$LayoutConfig.Companion.getClass();
        this.canvasDelegate = new CachedModelProperty<>(getDataNode(), InteractCommonWindowConfig$LayoutConfig.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig
    public List<InteractCommonWindowConfig$LayoutConfig.Slot> getSlots() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Companion.getClass();
        List<InteractCommonWindowConfig$LayoutConfig.Slot> list = (List) dataNode.get(InteractCommonWindowConfig$LayoutConfig.Companion.LIZJ, arrayList);
        if (list == null) {
            return null;
        }
        return list;
    }

    @Override // com.bytedance.android.livesdk.multilink.base.model.InteractCommonWindowConfig$LayoutConfig
    public void setSlots(List<InteractCommonWindowConfig$LayoutConfig.Slot> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InteractCommonWindowConfig$LayoutConfig.Companion.getClass();
        dataNode.set(InteractCommonWindowConfig$LayoutConfig.Companion.LIZJ, value);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public InteractCommonWindowConfig_LayoutConfigFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        InteractCommonWindowConfig$LayoutConfig.Companion.getClass();
        this.canvasDelegate = new CachedModelProperty<>(getDataNode(), InteractCommonWindowConfig$LayoutConfig.Companion.LIZIZ, null);
        getDataNode().initWith(reader, InteractCommonWindowConfig$LayoutConfig.Companion.LIZLLL);
    }
}
