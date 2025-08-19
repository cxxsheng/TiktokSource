package com.bytedance.android.livesdkapi.depend.model.live.linker;

import X.C07WH;
import X.C0A2Z;
import X.C1607280rop;
import X.C21247217yd;
import X.C21247617yh;
import X.C21247817yj;
import X.C21247917yk;
import X.C2561209u3;
import X.C260330A2a;
import X.C260390A2g;
import X.InterfaceC21248117ym;
import X.InterfaceC21252217zR;
import X.InterfaceC2508409lX;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.android.tools.pbadapter.runtime.ProtoReader;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.NullableCachedModelProperty;
import com.bytedance.tools.kcp.modelx.runtime.internal.json.FlexModelTypeAdapterFactory;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS301S0000000_5;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

@ProtoMessage("webcast.im.CrossRoomLinkReplyContent")
@JsonAdapter(FlexModelTypeAdapterFactory.class)
/* loaded from: classes51.dex */
public final class LinkRoomFightReplyContent extends FlexModelBase<ILinkRoomFightReplyContent> implements ILinkRoomFightReplyContent, InterfaceC2508409lX, C07WH {
    public static final C2561209u3 Companion = new C2561209u3();
    public static final InterfaceC21248117ym<LinkRoomFightReplyContent> META;
    public static final InterfaceC21252217zR meta_cross_room_kind;
    public static final InterfaceC21252217zR meta_cross_type;
    public static final InterfaceC21252217zR meta_follow_status;
    public static final InterfaceC21252217zR meta_guest_infos;
    public static final InterfaceC21252217zR meta_invite_source;
    public static final InterfaceC21252217zR meta_invitee_anchor_id;
    public static final InterfaceC21252217zR meta_invitee_live_room_mode;
    public static final InterfaceC21252217zR meta_invitee_open_id;
    public static final InterfaceC21252217zR meta_invitee_room_id;
    public static final InterfaceC21252217zR meta_process_info;
    public static final InterfaceC21252217zR meta_reply_open_id;
    public static final InterfaceC21252217zR meta_reply_operate;
    public static final InterfaceC21252217zR meta_reply_toast;
    public static final InterfaceC21252217zR meta_reply_type;
    public static final InterfaceC21252217zR meta_reply_user_id;

    @SerializedName("invitee_anchor_id")
    public final long _inviteeAnchorId;

    @SerializedName("invitee_open_id")
    public final String _inviteeOpenId;

    @SerializedName("reply_open_id")
    public final String _replyOpenId;

    @SerializedName("reply_user_id")
    public final long _replyUserId;

    @SerializedName("cross_room_kind")
    public final int crossRoomKind;

    @SerializedName("cross_type")
    public int crossType;

    @SerializedName("follow_status")
    public long followStatus;

    @SerializedName("guest_infos")
    public List<? extends LinkRoomFightReplyGuestInfo> guestInfos;

    @SerializedName("invite_source")
    public long inviteSource;

    @SerializedName("invitee_live_room_mode")
    public final long inviteeLiveRoomMode;

    @SerializedName("invitee_room_id")
    public long inviteeRoomId;

    @SerializedName("process_info")
    public RoomBattleProcessInfo processStatus;
    public NullableCachedModelProperty<RoomBattleProcessInfo> processStatusDelegate;

    @SerializedName("reply_operate")
    public int replyOperate;

    @SerializedName("reply_toast")
    public String replyToast;

