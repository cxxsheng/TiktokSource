package com.bytedance.kmp.livesdk.gift.platform.aio.model;

import X.C07WH;
import X.C21220417uJ;
import X.InterfaceC21220517uK;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.SerializableObjectBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class PropInfoSerialImpl extends SerializableObjectBase<InterfaceC21220517uK> implements InterfaceC21220517uK, C07WH {
    public long expireTime;
    public String expiredDescription;
    public int propCount;
    public long propDefId;
    public long propDefType;
    public long propSubDefType;
    public String refId;

    public long getExpireTime() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return ((Long) dataNode.get(C21220417uJ.LJII, 0L)).longValue();
    }

    public String getExpiredDescription() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return (String) dataNode.get(C21220417uJ.LJFF, "");
    }

    public int getPropCount() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return ((Integer) dataNode.get(C21220417uJ.LJ, 0)).intValue();
    }

    public long getPropDefId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return ((Long) dataNode.get(C21220417uJ.LIZIZ, 0L)).longValue();
    }

    public long getPropDefType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return ((Long) dataNode.get(C21220417uJ.LIZJ, 0L)).longValue();
    }

    public long getPropSubDefType() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return ((Long) dataNode.get(C21220417uJ.LIZLLL, 0L)).longValue();
    }

    public String getRefId() {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        return (String) dataNode.get(C21220417uJ.LJI, "");
    }

    @Override // X.InterfaceC21220517uK
    public void setExpireTime(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LJII, Long.valueOf(j));
    }

    @Override // X.InterfaceC21220517uK
    public void setExpiredDescription(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LJFF, value);
    }

    @Override // X.InterfaceC21220517uK
    public void setPropCount(int i) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LJ, Integer.valueOf(i));
    }

    @Override // X.InterfaceC21220517uK
    public void setPropDefId(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LIZIZ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21220517uK
    public void setPropDefType(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LIZJ, Long.valueOf(j));
    }

    @Override // X.InterfaceC21220517uK
    public void setPropSubDefType(long j) {
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LIZLLL, Long.valueOf(j));
    }

    @Override // X.InterfaceC21220517uK
    public void setRefId(String value) {
        Intrinsics.checkNotNullParameter(value, "value");
        FlexDataNode dataNode = getDataNode();
        InterfaceC21220517uK.LLLLLLZ.getClass();
        dataNode.set(C21220417uJ.LJI, value);
    }
}
