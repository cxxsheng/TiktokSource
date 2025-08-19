package com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player;

import X.AbstractC20284114Ii;
import X.C101N;
import X.C14J0;
import X.C14J1;
import X.C20148813lr;
import X.C20285114Is;
import X.C20285714Iy;
import X.C729530Scm;
import X.C960310azK;
import X.InterfaceC20283814If;
import X.InterfaceC20285614Ix;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.log.ToolsLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS128S0201000_40;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.SupervisorKt;

/* loaded from: classes36.dex */
public final class UniMusicPlaySession implements InterfaceC20283814If {
    public final C101N LIZ;
    public AbstractC20284114Ii LIZIZ;
    public C14J1 LIZJ;
    public final CoroutineScope LIZLLL;
    public final Lazy LJ;
    public final Function1<Function0<Unit>, Unit> LJFF;

    @Override // X.InterfaceC20283814If
    public final int LIZIZ() {
        return LJII().LIZ().getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC20283814If
    public final String LIZLLL() {
        return LJII().LIZ().getCurrentPlayPath();
    }

    @Override // X.InterfaceC20283814If
    public final int LJFF() {
        return LJII().LIZ().getDuration();
    }

    public final C20285714Iy LJII() {
        return (C20285714Iy) this.LJ.getValue();
    }

    @Override // X.InterfaceC20283814If
    public final void pause() {
        this.LJFF.invoke(new ALambdaS871S0100000_40(this, 256));
    }

    @Override // X.InterfaceC20283814If
    public final void play() {
        this.LJFF.invoke(new ALambdaS871S0100000_40(this, 257));
    }

    @Override // X.InterfaceC20283814If
    public final void release() {
        this.LIZJ = null;
        this.LJFF.invoke(new ALambdaS871S0100000_40(this, 259));
    }

    @Override // X.InterfaceC20283814If
    public final void stop() {
        this.LJFF.invoke(new ALambdaS871S0100000_40(this, 260));
    }

    @Override // X.InterfaceC20283814If
    public final boolean isPlaying() {
        if (LJII().LIZ().getPlaybackState() == 1) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC20283814If
    public final void LJ(C960310azK c960310azK) {
        this.LJFF.invoke(new ALambdaS565S0200000_40(this, c960310azK, 27));
    }

    @Override // X.InterfaceC20283814If
    public final void LIZ(AbstractC20284114Ii source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZIZ = source;
        this.LJFF.invoke(new ALambdaS565S0200000_40(this, source, 28));
    }

    public final void LJI(C14J0 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ = listener;
        this.LJFF.invoke(new ALambdaS565S0200000_40(this, listener, 26));
    }

    public UniMusicPlaySession(C101N config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ = config;
        this.LIZLLL = CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO().plus(new C20285114Is(CoroutineExceptionHandler.Key, this)).plus(SupervisorKt.SupervisorJob$default((Job) null, 1, (Object) null)));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS871S0100000_40(this, 258));
        this.LJFF = new ALambdaS922S0100000_38(this, 957);
    }

    public final void LJIIIIZZ(Function0<Unit> function0) {
        String strLIZ;
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.mu.abi.uniplayer.pl.UniMusicPlaySession", "handleBlockExecution", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.LIZ);
            sb.append(" | ");
            AbstractC20284114Ii abstractC20284114Ii = this.LIZIZ;
            if (abstractC20284114Ii != null) {
                strLIZ = abstractC20284114Ii.LIZ();
            } else {
                strLIZ = null;
            }
            sb.append(strLIZ);
            sb.append(". Error while handling exception: ");
            sb.append(e.getMessage());
            String strRelease = StringBuilderCache.release(sb);
            C20148813lr tag = C20148813lr.LIZIZ;
            Intrinsics.checkNotNullParameter(tag, "tag");
            ToolsLogger.LIZ.LJIIIIZZ(C729530Scm.LIZIZ, "uni_player", strRelease);
        }
    }

    @Override // X.InterfaceC20283814If
    public final void LIZJ(int i, InterfaceC20285614Ix interfaceC20285614Ix) {
        this.LJFF.invoke(new ALambdaS128S0201000_40(interfaceC20285614Ix, this, i, 2));
    }

    @Override // X.InterfaceC20283814If
    public final void setVolume(final float f, final float f2) {
        this.LJFF.invoke(new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.tools.music.ability.uniplayer.player.UniMusicPlaySession.setVolume.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                C20285714Iy c20285714IyLJII = UniMusicPlaySession.this.LJII();
                c20285714IyLJII.LIZ().setVolume(f, f2);
                return Unit.INSTANCE;
            }
        });
    }
}
