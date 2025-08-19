package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent;
import com.bytedance.android.livesdkapi.depend.model.live.link.IRoomBattleProcessInfo;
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
public class ILinkmicRoomBattleRandomMatchSuccessContentFlexImpl extends FlexModelBase<ILinkmicRoomBattleRandomMatchSuccessContent> implements ILinkmicRoomBattleRandomMatchSuccessContent, C07WH {
    public final String _operatorOpenId;
    public final Long _operatorUserId;
    public final Long _rivalAnchorId;
    public final String _rivalAnchorOpenId;
    public final Long inviteSource;
    public final int matchType;
    public final IRoomBattleProcessInfo processInfo;
    public NullableCachedModelProperty<IRoomBattleProcessInfo> processInfoDelegate;
    public final Long rivalChatRoomRank;
    public final Long rivalFollowStatus;
    public final Long rivalUserCount;

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public IRoomBattleProcessInfo getProcessInfo() {
        return this.processInfoDelegate.getValue();
    }

    public ILinkmicRoomBattleRandomMatchSuccessContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkmicRoomBattleRandomMatchSuccessContent.class));
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        this.processInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LIZJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public Long getInviteSource() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (Long) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public int getMatchType() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return ((Integer) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LIZIZ, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public Long getRivalChatRoomRank() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (Long) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public Long getRivalFollowStatus() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (Long) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJFF, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public Long getRivalUserCount() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (Long) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LIZLLL, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public String get_operatorOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (String) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJIIJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public Long get_operatorUserId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (Long) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJIIIIZZ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public Long get_rivalAnchorId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (Long) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJII, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkmicRoomBattleRandomMatchSuccessContent
    public String get_rivalAnchorOpenId() {
        FlexDataNode dataNode = getDataNode();
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        return (String) dataNode.get(ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJIIIZ, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkmicRoomBattleRandomMatchSuccessContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkmicRoomBattleRandomMatchSuccessContent.Companion.getClass();
        this.processInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LIZJ, null);
        getDataNode().initWith(reader, ILinkmicRoomBattleRandomMatchSuccessContent.Companion.LJIIJJI);
    }
}
