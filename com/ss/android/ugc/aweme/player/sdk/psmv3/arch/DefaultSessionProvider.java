package com.ss.android.ugc.aweme.player.sdk.psmv3.arch;

import X.C20072813Zb;
import X.C20108113fI;
import X.C20109713fY;
import X.InterfaceC20091613cd;
import X.InterfaceC20093513cw;
import X.InterfaceC20109613fX;
import X.InterfaceC20110413ff;
import X.InterfaceC20110713fi;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.xiaomi.push.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Queue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes36.dex */
public final class DefaultSessionProvider implements InterfaceC20110713fi {
    public final PlayerConfig.Type LIZ;
    public final PlaySessionConfig LIZIZ;
    public final InterfaceC20093513cw LIZJ;
    public final Queue<InterfaceC20110413ff> LIZLLL;
    public final ArrayList<InterfaceC20110413ff> LJ;
    public final ArrayList<PlaySessionV3> LJFF;
    public final Lazy LJI;
    public IPlayInfoCallback LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.InterfaceC20110713fi
    public final void release() {
        if (this.LJIIIIZZ) {
            return;
        }
        C20108113fI.LIZIZ("DefaultSessionProvider", BuildConfig.BUILD_TYPE);
        for (InterfaceC20110413ff interfaceC20110413ff : this.LIZLLL) {
            InterfaceC20109613fX.LIZ.getClass();
            C20109713fY.LIZ().LIZ(interfaceC20110413ff);
        }
        ((LinkedList) this.LIZLLL).clear();
        this.LJ.clear();
        this.LJIIIIZZ = true;
    }

    public final void LIZJ() {
        int threadPoolInitStrategy = this.LIZIZ.LJIILL;
        if (threadPoolInitStrategy <= 0) {
            threadPoolInitStrategy = PlayerSettingCenter.INSTANCE.getPLAYER_SESSION_MANAGER_V3_CONFIG().getThreadPoolInitStrategy();
        }
        C20108113fI.LIZIZ("DefaultSessionProvider", "initThreadPool | strategy: " + threadPoolInitStrategy);
        if (threadPoolInitStrategy != 0) {
            if (threadPoolInitStrategy != 1) {
                if (threadPoolInitStrategy == 2) {
                    LIZLLL(1);
                    return;
                }
                return;
            } else {
                try {
                    LIZLLL(this.LIZIZ.LJ);
                    return;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pl.sd.psm.arc.def41", "inthpoo", "java/lang/Exception", ProfileManager.VERSION);
                    return;
                }
            }
        }
        LIZLLL(this.LIZIZ.LJ);
    }

    public final class DefaultSessionCallback implements InterfaceC20091613cd {
        public final Lazy LIZ = LazyKt__LazyJVMKt.lazy((DefaultSessionProvider$DefaultSessionCallback$mMainHandler$2) new Function0<Handler>() { // from class: com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider$DefaultSessionCallback$mMainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DefaultSessionProvider$DefaultSessionCallback$mMainHandler$2_invoke");
                return transmitHandler;
            }
        });

        public DefaultSessionCallback() {
        }

