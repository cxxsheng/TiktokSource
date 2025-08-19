package com.bytedance.android.livesdkapi.depend.model;

import X.C07WH;
import X.C21187617p1;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IPrePayCashierInfoFlexImpl extends FlexModelBase<IPrePayCashierInfo> implements IPrePayCashierInfo, C07WH {
    public long batchQueryInfo;
    public int customOneStepPay;
    public long oneStepPay;
    public Map<Long, ? extends IDiamondRenderDataInfo> renderDataMap;

    public IPrePayCashierInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPrePayCashierInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public long getBatchQueryInfo() {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        return ((Long) dataNode.get(C21187617p1.LIZJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public int getCustomOneStepPay() {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        return ((Integer) dataNode.get(C21187617p1.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public long getOneStepPay() {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        return ((Long) dataNode.get(C21187617p1.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public Map<Long, IDiamondRenderDataInfo> getRenderDataMap() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        return (Map) dataNode.get(C21187617p1.LIZLLL, linkedHashMap);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public void setRenderDataMap(Map<Long, ? extends IDiamondRenderDataInfo> map) {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        dataNode.set(C21187617p1.LIZLLL, map);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPrePayCashierInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        dataNode.initWith(reader, C21187617p1.LJFF);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public void setBatchQueryInfo(long j) {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        dataNode.set(C21187617p1.LIZJ, Long.valueOf(j));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public void setCustomOneStepPay(int i) {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        dataNode.set(C21187617p1.LJ, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo
    public void setOneStepPay(long j) {
        FlexDataNode dataNode = getDataNode();
        IPrePayCashierInfo.Companion.getClass();
        dataNode.set(C21187617p1.LIZIZ, Long.valueOf(j));
    }
}
