package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2518409n9;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IPetEffectInfoFlexImpl extends FlexModelBase<IPetEffectInfo> implements IPetEffectInfo, C07WH {
    public final String actionExtra;
    public final int actionType;
    public final String petMeta;

    public IPetEffectInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IPetEffectInfo.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.IPetEffectInfo
    public String getActionExtra() {
        FlexDataNode dataNode = getDataNode();
        IPetEffectInfo.Companion.getClass();
        return (String) dataNode.get(C2518409n9.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IPetEffectInfo
    public int getActionType() {
        FlexDataNode dataNode = getDataNode();
        IPetEffectInfo.Companion.getClass();
        return ((Integer) dataNode.get(C2518409n9.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IPetEffectInfo
    public String getPetMeta() {
        FlexDataNode dataNode = getDataNode();
        IPetEffectInfo.Companion.getClass();
        return (String) dataNode.get(C2518409n9.LIZLLL, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IPetEffectInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IPetEffectInfo.Companion.getClass();
        dataNode.initWith(reader, C2518409n9.LJ);
    }
}
