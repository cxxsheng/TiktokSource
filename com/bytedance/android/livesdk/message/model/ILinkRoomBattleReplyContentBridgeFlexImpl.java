package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import X.C2591509yw;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public class ILinkRoomBattleReplyContentBridgeFlexImpl extends FlexModelBase<ILinkRoomBattleReplyContentBridge> implements ILinkRoomBattleReplyContentBridge, C07WH {
    public final long followStatus;
    public final long inviteeRoomId;
    public final int replyOperate;
    public final String replyToast;
    public final int replyType;
    public final int startType;

    public ILinkRoomBattleReplyContentBridgeFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkRoomBattleReplyContentBridge.class));
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridge
    public long getFollowStatus() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        return ((Long) dataNode.get(C2591509yw.LJ, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridge
    public long getInviteeRoomId() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        return ((Long) dataNode.get(C2591509yw.LIZLLL, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridge
    public int getReplyOperate() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        return ((Integer) dataNode.get(C2591509yw.LJI, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridge
    public String getReplyToast() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        return (String) dataNode.get(C2591509yw.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridge
    public int getReplyType() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        return ((Integer) dataNode.get(C2591509yw.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleReplyContentBridge
    public int getStartType() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        return ((Integer) dataNode.get(C2591509yw.LIZJ, 0)).intValue();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkRoomBattleReplyContentBridgeFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleReplyContentBridge.Companion.getClass();
        dataNode.initWith(reader, C2591509yw.LJII);
    }
}
