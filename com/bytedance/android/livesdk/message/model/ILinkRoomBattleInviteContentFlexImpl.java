package com.bytedance.android.livesdk.message.model;

import X.C07WH;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.multiscene.IRoomBattleMode;
import com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent;
import com.bytedance.android.livesdkapi.depend.model.live.link.ILinkInviteRoomInfo;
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
public class ILinkRoomBattleInviteContentFlexImpl extends FlexModelBase<ILinkRoomBattleInviteContent> implements ILinkRoomBattleInviteContent, C07WH {
    public final String introContent;
    public final String inviteTips;
    public final IBaseUser inviter;
    public NullableCachedModelProperty<IBaseUser> inviterDelegate;
    public final IRoomBattleMode roomBattleMode;
    public NullableCachedModelProperty<IRoomBattleMode> roomBattleModeDelegate;
    public final ILinkInviteRoomInfo roomInfo;
    public NullableCachedModelProperty<ILinkInviteRoomInfo> roomInfoDelegate;
    public final int startType;

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent
    public IBaseUser getInviter() {
        return this.inviterDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent
    public IRoomBattleMode getRoomBattleMode() {
        return this.roomBattleModeDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent
    public ILinkInviteRoomInfo getRoomInfo() {
        return this.roomInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent
    public String getIntroContent() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleInviteContent.Companion.getClass();
        return (String) dataNode.get(ILinkRoomBattleInviteContent.Companion.LJI, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent
    public String getInviteTips() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleInviteContent.Companion.getClass();
        return (String) dataNode.get(ILinkRoomBattleInviteContent.Companion.LJ, null);
    }

    @Override // com.bytedance.android.livesdk.message.model.ILinkRoomBattleInviteContent
    public int getStartType() {
        FlexDataNode dataNode = getDataNode();
        ILinkRoomBattleInviteContent.Companion.getClass();
        return ((Integer) dataNode.get(ILinkRoomBattleInviteContent.Companion.LIZLLL, 0)).intValue();
    }

    public ILinkRoomBattleInviteContentFlexImpl() {
        super(Reflection.getOrCreateKotlinClass(ILinkRoomBattleInviteContent.class));
        ILinkRoomBattleInviteContent.Companion.getClass();
        this.inviterDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkRoomBattleInviteContent.Companion.LIZIZ, null);
        this.roomInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkRoomBattleInviteContent.Companion.LIZJ, null);
        this.roomBattleModeDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkRoomBattleInviteContent.Companion.LJFF, null);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ILinkRoomBattleInviteContentFlexImpl(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        ILinkRoomBattleInviteContent.Companion.getClass();
        this.inviterDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkRoomBattleInviteContent.Companion.LIZIZ, null);
        this.roomInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkRoomBattleInviteContent.Companion.LIZJ, null);
        this.roomBattleModeDelegate = new NullableCachedModelProperty<>(getDataNode(), ILinkRoomBattleInviteContent.Companion.LJFF, null);
        getDataNode().initWith(reader, ILinkRoomBattleInviteContent.Companion.LJII);
    }
}
