package com.ss.android.ugc.aweme.player.player;

import X.C1216580hef;
import X.C18RH;
import X.C21712719rW;
import X.C2194581Ao1;
import X.C2195581Apd;
import X.C2195731Aps;
import X.C2199081AvH;
import X.InterfaceC2194661Ao9;
import X.InterfaceC2199061AvF;
import X.InterfaceC2199161AvP;
import X.InterfaceC2199981Awj;
import X.InterfaceC2199991Awk;
import android.content.Context;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.mute.api.IMuteModeService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.ALambdaS12S0000001_46;
import kotlin.jvm.internal.ALambdaS12S0002000_46;
import kotlin.jvm.internal.ALambdaS42S0000100_46;
import kotlin.jvm.internal.ALambdaS72S0200100_46;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MusicPlayerService extends C2195731Aps implements InterfaceC2194661Ao9, InterfaceC2199061AvF {
    public final InterfaceC2199981Awj a;
    public final CopyOnWriteArrayList<InterfaceC2199991Awk> b;
    public final Lazy c;
    public C18RH d;
    public C18RH e;
    public C2194581Ao1 f;

    @Override // X.InterfaceC2195751Apu
    public final C18RH LJIIIIZZ() {
        return this.e;
    }

    @Override // X.InterfaceC2195751Apu
    public final C18RH LJIIJ() {
        return this.d;
    }

    @Override // X.InterfaceC2194661Ao9
    public final PlaybackState LIZ() {
        return this.a.LIZ();
    }

    @Override // X.InterfaceC2194661Ao9
    public final int LIZJ() {
        return this.a.LIZJ();
    }

    @Override // X.InterfaceC2194661Ao9
    public final boolean LJIIJJI() {
        return this.a.LJIIJJI();
    }

    @Override // X.InterfaceC2194661Ao9
    public final float LJIILJJIL() {
        return this.a.LJIILJJIL();
    }

    @Override // X.InterfaceC2194661Ao9
    public final long getCurrentPlaybackTime() {
        return this.a.getCurrentPlaybackTime();
    }

    @Override // X.InterfaceC2194661Ao9
    public final long getDuration() {
        return this.a.getDuration();
    }

    @Override // X.InterfaceC2194661Ao9
    public final int getVideoHeight() {
        return this.a.getVideoHeight();
    }

    @Override // X.InterfaceC2194661Ao9
    public final int getVideoWidth() {
        return this.a.getVideoWidth();
    }

    @Override // X.InterfaceC2194661Ao9
    public final float getVolume() {
        return this.a.getVolume();
    }

    @Override // X.C2195731Aps, X.InterfaceC2199861AwX
    public final void onUnRegister() {
        super.onUnRegister();
        release();
    }

    @Override // X.InterfaceC2199061AvF
    public final void onCompletion() {
        LJJJLL(AFLambdaS405S0000000_46.get$arr$(249));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepare() {
        LJJJLL(AFLambdaS405S0000000_46.get$arr$(250));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPrepared() {
        LJJJLL(AFLambdaS405S0000000_46.get$arr$(251));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onRenderStart() {
        LJJJLL(AFLambdaS405S0000000_46.get$arr$(252));
    }

    @Override // X.InterfaceC2199971Awi
    public final void release() {
        this.a.release();
        this.b.clear();
        ((CopyOnWriteArrayList) this.c.getValue()).clear();
        this.e = null;
        this.d = null;
    }

    @Override // X.InterfaceC2194661Ao9
    public final void LJII(long j) {
        this.a.LJII(j);
    }

    @Override // X.InterfaceC2194661Ao9
    public final void setRadioMode(boolean z) {
        this.a.setRadioMode(z);
    }

    @Override // X.InterfaceC2194661Ao9
    public final void setSurface(Surface surface) {
        this.a.setSurface(surface);
    }

    @Override // X.InterfaceC2194661Ao9
    public final void LJFF(ScaleType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.a.LJFF(type);
    }

    @Override // X.InterfaceC2195501ApV
    public final void LJJ(InterfaceC2199991Awk interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.b.remove(interceptor);
    }

    @Override // X.InterfaceC2195501ApV
    public final void LJJJIL(InterfaceC2199991Awk interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.b.add(interceptor);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onBufferingUpdate(float f) {
        LJJJLL(new ALambdaS12S0000001_46(f, 0));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onLoadStateChanged(LoadingState loadingState) {
        Intrinsics.checkNotNullParameter(loadingState, "loadingState");
        LJJJLL(new ALambdaS930S0100000_46(loadingState, 697));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayableChanged(C2194581Ao1 playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        LJJJLL(new ALambdaS930S0100000_46(playable, 698));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChanged(long j) {
        LJJJLL(new ALambdaS42S0000100_46(j, 0));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackTimeChangedFast(long j) {
        LJJJLL(new ALambdaS42S0000100_46(j, 1));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlayerInfoSet(IPlayable playable) {
        Intrinsics.checkNotNullParameter(playable, "playable");
        LJJJLL(new ALambdaS930S0100000_46(playable, 700));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onSeekStateChanged(SeekState seekState) {
        Intrinsics.checkNotNullParameter(seekState, "seekState");
        LJJJLL(new ALambdaS930S0100000_46(seekState, 701));
    }

    @Override // X.InterfaceC2194161AnL
    public final void LJJJJI(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((CopyOnWriteArrayList) this.c.getValue()).contains(listener)) {
            ((CopyOnWriteArrayList) this.c.getValue()).add(listener);
        }
    }

    @Override // X.InterfaceC2194161AnL
    public final void LJJJJZ(InterfaceC2199061AvF listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        ((CopyOnWriteArrayList) this.c.getValue()).remove(listener);
    }

    @Override // X.InterfaceC2194661Ao9
    public final void pause(C18RH c18rh) {
        this.d = c18rh;
        LJJJLIIL(new ALambdaS877S0100000_46(this, 949), new ALambdaS930S0100000_46(c18rh, 702));
    }

    @Override // X.InterfaceC2194661Ao9
    public final void play(C18RH c18rh) {
        LJJJLIIL(new ALambdaS877S0100000_46(this, 950), new ALambdaS930S0100000_46(c18rh, 703));
    }

    @Override // X.InterfaceC2194661Ao9
    public final void resume(C18RH c18rh) {
        LJJJLIIL(new ALambdaS877S0100000_46(this, 951), new ALambdaS930S0100000_46(c18rh, 704));
    }

    @Override // X.InterfaceC2194661Ao9
    public final void stop(C18RH c18rh) {
        this.e = c18rh;
        LJJJLIIL(new ALambdaS877S0100000_46(this, 952), new ALambdaS930S0100000_46(c18rh, 705));
    }

    @Override // X.InterfaceC2194661Ao9
    public final void LJJJJJL(C2194581Ao1 playable) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(playable, "playable");
        Iterator<InterfaceC2199991Awk> it = this.b.iterator();
        C2194581Ao1 c2194581Ao1ProcessPlayable = playable;
        while (it.hasNext()) {
            try {
                c2194581Ao1ProcessPlayable = it.next().processPlayable(c2194581Ao1ProcessPlayable);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pl.mus21", "sepla3", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("Dsp.MusicPlayerService");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dsp.");
                sb.append("Dsp.MusicPlayerService");
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
            }
        }
        this.f = playable;
        this.a.LJJJJIZL(c2194581Ao1ProcessPlayable, false);
    }

    public final void LJJJLL(Function1<? super InterfaceC2199061AvF, Unit> function1) {
        Object objCreateFailure;
        Iterator it = ((CopyOnWriteArrayList) this.c.getValue()).iterator();
        while (it.hasNext()) {
            try {
                InterfaceC2199061AvF interfaceC2199061AvF = (InterfaceC2199061AvF) it.next();
                Intrinsics.checkNotNull(interfaceC2199061AvF);
                function1.invoke(interfaceC2199061AvF);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pl.mus21", "prcal1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                C21712719rW c21712719rW = new C21712719rW("Dsp.MusicPlayerService");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Dsp.");
                sb.append("Dsp.MusicPlayerService");
                c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
            }
        }
    }

    @Override // X.InterfaceC2199061AvF
    public final void onError(C2195581Apd errorCode) {
        List<String> listSubList;
        Intrinsics.checkNotNullParameter(errorCode, "errorCode");
        C2194581Ao1 c2194581Ao1 = this.f;
        if (c2194581Ao1 != null) {
            List<String> playUrl = c2194581Ao1.getPlayUrl();
            int size = 0;
            if (playUrl != null && playUrl.size() > 1) {
                List<String> playUrl2 = c2194581Ao1.getPlayUrl();
                String string = null;
                if (playUrl2 != null) {
                    List<String> playUrl3 = c2194581Ao1.getPlayUrl();
                    if (playUrl3 != null) {
                        size = playUrl3.size();
                    }
                    listSubList = playUrl2.subList(1, size);
                } else {
                    listSubList = null;
                }
                c2194581Ao1.setPlayUrl(listSubList);
                this.a.LJJJJIZL(c2194581Ao1, true);
                this.a.play(true);
                List<String> playUrl4 = c2194581Ao1.getPlayUrl();
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("error_code", errorCode.toString());
                if (playUrl4 != null) {
                    string = playUrl4.toString();
                }
                eventMapBuilderNewBuilder.appendParam("play_urls", string);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("music_performance_media_error_retry", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "com.ss.android.ugc.aweme.music.plugin.GlueLogUtils", "logPlayErrorRetry", "(Lcom/ss/android/ugc/aweme/player/player/ErrorCode;Ljava/util/List;)V", "0");
                return;
            }
        }
        LJJJLL(new ALambdaS930S0100000_46(errorCode, 696));
    }

    @Override // X.InterfaceC2199061AvF
    public final void onPlaybackStateChanged(PlaybackState currentState) {
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        LJJJLL(new ALambdaS930S0100000_46(currentState, 699));
        int[] iArr = C1216580hef.LIZ;
        if (iArr[currentState.ordinal()] != 1) {
            this.e = null;
            this.d = null;
        }
        IMuteModeService iMuteModeServiceLJJ = MuteModeServiceImpl.LJJ();
        int i = iArr[currentState.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && iMuteModeServiceLJJ != null) {
                        iMuteModeServiceLJJ.LJIJ(false);
                        return;
                    }
                    return;
                }
                if (iMuteModeServiceLJJ == null) {
                    return;
                }
                iMuteModeServiceLJJ.LJIJ(false);
                return;
            }
            if (iMuteModeServiceLJJ == null) {
                return;
            }
            iMuteModeServiceLJJ.LJIJ(true);
            return;
        }
        if (iMuteModeServiceLJJ == null) {
            return;
        }
        iMuteModeServiceLJJ.LJIJ(true);
    }

    @Override // X.InterfaceC2199061AvF
    public final void onVideoSizeChanged(int i, int i2) {
        LJJJLL(new ALambdaS12S0002000_46(i, i2, 1));
    }

    @Override // X.InterfaceC2194661Ao9
    public final void LIZIZ(long j, InterfaceC2199161AvP interfaceC2199161AvP) {
        LJJJLIIL(new ALambdaS72S0200100_46(this, j, interfaceC2199161AvP, 1), AFLambdaS405S0000000_46.get$arr$(253));
    }

    public MusicPlayerService(Context mAppContext, C2199081AvH playerFactory) {
        Intrinsics.checkNotNullParameter(mAppContext, "mAppContext");
        Intrinsics.checkNotNullParameter(playerFactory, "playerFactory");
        this.a = playerFactory.LIZ(mAppContext, this);
        this.b = new CopyOnWriteArrayList<>();
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(515));
    }

    public final void LJJJLIIL(Function0 function0, Function1 function1) {
        Object objCreateFailure;
        InterfaceC2199991Awk next;
        Iterator<InterfaceC2199991Awk> it = this.b.iterator();
        while (it.hasNext()) {
            try {
                next = it.next();
                Intrinsics.checkNotNull(next);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.pl.pl.mus21", "calwint5", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!((Boolean) function1.invoke(next)).booleanValue()) {
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    C21712719rW c21712719rW = new C21712719rW("Dsp.MusicPlayerService");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Dsp.");
                    sb.append("Dsp.MusicPlayerService");
                    c21712719rW.LIZIZ(StringBuilderCache.release(sb), null, thM1869exceptionOrNullimpl);
                }
            } else {
                return;
            }
        }
        function0.invoke();
    }
}
