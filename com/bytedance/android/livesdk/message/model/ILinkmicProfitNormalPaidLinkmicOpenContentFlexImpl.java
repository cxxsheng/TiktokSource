package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.chatroom.model.interact.INormalPaidLinkmicInfo;
import com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicOpenContent;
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
public class ILinkmicProfitNormalPaidLinkmicOpenContentFlexImpl extends FlexModelBase<ILinkmicProfitNormalPaidLinkmicOpenContent> implements ILinkmicProfitNormalPaidLinkmicOpenContent, C07WH {
    public final INormalPaidLinkmicInfo normalPaidLinkmicInfo;
    public NullableCachedModelProperty<INormalPaidLinkmicInfo> normalPaidLinkmicInfoDelegate;
    public final int openSource;
    public final Boolean waitingUserNeedLeave;
    public final String waitingUserToast;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicOpenContent
    public INormalPaidLinkmicInfo getNormalPaidLinkmicInfo() {
        return this.normalPaidLinkmicInfoDelegate.getValue();
    }

    public ILinkmicProfitNormalPaidLinkmicOpenContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicProfitNormalPaidLinkmicOpenContent.class));
        ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.getClass();
        this.normalPaidLinkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.LIZIZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicOpenContent
    public int getOpenSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.getClass();
        return ((Integer) dataNode.get(ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.LJ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicOpenContent
    public Boolean getWaitingUserNeedLeave() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.getClass();
        return (Boolean) dataNode.get(ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicProfitNormalPaidLinkmicOpenContent
    public String getWaitingUserToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.getClass();
        return (String) dataNode.get(ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.LIZLLL, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicProfitNormalPaidLinkmicOpenContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.getClass();
        this.normalPaidLinkmicInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.LIZIZ, null);
        getDataNode().initWith(reader, ILinkmicProfitNormalPaidLinkmicOpenContent.Companion.LJFF);
    }
}
