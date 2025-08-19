package com.bytedance.android.livesdk.revenue.service.interact;

import X.AbstractC1487150oh4;
import X.AnonymousClass1752;
import X.C04YE;
import X.C0BHE;
import X.C0C3E;
import X.C0C3F;
import X.C0C3I;
import X.C0C6R;
import X.C0C7H;
import X.C0C8L;
import X.C0CBI;
import X.C0CLP;
import X.C0QIV;
import X.C1460060nzN;
import X.C1486680ogJ;
import X.C1487240ohD;
import X.C1487260ohF;
import X.C1487350ohO;
import X.C15979067i;
import X.C1647320srP;
import X.C20993716yq;
import X.C210137174y;
import X.C210138174z;
import X.C210139175a;
import X.C292570BSa;
import X.C304610Bq4;
import X.C316830CNi;
import X.C406270Fpe;
import X.C647580PLl;
import X.C658270Pl8;
import X.C671850QGu;
import X.InterfaceC1487270ohG;
import X.InterfaceC1487320ohL;
import X.InterfaceC15980067j;
import X.InterfaceC1642340sjN;
import X.InterfaceC1644660sn7;
import X.InterfaceC20938116ps;
import X.InterfaceC267380ATd;
import X.InterfaceC271210AdI;
import X.InterfaceC304490Bps;
import X.InterfaceC306210Bse;
import X.InterfaceC308310Bw2;
import X.InterfaceC308780Bwn;
import X.InterfaceC309000Bx9;
import X.InterfaceC639450Ovs;
import X.InterfaceC671650QGa;
import Y.AConsumerS117S0100000_30;
import Y.AOSubscribeS775S0100000_30;
import Y.AObjectS180S0100000_43;
import android.content.Context;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.pushstream.IPushStreamService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.asr.GiftSpeechSdkManager;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.avframework.livestreamv2.ILiveStream;
import com.ss.avframework.livestreamv2.core.LiveCore;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.nio.Buffer;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes25.dex */
public final class RevInteractServiceImpl extends AbstractC1487150oh4<IInteractService> implements InterfaceC20938116ps {
    public final Map<Observer<?>, Disposable> b;
    public final Lazy c;
    public final Lazy d;
    public final Map<InterfaceC1487270ohG, ILiveStream.IAudioFrameAvailableListener> e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.AbstractC1487150oh4, X.AbstractC1487140oh3
    /* renamed from: LJIIJJI, reason: merged with bridge method [inline-methods] */
    public final IInteractService LJIIIZ() {
        return (IInteractService) super.LJIIIZ();
    }

    @Override // X.InterfaceC20938116ps
    public final void multiAnchorLoadVideoTalk() {
        LJIIIZ().multiAnchorLoadVideoTalk();
    }

    @Override // X.InterfaceC20938116ps
    public final void multiAnchorUnloadVideoTalk() {
        LJIIIZ().multiAnchorUnloadVideoTalk();
    }

    @Override // X.C07VH
    public final void onStop() {
        ((LinkedHashMap) this.e).clear();
    }

    @Override // X.InterfaceC20938116ps
    public final void pkInviteFailLoadWidget() {
        LJIIIZ().pkInviteFailLoadWidget();
    }

    @Override // X.InterfaceC20938116ps
    public final void pkInviteUnloadWidget() {
        LJIIIZ().pkInviteUnloadWidget();
    }

    @Override // X.InterfaceC20938116ps
    public final boolean Cc1() {
        return C0C7H.LJIIJ().LJIIL();
    }

    @Override // X.InterfaceC20938116ps
    public final InterfaceC1642340sjN Kb1() {
        return (InterfaceC1642340sjN) this.d.getValue();
    }

    @Override // X.InterfaceC20938116ps
    public final InterfaceC1644660sn7 dO0() {
        return (InterfaceC1644660sn7) this.c.getValue();
    }

    @Override // X.InterfaceC20938116ps
    public final boolean dynamicFromAudience() {
        return LJIIIZ().dynamicFromAudience();
    }

    @Override // X.InterfaceC20938116ps
    public final void ek() {
        RxBus.LIZJ().LIZ(new C304610Bq4(19));
    }

    @Override // X.InterfaceC20938116ps
    public final String getCurrentFunctionType() {
        String currentFunctionType = LJIIIZ().getCurrentFunctionType();
        if (currentFunctionType == null) {
            return "";
        }
        return currentFunctionType;
    }

