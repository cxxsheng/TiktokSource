package com.bytedance.android.livesdkapi.depend.model;

import X.C07WH;
import X.C21184417oV;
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
public class IQueryPrePayCashierDataFlexImpl extends FlexModelBase<IQueryPrePayCashierData> implements IQueryPrePayCashierData, C07WH {
    public final Map<Long, IPreRenderDataInfo> renderData;

    public IQueryPrePayCashierDataFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IQueryPrePayCashierData.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IQueryPrePayCashierData
    public Map<Long, IPreRenderDataInfo> getRenderData() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        FlexDataNode dataNode = getDataNode();
        IQueryPrePayCashierData.Companion.getClass();
        return (Map) dataNode.get(C21184417oV.LIZIZ, linkedHashMap);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IQueryPrePayCashierDataFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IQueryPrePayCashierData.Companion.getClass();
        dataNode.initWith(reader, C21184417oV.LIZJ);
    }
}
