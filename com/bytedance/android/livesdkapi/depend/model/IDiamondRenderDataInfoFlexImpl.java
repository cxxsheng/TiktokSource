package com.bytedance.android.livesdkapi.depend.model;

import X.C07WH;
import X.C21188017p5;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IDiamondRenderDataInfoFlexImpl extends FlexModelBase<IDiamondRenderDataInfo> implements IDiamondRenderDataInfo, C07WH {
    public String payBizParams;
    public String renderData;

    public IDiamondRenderDataInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IDiamondRenderDataInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo, X.InterfaceC405430FoI
    public String getPayBizParams() {
        FlexDataNode dataNode = getDataNode();
        IDiamondRenderDataInfo.Companion.getClass();
        return (String) dataNode.get(C21188017p5.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo, X.InterfaceC405430FoI
    public String getRenderData() {
        FlexDataNode dataNode = getDataNode();
        IDiamondRenderDataInfo.Companion.getClass();
        return (String) dataNode.get(C21188017p5.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo
    public void setPayBizParams(String str) {
        FlexDataNode dataNode = getDataNode();
        IDiamondRenderDataInfo.Companion.getClass();
        dataNode.set(C21188017p5.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo
    public void setRenderData(String str) {
        FlexDataNode dataNode = getDataNode();
        IDiamondRenderDataInfo.Companion.getClass();
        dataNode.set(C21188017p5.LIZIZ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IDiamondRenderDataInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IDiamondRenderDataInfo.Companion.getClass();
        dataNode.initWith(reader, C21188017p5.LIZLLL);
    }
}
