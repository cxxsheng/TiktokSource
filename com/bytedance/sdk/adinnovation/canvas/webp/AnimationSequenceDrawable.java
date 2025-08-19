package com.bytedance.sdk.adinnovation.canvas.webp;

import X.AbstractC1890330zBM;
import X.C1890310zBK;
import X.C2351131Gtw;
import X.C962180b2L;
import X.InterfaceC2351121Gtv;
import X.InterfaceC2351141Gtx;
import X.RunnableC2351091Gts;
import X.RunnableC2351101Gtt;
import X.RunnableC2351111Gtu;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Shader;
import android.graphics.drawable.Animatable;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.adinnovation.canvas.webp.AnimationSequenceDrawable;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;

/* loaded from: classes48.dex */
public final class AnimationSequenceDrawable implements Animatable {
    public static PthreadHandlerThreadV2 y;
    public static TransmitHandler z;
    public final AbstractC1890330zBM a;
    public BitmapShader b;
    public BitmapShader c;
    public final Object d;
    public final InterfaceC2351141Gtx e;
    public boolean f;
    public Bitmap g;
    public Bitmap h;
    public C962180b2L i;
    public C962180b2L j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f8110m;
    public final long n;
    public long o;
    public long p;
    public long q;
    public int r;
    public InterfaceC2351121Gtv s;

    /* renamed from: t, reason: collision with root package name */
    public Surface f8111t;
    public final RunnableC2351091Gts u;
    public final RunnableC2351101Gtt v;
    public final RunnableC2351111Gtu w;
    public static final Object x = new Object();
    public static final C2351131Gtw A = new InterfaceC2351141Gtx() { // from class: X.1Gtw
    };

    @Override // android.graphics.drawable.Animatable
    public final boolean isRunning() {
        boolean z2;
        synchronized (this.d) {
            if (this.r > -1 && !this.f) {
                z2 = true;
            } else {
                z2 = false;
            }
        }
        return z2;
    }

    @Override // android.graphics.drawable.Animatable
    public final void stop() {
        if (isRunning()) {
            synchronized (this.d) {
                this.r = -1;
                this.k = 0;
            }
            QmiHandler.removeCallbacks2(z, this.w);
        }
    }

    @Override // android.graphics.drawable.Animatable
    public final void start() {
        InterfaceC2351121Gtv interfaceC2351121Gtv;
        if (!isRunning()) {
            synchronized (this.d) {
                if (this.f && (interfaceC2351121Gtv = this.s) != null) {
                    interfaceC2351121Gtv.onError();
                }
                if (this.k == 1) {
                    return;
                }
                this.l = 0;
                this.k = 1;
                this.r = (this.r + 1) % this.a.LIZJ();
                z.post(this.u);
            }
        }
    }

