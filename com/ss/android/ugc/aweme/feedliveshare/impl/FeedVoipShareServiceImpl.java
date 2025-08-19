package com.ss.android.ugc.aweme.feedliveshare.impl;

import X.AnonymousClass1471;
import X.AnonymousClass1477;
import X.AnonymousClass1478;
import X.AnonymousClass1479;
import X.AnonymousClass1495;
import X.AnonymousClass1496;
import X.AnonymousClass1498;
import X.C01LR;
import X.C0UZ1;
import X.C1095880eVz;
import X.C10LA;
import X.C10LD;
import X.C10LK;
import X.C10LS;
import X.C10W6;
import X.C146T;
import X.C146V;
import X.C147C;
import X.C147D;
import X.C147E;
import X.C147M;
import X.C147O;
import X.C147P;
import X.C147Q;
import X.C147S;
import X.C147V;
import X.C148R;
import X.C148W;
import X.C149C;
import X.C14K1;
import X.C14K3;
import X.C1681580tkf;
import X.C1681600tkh;
import X.C1690690tzM;
import X.C1815400xEV;
import X.C1817020xH7;
import X.C20167713ou;
import X.C20167913ow;
import X.C202472144d;
import X.C202483144o;
import X.C202522146b;
import X.C202551147e;
import X.C202558147l;
import X.C778490UYy;
import X.InterfaceC202538146r;
import X.InterfaceC202542146v;
import X.InterfaceC202552147f;
import X.InterfaceC202573148a;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feedliveshare.api.model.AwemeListPanelParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareAwemeSimpleInfo;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareRoomParams;
import com.ss.android.ugc.aweme.feedliveshare.api.model.FeedShareRoomUpdateAction;
import com.ss.android.ugc.aweme.feedliveshare.api.model.ScreenChangedEvent;
import com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService;
import com.ss.android.ugc.aweme.feedliveshare.sync.notifier.OperatorSyncNotifier;
import com.ss.android.ugc.aweme.feedliveshare.sync.synchronizer.BizMsgSynchronizer;
import com.ss.android.ugc.aweme.feedliveshare.ui.FeedVoipShareFragment;
import com.ss.android.ugc.aweme.feedliveshare.viewmodel.FeedShareCommandViewModel;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.IPlayerManager;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FeedVoipShareServiceImpl implements IFeedVoipShareService {
    public static FeedVoipShareFragment LIZIZ;
    public static C202522146b LIZJ;
    public static C10LD LIZLLL;
    public static final FeedVoipShareServiceImpl LIZ = new FeedVoipShareServiceImpl();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(475));

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final IInterceptor LJIJI() {
        return C14K3.a;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final C148W getMessageService() {
        return C147E.a;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final Fragment LJIJ() {
        FeedVoipShareFragment feedVoipShareFragment = LIZIZ;
        if (feedVoipShareFragment == null) {
            return null;
        }
        return feedVoipShareFragment;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public void onSlidingChangeEvent() {
        FeedVoipShareFragment feedVoipShareFragment = LIZIZ;
        if (feedVoipShareFragment != null) {
            feedVoipShareFragment.onSlidingChangeEvent();
        }
    }

    public static boolean LJIJJLI() {
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && !anonymousClass1478.LJJIIJ()) {
            return true;
        }
        return false;
    }

    public static boolean LJIL() {
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null && anonymousClass1478.LJJIIJ()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final boolean LJ() {
        if (!LJIJJLI() && !LJIL()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final AnonymousClass1496 LJIILL() {
        return (C147V) LJ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIIIZZ() {
        new C01LR(0);
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        Integer.valueOf(AnonymousClass1477.j);
        if (anonymousClass1477.LJIIIIZZ()) {
            C10W6.LIZJ().getUid();
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIJJI() {
        FeedVoipShareFragment feedVoipShareFragment = LIZIZ;
        if (feedVoipShareFragment != null) {
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            AnonymousClass1479 anonymousClass1479 = feedVoipShareFragment.M;
            anonymousClass1479.getFeedContext();
            anonymousClass1479.feedPlayerContext().LJFF();
            feedVoipShareFragment.M.getFeedContext();
            AnonymousClass1477.B = !r0.feedPlayerContext().LJIJJ();
            AnonymousClass1479 anonymousClass14792 = feedVoipShareFragment.M;
            anonymousClass14792.getFeedContext();
            AnonymousClass1477.C = anonymousClass14792.feedPlayerContext().LJII();
            AnonymousClass1477.z = feedVoipShareFragment.M.getCurIndex();
        }
        LIZIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZLLL() {
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("thread: ");
        sb.append(ThreadMethodProxy.currentThread());
        sb.append("-stopFeedLifeCycle sessionId = ");
        sb.append(AnonymousClass1477.b);
        C147P.LIZ("FeedShareLifeCycle", StringBuilderCache.release(sb));
        AnonymousClass1478 anonymousClass1478 = AnonymousClass1477.f4144t;
        if (anonymousClass1478 != null) {
            anonymousClass1478.LJJ(false, 12, AnonymousClass1477.w);
        }
        AnonymousClass1478 anonymousClass14782 = AnonymousClass1477.f4144t;
        if (anonymousClass14782 != null) {
            anonymousClass14782.LJJ(false, 14, AnonymousClass1477.y);
        }
        AnonymousClass1477.x = false;
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        if (iPlayerManager != null) {
            iPlayerManager.stopPlay();
        }
        IPlayerManager iPlayerManager2 = C1681600tkh.LIZ;
        if (iPlayerManager2 != null) {
            iPlayerManager2.release();
        }
        C1681600tkh.LIZ = null;
        AnonymousClass1477.B = false;
        AnonymousClass1477.p = null;
        AnonymousClass1477.b = null;
        AnonymousClass1477.e = null;
        C147C c147c = AnonymousClass1477.f;
        if (c147c != null) {
            AnonymousClass1471.LIZ(c147c, null);
            c147c.a = false;
            c147c.b = null;
            ((LinkedHashMap) c147c.g).clear();
            c147c.d = null;
            c147c.c = null;
            C147Q.LIZIZ = false;
            C147Q.LIZJ = null;
            C147Q.LIZ = null;
            C147P.LIZLLL("times -- reset");
            C147Q.LIZLLL = 0L;
            C147Q.LJ = 0L;
            C147Q.LJFF = 0L;
            C147M c147m = c147c.e;
            if (c147m != null) {
                AnonymousClass1471.LIZ(c147m, null);
                Map<Integer, Runnable> map = c147m.d;
                if (map != null) {
                    ((LinkedHashMap) map).clear();
                }
                Map<Integer, Long> map2 = c147m.e;
                if (map2 != null) {
                    ((LinkedHashMap) map2).clear();
                }
                c147m.c = null;
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = c147m.b;
                if (pthreadHandlerThreadV2 != null) {
                    pthreadHandlerThreadV2.quit();
                }
            }
            c147c.e = null;
            C202551147e c202551147e = c147c.f;
            if (c202551147e != null) {
                String simpleName = C202551147e.class.getSimpleName();
                Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                C147P.LIZ(simpleName, "clear()");
                c202551147e.LIZ = null;
            }
            C147E c147e = C147E.a;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(AnonymousClass1477.LIZLLL());
            sb2.append('_');
            sb2.append(AnonymousClass1477.b);
            c147e.LIZLLL(StringBuilderCache.release(sb2));
            C147P.a = null;
        }
        AnonymousClass1477.h = null;
        AnonymousClass1477.d = 0;
        AnonymousClass1477.g = null;
        AnonymousClass1477.o = null;
        AnonymousClass1477.f = null;
        AnonymousClass1477.A = false;
        AnonymousClass1477.z = 0;
        AnonymousClass1477.s = null;
        AnonymousClass1477.f4144t = null;
        AnonymousClass1477.D = AwemeListPanelParams.ShareFeedStreamType.RECOMMEND;
        AnonymousClass1477.G.clear();
        BizMsgSynchronizer bizMsgSynchronizer = AnonymousClass1477.f4143m;
        if (bizMsgSynchronizer != null) {
            bizMsgSynchronizer.LJIIJJI();
        }
        AnonymousClass1477.f4143m = null;
        AnonymousClass1477.u = null;
        AnonymousClass1477.l = null;
        AnonymousClass1477.c = null;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIIZ(C149C c149c) {
        LIZLLL = c149c;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZIZ(String str) {
        C14K1.a.getClass();
        C14K1.f = str;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJFF(C1815400xEV callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.q = callback;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIL(AnonymousClass1498 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.r = callback;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIILJJIL(C1817020xH7 videoOperationCallback) {
        Intrinsics.checkNotNullParameter(videoOperationCallback, "videoOperationCallback");
        FeedVoipShareFragment feedVoipShareFragment = LIZIZ;
        if (feedVoipShareFragment != null) {
            feedVoipShareFragment.getClass();
            feedVoipShareFragment.M.b2 = videoOperationCallback;
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJII(boolean z) {
        FeedVoipShareFragment feedVoipShareFragment = LIZIZ;
        if (feedVoipShareFragment != null) {
            Aweme currentAweme = feedVoipShareFragment.M.getCurrentAweme();
            boolean z2 = false;
            if (currentAweme != null && currentAweme.isCopyRightLongVideo() && z) {
                z2 = true;
            }
            String currentAwemeId = feedVoipShareFragment.M.getCurrentAwemeId();
            Intrinsics.checkNotNullExpressionValue(currentAwemeId, "getCurrentAwemeId(...)");
            EventBusWrapper.post(new ScreenChangedEvent(currentAwemeId, !z2));
            C1681580tkf c1681580tkf = feedVoipShareFragment.y.LIZIZ;
            if (c1681580tkf != null) {
                c1681580tkf.LJJJJ();
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIJ(C778490UYy flsUser) {
        BizMsgSynchronizer bizMsgSynchronizer;
        Intrinsics.checkNotNullParameter(flsUser, "flsUser");
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        int i = flsUser.LIZ;
        if (i == FeedShareRoomUpdateAction.LEAVE_ROOM.getValue()) {
            EventBusWrapper.post(new C0UZ1(flsUser));
        } else {
            if (i != FeedShareRoomUpdateAction.SWITCH_ON_THE_CALL.getValue() || (bizMsgSynchronizer = AnonymousClass1477.f4143m) == null || !(bizMsgSynchronizer.LIZIZ instanceof OperatorSyncNotifier)) {
                return;
            }
            bizMsgSynchronizer.LJIILJJIL(new C202558147l(Boolean.TRUE, null, null, 6));
        }
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    /* JADX WARN: Type inference failed for: r0v16, types: [T extends com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, com.ss.android.ugc.aweme.common.presenter.BaseListPresenter] */
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final C148R LJI(Bundle bundle) {
        int i;
        if (LIZIZ == null) {
            if (bundle.getBoolean("is_sharing")) {
                i = 9;
            } else {
                i = 8;
            }
            bundle.putString("com.ss.android.ugc.aweme.intent.extra.EVENT_TYPE", "livesdk_co_play");
            bundle.putInt("room_type", i);
            bundle.putString("room_id", bundle.getString("room_id"));
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            AnonymousClass1477.d = i;
            FeedVoipShareFragment feedVoipShareFragment = new FeedVoipShareFragment();
            feedVoipShareFragment.setArguments(bundle);
            feedVoipShareFragment.A = Integer.valueOf(bundle.getInt("room_type"));
            String string = bundle.getString("room_id");
            EventBusWrapper.register(feedVoipShareFragment);
            boolean z = true;
            if (!bundle.getBoolean("is_switch")) {
                z = false;
            }
            feedVoipShareFragment.B = z;
            feedVoipShareFragment.E = false;
            InterfaceC202542146v<?> interfaceC202542146v = AnonymousClass1477.l;
            if (interfaceC202542146v != null) {
                feedVoipShareFragment.r = interfaceC202542146v.LIZ();
            } else {
                InterfaceC202542146v interfaceC202542146vLIZ = AnonymousClass1477.LIZ(feedVoipShareFragment.A, string);
                if (interfaceC202542146vLIZ != null) {
                    feedVoipShareFragment.r = interfaceC202542146vLIZ.LIZ();
                }
            }
            LIZIZ = feedVoipShareFragment;
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZJ(boolean z) {
        int iIntValue;
        boolean z2;
        float speed;
        Aweme aweme;
        Video video;
        ISimPlayer iSimPlayerLLIIJLIL;
        ISimPlayer.IVideoInfoProvider videoInfoProvider;
        IPlayerManager playerManager;
        Integer numLIZJ;
        IPlayerManager playerManager2;
        C202522146b c202522146b = LIZJ;
        if (c202522146b != null) {
            c202522146b.x = false;
            DmtStatusView dmtStatusView = c202522146b.u;
            if (dmtStatusView != null) {
                dmtStatusView.reset();
            }
            c202522146b.LIZ();
            AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
            C146T c146t = c202522146b.K;
            if (c146t != null && (playerManager2 = c146t.getPlayerManager()) != null) {
                playerManager2.getCurrentPosition();
            }
            C146T c146t2 = c202522146b.K;
            if (c146t2 != null && (numLIZJ = c146t2.LIZJ()) != null) {
                iIntValue = numLIZJ.intValue();
            } else {
                iIntValue = 0;
            }
            AnonymousClass1477.z = iIntValue;
            C146T c146t3 = c202522146b.K;
            if (c146t3 != null && (playerManager = c146t3.getPlayerManager()) != null && !playerManager.isPlaying()) {
                z2 = true;
            } else {
                z2 = false;
            }
            AnonymousClass1477.B = z2;
            IPlayerManager iPlayerManager = C1681600tkh.LIZ;
            if (iPlayerManager != null && (iSimPlayerLLIIJLIL = iPlayerManager.LLIIJLIL()) != null && (videoInfoProvider = iSimPlayerLLIIJLIL.getVideoInfoProvider()) != null) {
                speed = videoInfoProvider.getSpeed();
            } else {
                speed = 1.0f;
            }
            AnonymousClass1477.C = speed;
            FeedShareCommandViewModel feedShareCommandViewModel = AnonymousClass1477.n;
            if (feedShareCommandViewModel != null) {
                C1095880eVz l = c202522146b.f4139O;
                Intrinsics.checkNotNullParameter(l, "l");
                if (((ArrayList) feedShareCommandViewModel.f).contains(l)) {
                    ((ArrayList) feedShareCommandViewModel.f).remove(l);
                }
            }
            C146T c146t4 = c202522146b.K;
            if (c146t4 != null && (aweme = c146t4.LIZ.C) != null && (video = aweme.getVideo()) != null) {
                AnonymousClass1477.A = C202483144o.LIZ(video.getWidth(), video.getHeight());
            }
            C20167713ou c20167713ou = C20167913ow.LIZ;
            if (c20167713ou != null) {
                c20167713ou.LIZJ(c202522146b.R);
            }
            ((ArrayList) c202522146b.f.b).clear();
            c202522146b.f.notifyDataSetChanged();
            c202522146b.z = 0;
            c202522146b.A = 0;
            c202522146b.F = -1L;
            Iterator<C146V> it = C202472144d.LIZ.iterator();
            while (it.hasNext()) {
                it.next().f2(z);
            }
            C202472144d.LIZ.clear();
            if (c202522146b.n != null) {
                c202522146b.LJII().setVisibility(8);
            }
            QmiHandler.removeMessages2(c202522146b.LJIIJJI(), 20010);
            c202522146b.C = null;
            c202522146b.f4138J = false;
            c202522146b.V = false;
            c202522146b.LJJIFFI();
            EventBusWrapper.unregister(c202522146b);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onViewDestroyed recoveryCall = ");
            sb.append(z);
            sb.append(", isLandScape = ");
            sb.append(AnonymousClass1477.A);
            C147P.LIZ("FeedVideoViewManagerTag_", StringBuilderCache.release(sb));
        }
        if (!z) {
            LIZJ = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LIZ(Function0 callback, boolean z) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AnonymousClass1477.a.LJIILIIL(callback, z);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIIZILJ(C10LS c10ls, Function1<Object, Unit> function1) {
        FeedShareCommandViewModel feedShareCommandViewModel;
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startShareRecommendFeed params = ");
        sb.append(c10ls);
        C147P.LIZ("FeedVoipShareFragmentTag_", StringBuilderCache.release(sb));
        if (c10ls != null) {
            if (anonymousClass1477.LJ() != null && (feedShareCommandViewModel = AnonymousClass1477.n) != null) {
                feedShareCommandViewModel.jl1(c10ls, true, function1);
            }
            InterfaceC202538146r interfaceC202538146r = AnonymousClass1477.q;
            if (interfaceC202538146r != null) {
                interfaceC202538146r.LIZ(c10ls.LIZ.getValue());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final AnonymousClass1495 LJIILLIIL(String str, boolean z, boolean z2) {
        int i;
        if (LIZJ == null) {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity == null) {
                return null;
            }
            if (z) {
                i = 9;
            } else {
                i = 8;
            }
            AnonymousClass1477.d = i;
            LIZJ = new C202522146b(str, Integer.valueOf(i), topActivity);
        }
        return LIZJ;
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.1484] */
    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIILIIL(Function1 callback, String str, Integer num) {
        int iIntValue;
        Intrinsics.checkNotNullParameter(callback, "callback");
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        AnonymousClass1477.B = false;
        AnonymousClass1477.C = 1.0f;
        AnonymousClass1477.b = UUID.randomUUID().toString();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startFeedLifeCycle sessionId = ");
        sb.append(AnonymousClass1477.b);
        C147P.LIZ("FeedShareLifeCycle", StringBuilderCache.release(sb));
        if (C1681600tkh.LIZ == null) {
            C1681600tkh.LIZ = C1690690tzM.LIZ(SettingsManager.getInstance().getBooleanValue("feed_live_share_single_thread_mode_v3", false), false);
        }
        IPlayerManager iPlayerManager = C1681600tkh.LIZ;
        Intrinsics.checkNotNull(iPlayerManager);
        C1681600tkh.LIZ = iPlayerManager;
        AnonymousClass1477.p = null;
        AnonymousClass1477.e = new C147S();
        AnonymousClass1477.h = new C147D();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        AnonymousClass1477.d = iIntValue;
        AnonymousClass1477.g = new C147O();
        final C147C c147c = new C147C();
        AnonymousClass1477.f = c147c;
        if (!c147c.a) {
            C147P.LIZ("MsgCenter", "bindLifeCycle()");
            c147c.a = true;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "MsgCenter_bindLifeCycle_mainThreadHandler");
            c147c.b = transmitHandler;
            if (c147c.e == null) {
                c147c.e = new C147M(c147c.f);
            }
            c147c.c = FeedLiveShareServiceImpl.LJIIL().LJII();
            c147c.d = new InterfaceC202573148a() { // from class: X.1484
                @Override // X.InterfaceC202573148a
                public final boolean LIZ() {
                    InterfaceC1668290tPE interfaceC1668290tPE = c147c.c;
                    if (interfaceC1668290tPE != null) {
                        AnonymousClass1477 anonymousClass14772 = AnonymousClass1477.a;
                        return interfaceC1668290tPE.LLLF(AnonymousClass1477.d);
                    }
                    return false;
                }

                @Override // X.InterfaceC202573148a
                public final boolean isHost() {
                    InterfaceC1668290tPE interfaceC1668290tPE = c147c.c;
                    if (interfaceC1668290tPE != null) {
                        AnonymousClass1477 anonymousClass14772 = AnonymousClass1477.a;
                        return interfaceC1668290tPE.LLLIIIIL(AnonymousClass1477.d);
                    }
                    return false;
                }
            };
        }
        AnonymousClass1477.G.clear();
        AnonymousClass1477.F = -1;
        C14K1.a.getClass();
        AwemeListPanelParams.ShareFeedStreamType shareFeedStreamTypeLIZ = C10LA.LIZ(C14K1.g);
        if (shareFeedStreamTypeLIZ == null) {
            shareFeedStreamTypeLIZ = AwemeListPanelParams.ShareFeedStreamType.RECOMMEND;
        }
        AnonymousClass1477.D = shareFeedStreamTypeLIZ;
        AnonymousClass1477.c = str;
        FeedShareRoomParams feedShareRoomParams = new FeedShareRoomParams();
        feedShareRoomParams.setEventType("call_co_play");
        feedShareRoomParams.setHost(true);
        feedShareRoomParams.setLive(false);
        feedShareRoomParams.setEnterFrom("call");
        feedShareRoomParams.setEnterMethod("click");
        feedShareRoomParams.setEnterFromMerge("call");
        feedShareRoomParams.setFunctionType("co_play_watch");
        AnonymousClass1477.u = feedShareRoomParams;
        callback.invoke(AnonymousClass1477.b);
    }

    @Override // com.ss.android.ugc.aweme.feedliveshare.api.service.IFeedVoipShareService
    public final void LJIJJ(Integer num, Integer num2, String str, Function1 function1, boolean z) {
        FeedShareAwemeSimpleInfo feedShareAwemeSimpleInfo;
        AwemeListPanelParams.ShareFeedStreamType shareFeedStreamTypeLIZ;
        FeedShareCommandViewModel feedShareCommandViewModel;
        int iIntValue;
        C202522146b c202522146b = LIZJ;
        if (c202522146b != null) {
            c202522146b.LIZIZ();
        }
        C202522146b c202522146b2 = LIZJ;
        if (c202522146b2 != null) {
            c202522146b2.LIZ();
        }
        AnonymousClass1477 anonymousClass1477 = AnonymousClass1477.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startShareRecommendFeed awemeId = ");
        sb.append(str);
        sb.append(", awemeType = ");
        sb.append(num);
        C147P.LIZ("FeedVoipShareFragmentTag_", StringBuilderCache.release(sb));
        Aweme currentAweme = null;
        if (str != null) {
            Long lValueOf = Long.valueOf(Long.parseLong(str));
            if (num != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            feedShareAwemeSimpleInfo = new FeedShareAwemeSimpleInfo(lValueOf, iIntValue);
        } else {
            feedShareAwemeSimpleInfo = null;
        }
        C10LS c10ls = new C10LS();
        c10ls.LIZIZ(AwemeService.LJIJI().getAwemeById(str));
        if (num2 == null) {
            shareFeedStreamTypeLIZ = AnonymousClass1477.D;
        } else {
            shareFeedStreamTypeLIZ = C10LA.LIZ(num2);
        }
        c10ls.LIZJ(shareFeedStreamTypeLIZ);
        c10ls.LIZJ = feedShareAwemeSimpleInfo;
        InterfaceC202552147f interfaceC202552147f = AnonymousClass1477.s;
        if (interfaceC202552147f != null) {
            currentAweme = interfaceC202552147f.getCurrentAweme();
        }
        if (z && C10LK.LJI(currentAweme)) {
            c10ls.LIZIZ(currentAweme);
            c10ls.LIZJ(AwemeListPanelParams.ShareFeedStreamType.RECOMMEND);
        }
        if (anonymousClass1477.LJ() != null && (feedShareCommandViewModel = AnonymousClass1477.n) != null) {
            feedShareCommandViewModel.jl1(c10ls, true, function1);
        }
        InterfaceC202538146r interfaceC202538146r = AnonymousClass1477.q;
        if (interfaceC202538146r != null) {
            interfaceC202538146r.LIZ(c10ls.LIZ.getValue());
        }
    }
}
