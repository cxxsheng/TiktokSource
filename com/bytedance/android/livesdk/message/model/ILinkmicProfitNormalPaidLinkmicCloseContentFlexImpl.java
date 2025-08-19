package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2591609yx;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitNormalPaidLinkmicCloseContentFlexImpl extends FlexModelBase<ILinkmicProfitNormalPaidLinkmicCloseContent> implements ILinkmicProfitNormalPaidLinkmicCloseContent, C07WH {
    public final Boolean waitingUserNeedLeave;
    public final String waitingUserToast;

    public ILinkmicProfitNormalPaidLinkmicCloseContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitNormalPaidLinkmicCloseContent.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicCloseContent
    public Boolean getWaitingUserNeedLeave() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicCloseContent.Companion.getClass();
        return (Boolean) dataNode.get(C2591609yx.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicCloseContent
    public String getWaitingUserToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicCloseContent.Companion.getClass();
        return (String) dataNode.get(C2591609yx.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitNormalPaidLinkmicCloseContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicCloseContent.Companion.getClass();
        dataNode.initWith(reader, C2591609yx.LIZLLL);
    }
}
