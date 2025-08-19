package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2444509bE;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class IComboTrayInfoFlexImpl extends FlexModelBase<IComboTrayInfo> implements IComboTrayInfo, C07WH {
    public final int action;
    public final String comboId;
    public final String extra;

    public IComboTrayInfoFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(IComboTrayInfo.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.IComboTrayInfo
    public int getAction() {
        FlexDataNode dataNode = getDataNode();
        IComboTrayInfo.Companion.getClass();
        return ((Integer) dataNode.get(C2444509bE.LIZLLL, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.IComboTrayInfo
    public String getComboId() {
        FlexDataNode dataNode = getDataNode();
        IComboTrayInfo.Companion.getClass();
        return (String) dataNode.get(C2444509bE.LIZJ, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.IComboTrayInfo
    public String getExtra() {
        FlexDataNode dataNode = getDataNode();
        IComboTrayInfo.Companion.getClass();
        return (String) dataNode.get(C2444509bE.LIZIZ, "");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public IComboTrayInfoFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        IComboTrayInfo.Companion.getClass();
        dataNode.initWith(reader, C2444509bE.LJ);
    }
}
