package com.bytedance.android.shopping.widget.ecvideoplayer;

import X.AbstractRunnableC20270014Cx;
import X.C14D4;
import X.C14D6;
import X.C20269114Co;
import X.C20269314Cq;
import X.C20269514Cs;
import X.C20270114Cy;
import X.HandlerC20269214Cp;
import X.InterfaceC20268814Cl;
import X.RunnableC1353450lDQ;
import android.content.Context;
import android.os.Looper;
import android.os.Message;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoPlayer;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.SeekCompletionListener;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.ALambdaS565S0200000_40;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class ECVideoPlayer implements VideoEngineListener {
    public static final /* synthetic */ int q = 0;
    public final AVScene a;
    public TTVideoEngine b;
    public final C20269314Cq c;
    public volatile boolean d;
    public boolean e;
    public final LinkedList<InterfaceC20268814Cl> f;
    public final LinkedList<InterfaceC20268814Cl> g;
    public final C20269514Cs h;
    public int i;
    public int j;
    public boolean k;
    public volatile boolean l;

    /* renamed from: m, reason: collision with root package name */
    public Error f7293m;
    public final HandlerC20269214Cp n;
    public final ReentrantLock o;
    public final Condition p;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    public final List<InterfaceC20268814Cl> LIZLLL() {
        this.g.clear();
        this.g.addAll(this.f);
        return this.g;
    }

    public final boolean LJ() {
        if (this.h.LIZLLL == 4) {
            return true;
        }
        return false;
    }

    public final boolean LJFF() {
        if (this.h.LIZLLL == 3) {
            return true;
        }
        return false;
    }

    public final void LIZIZ() {
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
        } else {
            throw new IllegalStateException("only main thread can touch");
        }
    }

    public final void LJIIJ() {
        LIZIZ();
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14D0
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    C20269514Cs c20269514Cs = this.c.h;
                    c20269514Cs.getClass();
                    if (c20269514Cs.LIZJ(3)) {
                        this.c.LJII(this);
                        tTVideoEngine.pause();
                    } else {
                        this.c.LJI(this);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }
            });
        }
    }

    public final void LJIIJJI() {
        LIZIZ();
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14Cr
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    C20269514Cs c20269514Cs = this.c.h;
                    c20269514Cs.getClass();
                    if (c20269514Cs.LIZJ(0, 4, -1)) {
                        this.c.LJII(this);
                        if (this.c.h.LIZLLL == 0 || this.c.h.LIZLLL == -1) {
                            this.c.h.LIZ(7);
                            this.c.LIZJ();
                        }
                        ECVideoPlayer eCVideoPlayer = this.c;
                        TTVideoEngine tTVideoEngine2 = eCVideoPlayer.b;
                        if (tTVideoEngine2 != null) {
                            tTVideoEngine2.setIsMute(eCVideoPlayer.k);
                        }
                        if (this.c.a.getTag().length() > 0) {
                            tTVideoEngine.setTag(this.c.a.getTag());
                        }
                        if (this.c.a.getSubTag().length() > 0) {
                            tTVideoEngine.setSubTag(this.c.a.getSubTag());
                        }
                        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECVideoPlayer");
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("play tag: ");
                        sb.append(this.c.a.getTag());
                        sb.append(", subTag: ");
                        sb.append(this.c.a.getSubTag());
                        eCLoggerTag.i(StringBuilderCache.release(sb));
                        tTVideoEngine.play();
                        return;
                    }
                    this.c.LJI(this);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }
            });
        }
    }

    public final void LJIJ() {
        LIZIZ();
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14Ct
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    C20269514Cs c20269514Cs = this.c.h;
                    c20269514Cs.getClass();
                    if (c20269514Cs.LIZJ(3, 4, 2)) {
                        this.c.LJII(this);
                        tTVideoEngine.stop();
                        if (this.c.h.LIZLLL == 2) {
                            ECVideoPlayer eCVideoPlayer = this.c;
                            eCVideoPlayer.j = 0;
                            eCVideoPlayer.i = 0;
                            eCVideoPlayer.h.LIZ(0);
                            QmiHandler.removeMessages2(eCVideoPlayer.n, 1);
                            eCVideoPlayer.LIZJ();
                            return;
                        }
                        return;
                    }
                    this.c.LJI(this);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(2);
                }
            });
        }
    }

    public final void LIZJ() {
        ALambdaS871S0100000_40 aLambdaS871S0100000_40 = new ALambdaS871S0100000_40(this, 5);
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            aLambdaS871S0100000_40.invoke();
        } else {
            post(new RunnableC1353450lDQ(aLambdaS871S0100000_40));
        }
    }

    public final void LJIIIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" onSurfaceDestroy");
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        LIZIZ();
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx(this) { // from class: X.14Cv
                public CallbackRunnable _d_p;
                public final /* synthetic */ ECVideoPlayer d;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    tTVideoEngine.setSurface(null);
                    this.d.d = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("PlayerTaskExecutor");
                    sb2.append(LIZ().hashCode());
                    sb2.append(" run ");
                    sb2.append(LIZJ());
                    sb2.append(" onSurfaceDestroy");
                    C20269114Co.LIZ(StringBuilderCache.release(sb2));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(10);
                    this.d = this;
                }
            });
        }
    }

    public final void LJIIL() {
        LIZIZ();
        this.h.LIZ(6);
        final TTVideoEngine tTVideoEngine = this.b;
        this.b = null;
        Iterator<InterfaceC20268814Cl> it = LIZLLL().iterator();
        while (it.hasNext()) {
            it.next().onRelease();
        }
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14D3
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    this.c.LJII(this);
                    tTVideoEngine.releaseAsync();
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(3);
                }
            });
            QmiHandler.removeMessages2(this.n, 1);
        }
    }

    public /* synthetic */ ECVideoPlayer(Context context) {
        this(context, AVScene.CONTENT_DEFAULT);
    }

    public final void LJIILIIL(InterfaceC20268814Cl ecVideoListener) {
        Intrinsics.checkNotNullParameter(ecVideoListener, "ecVideoListener");
        LIZIZ();
        this.f.remove(ecVideoListener);
    }

    public final void LJIILL(boolean z) {
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setLooping(z);
        }
        this.e = z;
    }

    public final void LJIILLIIL(boolean z) {
        this.k = z;
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setIsMute(z);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
        onError(new Error("error", 0, String.valueOf(i)));
    }

    public final void LJIILJJIL(final int i) {
        LIZIZ();
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new C14D4() { // from class: X.14Cw
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() throws InterruptedException {
                    C20269514Cs c20269514Cs = this.d.h;
                    c20269514Cs.getClass();
                    if (c20269514Cs.LIZJ(3, 4)) {
                        TTVideoEngine tTVideoEngine2 = tTVideoEngine;
                        int i2 = i;
                        final ECVideoPlayer eCVideoPlayer = this.d;
                        tTVideoEngine2.seekTo(i2, new SeekCompletionListener() { // from class: X.14D1
                            @Override // com.ss.ttvideoengine.SeekCompletionListener
                            public final void onCompletion(boolean z) {
                                eCVideoPlayer.o.lock();
                                eCVideoPlayer.p.signalAll();
                                eCVideoPlayer.o.unlock();
                            }
                        });
                        this.d.o.lock();
                        this.d.p.await();
                        this.d.o.unlock();
                        this.d.LJII(this);
                        return;
                    }
                    this.d.LJI(this);
                }
            });
        }
    }

    public final void LJIIZILJ(final String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        LIZIZ();
        if (this.b != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14D2
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    TTVideoEngine tTVideoEngine = this.c.b;
                    if (tTVideoEngine != null) {
                        tTVideoEngine.setDirectURL(url);
                    }
                    this.c.LJII(this);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(4);
                }
            });
        }
    }

    public final void LIZ(InterfaceC20268814Cl ecVideoListener) {
        Intrinsics.checkNotNullParameter(ecVideoListener, "ecVideoListener");
        LIZIZ();
        this.f.add(ecVideoListener);
        ALambdaS565S0200000_40 aLambdaS565S0200000_40 = new ALambdaS565S0200000_40(this, ecVideoListener, 0);
        if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
            aLambdaS565S0200000_40.invoke();
        } else {
            post(new RunnableC1353450lDQ(aLambdaS565S0200000_40));
        }
    }

    public final void LJI(AbstractRunnableC20270014Cx playerTask) {
        Intrinsics.checkNotNullParameter(playerTask, "playerTask");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" ignore ");
        sb.append(playerTask.LIZJ());
        sb.append(" PlayerState = ");
        sb.append(C14D6.LIZ(this.h.LIZLLL));
        sb.append(" due to error or release");
        C20269114Co.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJII(AbstractRunnableC20270014Cx playerTask) {
        Intrinsics.checkNotNullParameter(playerTask, "playerTask");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" run ");
        sb.append(playerTask.LIZJ());
        sb.append(" PlayerState = ");
        sb.append(C14D6.LIZ(this.h.LIZLLL));
        C20269114Co.LIZ(StringBuilderCache.release(sb));
    }

    public final void LJIIIIZZ(final Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" onSurfaceCreated surface");
        sb.append(surface.hashCode());
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        LIZIZ();
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14Cu
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    if (surface.isValid()) {
                        tTVideoEngine.setSurface(surface);
                        this.d = true;
                        if (!surface.isValid()) {
                            tTVideoEngine.setSurface(null);
                            this.d = false;
                        }
                    }
                    if (this.d) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("PlayerTaskExecutor");
                        sb2.append(LIZ().hashCode());
                        sb2.append(" run setSurface success ");
                        sb2.append(LIZJ());
                        sb2.append(" surface = ");
                        sb2.append(surface.hashCode());
                        sb2.append(" isSurfaceValid = ");
                        sb2.append(surface.isValid());
                        C20269114Co.LIZ(StringBuilderCache.release(sb2));
                        return;
                    }
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("PlayerTaskExecutor");
                    sb3.append(LIZ().hashCode());
                    sb3.append(" run setSurface fail ");
                    sb3.append(LIZJ());
                    sb3.append(" surface = ");
                    sb3.append(surface.hashCode());
                    sb3.append(" isSurfaceValid = ");
                    sb3.append(surface.isValid());
                    C20269114Co.LIZ(StringBuilderCache.release(sb3));
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(10);
                }
            });
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" onPrepared isInErrorProcessing=");
        sb.append(this.l);
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        if (this.l) {
            return;
        }
        this.h.LIZ(2);
        if (!QmiHandler.hasMessages2(this.n, 1)) {
            sendEmptyMessage(1);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" DispatchPlayerEvent onRenderStart");
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        Iterator<InterfaceC20268814Cl> it = LIZLLL().iterator();
        while (it.hasNext()) {
            it.next().onRenderStart();
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        int duration;
        if (!this.e) {
            if (this.b != null) {
                this.c.LIZJ(new C20270114Cy(5));
            }
            for (InterfaceC20268814Cl interfaceC20268814Cl : LIZLLL()) {
                TTVideoEngine tTVideoEngine2 = this.b;
                int duration2 = 0;
                if (tTVideoEngine2 != null) {
                    duration = tTVideoEngine2.getDuration();
                } else {
                    duration = 0;
                }
                TTVideoEngine tTVideoEngine3 = this.b;
                if (tTVideoEngine3 != null) {
                    duration2 = tTVideoEngine3.getDuration();
                }
                interfaceC20268814Cl.onProgressUpdate(duration, duration2);
                interfaceC20268814Cl.onPlayCompleted();
            }
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" onError RetryStrategy=");
        if (error != null) {
            numValueOf = Integer.valueOf(error.getRetryStrategy());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(" onError=");
        sb.append(error);
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        if (this.l) {
            return;
        }
        this.f7293m = error;
        this.l = true;
        this.h.LIZ(-1);
        final TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            this.c.LIZJ(new AbstractRunnableC20270014Cx() { // from class: X.14Cz
                public CallbackRunnable _d_p;

                @Override // X.AbstractRunnableC20270014Cx
                public final void LIZIZ() {
                    this.c.LJII(this);
                    tTVideoEngine.stop();
                    QmiHandler.removeMessages2(this.c.n, 1);
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(6);
                }
            });
        }
        LIZJ();
    }

    public ECVideoPlayer(Context context, AVScene scene) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = scene;
        this.b = new TTVideoEngine(context, 0);
        C20269314Cq c20269314Cq = new C20269314Cq(this);
        this.c = c20269314Cq;
        this.f = new LinkedList<>();
        this.g = new LinkedList<>();
        C20269514Cs c20269514Cs = new C20269514Cs();
        this.h = c20269514Cs;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.14Cp
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                int currentPlaybackTime;
                int duration;
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1) {
                    ECVideoPlayer eCVideoPlayer = this.r;
                    TTVideoEngine tTVideoEngine = eCVideoPlayer.b;
                    if (tTVideoEngine != null && tTVideoEngine.getCurrentPlaybackTime() > 0 && eCVideoPlayer.h.LIZLLL == 2) {
                        eCVideoPlayer.h.LIZ(3);
                        eCVideoPlayer.LIZJ();
                    }
                    for (InterfaceC20268814Cl interfaceC20268814Cl : eCVideoPlayer.LIZLLL()) {
                        TTVideoEngine tTVideoEngine2 = eCVideoPlayer.b;
                        if (tTVideoEngine2 != null) {
                            currentPlaybackTime = tTVideoEngine2.getCurrentPlaybackTime();
                        } else {
                            currentPlaybackTime = 0;
                        }
                        TTVideoEngine tTVideoEngine3 = eCVideoPlayer.b;
                        if (tTVideoEngine3 != null) {
                            duration = tTVideoEngine3.getDuration();
                        } else {
                            duration = 0;
                        }
                        interfaceC20268814Cl.onProgressUpdate(currentPlaybackTime, duration);
                    }
                    sendEmptyMessageDelayed(1, 500L);
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "ECVideoPlayer_<init>_handler");
        this.n = (HandlerC20269214Cp) transmitHandler;
        TTVideoEngine tTVideoEngine = this.b;
        if (tTVideoEngine != null) {
            tTVideoEngine.setListener(this);
            tTVideoEngine.setTag(scene.getTag());
            tTVideoEngine.setSubTag(scene.getSubTag());
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECVideoPlayer");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init tag: ");
            sb.append(scene.getTag());
            sb.append(", subTag: ");
            sb.append(scene.getSubTag());
            eCLoggerTag.i(StringBuilderCache.release(sb));
        }
        c20269514Cs.LIZJ = c20269314Cq.hashCode();
        TTVideoEngine tTVideoEngine2 = this.b;
        if (tTVideoEngine2 != null) {
            tTVideoEngine2.setIntOption(4, 1);
        }
        ReentrantLock reentrantLock = new ReentrantLock();
        this.o = reentrantLock;
        this.p = reentrantLock.newCondition();
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" onLoadStateChanged ");
        sb.append(i);
        sb.append(" isInErrorProcessing=");
        sb.append(this.l);
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        if (this.l) {
            return;
        }
        if (i != 1) {
            if (i == 2) {
                if (this.h.LIZLLL == 0) {
                    this.h.LIZ(7);
                    LIZJ();
                    return;
                } else {
                    if (!LJFF() && this.h.LIZLLL != 2) {
                        return;
                    }
                    this.h.LIZ(8);
                    LIZJ();
                    return;
                }
            }
            return;
        }
        if (this.h.LIZLLL == 7) {
            this.h.LIZ(2);
            LIZJ();
            if (QmiHandler.hasMessages2(this.n, 1)) {
                return;
            }
            sendEmptyMessage(1);
            return;
        }
        if (this.h.LIZLLL != 8) {
            return;
        }
        this.h.LIZ(3);
        LIZJ();
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject playErrorInfo;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlayerTaskExecutor");
        sb.append(this.c.hashCode());
        sb.append(" onPlaybackStateChanged ");
        sb.append(i);
        sb.append(" isInErrorProcessing=");
        sb.append(this.l);
        C20269114Co.LIZ(StringBuilderCache.release(sb));
        if (this.l) {
            if (i == 0) {
                this.l = false;
                return;
            }
            return;
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        if (tTVideoEngine != null && (playErrorInfo = tTVideoEngine.getPlayErrorInfo()) != null) {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(playErrorInfo);
                        } else {
                            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = null;
                        }
                        onError(new Error("error", 0, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        return;
                    }
                    return;
                }
                this.h.LIZ(4);
                QmiHandler.removeMessages2(this.n, 1);
                LIZJ();
                return;
            }
            if (!QmiHandler.hasMessages2(this.n, 1)) {
                sendEmptyMessage(1);
            }
            this.h.LIZ(3);
            LIZJ();
            return;
        }
        this.j = 0;
        this.i = 0;
        this.h.LIZ(0);
        QmiHandler.removeMessages2(this.n, 1);
        LIZJ();
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
        this.i = i;
        this.j = i2;
        Iterator<InterfaceC20268814Cl> it = LIZLLL().iterator();
        while (it.hasNext()) {
            it.next().onVideoSizeChanged(i, i2);
        }
    }
}
