package com.ss.android.ugc.aweme.player.queue;

import X.AbstractC2196831Are;
import X.C18RH;
import X.C1920200zxX;
import X.C21712719rW;
import X.C2194581Ao1;
import X.C2195511ApW;
import X.C2195731Aps;
import X.C2196861Arh;
import X.C2198431AuE;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2194801AoN;
import X.InterfaceC2195061Aon;
import X.InterfaceC2195621Aph;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playerservice.api.DspPlaylist;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes42.dex */
public final class MusicQueueService extends C2195731Aps implements InterfaceC2194801AoN {
    public static final PlayMode g;
    public static final AbstractC2196831Are h;
    public InterfaceC2195061Aon a;
    public PlayMode b = g;
    public AbstractC2196831Are c = h;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(520));
    public final CopyOnWriteArrayList<InterfaceC2195621Aph> e = new CopyOnWriteArrayList<>();
    public C18RH f;

    @Override // X.InterfaceC2194751AoI
    public final InterfaceC2195061Aon LJIILIIL() {
        return this.a;
    }

    @Override // X.InterfaceC2196001AqJ
    public final C18RH LJJIJL() {
        return this.f;
    }

    @Override // X.InterfaceC2194751AoI
    public final PlayMode getPlayMode() {
        return this.b;
    }

    static {
        PlayMode playMode = PlayMode.SEQUENCE;
        g = playMode;
        h = C2196861Arh.LIZ(playMode);
    }

    @Override // X.InterfaceC2194751AoI
    public final boolean LJIIL() {
        if (getCurrent() != null) {
            return true;
        }
        return false;
    }

    public final C2195511ApW<IMusicQueueListener> LJJJLIIL() {
        return (C2195511ApW) this.d.getValue();
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry
    public final void clearMusicQueueListener() {
        LJJJLIIL().LIZ.clear();
    }

    @Override // X.InterfaceC2194751AoI
    public final C2194581Ao1 getCurrent() {
        AbstractC2196831Are abstractC2196831Are = this.c;
        if (abstractC2196831Are != null) {
            return abstractC2196831Are.LIZJ(this.a);
        }
        return null;
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        InterfaceC2195061Aon interfaceC2195061Aon = this.a;
        if (interfaceC2195061Aon != null) {
            interfaceC2195061Aon.release();
        }
        this.a = null;
        this.c = null;
        clearMusicQueueListener();
        this.e.clear();
        this.f = null;
    }

    @Override // X.InterfaceC2194801AoN
    public final void LJJIJ(C2194581Ao1 c2194581Ao1) throws JSONException {
        LIZLLL(c2194581Ao1, null);
    }

    @Override // X.InterfaceC2194801AoN
    public final void LJJJJZI(InterfaceC2195061Aon interfaceC2195061Aon) throws JSONException {
        LJJIIZ(interfaceC2195061Aon, null, true);
    }

    @Override // X.InterfaceC2194751AoI
    public final boolean LJI(int i) {
        if (LJJIIJ(i) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2195771Apw
    public final void LJIILLIIL(InterfaceC2195621Aph interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.e.remove(interceptor);
    }

    @Override // X.InterfaceC2194751AoI
    public final boolean LJJI(int i) {
        if (LJJJJLL(i) != null) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2194751AoI
    public final void LJJII(C18RH c18rh) throws JSONException {
        LJJJLL(LJJJJLL(-1), c18rh);
    }

    @Override // X.InterfaceC2194751AoI
    public final C2194581Ao1 LJJIIJ(int i) {
        AbstractC2196831Are abstractC2196831Are = this.c;
        if (abstractC2196831Are != null) {
            return abstractC2196831Are.LIZIZ(this.a, i);
        }
        return null;
    }

    @Override // X.InterfaceC2194801AoN
    public final void LJJIZ(PlayMode playMode) {
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        LJJJLZIJ(playMode);
    }

    @Override // X.InterfaceC2194751AoI
    public final void LJJJI(C18RH c18rh) throws JSONException {
        LJJJLL(LJJIIJ(-1), c18rh);
    }

    @Override // X.InterfaceC2194751AoI
    public final C2194581Ao1 LJJJJLL(int i) {
        AbstractC2196831Are abstractC2196831Are = this.c;
        if (abstractC2196831Are != null) {
            return abstractC2196831Are.LIZ(this.a, i);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry
    public final void addMusicQueueListener(IMusicQueueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJJLIIL().LIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.player.queue.IMusicQueueListenerRegistry
    public final void removeMusicQueueListener(IMusicQueueListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        LJJJLIIL().LIZ.remove(listener);
    }

    @Override // X.InterfaceC2195771Apw
    public final void LJJIIZI(InterfaceC2195621Aph interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        if (!this.e.contains(interceptor)) {
            this.e.add(interceptor);
        }
    }

    public final void LJJJLZIJ(PlayMode playMode) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(playMode, "playMode");
        Iterator<InterfaceC2195621Aph> it = this.e.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJIL(playMode);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.qu.mus29", "seplmod1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("Dsp.MusicQueueService");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dsp.");
                sb.append("Dsp.MusicQueueService");
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
            }
        }
        InterfaceC2195061Aon interfaceC2195061Aon = this.a;
        if (interfaceC2195061Aon != null) {
            interfaceC2195061Aon.LIZJ(playMode);
        }
        this.b = playMode;
        this.c = C2196861Arh.LIZ(playMode);
        LJJJLIIL().LIZIZ(new ALambdaS930S0100000_46(playMode, 707));
    }

    @Override // X.InterfaceC2194751AoI
    public final void LJIIIZ(C2194581Ao1 c2194581Ao1, C18RH c18rh) throws JSONException {
        LJJJLL(c2194581Ao1, c18rh);
    }

    public final void LJJJLL(C2194581Ao1 c2194581Ao1, C18RH c18rh) throws JSONException {
        LIZLLL(c2194581Ao1, c18rh);
        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
        if (interfaceC2194661Ao9 != null) {
            interfaceC2194661Ao9.play(c18rh);
        }
    }

    @Override // X.InterfaceC2194801AoN
    public final void LIZLLL(C2194581Ao1 c2194581Ao1, C18RH c18rh) throws JSONException {
        DspPlaylist dspPlaylist;
        InterfaceC2194661Ao9 interfaceC2194661Ao9;
        Object objCreateFailure;
        if (c2194581Ao1 == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setCurrentDataSource -> data is empty, operation: ");
            sb.append(c18rh);
            C2198431AuE.LIZ("Dsp.MusicQueueService", StringBuilderCache.release(sb));
            return;
        }
        this.f = c18rh;
        Iterator<InterfaceC2195621Aph> it = this.e.iterator();
        C2194581Ao1 c2194581Ao1LJJIJIIJIL = c2194581Ao1;
        while (it.hasNext()) {
            try {
                c2194581Ao1LJJIJIIJIL = it.next().LJJIJIIJIL(c2194581Ao1LJJIJIIJIL, c18rh);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.qu.mus29", "secudso", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("Dsp.MusicQueueService");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Dsp.");
                sb2.append("Dsp.MusicQueueService");
                c21712719rW.LIZIZ(StringBuilderCache.release(sb2), null, thM1869exceptionOrNullimpl);
            }
        }
        if (c2194581Ao1LJJIJIIJIL != null) {
            InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class);
            if (interfaceC2194661Ao92 != null) {
                interfaceC2194661Ao92.stop(new C18RH("STOP_FROM_DATA_SOURCE_CHANGED"));
            }
            InterfaceC2195061Aon interfaceC2195061Aon = this.a;
            if (interfaceC2195061Aon != null) {
                List<C2194581Ao1> listLIZIZ = interfaceC2195061Aon.LIZIZ();
                if (listLIZIZ != null) {
                    Iterator<C2194581Ao1> it2 = listLIZIZ.iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        if (Intrinsics.areEqual(it2.next().getId(), c2194581Ao1LJJIJIIJIL.getId())) {
                            break;
                        } else {
                            i++;
                        }
                    }
                    i = -1;
                    interfaceC2195061Aon.LIZ(i);
                } else {
                    i = -1;
                    interfaceC2195061Aon.LIZ(i);
                }
            }
            if (Intrinsics.areEqual(c2194581Ao1LJJIJIIJIL, getCurrent()) && (interfaceC2194661Ao9 = (InterfaceC2194661Ao9) getService(InterfaceC2194661Ao9.class)) != null) {
                interfaceC2194661Ao9.LJJJJJL(c2194581Ao1LJJIJIIJIL);
            }
            InterfaceC2195061Aon interfaceC2195061Aon2 = this.a;
            if ((interfaceC2195061Aon2 instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061Aon2) != null) {
                dspPlaylist.LJIIIIZZ().LIZ = c2194581Ao1;
            }
            LJJJLIIL().LIZIZ(new ALambdaS518S0200000_46(c2194581Ao1LJJIJIIJIL, c18rh, 150));
        }
    }

    @Override // X.InterfaceC2194801AoN
    public final void LJJIIZ(InterfaceC2195061Aon interfaceC2195061Aon, C18RH c18rh, boolean z) throws JSONException {
        DspPlaylist dspPlaylist;
        DspPlaylist dspPlaylist2;
        Object objCreateFailure;
        Iterator<InterfaceC2195621Aph> it = this.e.iterator();
        while (it.hasNext()) {
            try {
                it.next().LJJIL(interfaceC2195061Aon);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.qu.mus29", "sepla5", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("Dsp.MusicQueueService");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dsp.");
                sb.append("Dsp.MusicQueueService");
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
            }
        }
        if (interfaceC2195061Aon != null) {
            InterfaceC2195061Aon interfaceC2195061Aon2 = this.a;
            if (!Intrinsics.areEqual(interfaceC2195061Aon2, interfaceC2195061Aon) && (interfaceC2195061Aon2 instanceof DspPlaylist) && (dspPlaylist = (DspPlaylist) interfaceC2195061Aon2) != null && (interfaceC2195061Aon instanceof DspPlaylist) && (dspPlaylist2 = (DspPlaylist) interfaceC2195061Aon) != null && Intrinsics.areEqual(interfaceC2195061Aon2.getClass(), interfaceC2195061Aon.getClass())) {
                ConcurrentHashMap<String, C1920200zxX> concurrentHashMapLJIIJ = dspPlaylist.LJIIJ();
                if (!concurrentHashMapLJIIJ.isEmpty()) {
                    dspPlaylist2.LJIIJ().clear();
                    dspPlaylist2.LJIIJ().putAll(concurrentHashMapLJIIJ);
                    Iterator<C2194581Ao1> it2 = dspPlaylist2.LJII().iterator();
                    while (it2.hasNext()) {
                        C2194581Ao1 next = it2.next();
                        Intrinsics.checkNotNull(next);
                        dspPlaylist2.LJIILLIIL(next);
                    }
                }
            }
            this.a = interfaceC2195061Aon;
            if (z) {
                LIZLLL(getCurrent(), c18rh);
            }
            LJJJLIIL().LIZIZ(new ALambdaS930S0100000_46(interfaceC2195061Aon, 708));
        }
    }
}
