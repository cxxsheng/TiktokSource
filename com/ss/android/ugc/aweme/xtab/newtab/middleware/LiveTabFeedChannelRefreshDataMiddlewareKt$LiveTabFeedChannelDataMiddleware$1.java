package com.ss.android.ugc.aweme.xtab.newtab.middleware;

import X.AbstractC933410aHw;
import X.C0M4N;
import X.C384370EvQ;
import X.C778310UYg;
import X.C932210aG0;
import X.C932400aGJ;
import X.C932530aGW;
import X.C932790aGw;
import X.C933160aHX;
import X.C933170aHY;
import X.C933210aHc;
import X.C933470aI2;
import X.C933500aI5;
import X.C933520aI7;
import X.C933550aIA;
import X.C933570aIC;
import X.InterfaceC932830aH0;
import X.InterfaceC934050aIy;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.kmp.live.ug.livetab.skylight.environment.ISkylightViewModel;
import com.bytedance.kmp.live.ug.livetab.skylight.tabs.model.KMPTabUIInfo;
import com.ss.android.ugc.aweme.xtab.newtab.strategy.LiveTabRevisitLoadStrategyManager;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveTabDataProxyMonitor;
import com.ss.android.ugc.aweme.xtab.newtab.util.Status;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RequestSourceType;
import com.ss.ttm.player.MediaPlayer;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes16.dex */
public final class LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1 implements InterfaceC934050aIy<C933160aHX, AbstractC933410aHw> {
    public Job LIZLLL;
    public Job LJ;
    public Job LJFF;
    public Job LJI;
    public C933470aI2 LJIIIZ;
    public C933500aI5 LJIIJ;
    public InterfaceC932830aH0 LJIIJJI;
    public final String LIZ = "LiveTabFeedChannelDataMiddleware";
    public final C933570aIC LIZIZ = new C933570aIC();
    public final CoroutineScope LIZJ = CoroutineScopeKt.CoroutineScope(Dispatchers.getMain().plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
    public boolean LJII = true;
    public final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(1028));

    @Override // X.InterfaceC934050aIy
    public final Class<AbstractC933410aHw> LIZ() {
        return AbstractC933410aHw.class;
    }

    public final LiveTabDataProxyMonitor LJ() {
        return (LiveTabDataProxyMonitor) this.LJIIIIZZ.getValue();
    }