    @SerializedName("reply_type")
    public int replyType;

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public Integer getCrossRoomKind() {
        return (Integer) getDataNode().get(meta_cross_room_kind, 0);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public int getCrossType() {
        return ((Integer) getDataNode().get(meta_cross_type, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public long getFollowStatus() {
        return ((Long) getDataNode().get(meta_follow_status, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public long getInviteSource() {
        return ((Long) getDataNode().get(meta_invite_source, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public Long getInviteeLiveRoomMode() {
        return (Long) getDataNode().get(meta_invitee_live_room_mode, 0L);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public long getInviteeRoomId() {
        return ((Long) getDataNode().get(meta_invitee_room_id, 0L)).longValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public RoomBattleProcessInfo getProcessStatus() {
        return this.processStatusDelegate.getValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public int getReplyOperate() {
        return ((Integer) getDataNode().get(meta_reply_operate, 0)).intValue();
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public String getReplyToast() {
        return (String) getDataNode().get(meta_reply_toast, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public int getReplyType() {
        return ((Integer) getDataNode().get(meta_reply_type, 0)).intValue();
    }

    public final long get_inviteeAnchorId() {
        return ((Long) getDataNode().get(meta_invitee_anchor_id, 0L)).longValue();
    }

    public final String get_inviteeOpenId() {
        return (String) getDataNode().get(meta_invitee_open_id, "");
    }

    public final String get_replyOpenId() {
        return (String) getDataNode().get(meta_reply_open_id, "");
    }

    public final long get_replyUserId() {
        return ((Long) getDataNode().get(meta_reply_user_id, 0L)).longValue();
    }

    public void setCrossType(int i) {
        getDataNode().set(meta_cross_type, Integer.valueOf(i));
    }

    public void setFollowStatus(long j) {
        getDataNode().set(meta_follow_status, Long.valueOf(j));
    }

    public void setGuestInfos(List<? extends LinkRoomFightReplyGuestInfo> list) {
        getDataNode().set(meta_guest_infos, list);
    }

    public void setInviteSource(long j) {
        getDataNode().set(meta_invite_source, Long.valueOf(j));
    }

    public void setInviteeRoomId(long j) {
        getDataNode().set(meta_invitee_room_id, Long.valueOf(j));
    }

    public void setProcessStatus(RoomBattleProcessInfo roomBattleProcessInfo) {
        this.processStatusDelegate.setValue(roomBattleProcessInfo);
    }

    public void setReplyOperate(int i) {
        getDataNode().set(meta_reply_operate, Integer.valueOf(i));
    }

    public void setReplyToast(String str) {
        getDataNode().set(meta_reply_toast, str);
    }

    public void setReplyType(int i) {
        getDataNode().set(meta_reply_type, Integer.valueOf(i));
    }

    public LinkRoomFightReplyContent() {
        super(ILinkRoomFightReplyContent.class);
        this.processStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_process_info, null);
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public List<LinkRoomFightReplyGuestInfo> getGuestInfos() {
        return (List) getDataNode().get(meta_guest_infos, new ArrayList());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public String getInviteeAnchorId() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_inviteeAnchorId()), get_inviteeOpenId());
    }

    @Override // com.bytedance.android.livesdkapi.depend.model.live.linker.ILinkRoomFightReplyContent
    public String getReplyUserId() {
        return UserIdCompat.Companion.userId(Long.valueOf(get_replyUserId()), get_replyOpenId());
    }

    static {
        C0A2Z c0a2z = C0A2Z.LIZJ;
        C21247917yk c21247917yk = new C21247917yk("invitee_anchor_id", 5, c0a2z, null);
        meta_invitee_anchor_id = c21247917yk;
        C21247917yk c21247917yk2 = new C21247917yk("reply_user_id", 8, c0a2z, null);
        meta_reply_user_id = c21247917yk2;
        C260390A2g c260390A2g = C260390A2g.LIZJ;
        C21247917yk c21247917yk3 = new C21247917yk("invitee_open_id", 5000, c260390A2g, null);
        meta_invitee_open_id = c21247917yk3;
        C21247917yk c21247917yk4 = new C21247917yk("reply_open_id", 5001, c260390A2g, null);
        meta_reply_open_id = c21247917yk4;
        C260330A2a c260330A2a = C260330A2a.LIZJ;
        C21247917yk c21247917yk5 = new C21247917yk("reply_type", 1, c260330A2a, null);
        meta_reply_type = c21247917yk5;
        C21247917yk c21247917yk6 = new C21247917yk("invitee_room_id", 2, c0a2z, null);
        meta_invitee_room_id = c21247917yk6;
        C21247917yk c21247917yk7 = new C21247917yk("follow_status", 6, c0a2z, null);
        meta_follow_status = c21247917yk7;
        C21247917yk c21247917yk8 = new C21247917yk("invite_source", 7, c0a2z, null);
        meta_invite_source = c21247917yk8;
        C21247917yk c21247917yk9 = new C21247917yk("cross_type", 3, c260330A2a, null);
        meta_cross_type = c21247917yk9;
        C21247917yk c21247917yk10 = new C21247917yk("guest_infos", 4, new C1607280rop(new C21247617yh("webcast.data.CrossRoomLinkReplyGuestInfo")), AFLambdaS301S0000000_5.get$arr$(3030));
        meta_guest_infos = c21247917yk10;
        C21247917yk c21247917yk11 = new C21247917yk("reply_toast", 9, c260390A2g, null);
        meta_reply_toast = c21247917yk11;
        C21247917yk c21247917yk12 = new C21247917yk("reply_operate", 10, c260330A2a, null);
        meta_reply_operate = c21247917yk12;
        C21247917yk c21247917yk13 = new C21247917yk("process_info", 11, new C21247617yh("webcast.data.RoomBattleProcessInfo"), AFLambdaS301S0000000_5.get$arr$(3031));
        meta_process_info = c21247917yk13;
        C21247917yk c21247917yk14 = new C21247917yk("cross_room_kind", 12, c260330A2a, null);
        meta_cross_room_kind = c21247917yk14;
        C21247917yk c21247917yk15 = new C21247917yk("invitee_live_room_mode", 13, c0a2z, null);
        meta_invitee_live_room_mode = c21247917yk15;
        int i = 0;
        InterfaceC21252217zR[] interfaceC21252217zRArr = {c21247917yk3, c21247917yk, c21247917yk8, c21247917yk9, c21247917yk2, c21247917yk15, c21247917yk7, c21247917yk6, c21247917yk5, c21247917yk14, c21247917yk4, c21247917yk13, c21247917yk11, c21247917yk12, c21247917yk10};
        AObjectS332S0100000_43 aObjectS332S0100000_43LIZIZ = C21247217yd.LIZIZ(Reflection.getOrCreateKotlinClass(LinkRoomFightReplyContent.class));
        C21247617yh c21247617yh = new C21247617yh("webcast.im.CrossRoomLinkReplyContent");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        do {
            InterfaceC21252217zR interfaceC21252217zR = interfaceC21252217zRArr[i];
            if (interfaceC21252217zR instanceof C21247917yk) {
                arrayList2.add(interfaceC21252217zR);
            }
            i++;
        } while (i < 15);
        META = new C21247817yj(LinkRoomFightReplyContent.class, c21247617yh, arrayList, arrayList2, aObjectS332S0100000_43LIZIZ);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public LinkRoomFightReplyContent(ProtoReader reader) {
        this();
        Intrinsics.checkNotNullParameter(reader, "reader");
        this.processStatusDelegate = new NullableCachedModelProperty<>(getDataNode(), (C21247917yk) meta_process_info, null);
        getDataNode().initWith(reader, META);
    }
}