        @Override // X.InterfaceC20091613cd
        public final void LJI(final C20072813Zb c20072813Zb, final InterfaceC20110413ff interfaceC20110413ff) {
            InterfaceC20093513cw interfaceC20093513cw = DefaultSessionProvider.this.LIZJ;
            if (interfaceC20093513cw != null) {
                interfaceC20093513cw.get().post(new Runnable() { // from class: X.13fU
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(c20072813Zb, interfaceC20110413ff);
                    }
                });
            } else if (PlayerSettingCenter.INSTANCE.getPLAYER_SESSION_MANAGER_V3_CONFIG().getConcurrentReleaseFix()) {
                ((Handler) this.LIZ.getValue()).post(new Runnable() { // from class: X.13fV
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LIZ(c20072813Zb, interfaceC20110413ff);
                    }
                });
            } else {
                LIZ(c20072813Zb, interfaceC20110413ff);
            }
        }

        public final void LIZ(C20072813Zb c20072813Zb, InterfaceC20110413ff interfaceC20110413ff) {
            TypeIntrinsics.asMutableCollection(DefaultSessionProvider.this.LJFF).remove(c20072813Zb);
            DefaultSessionProvider defaultSessionProvider = DefaultSessionProvider.this;
            if (defaultSessionProvider.LJIIIIZZ) {
                InterfaceC20109613fX.LIZ.getClass();
                C20109713fY.LIZ().LIZ(interfaceC20110413ff);
                DefaultSessionProvider.this.LJ.clear();
                ((LinkedList) DefaultSessionProvider.this.LIZLLL).clear();
                DefaultSessionProvider.this.LJFF.clear();
                return;
            }
            Iterator<PlaySessionV3> it = defaultSessionProvider.LJFF.iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().LIZLLL, interfaceC20110413ff)) {
                    return;
                }
            }
            int size = ((LinkedList) DefaultSessionProvider.this.LIZLLL).size();
            DefaultSessionProvider defaultSessionProvider2 = DefaultSessionProvider.this;
            if (size < defaultSessionProvider2.LIZIZ.LJ) {
                if (!((LinkedList) defaultSessionProvider2.LIZLLL).contains(interfaceC20110413ff)) {
                    ((LinkedList) DefaultSessionProvider.this.LIZLLL).add(interfaceC20110413ff);
                }
                TypeIntrinsics.asMutableCollection(DefaultSessionProvider.this.LJ).remove(interfaceC20110413ff);
            } else {
                InterfaceC20109613fX.LIZ.getClass();
                C20109713fY.LIZ().LIZ(interfaceC20110413ff);
                TypeIntrinsics.asMutableCollection(DefaultSessionProvider.this.LJ).remove(interfaceC20110413ff);
                ((LinkedList) DefaultSessionProvider.this.LIZLLL).remove(interfaceC20110413ff);
            }
        }
    }

    public final void LIZLLL(int i) {
        if (i >= 0) {
            int i2 = 0;
            while (true) {
                InterfaceC20109613fX.LIZ.getClass();
                InterfaceC20109613fX interfaceC20109613fXLIZ = C20109713fY.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("play_thread_");
                sb.append(i2);
                ((LinkedList) this.LIZLLL).add(interfaceC20109613fXLIZ.LIZIZ(StringBuilderCache.release(sb)));
                if (i2 != i) {
                    i2++;
                } else {
                    return;
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a6  */
    @Override // X.InterfaceC20110713fi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3 LIZIZ(com.ss.android.ugc.playerkit.model.PrepareData r12) {
        /*
            r11 = this;
            com.ss.android.ugc.playerkit.exp.PlayerSettingCenter r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.INSTANCE
            com.ss.android.ugc.aweme.player.sdk.psmv3.DynamicConfig r0 = r0.getPLAYER_SESSION_MANAGER_V3_CONFIG()
            boolean r0 = r0.getLazyInitThreadPool()
            r3 = 1
            if (r0 == 0) goto L16
            boolean r0 = r11.LJIIIZ
            if (r0 != 0) goto L16
            r11.LIZJ()
            r11.LJIIIZ = r3
        L16:
            boolean r0 = r11.LJIIIIZZ
            r5 = 0
            if (r0 == 0) goto L20
            r11.LIZJ()
            r11.LJIIIIZZ = r5
        L20:
            java.util.Queue<X.13ff> r0 = r11.LIZLLL
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            java.lang.Object r7 = r0.poll()
            X.13ff r7 = (X.InterfaceC20110413ff) r7
            java.lang.String r4 = "DefaultSessionProvider"
            if (r7 != 0) goto Lb5
            com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig r0 = r11.LIZIZ
            int r2 = r0.LIZLLL
            java.util.Queue<X.13ff> r0 = r11.LIZLLL
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            int r1 = r0.size()
            java.util.ArrayList<X.13ff> r0 = r11.LJ
            int r0 = r0.size()
            int r1 = r1 + r0
            if (r2 > r1) goto L44
            r3 = 0
        L44:
            if (r3 == 0) goto L7f
            r0 = 755(0x2f3, float:1.058E-42)
            kotlin.jvm.internal.AFLambdaS338S0000000_40 r0 = kotlin.jvm.internal.AFLambdaS338S0000000_40.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS338S0000000_40 r0 = (kotlin.jvm.internal.AFLambdaS338S0000000_40) r0
            X.C20108113fI.LIZ(r4, r0)
            java.util.Queue<X.13ff> r0 = r11.LIZLLL
            java.util.LinkedList r0 = (java.util.LinkedList) r0
            int r3 = r0.size()
            java.util.ArrayList<X.13ff> r0 = r11.LJ
            int r0 = r0.size()
            int r3 = r3 + r0
            X.13fY r0 = X.InterfaceC20109613fX.LIZ
            r0.getClass()
            X.13fX r2 = X.C20109713fY.LIZ()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "explay_thread_"
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.13ff r7 = r2.LIZIZ(r0)
            if (r7 != 0) goto Lb5
        L7f:
            java.util.ArrayList<X.13ff> r0 = r11.LJ
            int r0 = r0.size()
            if (r0 <= 0) goto La6
            r0 = 754(0x2f2, float:1.057E-42)
            kotlin.jvm.internal.AFLambdaS338S0000000_40 r0 = kotlin.jvm.internal.AFLambdaS338S0000000_40.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS338S0000000_40 r0 = (kotlin.jvm.internal.AFLambdaS338S0000000_40) r0
            X.C20108113fI.LIZ(r4, r0)
            java.lang.Boolean r0 = com.ss.android.ugc.playerkit.exp.PlayerSettingCenter.isFixSimPlayerWorkingThreadsErr()
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lec
            java.util.ArrayList<X.13ff> r0 = r11.LJ
            java.lang.Object r7 = r0.remove(r5)
            X.13ff r7 = (X.InterfaceC20110413ff) r7
        La4:
            if (r7 != 0) goto Lb5
        La6:
            X.13fY r0 = X.InterfaceC20109613fX.LIZ
            r0.getClass()
            X.13fX r1 = X.C20109713fY.LIZ()
            java.lang.String r0 = "new_create"
            X.13ff r7 = r1.LIZIZ(r0)
        Lb5:
            java.util.ArrayList<X.13ff> r0 = r11.LJ
            r0.add(r7)
            kotlin.jvm.internal.ALambdaS871S0100000_40 r1 = new kotlin.jvm.internal.ALambdaS871S0100000_40
            r0 = 220(0xdc, float:3.08E-43)
            r1.<init>(r7, r0)
            X.C20108113fI.LIZ(r4, r1)
            com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3 r5 = new com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3
            com.ss.android.ugc.playerkit.model.PlayerConfig$Type r6 = r11.LIZ
            kotlin.Lazy r0 = r11.LJI
            java.lang.Object r9 = r0.getValue()
            com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider$DefaultSessionCallback r9 = (com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider.DefaultSessionCallback) r9
            com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback r10 = r11.LJII
            r8 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            com.ss.android.ugc.aweme.player.sdk.v3.PlaySessionConfig r0 = r11.LIZIZ
            boolean r0 = r0.LJIIIZ
            r5.LJIIZILJ = r0
            kotlin.jvm.internal.ALambdaS870S0100000_39 r1 = new kotlin.jvm.internal.ALambdaS870S0100000_39
            r0 = 520(0x208, float:7.29E-43)
            r1.<init>(r5, r0)
            X.C20108113fI.LIZ(r4, r1)
            java.util.ArrayList<com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3> r0 = r11.LJFF
            r0.add(r5)
            return r5
        Lec:
            java.util.ArrayList<X.13ff> r1 = r11.LJ
            int r0 = r1.size()
            int r0 = r0 + (-1)
            java.lang.Object r7 = r1.get(r0)
            X.13ff r7 = (X.InterfaceC20110413ff) r7
            goto La4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.player.sdk.psmv3.arch.DefaultSessionProvider.LIZIZ(com.ss.android.ugc.playerkit.model.PrepareData):com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3");
    }

    public DefaultSessionProvider(PlayerConfig.Type playerType, PlaySessionConfig playSessionConfig, InterfaceC20093513cw interfaceC20093513cw) {
        Intrinsics.checkNotNullParameter(playerType, "playerType");
        Intrinsics.checkNotNullParameter(playSessionConfig, "playSessionConfig");
        this.LIZ = playerType;
        this.LIZIZ = playSessionConfig;
        this.LIZJ = interfaceC20093513cw;
        this.LIZLLL = new LinkedList();
        this.LJ = new ArrayList<>(playSessionConfig.LIZLLL);
        this.LJFF = new ArrayList<>();
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 221));
        if (!PlayerSettingCenter.INSTANCE.getPLAYER_SESSION_MANAGER_V3_CONFIG().getLazyInitThreadPool()) {
            LIZJ();
        }
    }
}
