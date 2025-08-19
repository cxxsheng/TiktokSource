package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21220217uH;
import X.InterfaceC21220317uI;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class SelectedDialogIconModelSerialImpl extends SerializableObjectBase<InterfaceC21220317uI> implements InterfaceC21220317uI, C07WH {
    public IText bottomSendText;
    public NullableCachedModelProperty<IText> bottomSendTextDelegate;
    public IImageModel giftIcon;
    public NullableCachedModelProperty<IImageModel> giftIconDelegate;
    public String giftPriceText;
    public boolean gray;

    public IText getBottomSendText() {
        return this.bottomSendTextDelegate.getValue();
    }

    public IImageModel getGiftIcon() {
        return this.giftIconDelegate.getValue();
    }

    @Override // X.InterfaceC21220317uI
    public void setBottomSendText(IText iText) {
        this.bottomSendTextDelegate.setValue(iText);
    }

    @Override // X.InterfaceC21220317uI
    public void setGiftIcon(IImageModel iImageModel) {
        this.giftIconDelegate.setValue(iImageModel);
    }

    public String getGiftPriceText() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220317uI.LLLLLLZZ.getClass();
        return (String) dataNode.get(C21220217uH.LIZJ, "");
    }

    public boolean getGray() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220317uI.LLLLLLZZ.getClass();
        return ((Boolean) dataNode.get(C21220217uH.LJ, Boolean.FALSE)).booleanValue();
    }

    public SelectedDialogIconModelSerialImpl() {
        InterfaceC21220317uI.LLLLLLZZ.getClass();
        this.giftIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21220217uH.LIZIZ, null);
        this.bottomSendTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C21220217uH.LIZLLL, null);
    }

    @Override // X.InterfaceC21220317uI
    public void setGiftPriceText(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220317uI.LLLLLLZZ.getClass();
        dataNode.set(C21220217uH.LIZJ, value);
    }

    @Override // X.InterfaceC21220317uI
    public void setGray(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220317uI.LLLLLLZZ.getClass();
        dataNode.set(C21220217uH.LJ, Boolean.valueOf(z));
    }
}
