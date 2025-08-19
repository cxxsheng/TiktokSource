package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicConfigUpdateContent;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkmicProfitNormalPaidLinkmicConfigUpdateContentFlexImpl extends FlexModelBase<ILinkmicProfitNormalPaidLinkmicConfigUpdateContent> implements ILinkmicProfitNormalPaidLinkmicConfigUpdateContent, C07WH {
    public final INormalPaidLinkmicInfo normalPaidLinkmicInfo;
    public NullableCachedModelProperty<INormalPaidLinkmicInfo> normalPaidLinkmicInfoDelegate;
    public final Boolean waitingUserNeedLeave;
    public final String waitingUserToast;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicConfigUpdateContent
    public INormalPaidLinkmicInfo getNormalPaidLinkmicInfo() {
        return this.normalPaidLinkmicInfoDelegate.getValue();
    }

    public ILinkmicProfitNormalPaidLinkmicConfigUpdateContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.class));
        ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.getClass();
        this.normalPaidLinkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicConfigUpdateContent
    public Boolean getWaitingUserNeedLeave() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.getClass();
        return (Boolean) dataNode.get(ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicConfigUpdateContent
    public String getWaitingUserToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.getClass();
        return (String) dataNode.get(ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.LIZJ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitNormalPaidLinkmicConfigUpdateContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.getClass();
        this.normalPaidLinkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.LIZLLL, null);
        getDataNode().initWith(reader, ILinkmicProfitNormalPaidLinkmicConfigUpdateContent.Companion.LJ);
    }
}