    public static C933170aHY LIZJ(C933160aHX c933160aHX) {
        return new C933170aHY(c933160aHX.LJI, c933160aHX.LJII, c933160aHX.LJIIIIZZ, c933160aHX.LJIIIZ, c933160aHX.LJFF, 0, null, false, null, 480);
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a8 A[PHI: r3 r4
      0x00a8: PHI (r3v5 com.bytedance.android.live.base.model.feed.FeedExtra) = 
      (r3v1 com.bytedance.android.live.base.model.feed.FeedExtra)
      (r3v7 com.bytedance.android.live.base.model.feed.FeedExtra)
     binds: [B:85:0x016c, B:37:0x00a4] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r4v5 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>) = 
      (r4v1 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r4v6 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
     binds: [B:85:0x016c, B:37:0x00a4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x015e  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0162  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x016b A[PHI: r4
      0x016b: PHI (r4v1 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>) = 
      (r4v0 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r4v6 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r4v6 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r4v6 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
     binds: [B:82:0x0167, B:32:0x0096, B:34:0x009c, B:36:0x00a2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0170 A[PHI: r3 r4
      0x0170: PHI (r3v2 com.bytedance.android.live.base.model.feed.FeedExtra) = 
      (r3v1 com.bytedance.android.live.base.model.feed.FeedExtra)
      (r3v5 com.bytedance.android.live.base.model.feed.FeedExtra)
      (r3v5 com.bytedance.android.live.base.model.feed.FeedExtra)
     binds: [B:85:0x016c, B:39:0x00b3, B:41:0x00b9] A[DONT_GENERATE, DONT_INLINE]
      0x0170: PHI (r4v2 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>) = 
      (r4v1 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r4v5 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
      (r4v5 java.util.List<com.bytedance.android.live.base.model.feed.FeedItem>)
     binds: [B:85:0x016c, B:39:0x00b3, B:41:0x00b9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse r18, X.C933520aI7 r19, X.C0M4N r20) {
        /*
            Method dump skipped, instructions count: 372
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.LIZLLL(com.ss.android.ugc.aweme.xtab.newtab.response.LiveTabFeedChannelResponse, X.0aI7, X.0M4N):void");
    }

    public final void LJFF(C933160aHX c933160aHX, final C0M4N c0m4n, final C933520aI7 c933520aI7, final Function3<? super RequestSourceType, ? super Boolean, ? super Boolean, Unit> function3) {
        RefreshMethod refreshMethod;
        RefreshMethod refreshMethod2;
        C384370EvQ c384370EvQLIZ;
        ISkylightViewModel iSkylightViewModel;
        C932790aGw c932790aGw;
        if (C932210aG0.LIZJ()) {
            C933550aIA.LIZ.getClass();
            if (c933520aI7 != null) {
                refreshMethod = c933520aI7.LIZ;
            } else {
                refreshMethod = null;
            }
            if (refreshMethod == RefreshMethod.REFRESH_AUTO && C933550aIA.LJIIIZ <= 0) {
                C933550aIA.LJIIIZ = SystemClock.elapsedRealtime();
            }
            InterfaceC932830aH0 interfaceC932830aH0 = this.LJIIJJI;
            if (interfaceC932830aH0 != null && (c932790aGw = C932210aG0.LJFF) != null) {
                c932790aGw.LIZLLL.remove(interfaceC932830aH0);
            }
            InterfaceC932830aH0 interfaceC932830aH02 = new InterfaceC932830aH0() { // from class: X.0aHx
                @Override // X.InterfaceC932830aH0
                public final void LIZ() {
                }

                @Override // X.InterfaceC932830aH0
                public final void LIZJ(int i) {
                }

                @Override // X.InterfaceC932830aH0
                public final void LJ(int i) {
                }

                @Override // X.InterfaceC932830aH0
                public final void LJFF() {
                }

                @Override // X.InterfaceC932830aH0
                public final void LIZIZ(KMPTabUIInfo tabInfo) {
                    Intrinsics.checkNotNullParameter(tabInfo, "tabInfo");
                }

                @Override // X.InterfaceC932830aH0
                public final void LJI(String message) {
                    Intrinsics.checkNotNullParameter(message, "message");
                    LiveTabRevisitLoadStrategyManager liveTabRevisitLoadStrategyManager = LiveTabRevisitLoadStrategyManager.LIZ;
                    LiveTabRevisitLoadStrategyManager.LJ.LIZIZ = false;
                    Function3<RequestSourceType, Boolean, Boolean, Unit> function32 = function3;
                    RequestSourceType requestSourceType = RequestSourceType.SPLIT_REVISIT;
                    Boolean bool = Boolean.TRUE;
                    function32.invoke(requestSourceType, bool, bool);
                }

                @Override // X.InterfaceC932830aH0
                public final void LIZLLL(C2005307ma info) {
                    Intrinsics.checkNotNullParameter(info, "info");
                    C933550aIA c933550aIA = C933550aIA.LIZ;
                    C933520aI7 c933520aI72 = c933520aI7;
                    C933170aHY c933170aHY = new C933170aHY(null, null, null, null, null, 0, null, false, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME);
                    boolean z = info.LIZIZ;
                    c933550aIA.getClass();
                    C933550aIA.LIZJ(c933520aI72, c933170aHY, z, info);
                }

                @Override // X.InterfaceC932830aH0
                public final void LJII(C384240EvD skylightData) {
                    RefreshMethod refreshMethod3;
                    Intrinsics.checkNotNullParameter(skylightData, "skylightData");
                    if (!skylightData.LIZIZ) {
                        c0m4n.wM(new C933780aIX());
                    }
                    Function3<RequestSourceType, Boolean, Boolean, Unit> function32 = function3;
                    RequestSourceType requestSourceType = RequestSourceType.SPLIT_REVISIT;
                    function32.invoke(requestSourceType, Boolean.valueOf(skylightData.LIZIZ), Boolean.FALSE);
                    C933550aIA c933550aIA = C933550aIA.LIZ;
                    C933520aI7 c933520aI72 = c933520aI7;
                    c933550aIA.getClass();
                    RequestSourceType requestSourceType2 = null;
                    if (c933520aI72 != null) {
                        refreshMethod3 = c933520aI72.LIZ;
                    } else {
                        refreshMethod3 = null;
                    }
                    if (refreshMethod3 == RefreshMethod.REFRESH_AUTO) {
                        if (c933520aI72 != null) {
                            requestSourceType2 = c933520aI72.LJ;
                        }
                        if (requestSourceType2 == requestSourceType) {
                            if (C933550aIA.LJIIIZ > 0 && C933550aIA.LJIILL <= 0) {
                                C933550aIA.LJIILL = SystemClock.elapsedRealtime() - C933550aIA.LJIIIZ;
                            }
                            C933550aIA.LJJIFFI = Status.REVISIT_FINISH;
                        }
                    }
                }
            };
            this.LJIIJJI = interfaceC932830aH02;
            C932790aGw c932790aGw2 = C932210aG0.LJFF;
            if (c932790aGw2 != null) {
                c932790aGw2.LIZLLL.add(interfaceC932830aH02);
            }
            if (c933520aI7 != null && (refreshMethod2 = c933520aI7.LIZ) != null && (c384370EvQLIZ = C933210aHc.LIZ(refreshMethod2)) != null) {
                C932400aGJ c932400aGJ = C932400aGJ.LIZ;
                C932400aGJ.LIZJ(c933520aI7.LIZ, c933520aI7.LIZLLL);
                Bundle bundle = c933520aI7.LIZLLL;
                C778310UYg c778310UYg = new C778310UYg(null);
                c932400aGJ.LIZ(c778310UYg, bundle);
                HashMap<String, String> map = c778310UYg.LIZ;
                if (c932790aGw2 != null && (iSkylightViewModel = c932790aGw2.LIZIZ().LJIIJ) != null) {
                    iSkylightViewModel.LJIIJJI(c384370EvQLIZ, map);
                    if (Unit.INSTANCE != null) {
                        return;
                    }
                }
            }
            C932530aGW.LJ(this.LIZ, "kmp refresh info is null, not trig skylight refresh");
            return;
        }
        BuildersKt__Builders_commonKt.async$default(this.LIZJ, null, null, new LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1$doRefreshRevisit$1(this, c933160aHX, c933520aI7, c0m4n, function3, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:366:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:63:0x016e  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01b1  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01b7  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01df  */
    @Override // X.InterfaceC934050aIy
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(final X.C0M4N r24, java.lang.Object r25, X.InterfaceC23656098p r26, kotlin.coroutines.Continuation r27) {
        /*
            Method dump skipped, instructions count: 1458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xtab.newtab.middleware.LiveTabFeedChannelRefreshDataMiddlewareKt$LiveTabFeedChannelDataMiddleware$1.LIZIZ(X.0M4N, java.lang.Object, X.098p, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
