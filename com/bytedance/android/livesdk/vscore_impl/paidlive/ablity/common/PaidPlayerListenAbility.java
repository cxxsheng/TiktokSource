package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common;

import X.C07VH;
import X.C07WI;
import X.C1704906fE;
import X.C1706906fY;
import X.InterfaceC1679906bC;
import X.InterfaceC18375071m;
import X.InterfaceC1913207Up;
import X.InterfaceC1927007Zx;
import Y.AObjectS143S0100000_3;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS109S0101000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes34.dex */
public final class PaidPlayerListenAbility implements InterfaceC1913207Up, C07VH {
    public final IPaidScope a;
    public final long b;
    public final List<C07WI> c;
    public final AObjectS143S0100000_3 d;
    public final AObjectS143S0100000_3 e;
    public final AObjectS143S0100000_3 f;
    public final AObjectS143S0100000_3 g;
    public PaidPlayerListenAbility$registerPaidReplayEventHub$2 h;
    public PaidPlayerListenAbility$registerPaidReplayEventHub$4 i;

    @Override // X.C07VH
    public final void onStart() {
    }

    public final IRoomEventHub LIZIZ() {
        ILivePlayerClient iLivePlayerClientInvoke;
        Function0<ILivePlayerClient> playerClient = this.a.getPaidScopeDataProvider().getPlayerClient();
        if (playerClient != null && (iLivePlayerClientInvoke = playerClient.invoke()) != null) {
            return iLivePlayerClientInvoke.getEventHub();
        }
        return null;
    }

    @Override // X.InterfaceC1913207Up
    public final void gg() {
        if (!this.a.getPaidSceneViewEntry().isReplay()) {
            IRoomEventHub iRoomEventHubLIZIZ = LIZIZ();
            if (iRoomEventHubLIZIZ != null) {
                iRoomEventHubLIZIZ.getReleased().removeObserver(this.d);
                iRoomEventHubLIZIZ.getStopped().removeObserver(this.e);
                iRoomEventHubLIZIZ.getPlayingHandlerRunning().removeObserver(this.f);
                iRoomEventHubLIZIZ.getBackgroundHandlerRunning().removeObserver(this.g);
            }
            LIZJ();
        }
    }

    @Override // X.C07VH
    public final void onStop() {
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        VideoContext videoContext;
        IRoomEventHub iRoomEventHubLIZIZ = LIZIZ();
        if (iRoomEventHubLIZIZ != null) {
            iRoomEventHubLIZIZ.getReleased().removeObserver(this.d);
            iRoomEventHubLIZIZ.getStopped().removeObserver(this.e);
            iRoomEventHubLIZIZ.getPlayingHandlerRunning().removeObserver(this.f);
            iRoomEventHubLIZIZ.getBackgroundHandlerRunning().removeObserver(this.g);
        }
        PaidPlayerListenAbility$registerPaidReplayEventHub$2 paidPlayerListenAbility$registerPaidReplayEventHub$2 = this.h;
        if (paidPlayerListenAbility$registerPaidReplayEventHub$2 != null && (videoContext = this.a.getPaidScopeDataProvider().getVideoContext()) != null) {
            videoContext.unregisterVideoPlayListener(paidPlayerListenAbility$registerPaidReplayEventHub$2);
        }
        PaidPlayerListenAbility$registerPaidReplayEventHub$4 paidPlayerListenAbility$registerPaidReplayEventHub$4 = this.i;
        if (paidPlayerListenAbility$registerPaidReplayEventHub$4 != null && (interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(this.a.getPaidScopeDataProvider().getDataCenter())) != null) {
            interfaceC1679906bCLIZ.unregisterReplaySwitchListener(paidPlayerListenAbility$registerPaidReplayEventHub$4);
        }
    }

