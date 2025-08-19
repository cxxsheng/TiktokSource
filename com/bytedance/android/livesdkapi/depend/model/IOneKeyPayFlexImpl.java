package com.bytedance.android.livesdkapi.depend.model;

import X.C07WH;
import X.C21190117pQ;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes39.dex */
public class IOneKeyPayFlexImpl extends FlexModelBase<IOneKeyPay> implements IOneKeyPay, C07WH {
    public String oneKeyPayMsg;
    public boolean supportOneKeyPay;

    public IOneKeyPayFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IOneKeyPay.class));
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IOneKeyPay
    public String getOneKeyPayMsg() {
        FlexDataNode dataNode = getDataNode();
        IOneKeyPay.Companion.getClass();
        return (String) dataNode.get(C21190117pQ.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IOneKeyPay
    public boolean getSupportOneKeyPay() {
        FlexDataNode dataNode = getDataNode();
        IOneKeyPay.Companion.getClass();
        return ((Boolean) dataNode.get(C21190117pQ.LIZIZ, Boolean.FALSE)).booleanValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IOneKeyPay
    public void setOneKeyPayMsg(String str) {
        FlexDataNode dataNode = getDataNode();
        IOneKeyPay.Companion.getClass();
        dataNode.set(C21190117pQ.LIZJ, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IOneKeyPayFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IOneKeyPay.Companion.getClass();
        dataNode.initWith(reader, C21190117pQ.LIZLLL);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.IOneKeyPay
    public void setSupportOneKeyPay(boolean z) {
        FlexDataNode dataNode = getDataNode();
        IOneKeyPay.Companion.getClass();
        dataNode.set(C21190117pQ.LIZIZ, Boolean.valueOf(z));
    }
}