    @Override // X.InterfaceC20938116ps
    public final int getCurrentScene() {
        return LJIIIZ().getCurrentScene();
    }

    @Override // X.InterfaceC20938116ps
    public final String getFunctionTypeForLog() {
        String functionTypeForLog = LJIIIZ().getFunctionTypeForLog();
        Intrinsics.checkNotNullExpressionValue(functionTypeForLog, "getFunctionTypeForLog(...)");
        return functionTypeForLog;
    }

    @Override // X.InterfaceC20938116ps
    public final String getLinkConnectionType() {
        String linkConnectionType = LJIIIZ().getLinkConnectionType();
        Intrinsics.checkNotNullExpressionValue(linkConnectionType, "getLinkConnectionType(...)");
        return linkConnectionType;
    }

    @Override // X.InterfaceC20938116ps
    public final String getLiveTypeForLog() {
        String liveTypeForLog = LJIIIZ().getLiveTypeForLog();
        Intrinsics.checkNotNullExpressionValue(liveTypeForLog, "getLiveTypeForLog(...)");
        return liveTypeForLog;
    }

    @Override // X.InterfaceC20938116ps
    public final int getMultiInteractMode() {
        return LJIIIZ().getMultiInteractMode();
    }

    @Override // X.InterfaceC20938116ps
    public final int getMultiLinkScene() {
        return LJIIIZ().getMultiLinkScene();
    }

    @Override // X.InterfaceC20938116ps
    public final boolean isAudienceLinkEngineOn() {
        return LJIIIZ().isAudienceLinkEngineOn();
    }

    @Override // X.InterfaceC20938116ps
    public final int xI0() {
        return LJIIIZ().getCurrentUiLayout();
    }

