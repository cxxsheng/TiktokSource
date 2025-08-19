package com.bytedance.android.xrtc.host;

import X.AnonymousClass1487;
import X.AnonymousClass1494;
import X.AnonymousClass1495;
import X.AnonymousClass1496;
import X.C10LD;
import X.C10LS;
import X.C148R;
import X.C148W;
import X.C148Z;
import X.C1815160xE7;
import X.C1815220xED;
import X.C1815270xEI;
import X.C1815280xEJ;
import X.C1815410xEW;
import X.C1815440xEZ;
import X.C1825960xVX;
import X.C1ISG;
import X.C778490UYy;
import X.InterfaceC1815260xEH;
import X.InterfaceC1817030xH8;
import X.InterfaceC202538146r;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager$xrFeedShareService$1$1;
import com.bytedance.android.xrsdk.api.host.IXrFeedShareService;
import com.bytedance.android.xrsdk.api.host.IXrtcHostFeedShareComponent;
import com.bytedance.android.xrtc.host.alog.XrALogGlobal;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.Channel;
import com.ss.android.ugc.aweme.feedliveshare.api.service.FlsUIService;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService;
import com.ss.android.ugc.aweme.feedliveshare.impl.FeedLiveShareServiceImpl;
import com.ss.android.ugc.aweme.profile.model.User;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class XrFeedShareServiceImpl implements IXrFeedShareService {
    public C148W LJ;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((XrFeedShareServiceImpl$feedVoipShareService$2) new Function0<IFeedVoipShareService>() { // from class: com.bytedance.android.xrtc.host.XrFeedShareServiceImpl$feedVoipShareService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IFeedVoipShareService invoke() {
            return FeedLiveShareServiceImpl.LJIIL().LIZLLL();
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((XrFeedShareServiceImpl$flsUIService$2) new Function0<FlsUIService>() { // from class: com.bytedance.android.xrtc.host.XrFeedShareServiceImpl$flsUIService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ FlsUIService invoke() {
            return FeedLiveShareServiceImpl.LJIIL().LIZ();
        }
    });
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(100));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((XrFeedShareServiceImpl$accountService$2) new Function0<IAccountService>() { // from class: com.bytedance.android.xrtc.host.XrFeedShareServiceImpl$accountService$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ IAccountService invoke() {
            return AccountService.LIZLLL();
        }
    });
    public boolean LJFF = true;

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIILIIL() {
        LJJI().LJIIJJI();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public void onSlidingChangeEvent() {
        LJJI().onSlidingChangeEvent();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LIZLLL() {
        LJJI().LIZLLL();
        this.LJFF = false;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final boolean LJ() {
        AnonymousClass1496 anonymousClass1496LJIILL = LJJI().LJIILL();
        if (anonymousClass1496LJIILL != null) {
            anonymousClass1496LJIILL.LJ();
            return false;
        }
        return false;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final C1815410xEW LJIIIIZZ() {
        LJJI().LJIIIIZZ();
        return null;
    }

    public final IFeedVoipShareService LJJI() {
        return (IFeedVoipShareService) this.LIZ.getValue();
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final boolean LIZJ() {
        AnonymousClass1496 anonymousClass1496LJIILL = LJJI().LJIILL();
        if (anonymousClass1496LJIILL == null || !anonymousClass1496LJIILL.LIZJ()) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final Bundle LJFF() {
        Bundle bundleLJFF;
        AnonymousClass1496 anonymousClass1496LJIILL = LJJI().LJIILL();
        if (anonymousClass1496LJIILL == null || (bundleLJFF = anonymousClass1496LJIILL.LJFF()) == null) {
            return new Bundle();
        }
        return bundleLJFF;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final boolean LJI() {
        AnonymousClass1496 anonymousClass1496LJIILL = LJJI().LJIILL();
        if (anonymousClass1496LJIILL == null || !anonymousClass1496LJIILL.LJI()) {
            return false;
        }
        return true;
    }

    public final List<Aweme> LJJ() {
        AnonymousClass1496 anonymousClass1496LJIILL = LJJI().LJIILL();
        if (anonymousClass1496LJIILL != null) {
            return anonymousClass1496LJIILL.LIZ();
        }
        return null;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LIZIZ(String str) {
        LJJI().LIZIZ(str);
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJII(boolean z) {
        LJJI().LJII(z);
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIILLIIL(boolean z) {
        LJJI().LIZJ(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0xH7] */
    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIIIZ(final C1815280xEJ c1815280xEJ) {
        IFeedVoipShareService iFeedVoipShareServiceLJJI = LJJI();
        if (iFeedVoipShareServiceLJJI != 0) {
            iFeedVoipShareServiceLJJI.LJIILJJIL(new InterfaceC1817030xH8() { // from class: X.0xH7
                @Override // X.InterfaceC1817030xH8
                public final void LIZ(C20991084c event) {
                    String str;
                    Intrinsics.checkNotNullParameter(event, "event");
                    String str2 = event.LIZ;
                    switch (str2.hashCode()) {
                        case -1759387772:
                            str = "on_play_complete";
                            if (!str2.equals("on_play_complete")) {
                                return;
                            }
                            break;
                        case -1235492779:
                            str = "on_render_first_frame";
                            if (!str2.equals("on_render_first_frame")) {
                                return;
                            }
                            break;
                        case -147743171:
                            str = "on_pause_play";
                            if (!str2.equals("on_pause_play")) {
                                return;
                            }
                            break;
                        case 1067780026:
                            str = "on_play_next_video";
                            if (!str2.equals("on_play_next_video")) {
                                return;
                            }
                            break;
                        case 1101800870:
                            str = "on_resume_play";
                            if (!str2.equals("on_resume_play")) {
                                return;
                            }
                            break;
                        default:
                            return;
                    }
                    InterfaceC1815370xES interfaceC1815370xES = c1815280xEJ;
                    if (interfaceC1815370xES == null) {
                        return;
                    }
                    interfaceC1815370xES.LIZ(new C084Q(str, event.LIZIZ));
                }
            });
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIIJJI(int i) {
        C778490UYy c778490UYy = new C778490UYy();
        c778490UYy.LIZ = i;
        LJJI().LJIIJ(c778490UYy);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0xEV] */
    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIILJJIL(final C1815270xEI callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LJJI().LJFF(new InterfaceC202538146r() { // from class: X.0xEV
            @Override // X.InterfaceC202538146r
            public final void LIZ(int i) {
                callBack.LIZ(i);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.1498] */
    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIIZILJ(final C1815440xEZ callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJI().LJIIL(new AnonymousClass1487() { // from class: X.1498
            @Override // X.AnonymousClass1487
            public final void LIZ(boolean z) {
                callback.LIZ(z);
            }

            @Override // X.AnonymousClass1487
            public final void LIZIZ(Integer num) {
                callback.LIZIZ(num);
            }

            @Override // X.AnonymousClass1487
            public final void LIZLLL(int i) {
                callback.LIZLLL(i);
            }

            @Override // X.AnonymousClass1487
            public final void LJ(int i) {
                callback.LJ();
            }

            @Override // X.AnonymousClass1487
            public final void LIZJ(int i, String awemeId) {
                Intrinsics.checkNotNullParameter(awemeId, "awemeId");
                callback.LIZJ(i, awemeId);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.149C] */
    public final void LJJIFFI(final XrFeedShareSceneManager$xrFeedShareService$1$1 service) {
        Intrinsics.checkNotNullParameter(service, "service");
        LJJI().LJIIIZ(new C10LD() { // from class: X.149C
            @Override // X.C10LD
            public final boolean LIZ() {
                return service.LIZ();
            }

            @Override // X.C10LD
            public final boolean LIZIZ() {
                return service.LIZIZ();
            }

            @Override // X.C10LD
            public final View getGameListView() {
                return service.getGameListView();
            }

            @Override // X.C10LD
            public final void LIZJ(C10LS c10ls) {
                service.onClickStartFeedShare(c10ls);
            }
        });
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIIL(final C1815220xED postMan) {
        C148W c148w;
        Intrinsics.checkNotNullParameter(postMan, "postMan");
        if (this.LJ == null) {
            this.LJ = LJJI().getMessageService();
        }
        String strLIZJ = postMan.LIZJ();
        if (strLIZJ != null && (c148w = this.LJ) != null) {
            c148w.LIZJ("voip", strLIZJ, new C148Z() { // from class: X.1497
                @Override // X.C148Z
                public final void LIZ(Channel channel, String str) {
                    if (str == null) {
                        return;
                    }
                    if (channel == Channel.IM) {
                        postMan.LIZIZ(str);
                    } else {
                        postMan.LIZ(str);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LIZ(Function0 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJI().LIZ(callback, z);
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIJI(Object obj, Function1<Object, Unit> function1) {
        if (obj instanceof C10LS) {
            LJJI().LJIIZILJ((C10LS) obj, function1);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIJJ(String str, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (msg.length() == 0) {
            XrALogGlobal.LIZ.LJI("MsgLogger", "msg is empty, so return", true);
            return;
        }
        C148W messageService = LJJI().getMessageService();
        if (messageService != null) {
            messageService.LIZ(msg);
        }
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIIJ(String str, Function1 callback, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (z) {
            i = 9;
        } else {
            i = 8;
        }
        LJJI().LJIILIIL(callback, str, Integer.valueOf(i));
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIL(Bundle bundle, C1815160xE7 component, Function2 function2) {
        Fragment fragmentAsFragment;
        Intrinsics.checkNotNullParameter(component, "component");
        C148R c148rLJI = LJJI().LJI(bundle);
        if (c148rLJI != null) {
            c148rLJI.Cb(new C1ISG(component, this));
        }
        if (function2 != null) {
            String sessionId = null;
            if (c148rLJI != null) {
                fragmentAsFragment = c148rLJI.asFragment();
                sessionId = c148rLJI.getSessionId();
            } else {
                fragmentAsFragment = null;
            }
            function2.invoke(fragmentAsFragment, sessionId);
        }
        this.LJFF = true;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1494] */
    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final AnonymousClass1494 LJIJ(String str, boolean z, C1815160xE7 component, boolean z2) {
        Intrinsics.checkNotNullParameter(component, "component");
        final AnonymousClass1495 anonymousClass1495LJIILLIIL = LJJI().LJIILLIIL(str, z, z2);
        if (anonymousClass1495LJIILLIIL != null) {
            anonymousClass1495LJIILLIIL.Cb(new C1ISG(component, this));
        }
        return new InterfaceC1815260xEH() { // from class: X.1494
            @Override // X.InterfaceC1815260xEH
            public final void B0() {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    anonymousClass1495.B0();
                }
            }

            @Override // X.InterfaceC1815260xEH
            public final void H1() {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    anonymousClass1495.ld(null);
                }
            }

            @Override // X.InterfaceC1815260xEH
            public final void I1() {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    anonymousClass1495.Ym(null);
                }
            }

            @Override // X.InterfaceC1815260xEH
            public final View getVideoView() {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    return anonymousClass1495.getVideoView();
                }
                return null;
            }

            @Override // X.InterfaceC1815260xEH
            public final void F1(boolean z3) {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    anonymousClass1495.F1(z3);
                }
            }

            @Override // X.InterfaceC1815260xEH
            public final void LLLZ(boolean z3) {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    anonymousClass1495.LLLZ(z3);
                }
            }

            @Override // X.InterfaceC1815260xEH
            public final void P(boolean z3) {
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != null) {
                    anonymousClass1495.P(z3);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [X.149A] */
            /* JADX WARN: Type inference failed for: r1v3, types: [X.0xDz] */
            @Override // X.InterfaceC1815260xEH
            public final void G1(Bundle bundle, final C1815060xDx videoSizeChangeCallback, final C1815180xE9 xrFloatWindowPlayStatusCallback) {
                int i;
                Intrinsics.checkNotNullParameter(bundle, "bundle");
                Intrinsics.checkNotNullParameter(videoSizeChangeCallback, "videoSizeChangeCallback");
                Intrinsics.checkNotNullParameter(xrFloatWindowPlayStatusCallback, "xrFloatWindowPlayStatusCallback");
                if (bundle.getBoolean("is_sharing", false)) {
                    i = 9;
                } else {
                    i = 8;
                }
                bundle.putInt("room_type", i);
                AnonymousClass1495 anonymousClass1495 = anonymousClass1495LJIILLIIL;
                if (anonymousClass1495 != 0) {
                    anonymousClass1495.Mq(bundle, new InterfaceC1827580xY9() { // from class: X.0xDz
                        @Override // X.InterfaceC1827580xY9
                        public final void LIZ(boolean z3) {
                            videoSizeChangeCallback.LIZ(z3);
                        }
                    }, new C146X() { // from class: X.149A
                        @Override // X.C146X
                        public final void LIZ() {
                            xrFloatWindowPlayStatusCallback.LIZ();
                        }

                        @Override // X.C146X
                        public final void LJ() {
                            xrFloatWindowPlayStatusCallback.LJ();
                        }

                        @Override // X.C146X
                        public final void LIZJ(boolean z3) {
                            xrFloatWindowPlayStatusCallback.LIZJ(z3);
                        }

                        @Override // X.C146X
                        public final void LIZLLL(Integer num) {
                            xrFloatWindowPlayStatusCallback.LIZLLL(num);
                        }

                        @Override // X.C146X
                        public final void LIZIZ(long j, boolean z3) {
                            xrFloatWindowPlayStatusCallback.LIZIZ(j, z3);
                        }
                    });
                }
            }
        };
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIJJLI(Integer num, Integer num2, String str, Function1 function1, boolean z, boolean z2, boolean z3) {
        LJJI().LJIJJ(num, num2, str, function1, z2);
        this.LJFF = true;
    }

    @Override // com.bytedance.android.xrsdk.api.host.IXrFeedShareService
    public final void LJIILL(Fragment fragment, boolean z, IXrtcHostFeedShareComponent.TargetUserType userType, Long l, IXrtcHostFeedShareComponent.ShareFeedStatus status, boolean z2, boolean z3, int i) {
        AwemeListPanelParams.TargetUserType targetUserType;
        AwemeListPanelParams.ShareFeedStatus shareFeedStatus;
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(status, "status");
        int i2 = C1825960xVX.LIZ[userType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    targetUserType = AwemeListPanelParams.TargetUserType.Author;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                targetUserType = AwemeListPanelParams.TargetUserType.Audience;
            }
        } else {
            targetUserType = AwemeListPanelParams.TargetUserType.Anchor;
        }
        switch (C1825960xVX.LIZIZ[status.ordinal()]) {
            case 1:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.WATCHING;
                break;
            case 2:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.SHARING_RECOMMEND;
                break;
            case 3:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.SHARING_PUBLISH;
                break;
            case 4:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.SHARING_FAVORITE;
                break;
            case 5:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.SHARING_CHALLENGE_LIST;
                break;
            case 6:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.SHARING_MEDIA_LIST;
                break;
            case 7:
                shareFeedStatus = AwemeListPanelParams.ShareFeedStatus.GAMING;
                break;
            default:
                throw new NoWhenBranchMatchedException();
        }
        Object value = this.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        User curUser = ((IAccountService) value).userService().getCurUser();
        Intrinsics.checkNotNullExpressionValue(curUser, "getCurUser(...)");
        AwemeListPanelParams awemeListPanelParams = new AwemeListPanelParams(curUser, targetUserType, l, shareFeedStatus, null, i, z, 16);
        awemeListPanelParams.LJIIIIZZ = z2;
        awemeListPanelParams.LJIIIZ = z3;
        ((FlsUIService) this.LIZIZ.getValue()).LJFF(fragment, awemeListPanelParams);
    }
}
