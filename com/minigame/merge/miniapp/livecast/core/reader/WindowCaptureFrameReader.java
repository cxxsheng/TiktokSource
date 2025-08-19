package com.minigame.merge.miniapp.livecast.core.reader;

import X.C0JA8;
import X.C1774160w9z;
import X.C1774180wA1;
import X.C1774200wA3;
import X.HandlerC1774190wA2;
import X.RunnableC1774170wA0;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.media.Image;
import android.media.ImageReader;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.view.Surface;
import com.bytedance.bdp.appbase.base.bdptask.BdpHandler;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.livecast.core.reader.WindowCaptureFrameReader;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.nio.ByteBuffer;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS1020S0100000_35;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class WindowCaptureFrameReader implements C0JA8 {
    public C1774160w9z LIZ;
    public final HandlerC1774190wA2 LIZIZ;
    public final CustomerHandler LIZJ;
    public final PthreadHandlerThreadV2 LIZLLL;
    public final PthreadHandlerThreadV2 LJ;
    public Rect LJFF;
    public final Object LJI;
    public boolean LJII;
    public final C1774200wA3 LJIIIIZZ;
    public C1774180wA1 LJIIIZ;
    public final long LJIIJ;
    public final int LJIIJJI;

    @Override // X.C0JA8
    public final void release() {
        stop().certain(new ALambdaS1020S0100000_35(this, 3)).start();
    }

    @Override // X.C0JA8
    public final Chain<Throwable> stop() {
        return Chain.Companion.create().map(new ALambdaS972S0100000_35(this, 38));
    }

    @Override // X.C0JA8
    public final void LIZ(Surface surface) {
        if (surface != null) {
            C1774200wA3 c1774200wA3 = this.LJIIIIZZ;
            c1774200wA3.getClass();
            c1774200wA3.LIZ = surface;
        }
    }

    public WindowCaptureFrameReader(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("frameReader-producer");
        this.LIZLLL = pthreadHandlerThreadV2;
        PthreadHandlerThreadV2 pthreadHandlerThreadV22 = new PthreadHandlerThreadV2("frameReader-customer");
        this.LJ = pthreadHandlerThreadV22;
        this.LJI = new Object();
        this.LJIIIIZZ = new C1774200wA3();
        this.LJIIJ = 50L;
        this.LJIIJJI = 3;
        ThreadMethodProxy.start(pthreadHandlerThreadV2);
        ThreadMethodProxy.start(pthreadHandlerThreadV22);
        Looper looper = pthreadHandlerThreadV2.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "mProducerThread.looper");
        BdpHandler bdpHandler = new BdpHandler(this, looper) { // from class: X.0wA2
            public final /* synthetic */ WindowCaptureFrameReader r;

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
                Intrinsics.checkNotNullParameter(msg, "msg");
                if (msg.what == 1001) {
                    Object obj = msg.obj;
                    if (obj instanceof C1774180wA1) {
                        WindowCaptureFrameReader windowCaptureFrameReader = this.r;
                        synchronized (windowCaptureFrameReader.LJI) {
                            if (windowCaptureFrameReader.LJII) {
                                C1774180wA1 c1774180wA1 = windowCaptureFrameReader.LJIIIZ;
                                windowCaptureFrameReader.LJIIIZ = (C1774180wA1) obj;
                                obj = c1774180wA1;
                            }
                        }
                        C1774180wA1 c1774180wA12 = (C1774180wA1) obj;
                        if (c1774180wA12 != null) {
                            C1774210wA4 c1774210wA4 = C1774220wA5.LIZ;
                            C1774220wA5.LIZJ(c1774180wA12.LIZ);
                        }
                    }
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(looper);
                Intrinsics.checkNotNullParameter(looper, "looper");
                this.r = this;
            }
        };
        QmiHandler.setName2(bdpHandler, "WindowCaptureFrameReader_<init>");
        this.LIZIZ = (HandlerC1774190wA2) bdpHandler;
        Looper looper2 = pthreadHandlerThreadV22.getLooper();
        Intrinsics.checkNotNullExpressionValue(looper2, "mCustomerThread.looper");
        CustomerHandler customerHandler = new CustomerHandler(this, looper2);
        QmiHandler.setName2(customerHandler, "WindowCaptureFrameReader_<init>");
        this.LIZJ = customerHandler;
    }

    public final class CustomerHandler extends BdpHandler {
        public long r;
        public final /* synthetic */ WindowCaptureFrameReader s;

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
            long j;
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = msg.what;
            if (i != 1002) {
                if (i == 1003) {
                    Chain.Companion.create().asList(new ALambdaS948S0100000_11(this.s, 455)).each(new ALambdaS972S0100000_35(this.s, 37)).start();
                    return;
                }
                return;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            WindowCaptureFrameReader windowCaptureFrameReader = this.s;
            synchronized (windowCaptureFrameReader.LJI) {
                if (!windowCaptureFrameReader.LJII) {
                    return;
                }
                C1774180wA1 c1774180wA1 = windowCaptureFrameReader.LJIIIZ;
                windowCaptureFrameReader.LJIIIZ = null;
                if (c1774180wA1 != null) {
                    WindowCaptureFrameReader windowCaptureFrameReader2 = this.s;
                    long j2 = c1774180wA1.LIZIZ;
                    if (j2 > this.r) {
                        C1774200wA3 c1774200wA3 = windowCaptureFrameReader2.LJIIIIZZ;
                        Bitmap bitmap = c1774180wA1.LIZ;
                        Rect rect = windowCaptureFrameReader2.LJFF;
                        if (rect == null) {
                            rect = new Rect();
                        }
                        c1774200wA3.LIZ(bitmap, rect);
                    }
                    this.r = j2;
                }
                WindowCaptureFrameReader windowCaptureFrameReader3 = this.s;
                synchronized (windowCaptureFrameReader3.LJI) {
                    if (windowCaptureFrameReader3.LJII) {
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        long j3 = windowCaptureFrameReader3.LJIIJ;
                        if (j3 > jCurrentTimeMillis2) {
                            j = j3 - jCurrentTimeMillis2;
                        } else {
                            j = 0;
                        }
                        windowCaptureFrameReader3.LIZJ.sendMessageDelayed(Message.obtain(windowCaptureFrameReader3.LIZJ, 1002), j);
                    }
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public CustomerHandler(WindowCaptureFrameReader windowCaptureFrameReader, Looper looper) {
            super(looper);
            Intrinsics.checkNotNullParameter(looper, "looper");
            this.s = windowCaptureFrameReader;
        }
    }

    @Override // X.C0JA8
    public final Chain LIZIZ(final int i, final int i2, final int i3, final Rect rect) {
        Intrinsics.checkNotNullParameter(rect, "rect");
        return Chain.Companion.create().map(new Function2<Flow, Object, Surface>() { // from class: com.minigame.merge.miniapp.livecast.core.reader.WindowCaptureFrameReader$start$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Surface invoke(Flow flow, Object obj) {
                Flow map = flow;
                Intrinsics.checkNotNullParameter(map, "$this$map");
                WindowCaptureFrameReader windowCaptureFrameReader = this.this$0;
                windowCaptureFrameReader.LJFF = rect;
                Object obj2 = windowCaptureFrameReader.LJI;
                int i4 = i;
                int i5 = i2;
                int i6 = i3;
                synchronized (obj2) {
                    C1774160w9z c1774160w9z = windowCaptureFrameReader.LIZ;
                    if (c1774160w9z != null) {
                        Intrinsics.checkNotNull(c1774160w9z);
                        c1774160w9z.LIZ.post(new RunnableC1774170wA0(c1774160w9z));
                    }
                    final C1774160w9z c1774160w9z2 = new C1774160w9z(i4, i5, i6, windowCaptureFrameReader.LIZIZ);
                    c1774160w9z2.LJ.setOnImageAvailableListener(new ImageReader.OnImageAvailableListener() { // from class: X.0w9x
                        @Override // android.media.ImageReader.OnImageAvailableListener
                        public final void onImageAvailable(ImageReader imageReader) {
                            Image imageAcquireLatestImage;
                            ByteBuffer buffer;
                            if (c1774160w9z2.LJFF || (imageAcquireLatestImage = c1774160w9z2.LJ.acquireLatestImage()) == null) {
                                return;
                            }
                            C1774160w9z c1774160w9z3 = c1774160w9z2;
                            if (c1774160w9z3.LIZLLL != null) {
                                long jElapsedRealtime = SystemClock.elapsedRealtime();
                                if (jElapsedRealtime - c1774160w9z3.LJI > c1774160w9z3.LIZLLL.longValue()) {
                                    c1774160w9z3.LJI = jElapsedRealtime;
                                } else {
                                    imageAcquireLatestImage.close();
                                    return;
                                }
                            }
                            C1774160w9z c1774160w9z4 = c1774160w9z2;
                            c1774160w9z4.getClass();
                            try {
                                try {
                                    int width = imageAcquireLatestImage.getWidth();
                                    int height = imageAcquireLatestImage.getHeight();
                                    Image.Plane[] planes = imageAcquireLatestImage.getPlanes();
                                    Intrinsics.checkNotNullExpressionValue(planes, "planes");
                                    if (planes.length != 0 && (buffer = planes[0].getBuffer()) != null) {
                                        Bitmap bitmapLIZIZ = C1774160w9z.LIZIZ(width, height, buffer, new C1774150w9y(Bitmap.Config.RGB_565, c1774160w9z4.LIZJ));
                                        try {
                                            imageAcquireLatestImage.close();
                                        } catch (Throwable th) {
                                            CatcherTrace.reportThrowable(th, "c.mi.me.m.liv7.co.liv52", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                                            BdpLogger.e("CaptureImageDecoder", "close Image error:", th);
                                        }
                                        if (bitmapLIZIZ != null) {
                                            C1774160w9z c1774160w9z5 = c1774160w9z2;
                                            C1774180wA1 c1774180wA1 = new C1774180wA1(bitmapLIZIZ);
                                            Message messageObtain = Message.obtain(c1774160w9z5.LIZ);
                                            messageObtain.what = 1001;
                                            messageObtain.obj = c1774180wA1;
                                            c1774160w9z5.LIZ.sendMessageDelayed(messageObtain, c1774160w9z5.LIZIZ);
                                            return;
                                        }
                                        return;
                                    }
                                    try {
                                        imageAcquireLatestImage.close();
                                    } catch (Throwable th2) {
                                        CatcherTrace.reportThrowable(th2, "c.mi.me.m.liv7.co.liv52", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                                        BdpLogger.e("CaptureImageDecoder", "close Image error:", th2);
                                    }
                                } catch (Exception e) {
                                    CatcherTrace.reportThrowable(e, "c.mi.me.m.liv7.co.liv52", "decim", "java/lang/Exception", ProfileManager.VERSION);
                                    BdpLogger.e("CaptureImageDecoder", "decodeImage error:", e);
                                    try {
                                        imageAcquireLatestImage.close();
                                    } catch (Throwable th3) {
                                        CatcherTrace.reportThrowable(th3, "c.mi.me.m.liv7.co.liv52", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                                        BdpLogger.e("CaptureImageDecoder", "close Image error:", th3);
                                    }
                                }
                            } catch (Throwable th4) {
                                try {
                                    imageAcquireLatestImage.close();
                                    throw th4;
                                } catch (Throwable th5) {
                                    CatcherTrace.reportThrowable(th5, "c.mi.me.m.liv7.co.liv52", "decim", "java/lang/Throwable", ProfileManager.VERSION);
                                    BdpLogger.e("CaptureImageDecoder", "close Image error:", th5);
                                    throw th4;
                                }
                            }
                        }
                    }, c1774160w9z2.LIZ);
                    windowCaptureFrameReader.LIZ = c1774160w9z2;
                    windowCaptureFrameReader.LJII = true;
                }
                WindowCaptureFrameReader windowCaptureFrameReader2 = this.this$0;
                windowCaptureFrameReader2.LIZJ.sendMessageDelayed(Message.obtain(windowCaptureFrameReader2.LIZJ, 1002), 0L);
                C1774160w9z c1774160w9z3 = this.this$0.LIZ;
                Intrinsics.checkNotNull(c1774160w9z3);
                Surface surface = c1774160w9z3.LJ.getSurface();
                Intrinsics.checkNotNullExpressionValue(surface, "imageReader.surface");
                return surface;
            }
        });
    }
}