    @Override // X.InterfaceC20938116ps
    public final C0C6R AY() {
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = LJIIIZ().teamFightService();
        if (interfaceC308780BwnTeamFightService != null) {
            return new C0C6R(interfaceC308780BwnTeamFightService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C1487260ohF CG() {
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService = LJIIIZ().linkRoomFightService();
        if (interfaceC308310Bw2LinkRoomFightService != null) {
            return new C1487260ohF(interfaceC308310Bw2LinkRoomFightService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final void CM() {
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_online_changed_list", new ArrayList());
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void Mg() {
        C0C3E c0c3eLIZ;
        if (LJIIIZ().getLinkMultiOutService() != null && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
            c0c3eLIZ.Mg();
        }
    }

    @Override // X.InterfaceC20938116ps
    public final C1647320srP RX0() {
        InterfaceC306210Bse interfaceC306210BseGuestBattleService = LJIIIZ().guestBattleService();
        if (interfaceC306210BseGuestBattleService != null) {
            return new C1647320srP(interfaceC306210BseGuestBattleService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C1460060nzN getAdventureService() {
        InterfaceC267380ATd adventureService = LJIIIZ().getAdventureService();
        if (adventureService != null) {
            return new C1460060nzN(adventureService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C1487350ohO getAudioTalkService() {
        C0C3I audioTalkService = LJIIIZ().getAudioTalkService();
        Intrinsics.checkNotNullExpressionValue(audioTalkService, "getAudioTalkService(...)");
        return new C1487350ohO(audioTalkService);
    }

    public final DataCenter getDataCenter() {
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C1486680ogJ.LIZJ(C15979067i.LIZ(), InterfaceC1487320ohL.class);
        if (interfaceC1487320ohL != null) {
            return interfaceC1487320ohL.getDataCenter();
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C671850QGu getInteractAnimationService() {
        InterfaceC671650QGa interactAnimationService = LJIIIZ().getInteractAnimationService();
        if (interactAnimationService != null) {
            return new C671850QGu(interactAnimationService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C0QIV getInteractAudienceService() {
        InterfaceC271210AdI interactAudienceService = LJIIIZ().getInteractAudienceService();
        if (interactAudienceService != null) {
            return new C0QIV(interactAudienceService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C210138174z getRadioLinkService() {
        AnonymousClass1752 radioLinkService = LJIIIZ().getRadioLinkService();
        if (radioLinkService != null) {
            return new C210138174z(radioLinkService);
        }
        return null;
    }

    @Override // X.InterfaceC20938116ps
    public final C210137174y nj() {
        C0C3F videoTalkService = LJIIIZ().getVideoTalkService();
        if (videoTalkService != null) {
            return new C210137174y(videoTalkService);
        }
        return null;
    }

    public RevInteractServiceImpl() {
        super(AFLambdaS328S0000000_30.get$arr$(449));
        this.b = new LinkedHashMap();
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(451));
        this.d = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(450));
        this.e = new LinkedHashMap();
    }

    @Override // X.InterfaceC20938116ps
    public final int kw() {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserInfoCenter = LJIIIZ().getLinkUserInfoCenter();
        if (linkUserInfoCenter != null) {
            List<T> onlineUserList = new C1487240ohD(linkUserInfoCenter).LIZ.getOnlineUserList();
            Intrinsics.checkNotNullExpressionValue(onlineUserList, "getOnlineUserList(...)");
            return onlineUserList.size();
        }
        return 0;
    }

    @Override // X.InterfaceC20938116ps
    public final C316830CNi getData() {
        C0CBI anchorRtcManager;
        C0CLP c0clpLJ;
        C20993716yq c20993716yq;
        LJIIIZ().getLinkMultiOutService().getClass();
        InterfaceC304490Bps.O3.getClass();
        InterfaceC304490Bps interfaceC304490BpsLIZ = C0C8L.LIZ();
        C20993716yq c20993716yq2 = null;
        if (interfaceC304490BpsLIZ == null || (anchorRtcManager = interfaceC304490BpsLIZ.getAnchorRtcManager()) == null || (c0clpLJ = anchorRtcManager.LJ()) == null) {
            return null;
        }
        Client client = c0clpLJ.LIZ;
        if (client != null) {
            c20993716yq = new C20993716yq(client);
        } else {
            c20993716yq = null;
        }
        boolean z = c0clpLJ.LIZIZ;
        C406270Fpe c406270Fpe = new C406270Fpe(c0clpLJ.LIZJ);
        LiveCore liveCore = c0clpLJ.LIZLLL;
        if (liveCore != null) {
            c20993716yq2 = new C20993716yq(liveCore);
        }
        return new C316830CNi(c20993716yq, z, c406270Fpe, c20993716yq2, c0clpLJ.LJ);
    }

    @Override // X.InterfaceC20938116ps
    public final List<C647580PLl> getOnlineList() {
        List<ILinkPlayerInfoBridge> list;
        String idString;
        DataCenter dataCenter = getDataCenter();
        if (dataCenter != null && (list = (List) dataCenter.get("data_online_changed_list", (String) CollectionsKt__CollectionsKt.emptyList())) != null) {
            ArrayList arrayList = new ArrayList();
            for (ILinkPlayerInfoBridge iLinkPlayerInfoBridge : list) {
                IBaseUser user = iLinkPlayerInfoBridge.getUser();
                if (user != null && (idString = user.getIdString()) != null) {
                    arrayList.add(new C647580PLl(idString, iLinkPlayerInfoBridge.getFanTicketDisplayStr()));
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC20938116ps
    public final boolean a90(List<Integer> playModes) {
        Intrinsics.checkNotNullParameter(playModes, "playModes");
        return LinkMicPlayMode.haveDynamicLayoutPlayMode(playModes);
    }

    @Override // X.InterfaceC20938116ps
    public final String changeMode2String(int i) {
        String strChangeMode2String = LJIIIZ().changeMode2String(i);
        if (strChangeMode2String == null) {
            return "";
        }
        return strChangeMode2String;
    }

    @Override // X.InterfaceC20938116ps
    public final boolean isMicRoomHost(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        return LJIIIZ().isMicRoomHost(uid);
    }

    @Override // X.InterfaceC20938116ps
    public final boolean ul0(IRoom iRoom) {
        Intrinsics.checkNotNull(iRoom, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.live.Room");
        return LinkMicPlayMode.isEqualOnVoice(iRoom);
    }

    @Override // X.InterfaceC20938116ps
    public final void SV(int i) {
        C210139175a.LIZ().LJI(i | ((InterfaceC20938116ps) C658270Pl8.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode());
    }

    @Override // X.InterfaceC20938116ps
    public final boolean pD(C04YE callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        return LJIIIZ().enableVideoChorus(Boolean.FALSE, 1, "pk_icon", callback);
    }

    public final LiveCore LJIIJ(boolean z) {
        InterfaceC639450Ovs pushLiveStream;
        LiveCore liveCore;
        LiveCore liveCore2 = LJIIIZ().getLiveCore(z);
        if (liveCore2 == null) {
            IPushStreamService iPushStreamService = (IPushStreamService) ServiceManager.getService(IPushStreamService.class);
            if (iPushStreamService == null || (pushLiveStream = iPushStreamService.getPushLiveStream()) == null || (liveCore = pushLiveStream.getLiveCore()) == null) {
                InterfaceC639450Ovs guestRtcLiveStream = LJIIIZ().getGuestRtcLiveStream();
                if (guestRtcLiveStream == null) {
                    return null;
                }
                return guestRtcLiveStream.getLiveCore();
            }
            return liveCore;
        }
        return liveCore2;
    }

    @Override // X.InterfaceC20938116ps
    public final void hV0(AObjectS180S0100000_43 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        DataCenter dataCenter = getDataCenter();
        if (dataCenter == null) {
            return;
        }
        this.b.put(observer, Observable.create(new AOSubscribeS775S0100000_30(dataCenter, 7)).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15((Observer) observer, (Observer<List<C647580PLl>>) 730), 550)));
    }

    @Override // X.InterfaceC20938116ps
    public final void o5(Map<String, String> params) {
        Intrinsics.checkNotNullParameter(params, "params");
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleContext();
        if (interfaceC309000Bx9GuestBattleContext != null && interfaceC309000Bx9GuestBattleContext.k3()) {
            params.put("compete_mode", String.valueOf(interfaceC309000Bx9GuestBattleContext.IO0()));
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void w70(AObjectS180S0100000_43 observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (this.b.containsKey(observer)) {
            Disposable disposable = (Disposable) ((LinkedHashMap) this.b).get(observer);
            if (disposable != null) {
                disposable.dispose();
            }
            this.b.remove(observer);
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void Nd1(boolean z, InterfaceC1487270ohG listener) {
        LiveCore liveCoreLJIIJ;
        Intrinsics.checkNotNullParameter(listener, "listener");
        ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListenerRemove = this.e.remove(listener);
        if (iAudioFrameAvailableListenerRemove != null && (liveCoreLJIIJ = LJIIJ(z)) != null) {
            liveCoreLJIIJ.removeAudioFrameAvailableListener(iAudioFrameAvailableListenerRemove);
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void bc(int i, boolean z) {
        C0C3E c0c3eLIZ;
        if (LJIIIZ().getLinkMultiOutService() != null && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
            c0c3eLIZ.bc(i, z);
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void wL0(boolean z, final GiftSpeechSdkManager listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ILiveStream.IAudioFrameAvailableListener iAudioFrameAvailableListener = new ILiveStream.IAudioFrameAvailableListener() { // from class: X.0ohE
            @Override // com.ss.avframework.livestreamv2.ILiveStream.IAudioFrameAvailableListener
            public final void onAudioFrameAvailable(Buffer buffer, int i, int i2, int i3, long j) {
                listener.LIZ(j, buffer, i2);
            }
        };
        this.e.put(listener, iAudioFrameAvailableListener);
        LiveCore liveCoreLJIIJ = LJIIJ(z);
        if (liveCoreLJIIJ != null) {
            liveCoreLJIIJ.addAudioFrameAvailableListener(iAudioFrameAvailableListener);
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void y9(int i, boolean z) {
        C0C3E c0c3eLIZ;
        if (LJIIIZ().getLinkMultiOutService() != null && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
            c0c3eLIZ.y9(i, z);
        }
    }

    @Override // X.InterfaceC20938116ps
    public final String getDisplayTicketStr(long j, List<Long> list, String str, String str2) {
        return LJIIIZ().getDisplayTicketStr(j, list, str, str2);
    }

    @Override // X.InterfaceC20938116ps
    public final void T(long j, String toUserId, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(toUserId, "toUserId");
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        C0BHE interactiveSongService = LJIIIZ().getInteractiveSongService();
        if (interactiveSongService != null) {
            interactiveSongService.T(j, toUserId, TypeIntrinsics.asMutableMap(logMap), z);
        }
    }

    @Override // X.InterfaceC20938116ps
    public final void showLynxGuestContributionRankList(Context context, IBaseUser user, IRoom room, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(room, "room");
        LJIIIZ().showLynxGuestContributionRankList(context, user, room, map);
    }
}
