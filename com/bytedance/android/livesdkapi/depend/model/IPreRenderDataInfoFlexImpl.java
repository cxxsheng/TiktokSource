package com.bytedance.android.livesdkapi.depend.model;

import X.C07WH;
import X.C21188117p6;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IPreRenderDataInfoFlexImpl extends FlexModelBase<IPreRenderDataInfo> implements IPreRenderDataInfo, C07WH {
    public String payBizParams;
    public String renderData;

    public IPreRenderDataInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPreRenderDataInfo.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPreRenderDataInfo, X.InterfaceC405430FoI
    public String getPayBizParams() {
        FlexDataNode dataNode = getDataNode();
        IPreRenderDataInfo.Companion.getClass();
        return (String) dataNode.get(C21188117p6.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPreRenderDataInfo, X.InterfaceC405430FoI
    public String getRenderData() {
        FlexDataNode dataNode = getDataNode();
        IPreRenderDataInfo.Companion.getClass();
        return (String) dataNode.get(C21188117p6.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPreRenderDataInfo
    public void setPayBizParams(String str) {
        FlexDataNode dataNode = getDataNode();
        IPreRenderDataInfo.Companion.getClass();
        dataNode.set(C21188117p6.LIZJ, str);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IPreRenderDataInfo
    public void setRenderData(String str) {
        FlexDataNode dataNode = getDataNode();
        IPreRenderDataInfo.Companion.getClass();
        dataNode.set(C21188117p6.LIZIZ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPreRenderDataInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPreRenderDataInfo.Companion.getClass();
        dataNode.initWith(reader, C21188117p6.LIZLLL);
    }
}