    public final void LIZ() {
        Bitmap bitmap;
        InterfaceC2351121Gtv interfaceC2351121Gtv;
        InterfaceC2351121Gtv interfaceC2351121Gtv2;
        if (this.f) {
            return;
        }
        if (this.e == null && (interfaceC2351121Gtv2 = this.s) != null) {
            interfaceC2351121Gtv2.onError();
        }
        synchronized (this.d) {
            if (this.f && (interfaceC2351121Gtv = this.s) != null) {
                interfaceC2351121Gtv.onError();
            }
            this.g = null;
            if (this.k != 2) {
                bitmap = this.h;
                this.h = null;
            } else {
                bitmap = null;
            }
            this.f8111t = null;
            this.f = true;
        }
        this.e.getClass();
        if (bitmap != null) {
            this.e.getClass();
        }
        this.i = null;
        this.j = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007f A[Catch: all -> 0x00e1, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x000f, B:9:0x0012, B:11:0x0018, B:13:0x0025, B:14:0x0027, B:16:0x002f, B:18:0x0033, B:20:0x0056, B:27:0x006d, B:25:0x0065, B:33:0x007f, B:28:0x0074, B:30:0x0078, B:48:0x00ca, B:46:0x00c4, B:47:0x00c9, B:49:0x00cf, B:51:0x00d3, B:52:0x00d8, B:53:0x00df), top: B:60:0x0003 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00d3 A[Catch: all -> 0x00e1, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x000b, B:8:0x000f, B:9:0x0012, B:11:0x0018, B:13:0x0025, B:14:0x0027, B:16:0x002f, B:18:0x0033, B:20:0x0056, B:27:0x006d, B:25:0x0065, B:33:0x007f, B:28:0x0074, B:30:0x0078, B:48:0x00ca, B:46:0x00c4, B:47:0x00c9, B:49:0x00cf, B:51:0x00d3, B:52:0x00d8, B:53:0x00df), top: B:60:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            Method dump skipped, instructions count: 228
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.adinnovation.canvas.webp.AnimationSequenceDrawable.LIZIZ():void");
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Gts] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Gtt] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1Gtu] */
    public AnimationSequenceDrawable(C1890310zBK c1890310zBK, Surface surface) {
        C2351131Gtw c2351131Gtw = A;
        this.d = new Object();
        this.f = false;
        this.f8110m = 3;
        this.n = 0L;
        this.u = new Runnable() { // from class: X.1Gts
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmap;
                boolean z2;
                long jCurrentTimeMillis = System.currentTimeMillis();
                synchronized (this.a.d) {
                    AnimationSequenceDrawable animationSequenceDrawable = this.a;
                    if (animationSequenceDrawable.f) {
                        return;
                    }
                    int i = animationSequenceDrawable.r;
                    if (i < 0) {
                        return;
                    }
                    Bitmap bitmap2 = animationSequenceDrawable.h;
                    C962180b2L c962180b2L = animationSequenceDrawable.j;
                    animationSequenceDrawable.k = 2;
                    try {
                        animationSequenceDrawable.a.LIZIZ(i, bitmap2, c962180b2L);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.sd.adinnovation.can1.webp.AnimationSequenceDrawable$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    synchronized (this.a.d) {
                        AnimationSequenceDrawable animationSequenceDrawable2 = this.a;
                        bitmap = null;
                        z2 = false;
                        if (animationSequenceDrawable2.f) {
                            Bitmap bitmap3 = animationSequenceDrawable2.h;
                            animationSequenceDrawable2.h = null;
                            bitmap = bitmap3;
                        } else if (animationSequenceDrawable2.r >= 0 && animationSequenceDrawable2.k == 2) {
                            animationSequenceDrawable2.o = System.currentTimeMillis();
                            this.a.k = 3;
                            z2 = true;
                        }
                    }
                    this.a.q = System.currentTimeMillis() - jCurrentTimeMillis;
                    AnimationSequenceDrawable animationSequenceDrawable3 = this.a;
                    long j = animationSequenceDrawable3.q + animationSequenceDrawable3.p;
                    if (z2) {
                        long j2 = animationSequenceDrawable3.n;
                        long j3 = 0;
                        if (j <= j2 && j > 0 && j < j2) {
                            j3 = j2 - j;
                        }
                        AnimationSequenceDrawable.z.postDelayed(animationSequenceDrawable3.w, j3);
                    }
                    if (bitmap != null) {
                        this.a.e.getClass();
                    }
                }
            }
        };
        this.v = new Runnable() { // from class: X.1Gtt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnimationSequenceDrawable animationSequenceDrawable;
                synchronized (this.a.d) {
                    animationSequenceDrawable = this.a;
                    animationSequenceDrawable.r = -1;
                    animationSequenceDrawable.k = 0;
                }
                InterfaceC2351121Gtv interfaceC2351121Gtv = animationSequenceDrawable.s;
                if (interfaceC2351121Gtv != null) {
                    interfaceC2351121Gtv.onFinished();
                }
            }
        };
        this.w = new Runnable() { // from class: X.1Gtu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AnimationSequenceDrawable animationSequenceDrawable;
                boolean z2;
                synchronized (this.a.d) {
                    animationSequenceDrawable = this.a;
                    if (animationSequenceDrawable.r >= 0 && animationSequenceDrawable.k == 3) {
                        animationSequenceDrawable.k = 4;
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    animationSequenceDrawable.LIZIZ();
                }
            }
        };
        int iLJ = c1890310zBK.LJ();
        int iLIZLLL = c1890310zBK.LIZLLL();
        this.e = c2351131Gtw;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLJ, iLIZLLL, Bitmap.Config.ARGB_8888);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getConfig();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        this.g = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iLJ, iLIZLLL, config);
        bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2.getConfig();
        this.h = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2;
        Bitmap bitmap = this.g;
        Shader.TileMode tileMode = Shader.TileMode.CLAMP;
        this.b = new BitmapShader(bitmap, tileMode, tileMode);
        Bitmap bitmap2 = this.h;
        Shader.TileMode tileMode2 = Shader.TileMode.CLAMP;
        this.c = new BitmapShader(bitmap2, tileMode2, tileMode2);
        C962180b2L c962180b2L = new C962180b2L();
        this.i = c962180b2L;
        this.j = new C962180b2L();
        this.r = -1;
        this.a = c1890310zBK;
        long j = c1890310zBK.LIZIZ;
        this.n = j;
        c1890310zBK.LIZIZ(0, this.g, c962180b2L);
        if (j < 20) {
            this.n = 40L;
        }
        synchronized (x) {
            if (y == null) {
                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("BaseAnimationSequence", -4);
                y = pthreadHandlerThreadV2;
                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                TransmitHandler transmitHandler = new TransmitHandler(y.getLooper());
                QmiHandler.setName2(transmitHandler, "AnimationSequenceDrawable_initializeDecodingThread_sDecodingThreadHandler");
                z = transmitHandler;
            }
        }
        this.f8111t = surface;
    }
}
