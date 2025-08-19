package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2596809zn;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.liveinteract.multiscene.RoomBattleMode;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.CrossRoomLinkInviteContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightInviteContent extends FlexModelBase<ILinkRoomFightInviteContent> implements ILinkRoomFightInviteContent, InterfaceC2508409lX, C07WH {
    public static final C2596809zn Companion = new C2596809zn();
    public static final InterfaceC21248117ym<LinkRoomFightInviteContent> META;
    public static final InterfaceC21252217zR meta_cross_room_kind;
    public static final InterfaceC21252217zR meta_introduction_content;
    public static final InterfaceC21252217zR meta_invite_tips;
    public static final InterfaceC21252217zR meta_inviter;
    public static final InterfaceC21252217zR meta_inviter_room_join_status;
    public static final InterfaceC21252217zR meta_room_battle_mode;
    public static final InterfaceC21252217zR meta_room_info;

    @SerializedName("cross_room_kind")
    public int crossRoomKind;

    @SerializedName("introduction_content")
    public String introContent;

    @SerializedName("invite_tips")
    public String inviteTips;

    @SerializedName("inviter")
    public User inviter;
    public NullableCachedModelProperty<User> inviterDelegate;

    @SerializedName("room_info")
    public LinkInviteRoomInfo inviterRoomInfo;
    public NullableCachedModelProperty<LinkInviteRoomInfo> inviterRoomInfoDelegate;

    @SerializedName("inviter_room_join_status")
    public int inviterRoomJoinStatus;

    @SerializedName("room_battle_mode")
    public RoomBattleMode roomBattleMode;
    public NullableCachedModelProperty<RoomBattleMode> roomBattleModeDelegate;

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public int getCrossRoomKind() {
        return ((Integer) getDataNode().get(meta_cross_room_kind, 0)).intValue();
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public String getIntroContent() {
        return (String) getDataNode().get(meta_introduction_content, null);
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public String getInviteTips() {
        return (String) getDataNode().get(meta_invite_tips, null);
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public User getInviter() {
        return this.inviterDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public LinkInviteRoomInfo getInviterRoomInfo() {
        return this.inviterRoomInfoDelegate.getValue();
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public Integer getInviterRoomJoinStatus() {
        return (Integer) getDataNode().get(meta_inviter_room_join_status, 0);
    }

    @Override // com.bytedance.android.live.base.model.data.ILinkRoomFightInviteContent
    public RoomBattleMode getRoomBattleMode() {
        return this.roomBattleModeDelegate.getValue();
    }

    public void setCrossRoomKind(int i) {
        getDataNode().set(meta_cross_room_kind, Integer.valueOf(i));
    }

    public void setIntroContent(String str) {
        getDataNode().set(meta_introduction_content, str);
    }

    public void setInviteTips(String str) {
        getDataNode().set(meta_invite_tips, str);
    }

    public void setInviter(User user) {
        this.inviterDelegate.setValue(user);
    }

    public void setInviterRoomInfo(LinkInviteRoomInfo linkInviteRoomInfo) {
        this.inviterRoomInfoDelegate.setValue(linkInviteRoomInfo);
    }

    public void setInviterRoomJoinStatus(int i) {
        getDataNode().set(meta_inviter_room_join_status, Integer.valueOf(i));
    }

    public void setRoomBattleMode(RoomBattleMode roomBattleMode) {
        this.roomBattleModeDelegate.setValue(roomBattleMode);
    }

    public LinkRoomFightInviteContent() {
        super(ILinkRoomFightInviteContent.class);
        this.inviterDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_inviter, null);
        this.inviterRoomInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_info, null);
        this.roomBattleModeDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_mode, null);
    }

    static {
        C21247917yk c21247917yk = new C21247917yk("inviter", 1, new C21247617yh("webcast.data.User"), AFLambdaS301S0000000_5.get$arr$(3027));
        meta_inviter = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("room_info", 2, new C21247617yh("webcast.data.InviteRoomInfo"), AFLambdaS301S0000000_5.get$arr$(3029));
        meta_room_info = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("invite_tips", 3, c260390A2g, null);
        meta_invite_tips = c21247917yk3;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk4 = new C21247917yk("inviter_room_join_status", 4, c260330A2a, null);
        meta_inviter_room_join_status = c21247917yk4;
        C21247917yk c21247917yk5 = new C21247917yk("room_battle_mode", 5, new C21247617yh("webcast.data.RoomBattleMode"), AFLambdaS301S0000000_5.get$arr$(3028));
        meta_room_battle_mode = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("introduction_content", 6, c260390A2g, null);
        meta_introduction_content = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("cross_room_kind", 7, c260330A2a, null);
        meta_cross_room_kind = c21247917yk7;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk6, c21247917yk2, c21247917yk, c21247917yk4, c21247917yk7, c21247917yk5};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightInviteContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossRoomLinkInviteContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 7);
        META = new C21247817yj(LinkRoomFightInviteContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightInviteContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.inviterDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_inviter, null);
        this.inviterRoomInfoDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_info, null);
        this.roomBattleModeDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_room_battle_mode, null);
        getDataNode().initWith(reader, META);
    }
}
