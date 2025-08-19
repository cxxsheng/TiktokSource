package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21219117u6;
import X.InterfaceC21219917uE;
import X.InterfaceC21220317uI;
import X.InterfaceC21220517uK;
import X.InterfaceC21220617uL;
import com.bytedance.android.livesdk.gift.model.GiftGroupInfo;
import com.bytedance.tools.kcp.modelx.runtime.CachedModelProperty;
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
public class DialogIconSerialImpl extends SerializableObjectBase<InterfaceC21220617uL> implements InterfaceC21220617uL, C07WH {
    public List<Long> assetIds;
    public String bannerSchemeUrl;
    public InterfaceC21219917uE defaultDialogIconModel;
    public CachedModelProperty<InterfaceC21219917uE> defaultDialogIconModelDelegate;
    public int diamondCount;
    public List<? extends GiftGroupInfo> giftGroupList;
    public long giftId;
    public int giftType;
    public boolean isProp;
    public long primaryEffectId;
    public InterfaceC21220517uK propInfo;
    public NullableCachedModelProperty<InterfaceC21220517uK> propInfoDelegate;
    public InterfaceC21220317uI selectedDialogIconModel;
    public CachedModelProperty<InterfaceC21220317uI> selectedDialogIconModelDelegate;
    public long selectedDynamicEffect;

    public InterfaceC21219917uE getDefaultDialogIconModel() {
        return this.defaultDialogIconModelDelegate.getValue();
    }

    public InterfaceC21220517uK getPropInfo() {
        return this.propInfoDelegate.getValue();
    }

    public InterfaceC21220317uI getSelectedDialogIconModel() {
        return this.selectedDialogIconModelDelegate.getValue();
    }

    @Override // X.InterfaceC21220617uL
    public void setDefaultDialogIconModel(InterfaceC21219917uE value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.defaultDialogIconModelDelegate.setValue(value);
    }

    @Override // X.InterfaceC21220617uL
    public void setPropInfo(InterfaceC21220517uK interfaceC21220517uK) {
        this.propInfoDelegate.setValue(interfaceC21220517uK);
    }

    @Override // X.InterfaceC21220617uL
    public void setSelectedDialogIconModel(InterfaceC21220317uI value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.selectedDialogIconModelDelegate.setValue(value);
    }

    public List<Long> getAssetIds() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return (List) dataNode.get(C21219117u6.LJIIL, arrayList);
    }

    public String getBannerSchemeUrl() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return (String) dataNode.get(C21219117u6.LIZJ, null);
    }

    public int getDiamondCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return ((Integer) dataNode.get(C21219117u6.LJFF, 0)).intValue();
    }

    public List<GiftGroupInfo> getGiftGroupList() {
        ArrayList arrayList = new ArrayList();
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return (List) dataNode.get(C21219117u6.LJI, arrayList);
    }

    @Override // X.InterfaceC21220617uL
    public long getGiftId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return ((Long) dataNode.get(C21219117u6.LIZIZ, 0L)).longValue();
    }

    public int getGiftType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return ((Integer) dataNode.get(C21219117u6.LJIIJ, 0)).intValue();
    }

    public long getPrimaryEffectId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return ((Long) dataNode.get(C21219117u6.LJIIJJI, 0L)).longValue();
    }

    public long getSelectedDynamicEffect() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return ((Long) dataNode.get(C21219117u6.LJII, 0L)).longValue();
    }

    public boolean isProp() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        return ((Boolean) dataNode.get(C21219117u6.LJIIIIZZ, Boolean.FALSE)).booleanValue();
    }

    public DialogIconSerialImpl() {
        InterfaceC21220617uL.LLLLLLIL.getClass();
        this.defaultDialogIconModelDelegate = new CachedModelProperty<>(getDataNode(), C21219117u6.LIZLLL, null);
        this.selectedDialogIconModelDelegate = new CachedModelProperty<>(getDataNode(), C21219117u6.LJ, null);
        this.propInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), C21219117u6.LJIIIZ, null);
    }

    @Override // X.InterfaceC21220617uL
    public void setBannerSchemeUrl(String str) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LIZJ, str);
    }

    @Override // X.InterfaceC21220617uL
    public void setAssetIds(List<Long> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJIIL, value);
    }

    @Override // X.InterfaceC21220617uL
    public void setDiamondCount(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJFF, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21220617uL
    public void setGiftGroupList(List<? extends GiftGroupInfo> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJI, value);
    }

    @Override // X.InterfaceC21220617uL
    public void setGiftId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LIZIZ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21220617uL
    public void setGiftType(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJIIJ, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21220617uL
    public void setPrimaryEffectId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJIIJJI, Long.valueOf(j));
    }

    @Override // X.InterfaceC21220617uL
    public void setProp(boolean z) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJIIIIZZ, Boolean.valueOf(z));
    }

    @Override // X.InterfaceC21220617uL
    public void setSelectedDynamicEffect(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220617uL.LLLLLLIL.getClass();
        dataNode.set(C21219117u6.LJII, Long.valueOf(j));
    }
}
