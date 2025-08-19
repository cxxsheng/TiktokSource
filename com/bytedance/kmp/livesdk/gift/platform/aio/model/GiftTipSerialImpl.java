package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21220017uF;
import X.InterfaceC21220117uG;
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
public class GiftTipSerialImpl extends SerializableObjectBase<InterfaceC21220117uG> implements InterfaceC21220117uG, C07WH {
    public String backgroundColor;
    public IText displayText;
    public NullableCachedModelProperty<IText> displayTextDelegate;
    public IImageModel prefixImage;
    public NullableCachedModelProperty<IImageModel> prefixImageDelegate;

    public IText getDisplayText() {
        return this.displayTextDelegate.getValue();
    }

    public IImageModel getPrefixImage() {
        return this.prefixImageDelegate.getValue();
    }

    @Override // X.InterfaceC21220117uG
    public void setDisplayText(IText iText) {
        this.displayTextDelegate.setValue(iText);
    }

    @Override // X.InterfaceC21220117uG
    public void setPrefixImage(IImageModel iImageModel) {
        this.prefixImageDelegate.setValue(iImageModel);
    }

    public String getBackgroundColor() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220117uG.LLLLLLLLLL.getClass();
        return (String) dataNode.get(C21220017uF.LIZJ, "");
    }

    public GiftTipSerialImpl() {
        InterfaceC21220117uG.LLLLLLLLLL.getClass();
        this.displayTextDelegate = new NullableCachedModelProperty<>(getDataNode(), C21220017uF.LIZIZ, null);
        this.prefixImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21220017uF.LIZLLL, null);
    }

    @Override // X.InterfaceC21220117uG
    public void setBackgroundColor(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220117uG.LLLLLLLLLL.getClass();
        dataNode.set(C21220017uF.LIZJ, value);
    }
}
