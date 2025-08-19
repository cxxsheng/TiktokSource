package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21221317uS;
import X.InterfaceC21219317u8;
import X.InterfaceC21219617uB;
import X.InterfaceC21221417uT;
import com.bytedance.android.live.api.IImageModel;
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
public class GiftDIYCardModelSerialImpl extends SerializableObjectBase<InterfaceC21221417uT> implements InterfaceC21221417uT, C07WH {
    public String cardName;
    public final int cardType;
    public long configId;
    public String configIdStr;
    public final long defaultChose;
    public IImageModel giftCellIcon;
    public NullableCachedModelProperty<IImageModel> giftCellIconDelegate;
    public IImageModel giftDescribeImg;
    public NullableCachedModelProperty<IImageModel> giftDescribeImgDelegate;
    public IImageModel iconImg;
    public NullableCachedModelProperty<IImageModel> iconImgDelegate;
    public InterfaceC21219617uB lockInfo;
    public NullableCachedModelProperty<InterfaceC21219617uB> lockInfoDelegate;
    public final boolean notCache;
    public List<? extends InterfaceC21219317u8> plugins;
    public long totalDiamonds;

    public IImageModel getGiftCellIcon() {
        return this.giftCellIconDelegate.getValue();
    }

    public IImageModel getGiftDescribeImg() {
        return this.giftDescribeImgDelegate.getValue();
    }

    public IImageModel getIconImg() {
        return this.iconImgDelegate.getValue();
    }

    public InterfaceC21219617uB getLockInfo() {
        return this.lockInfoDelegate.getValue();
    }

    public void setGiftCellIcon(IImageModel iImageModel) {
        this.giftCellIconDelegate.setValue(iImageModel);
    }

    public void setGiftDescribeImg(IImageModel iImageModel) {
        this.giftDescribeImgDelegate.setValue(iImageModel);
    }

    public void setIconImg(IImageModel iImageModel) {
        this.iconImgDelegate.setValue(iImageModel);
    }

    public void setLockInfo(InterfaceC21219617uB interfaceC21219617uB) {
        this.lockInfoDelegate.setValue(interfaceC21219617uB);
    }

    @Override // X.InterfaceC21221417uT
    public String getCardName() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return (String) dataNode.get(C21221317uS.LJI, null);
    }

    public int getCardType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return ((Integer) dataNode.get(C21221317uS.LJIIJJI, 0)).intValue();
    }

    @Override // X.InterfaceC21221417uT
    public long getConfigId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return ((Long) dataNode.get(C21221317uS.LJII, 0L)).longValue();
    }

    @Override // X.InterfaceC21221417uT
    public String getConfigIdStr() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return (String) dataNode.get(C21221317uS.LJIIIIZZ, null);
    }

    public long getDefaultChose() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return ((Long) dataNode.get(C21221317uS.LJIIJ, 0L)).longValue();
    }

    public boolean getNotCache() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return ((Boolean) dataNode.get(C21221317uS.LJIIL, Boolean.FALSE)).booleanValue();
    }

    @Override // X.InterfaceC21221417uT
    public List<InterfaceC21219317u8> getPlugins() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return (List) dataNode.get(C21221317uS.LIZLLL, arrayList);
    }

    public long getTotalDiamonds() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        return ((Long) dataNode.get(C21221317uS.LJ, 0L)).longValue();
    }

    public GiftDIYCardModelSerialImpl() {
        InterfaceC21221417uT.LLLLLLJ.getClass();
        this.iconImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21221317uS.LIZIZ, null);
        this.giftDescribeImgDelegate = new NullableCachedModelProperty<>(getDataNode(), C21221317uS.LIZJ, null);
        this.giftCellIconDelegate = new NullableCachedModelProperty<>(getDataNode(), C21221317uS.LJFF, null);
        this.lockInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21221317uS.LJIIIZ, null);
    }

    public void setCardName(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        dataNode.set(C21221317uS.LJI, str);
    }

    @Override // X.InterfaceC21221417uT
    public void setConfigIdStr(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        dataNode.set(C21221317uS.LJIIIIZZ, str);
    }

    @Override // X.InterfaceC21221417uT
    public void setConfigId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        dataNode.set(C21221317uS.LJII, Long.valueOf(j));
    }

    public void setPlugins(List<? extends InterfaceC21219317u8> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        dataNode.set(C21221317uS.LIZLLL, value);
    }

    public void setTotalDiamonds(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21221417uT.LLLLLLJ.getClass();
        dataNode.set(C21221317uS.LJ, Long.valueOf(j));
    }
}