    public final void LIZJ() {
        IRoomEventHub iRoomEventHubLIZIZ = LIZIZ();
        if (iRoomEventHubLIZIZ != null) {
            iRoomEventHubLIZIZ.getReleased().observeForever(this.d);
            iRoomEventHubLIZIZ.getStopped().observeForever(this.e);
            Boolean value = iRoomEventHubLIZIZ.getFirstFrame().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                LIZ(this.c, AFLambdaS355S0000000_3.get$arr$(535));
            }
            iRoomEventHubLIZIZ.getFirstFrame().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS143S0100000_3(this, NitaOptAB.OPEN_ALL));
            if (Intrinsics.areEqual(iRoomEventHubLIZIZ.getPlaying().getValue(), bool)) {
                LIZ(this.c, AFLambdaS355S0000000_3.get$arr$(536));
            }
            iRoomEventHubLIZIZ.getPlaying().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS143S0100000_3(this, 128));
            iRoomEventHubLIZIZ.getPlayerMediaError().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS143S0100000_3(this, 129));
            iRoomEventHubLIZIZ.getPlayingHandlerRunning().observeForever(this.f);
            iRoomEventHubLIZIZ.getBackgroundHandlerRunning().observeForever(this.g);
            iRoomEventHubLIZIZ.getPlayerMute().observe(this.a.getPaidScopeDataProvider().LIZ(), new AObjectS143S0100000_3(this, 130));
        }
    }

    @Override // X.InterfaceC1913207Up
    public final void t7(String key) {
        C07WI next;
        Intrinsics.checkNotNullParameter(key, "key");
        Iterator<C07WI> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, key)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        TypeIntrinsics.asMutableCollection(this.c).remove(next);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidPlayerListenAbility$registerPaidReplayEventHub$2, com.ss.android.videoshop.api.IVideoPlayListener] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.071m, com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidPlayerListenAbility$registerPaidReplayEventHub$4] */
    public PaidPlayerListenAbility(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        this.b = 1000L;
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new AObjectS143S0100000_3(this, 131);
        this.e = new AObjectS143S0100000_3(this, 132);
        this.f = new AObjectS143S0100000_3(this, 126);
        this.g = new AObjectS143S0100000_3(this, 125);
        if (!scope.getPaidSceneViewEntry().isReplay()) {
            LIZJ();
            return;
        }
        VideoContext videoContext = scope.getPaidScopeDataProvider().getVideoContext();
        if (videoContext != null && videoContext.isPlaying()) {
            LIZ(arrayList, AFLambdaS355S0000000_3.get$arr$(537));
        }
        ?? r1 = new IVideoPlayListener.Stub() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidPlayerListenAbility$registerPaidReplayEventHub$2
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                PaidPlayerListenAbility.LIZ(this.a.c, AFLambdaS355S0000000_3.get$arr$(538));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                PaidPlayerListenAbility.LIZ(this.a.c, AFLambdaS355S0000000_3.get$arr$(539));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                PaidPlayerListenAbility.LIZ(this.a.c, AFLambdaS355S0000000_3.get$arr$(540));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                PaidPlayerListenAbility.LIZ(this.a.c, AFLambdaS355S0000000_3.get$arr$(542));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPreCompleted(VideoStateInquirer videoStateInquirer, PlayEntity entity) {
                Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
                Intrinsics.checkNotNullParameter(entity, "entity");
                PaidPlayerListenAbility.LIZ(this.a.c, AFLambdaS355S0000000_3.get$arr$(541));
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                PaidPlayerListenAbility paidPlayerListenAbility = this.a;
                PaidPlayerListenAbility.LIZ(paidPlayerListenAbility.c, new ALambdaS109S0101000_3(i, paidPlayerListenAbility, 10));
            }
        };
        VideoContext videoContext2 = scope.getPaidScopeDataProvider().getVideoContext();
        if (videoContext2 != 0) {
            videoContext2.registerVideoPlayListener(r1);
        }
        this.h = r1;
        ?? r2 = new InterfaceC18375071m() { // from class: com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidPlayerListenAbility$registerPaidReplayEventHub$4
            @Override // X.InterfaceC18375071m
            public final void Vy() {
            }

            @Override // X.InterfaceC18375071m
            public final void JO(C1706906fY c1706906fY) {
                PaidPlayerListenAbility.LIZ(this.a.c, AFLambdaS355S0000000_3.get$arr$(543));
            }
        };
        InterfaceC1679906bC interfaceC1679906bCLIZ = C1704906fE.LJ().LIZ(scope.getPaidScopeDataProvider().getDataCenter());
        if (interfaceC1679906bCLIZ != 0) {
            interfaceC1679906bCLIZ.registerReplaySwitchListener(r2, false);
        }
        this.i = r2;
    }

    public static void LIZ(List list, Function1 action) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1927007Zx interfaceC1927007Zx = ((C07WI) it.next()).LIZIZ;
            if (interfaceC1927007Zx != null) {
                action.invoke(interfaceC1927007Zx);
            }
        }
    }

    @Override // X.InterfaceC1913207Up
    public final void L9(String key, InterfaceC1927007Zx listener) {
        C07WI next;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(listener, "listener");
        Iterator<C07WI> it = this.c.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(next.LIZ, key)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C07WI c07wi = next;
        if (c07wi == null) {
            ((ArrayList) this.c).add(new C07WI(key, listener));
        } else {
            c07wi.LIZIZ = listener;
        }
        IRoomEventHub iRoomEventHubLIZIZ = LIZIZ();
        if (iRoomEventHubLIZIZ != null) {
            Boolean value = iRoomEventHubLIZIZ.getFirstFrame().getValue();
            Boolean bool = Boolean.TRUE;
            if (Intrinsics.areEqual(value, bool)) {
                listener.LJFF(true);
            }
            if (Intrinsics.areEqual(iRoomEventHubLIZIZ.getPlaying().getValue(), bool)) {
                listener.LJIIJJI(true);
            }
        }
        VideoContext videoContext = this.a.getPaidScopeDataProvider().getVideoContext();
        if (videoContext != null && videoContext.isStarted()) {
            listener.LJFF(true);
        }
        VideoContext videoContext2 = this.a.getPaidScopeDataProvider().getVideoContext();
        if (videoContext2 != null && videoContext2.isPlaying()) {
            listener.LJIIJJI(true);
        }
    }
}
