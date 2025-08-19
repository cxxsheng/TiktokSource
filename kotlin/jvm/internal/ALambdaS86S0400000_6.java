package kotlin.jvm.internal;

import X.AbstractC293770BWq;
import X.C0A62;
import X.C0BGI;
import X.C0BVQ;
import X.C0BXO;
import X.C0BZN;
import X.C0CB7;
import X.C12M5;
import X.C19NU;
import X.C19NX;
import X.C270180Abd;
import X.C294390BZa;
import X.C295190Bas;
import X.C295780Bbp;
import X.C295800Bbr;
import X.C295830Bbu;
import X.C297010Bdo;
import X.C941030aUE;
import X.InterfaceC295530BbQ;
import X.InterfaceC295540BbR;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.BroadcastMultiCameraService;
import com.bytedance.android.live.broadcast.panel.ConnectSubDeviceDialog;
import com.bytedance.android.live.broadcast.panel.SwitchCameraViewDialog;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.presenter.BaseTalkInviteListWidgetPresenter;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUserInfo;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.livepkaudience.presenter.PkAudienceInviteListPresenter;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkMultiInviteResponse;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.diversion.DiversionAppService;
import com.ss.android.ugc.aweme.diversion.model.ComplianceInfo;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt___SequencesKt;

/* loaded from: classes52.dex */
public class ALambdaS86S0400000_6 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS86S0400000_6 aLambdaS86S0400000_6, Object obj) {
        ComplianceInfo it = (ComplianceInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (((DiversionAppService) aLambdaS86S0400000_6.l3).LIZIZ) {
            Context context = (Context) aLambdaS86S0400000_6.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("正在下载");
            sb.append(it.getDisplayName());
            DuxToast.showText(context, StringBuilderCache.release(sb));
        } else {
            C0BGI c0bgi = ((C19NX) aLambdaS86S0400000_6.l1).LJIIIIZZ;
            if (c0bgi != null) {
                c0bgi.LIZ(it, (C19NU) aLambdaS86S0400000_6.l2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS86S0400000_6 aLambdaS86S0400000_6, Object obj) {
        Set set;
        Sequence sequenceAsSequence;
        Sequence map;
        C12M5 c12m5 = (C12M5) obj;
        List<Long> invitedUserList = ((ILinkMultiInviteResponse) c12m5.LIZJ).getInvitedUserList();
        if (invitedUserList != null && (sequenceAsSequence = CollectionsKt___CollectionsKt.asSequence(invitedUserList)) != null && (map = SequencesKt___SequencesKt.map(sequenceAsSequence, AFLambdaS353S0000000_1.get$arr$(10))) != null) {
            set = SequencesKt___SequencesKt.toSet(map);
        } else {
            set = null;
        }
        List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.onEach(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence((List) aLambdaS86S0400000_6.l1), new ALambdaS890S0100000_6(set, (Set<String>) 227)), AFLambdaS358S0000000_6.get$arr$(67)));
        ((Function2) aLambdaS86S0400000_6.l0).invoke((List) aLambdaS86S0400000_6.l1, (IRoom) aLambdaS86S0400000_6.l2);
        AbstractC293770BWq abstractC293770BWq = (AbstractC293770BWq) ((BaseTalkInviteListWidgetPresenter) aLambdaS86S0400000_6.l3).LIZIZ;
        if (abstractC293770BWq != null) {
            abstractC293770BWq.Kg(list, ((ILinkMultiInviteResponse) c12m5.LIZJ).getNoticeInfoList());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS86S0400000_6 aLambdaS86S0400000_6, Object obj) {
        List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list = SequencesKt___SequencesKt.toList(SequencesKt___SequencesKt.onEach(SequencesKt___SequencesKt.filter(CollectionsKt___CollectionsKt.asSequence((List) aLambdaS86S0400000_6.l1), new ALambdaS890S0100000_6(SequencesKt___SequencesKt.toSet(SequencesKt___SequencesKt.map(CollectionsKt___CollectionsKt.asSequence(((C0A62) ((C941030aUE) obj).data).LIZ), AFLambdaS353S0000000_1.get$arr$(11))), (Set<String>) 499)), AFLambdaS358S0000000_6.get$arr$(169)));
        ((Function2) aLambdaS86S0400000_6.l0).invoke((List) aLambdaS86S0400000_6.l1, (IRoom) aLambdaS86S0400000_6.l2);
        C0BXO c0bxo = (C0BXO) ((PkAudienceInviteListPresenter) aLambdaS86S0400000_6.l3).LIZIZ;
        if (c0bxo != null) {
            c0bxo.AV(list);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S0400000_6 aLambdaS86S0400000_6, Object obj) {
        ConnectSubDeviceDialog connectSubDeviceDialog;
        C0BVQ c0bvq;
        C941030aUE c941030aUE = (C941030aUE) obj;
        SwitchCameraViewDialog switchCameraViewDialog = ((BroadcastMultiCameraService) aLambdaS86S0400000_6.l3).getSwitchCameraViewDialog();
        int i = 0;
        if ((switchCameraViewDialog == null || !switchCameraViewDialog.isShowing()) && ((connectSubDeviceDialog = ((BroadcastMultiCameraService) aLambdaS86S0400000_6.l3).getConnectSubDeviceDialog()) == null || !connectSubDeviceDialog.isShowing())) {
            if (c941030aUE != null && (c0bvq = (C0BVQ) c941030aUE.data) != null) {
                i = c0bvq.LIZ;
            }
            C0BVQ c0bvq2 = null;
            if (i > 0) {
                BroadcastMultiCameraService broadcastMultiCameraService = (BroadcastMultiCameraService) aLambdaS86S0400000_6.l3;
                Context context = (Context) aLambdaS86S0400000_6.l0;
                DataCenter dataCenter = (DataCenter) aLambdaS86S0400000_6.l1;
                Map map = (Map) aLambdaS86S0400000_6.l2;
                if (c941030aUE != null) {
                    c0bvq2 = (C0BVQ) c941030aUE.data;
                }
                broadcastMultiCameraService.setSwitchCameraViewDialog(new SwitchCameraViewDialog(context, dataCenter, map, c0bvq2));
                SwitchCameraViewDialog switchCameraViewDialog2 = ((BroadcastMultiCameraService) aLambdaS86S0400000_6.l3).getSwitchCameraViewDialog();
                if (switchCameraViewDialog2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(switchCameraViewDialog2);
                }
            } else {
                BroadcastMultiCameraService broadcastMultiCameraService2 = (BroadcastMultiCameraService) aLambdaS86S0400000_6.l3;
                Context context2 = (Context) aLambdaS86S0400000_6.l0;
                DataCenter dataCenter2 = (DataCenter) aLambdaS86S0400000_6.l1;
                Map map2 = (Map) aLambdaS86S0400000_6.l2;
                if (c941030aUE != null) {
                    c0bvq2 = (C0BVQ) c941030aUE.data;
                }
                broadcastMultiCameraService2.setConnectSubDeviceDialog(new ConnectSubDeviceDialog(context2, dataCenter2, map2, c0bvq2));
                ConnectSubDeviceDialog connectSubDeviceDialog2 = ((BroadcastMultiCameraService) aLambdaS86S0400000_6.l3).getConnectSubDeviceDialog();
                if (connectSubDeviceDialog2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(connectSubDeviceDialog2);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S0400000_6 aLambdaS86S0400000_6, Object obj) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter;
        Collection<ILinkPlayerInfoBridge> onlineUserList;
        String secUid;
        IWaitingListUserInfo waitingListUserInfo;
        IWaitingListUserInfo waitingListUserInfo2;
        View view = (View) obj;
        Intrinsics.checkNotNullParameter(view, "view");
        int linkMode = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkMode();
        if (C270180Abd.LIZ(linkMode, 4)) {
            ToastUtil.centerToast(R.string.__res_0x7f11aa96);
        } else if (C270180Abd.LIZ(linkMode, 64)) {
            ToastUtil.centerToast(R.string.__res_0x7f11a21d);
        } else {
            String str = "anchor";
            String applyReason = null;
            if (((C295780Bbp) aLambdaS86S0400000_6.l3).c == 0) {
                ILinkPlayerInfoBridge iLinkPlayerInfoBridge = (ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1;
                if (iLinkPlayerInfoBridge != null && (waitingListUserInfo2 = iLinkPlayerInfoBridge.getWaitingListUserInfo()) != null && waitingListUserInfo2.isHasExpired() && C295830Bbu.LIZ()) {
                    RxBus rxBusLIZJ = RxBus.LIZJ();
                    UserProfileEvent userProfileEvent = new UserProfileEvent(((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).getUser());
                    userProfileEvent.setClickUserPosition("pk_linked_audience");
                    userProfileEvent.setReportSource("audience_audio");
                    userProfileEvent.setReportType("data_card_linked_audience");
                    rxBusLIZJ.LIZ(userProfileEvent);
                } else {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("position", String.valueOf(((C295800Bbr) aLambdaS86S0400000_6.l2).getAdapterPosition()));
                    ((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).getPaidAmount();
                    linkedHashMap.put("paid_amount", String.valueOf(((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).getPaidAmount()));
                    TalkRoomLogUtils talkRoomLogUtils = TalkRoomLogUtils.LIZ;
                    IBaseUser user = ((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).getUser();
                    Intrinsics.checkNotNull(user);
                    String idString = user.getIdString();
                    if (!((C295780Bbp) aLambdaS86S0400000_6.l3).e) {
                        str = "administrator";
                    }
                    ILinkPlayerInfoBridge iLinkPlayerInfoBridge2 = (ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1;
                    if (iLinkPlayerInfoBridge2 != null && (waitingListUserInfo = iLinkPlayerInfoBridge2.getWaitingListUserInfo()) != null) {
                        applyReason = waitingListUserInfo.getApplyReason();
                    }
                    boolean z = !TextUtils.isEmpty(applyReason);
                    IBaseUser user2 = ((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).getUser();
                    Intrinsics.checkNotNull(user2);
                    TalkRoomLogUtils.LJJLL(talkRoomLogUtils, idString, str, null, "list", z, null, null, null, null, user2.isSubscriber(), null, linkedHashMap, 1504);
                    ((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).setHasApplied(true);
                    InterfaceC295530BbQ interfaceC295530BbQ = ((C295780Bbp) aLambdaS86S0400000_6.l3).b;
                    if (interfaceC295530BbQ != null) {
                        interfaceC295530BbQ.kF(((C295800Bbr) aLambdaS86S0400000_6.l2).getAdapterPosition(), (ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1);
                    }
                }
            } else {
                InterfaceC295540BbR.S3.getClass();
                InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
                if (interfaceC295540BbRLIZ != null && (linkUserCenter = interfaceC295540BbRLIZ.getLinkUserCenter()) != null && (onlineUserList = linkUserCenter.getOnlineUserList()) != null) {
                    IBaseUser iBaseUser = (IBaseUser) aLambdaS86S0400000_6.l0;
                    for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge3 : onlineUserList) {
                        String secUid2 = iBaseUser.getSecUid();
                        IBaseUser user3 = iLinkPlayerInfoBridge3.getUser();
                        if (user3 != null) {
                            secUid = user3.getSecUid();
                        } else {
                            secUid = null;
                        }
                        Intrinsics.areEqual(secUid2, secUid);
                    }
                }
                String idString2 = ((IBaseUser) aLambdaS86S0400000_6.l0).getIdString();
                if (idString2 != null) {
                    applyReason = idString2;
                }
                C295190Bas.LIZLLL(applyReason, "list", ((C295780Bbp) aLambdaS86S0400000_6.l3).e);
                ((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1).setHasInvited(true);
                InterfaceC295530BbQ interfaceC295530BbQ2 = ((C295780Bbp) aLambdaS86S0400000_6.l3).b;
                if (interfaceC295530BbQ2 != null) {
                    interfaceC295530BbQ2.sc((ILinkPlayerInfoBridge) aLambdaS86S0400000_6.l1);
                }
                IRoom iRoom = ((C295780Bbp) aLambdaS86S0400000_6.l3).d;
                if (iRoom != null) {
                    long id = iRoom.getId();
                    C295780Bbp c295780Bbp = (C295780Bbp) aLambdaS86S0400000_6.l3;
                    IBaseUser iBaseUser2 = (IBaseUser) aLambdaS86S0400000_6.l0;
                    HashMap map = new HashMap();
                    map.put("page", "list");
                    if (!c295780Bbp.e) {
                        str = "administrator";
                    }
                    map.put("invite_type", str);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_anchor_invite", map, IRoom.class);
                    if (c295780Bbp.e) {
                        InterfaceC295540BbR.S3.getClass();
                        InterfaceC295540BbR interfaceC295540BbRLIZ2 = C297010Bdo.LIZ();
                        if (interfaceC295540BbRLIZ2 != null) {
                            interfaceC295540BbRLIZ2.invite(id, iBaseUser2.getIdString(), iBaseUser2.getSecUid(), 1, 0L);
                        }
                    } else if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
                        C0BZN.R3.getClass();
                        C0BZN c0bznLIZ = C294390BZa.LIZ();
                        if (c0bznLIZ != null) {
                            c0bznLIZ.u1(id, iBaseUser2.getIdString(), iBaseUser2.getSecUid(), 1);
                        }
                    } else {
                        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
                            ToastUtil.centerToast(R.string.__res_0x7f118dff);
                        } else {
                            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
                        }
                        C0CB7.LJLLLL(TalkRoomOperate.INVITE);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0400000_6(DiversionAppService diversionAppService, Context context, C19NX c19nx, C19NU c19nu, int i) {
        super(1);
        this.$t = i;
        this.l3 = diversionAppService;
        this.l0 = context;
        this.l1 = c19nx;
        this.l2 = c19nu;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S0400000_6(BroadcastMultiCameraService broadcastMultiCameraService, BroadcastMultiCameraService broadcastMultiCameraService2, Context context, DataCenter dataCenter, Map<String, String> map) {
        super(1);
        this.$t = map;
        this.l3 = broadcastMultiCameraService;
        this.l0 = broadcastMultiCameraService2;
        this.l1 = context;
        this.l2 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0400000_6(C295780Bbp c295780Bbp, ILinkPlayerInfoBridge iLinkPlayerInfoBridge, C295800Bbr c295800Bbr, IBaseUser iBaseUser, int i) {
        super(1);
        this.$t = i;
        this.l3 = c295780Bbp;
        this.l1 = iLinkPlayerInfoBridge;
        this.l2 = c295800Bbr;
        this.l0 = iBaseUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S0400000_6(List list, List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list2, Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit> function2, IRoom iRoom, PkAudienceInviteListPresenter pkAudienceInviteListPresenter) {
        super(1);
        this.$t = pkAudienceInviteListPresenter;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = function2;
        this.l3 = iRoom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S0400000_6(List list, List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend> list2, Function2<? super List<? extends IMiddlewareHostSocial.InviteFriendsConfig.Friend>, ? super IRoom, Unit> function2, IRoom iRoom, BaseTalkInviteListWidgetPresenter baseTalkInviteListWidgetPresenter) {
        super(1);
        this.$t = baseTalkInviteListWidgetPresenter;
        this.l1 = list;
        this.l0 = list2;
        this.l2 = function2;
        this.l3 = iRoom;
    }
}
