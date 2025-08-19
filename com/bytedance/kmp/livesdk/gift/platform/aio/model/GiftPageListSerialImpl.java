package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21220817uN;
import X.InterfaceC21220617uL;
import X.InterfaceC21220717uM;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.livesdk.gift.model.PageInfo;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class GiftPageListSerialImpl extends SerializableObjectBase<InterfaceC21220717uM> implements InterfaceC21220717uM, C07WH {
    public IImageModel backgroundImage;
    public NullableCachedModelProperty<IImageModel> backgroundImageDelegate;
    public List<? extends InterfaceC21220617uL> giftList;
    public PageInfo pageInfo;
    public NullableCachedModelProperty<PageInfo> pageInfoDelegate;
    public int pageType;
    public String tabName;

    public IImageModel getBackgroundImage() {
        return this.backgroundImageDelegate.getValue();
    }

    public PageInfo getPageInfo() {
        return this.pageInfoDelegate.getValue();
    }

    @Override // X.InterfaceC21220717uM
    public void setBackgroundImage(IImageModel iImageModel) {
        this.backgroundImageDelegate.setValue(iImageModel);
    }

    @Override // X.InterfaceC21220717uM
    public void setPageInfo(PageInfo pageInfo) {
        this.pageInfoDelegate.setValue(pageInfo);
    }

    @Override // X.InterfaceC21220717uM
    public List<InterfaceC21220617uL> getGiftList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        return (List) dataNode.get(C21220817uN.LIZIZ, arrayList);
    }

    @Override // X.InterfaceC21220717uM
    public int getPageType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        return ((Integer) dataNode.get(C21220817uN.LJ, 0)).intValue();
    }

    @Override // X.InterfaceC21220717uM
    public String getTabName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        return (String) dataNode.get(C21220817uN.LIZJ, "");
    }

    public GiftPageListSerialImpl() {
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        this.backgroundImageDelegate = new NullableCachedModelProperty<>(getDataNode(), C21220817uN.LIZLLL, null);
        this.pageInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21220817uN.LJFF, null);
    }

    @Override // X.InterfaceC21220717uM
    public void setGiftList(List<? extends InterfaceC21220617uL> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        dataNode.set(C21220817uN.LIZIZ, value);
    }

    @Override // X.InterfaceC21220717uM
    public void setPageType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        dataNode.set(C21220817uN.LJ, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21220717uM
    public void setTabName(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220717uM.LLLLLLLLL.getClass();
        dataNode.set(C21220817uN.LIZJ, value);
    }
}
