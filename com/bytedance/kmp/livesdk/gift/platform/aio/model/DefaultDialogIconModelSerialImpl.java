package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21219817uD;
import X.InterfaceC21219917uE;
import X.InterfaceC21220117uG;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class DefaultDialogIconModelSerialImpl extends SerializableObjectBase<InterfaceC21219917uE> implements InterfaceC21219917uE, C07WH {
    public InterfaceC21220117uG centerLabel;
    public NullableCachedModelProperty<InterfaceC21220117uG> centerLabelDelegate;
    public IImageModel giftIcon;
    public NullableCachedModelProperty<IImageModel> giftIconDelegate;
    public String giftName;
    public String giftPriceText;
    public String lockStatus;
    public IImageModel topLeftLabel;
    public NullableCachedModelProperty<IImageModel> topLeftLabelDelegate;

    public InterfaceC21220117uG getCenterLabel() {
        return this.centerLabelDelegate.getValue();
    }

    public IImageModel getGiftIcon() {
        return this.giftIconDelegate.getValue();
    }

    public IImageModel getTopLeftLabel() {
        return this.topLeftLabelDelegate.getValue();
    }

    @Override // X.InterfaceC21219917uE
    public void setCenterLabel(InterfaceC21220117uG interfaceC21220117uG) {
        this.centerLabelDelegate.setValue(interfaceC21220117uG);
    }

    @Override // X.InterfaceC21219917uE
    public void setGiftIcon(IImageModel iImageModel) {
        this.giftIconDelegate.setValue(iImageModel);
    }

    @Override // X.InterfaceC21219917uE
    public void setTopLeftLabel(IImageModel iImageModel) {
        this.topLeftLabelDelegate.setValue(iImageModel);
    }

    public String getGiftName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219917uE.LLLLLL.getClass();
        return (String) dataNode.get(C21219817uD.LIZJ, "");
    }

    public String getGiftPriceText() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219917uE.LLLLLL.getClass();
        return (String) dataNode.get(C21219817uD.LIZLLL, "");
    }

    public String getLockStatus() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219917uE.LLLLLL.getClass();
        return (String) dataNode.get(C21219817uD.LJI, "");
    }

    public DefaultDialogIconModelSerialImpl() {
        InterfaceC21219917uE.LLLLLL.getClass();
        this.giftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21219817uD.LIZIZ, null);
        this.topLeftLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C21219817uD.LJ, null);
        this.centerLabelDelegate = new NullableCachedModelProperty<>(getDataNode(), C21219817uD.LJFF, null);
    }

    @Override // X.InterfaceC21219917uE
    public void setGiftName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219917uE.LLLLLL.getClass();
        dataNode.set(C21219817uD.LIZJ, value);
    }

    @Override // X.InterfaceC21219917uE
    public void setGiftPriceText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219917uE.LLLLLL.getClass();
        dataNode.set(C21219817uD.LIZLLL, value);
    }

    @Override // X.InterfaceC21219917uE
    public void setLockStatus(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21219917uE.LLLLLL.getClass();
        dataNode.set(C21219817uD.LJI, value);
    }
}
