package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2591709yy;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitNormalPaidLinkmicAddPriceContentFlexImpl extends FlexModelBase<ILinkmicProfitNormalPaidLinkmicAddPriceContent> implements ILinkmicProfitNormalPaidLinkmicAddPriceContent, C07WH {
    public final String _addPriceOpenId;
    public final long _addPriceUserId;
    public final long addPriceValue;

    public ILinkmicProfitNormalPaidLinkmicAddPriceContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitNormalPaidLinkmicAddPriceContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicAddPriceContent
    public long getAddPriceValue() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicAddPriceContent.Companion.getClass();
        return ((Long) dataNode.get(C2591709yy.LIZIZ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicAddPriceContent
    public String get_addPriceOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicAddPriceContent.Companion.getClass();
        return (String) dataNode.get(C2591709yy.LIZLLL, "");
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicAddPriceContent
    public long get_addPriceUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicAddPriceContent.Companion.getClass();
        return ((Long) dataNode.get(C2591709yy.LIZJ, 0L)).longValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitNormalPaidLinkmicAddPriceContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicAddPriceContent.Companion.getClass();
        dataNode.initWith(reader, C2591709yy.LJ);
    }
}
