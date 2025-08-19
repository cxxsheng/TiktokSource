package com.bytedance.android.livesdk.radio;

import X.C0QBH;
import X.C0QBJ;
import X.C0QBK;
import X.C0QBL;
import X.C0QBM;
import X.C0XNL;
import X.C2351041Gtn;
import X.InterfaceC670120QAd;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Movie;
import android.graphics.Paint;
import android.graphics.Rect;
import android.media.MediaMetadataRetriever;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.FileUtils;
import com.bytedance.android.live.ui.IVideoThemeLoadListener;
import com.bytedance.android.live.ui.IVideoThemeView;
import com.bytedance.android.livesdk.radio.VideoThemeView;
import com.bytedance.android.livesdkapi.depend.model.live.audio.IThemeShowArea;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import defpackage.v2;
import java.io.File;
import java.io.FileInputStream;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class VideoThemeView extends FrameLayout implements SurfaceHolder.Callback, IVideoThemeView {
    public final C0QBK A;
    public final C0QBL B;
    public final C0QBM C;
    public AsyncContext _async_context;
    public TTVideoEngine a;
    public String b;
    public IThemeShowArea c;
    public boolean d;
    public Rect e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public int j;
    public int k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6903m;
    public boolean n;
    public boolean o;
    public Movie p;
    public String q;
    public IVideoThemeLoadListener r;
    public final TransmitHandler s;

    /* renamed from: t, reason: collision with root package name */
    public final C0QBJ f6904t;
    public long u;
    public final Paint v;
    public int w;
    public SurfaceHolder x;
    public final SurfaceView y;
    public final C0QBH z;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VideoThemeView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public int getShowDirection() {
        return this.w;
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public int getShowHeight() {
        return this.j;
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public int getShowWidth() {
        return this.k;
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final void hide() {
        setVisibility(8);
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final void show() {
        setVisibility(0);
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final void LJIIIZ() {
        TTVideoEngine tTVideoEngine;
        if (this.o && (tTVideoEngine = this.a) != null) {
            tTVideoEngine.pause();
        }
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final boolean isPlaying() {
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine == null || tTVideoEngine.getPlaybackState() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final boolean isVisible() {
        if (getVisibility() == 0) {
            return true;
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ALogger.d("VideoThemeView", "onDetachedFromWindow mPlayer?.release()");
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
        }
        this.a = null;
        C0QBJ c0qbj = this.f6904t;
        if (c0qbj != null) {
            QmiHandler.removeCallbacks2(this.s, c0qbj);
        }
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final void tryResumePlay() {
        TTVideoEngine tTVideoEngine;
        TTVideoEngine tTVideoEngine2;
        if (this.o && (tTVideoEngine = this.a) != null && tTVideoEngine.isPrepared() && (tTVideoEngine2 = this.a) != null) {
            tTVideoEngine2.play();
        }
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final void tryStopPlay() {
        C0QBJ c0qbj;
        TTVideoEngine tTVideoEngine;
        if (this.o && (tTVideoEngine = this.a) != null) {
            tTVideoEngine.stop();
        }
        if (this.n && (c0qbj = this.f6904t) != null) {
            QmiHandler.removeCallbacks2(this.s, c0qbj);
        }
    }

    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams;
        float fHeight;
        float f;
        int i;
        if (this.f && this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            SurfaceView surfaceView = this.y;
            if (surfaceView != null) {
                layoutParams = surfaceView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            if (this.d && (((i = this.i) != 90 && i != 270 && this.h < this.g) || this.f6903m < this.l)) {
                this.w = 0;
                Intrinsics.checkNotNull(this.e);
                fHeight = r0.height() / measuredHeight;
                int i2 = this.l;
                int i3 = this.f6903m;
                if (i2 > i3) {
                    f = (measuredHeight / measuredWidth) * (i2 / i3);
                } else {
                    f = (measuredHeight / measuredWidth) * (this.g / this.h);
                }
                layoutParams2.gravity = 1;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notifyShowAreaChanged heightScale:");
                sb.append(fHeight);
                sb.append(" widthScale : ");
                sb.append(f);
                sb.append(" videoWidth: ");
                sb.append(this.g);
                sb.append(" videoHeight:");
                sb.append(this.h);
                ALogger.d("VideoThemeView", StringBuilderCache.release(sb));
                Rect rect = this.e;
                Intrinsics.checkNotNull(rect);
                layoutParams2.topMargin = rect.top;
            } else {
                fHeight = 1.0f;
                f = 1.0f;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("heightScale : ");
            sb2.append(fHeight);
            sb2.append(", widthScale: ");
            sb2.append(f);
            ALogger.d("VideoThemeView", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("before it.height ");
            sb3.append(layoutParams2.height);
            sb3.append(" it.width : ");
            sb3.append(layoutParams2.width);
            ALogger.d("VideoThemeView", StringBuilderCache.release(sb3));
            int i4 = (int) (measuredHeight * fHeight);
            layoutParams2.height = i4;
            int i5 = (int) (measuredWidth * f);
            layoutParams2.width = i5;
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("it.height ");
            sb4.append(layoutParams2.height);
            sb4.append(" it.width : ");
            sb4.append(layoutParams2.width);
            ALogger.d("VideoThemeView", StringBuilderCache.release(sb4));
            SurfaceView surfaceView2 = this.y;
            if (surfaceView2 != null) {
                surfaceView2.requestLayout();
            }
            this.j = i4;
            this.k = i5;
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("showHeight : ");
            sb5.append(this.j);
            sb5.append(", showWidth: ");
            sb5.append(this.k);
            sb5.append(' ');
            ALogger.d("VideoThemeView", StringBuilderCache.release(sb5));
            this.f = false;
        }
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public void setShowArea(IThemeShowArea iThemeShowArea) {
        this.c = iThemeShowArea;
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public void setThemeViewAlpha(float f) {
        setAlpha(f);
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public void setDisplayWindowRect(Rect rect) {
        this.e = rect;
        if (rect != null) {
            this.d = true;
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            IVideoThemeView.DefaultImpls.startPlay$default(this, this.b, this.q, null, 4, null);
        } finally {
            CallbackContextCarrier.restore(zReplay);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (Boolean.FALSE != null) {
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    Intrinsics.checkNotNullExpressionValue(this, "This.get()");
                    v2.LIZJ(false, motionEvent, this);
                    return false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.rad.vid160", "com_bytedance_android_livesdk_radio_VideoThemeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(String str) throws IllegalArgumentException {
        int i;
        int i2;
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        mediaMetadataRetriever.setDataSource(new FileInputStream(str).getFD());
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
        int i3 = 0;
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata != null) {
            i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
        } else {
            i = 0;
        }
        this.g = i;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 != null) {
            i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
        } else {
            i2 = 0;
        }
        this.h = i2;
        String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 24);
        if (strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3 != null) {
            i3 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata3);
        }
        this.i = i3;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0QBJ] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0QBL] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0QBH] */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0QBK] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0QBM] */
    public VideoThemeView(Context context, AttributeSet attributeSet, int i) throws Throwable {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.q = "";
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "VideoThemeView_<init>_mHandler");
        this.s = transmitHandler;
        this.w = 1;
        this.z = new InterfaceC670120QAd() { // from class: X.0QBH
            @Override // X.InterfaceC670120QAd
            public final void LIZ() {
            }

            @Override // X.InterfaceC670120QAd
            public final void LIZIZ(final String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                final VideoThemeView videoThemeView = this.LIZ;
                TimonTransmit.android_view_View_post(videoThemeView, new Runnable() { // from class: X.0QBI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoThemeView videoThemeView2 = videoThemeView;
                        videoThemeView2.startPlay(path, videoThemeView2.q, videoThemeView2.r);
                    }
                });
            }
        };
        this.A = new C2351041Gtn() { // from class: X.0QBK
            @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                super.onPrepared(tTVideoEngine);
                if (tTVideoEngine != null) {
                    tTVideoEngine.start();
                }
            }

            @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i2) {
                IVideoThemeLoadListener iVideoThemeLoadListener;
                super.onPlaybackStateChanged(tTVideoEngine, i2);
                if (i2 == 1 && (iVideoThemeLoadListener = this.a.r) != null) {
                    iVideoThemeLoadListener.LIZ();
                }
            }

            @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i2, int i3) {
                super.onVideoSizeChanged(tTVideoEngine, i2, i3);
                VideoThemeView videoThemeView = this.a;
                videoThemeView.g = i2;
                videoThemeView.h = i3;
            }
        };
        this.C = new VideoInfoListener() { // from class: X.0QBM
            @Override // com.ss.ttvideoengine.VideoInfoListener
            public final boolean onFetchedVideoInfo(VideoModel videoModel) {
                this.a.LIZ();
                return false;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37e3, this, true);
        SurfaceView surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zho);
        this.y = surfaceView;
        SurfaceHolder holder = surfaceView != null ? surfaceView.getHolder() : null;
        this.x = holder;
        if (holder != null) {
            CallbackContextCarrier.captureAndSet(this);
            holder.addCallback(this);
        }
        Paint paint = new Paint();
        this.v = paint;
        Intrinsics.checkNotNull(paint);
        paint.setAntiAlias(true);
        this.f6904t = new Runnable() { // from class: X.0QBJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Canvas canvasLockCanvas;
                Movie movie = this.a.p;
                if (movie == null) {
                    return;
                }
                Intrinsics.checkNotNull(movie);
                int iWidth = movie.width();
                Movie movie2 = this.a.p;
                Intrinsics.checkNotNull(movie2);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(iWidth, movie2.height(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                Movie movie3 = this.a.p;
                Intrinsics.checkNotNull(movie3);
                movie3.draw(canvas, 0.0f, 0.0f);
                Movie movie4 = this.a.p;
                Intrinsics.checkNotNull(movie4);
                if (movie4.duration() != 0) {
                    Movie movie5 = this.a.p;
                    Intrinsics.checkNotNull(movie5);
                    VideoThemeView videoThemeView = this.a;
                    long j = videoThemeView.u;
                    Intrinsics.checkNotNull(videoThemeView.p);
                    movie5.setTime((int) (j % r0.duration()));
                } else {
                    Movie movie6 = this.a.p;
                    Intrinsics.checkNotNull(movie6);
                    movie6.setTime(0);
                }
                canvas.save();
                int width = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getWidth();
                int height = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.getHeight();
                SurfaceView surfaceView2 = this.a.y;
                Intrinsics.checkNotNull(surfaceView2);
                int width2 = (surfaceView2.getWidth() - this.a.getWidth()) / 2;
                SurfaceView surfaceView3 = this.a.y;
                Intrinsics.checkNotNull(surfaceView3);
                int height2 = (surfaceView3.getHeight() - this.a.getHeight()) / 2;
                Rect rect = new Rect(width2, height2, this.a.getWidth() + width2, this.a.getHeight() + height2);
                Matrix matrix = new Matrix();
                matrix.postScale(this.a.getWidth() / width, this.a.getHeight() / height);
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, 0, 0, width, height, matrix, true);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, "createBitmap(...)");
                SurfaceHolder surfaceHolder = this.a.x;
                if (surfaceHolder != null && (canvasLockCanvas = surfaceHolder.lockCanvas()) != null) {
                    Paint paint2 = this.a.v;
                    Intrinsics.checkNotNull(paint2);
                    canvasLockCanvas.drawBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap2, (Rect) null, rect, paint2);
                    SurfaceHolder surfaceHolder2 = this.a.x;
                    if (surfaceHolder2 != null) {
                        surfaceHolder2.unlockCanvasAndPost(canvasLockCanvas);
                    }
                    VideoThemeView videoThemeView2 = this.a;
                    videoThemeView2.u += 35;
                    C0QBJ c0qbj = videoThemeView2.f6904t;
                    if (c0qbj != null) {
                        videoThemeView2.s.postDelayed(c0qbj, 35L);
                    }
                }
            }
        };
        this.B = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0QBL
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.a.B);
            }
        };
    }

    @Override // com.bytedance.android.live.ui.IVideoThemeView
    public final void startPlay(String str, String id, IVideoThemeLoadListener iVideoThemeLoadListener) {
        IVideoThemeLoadListener iVideoThemeLoadListener2;
        SurfaceHolder holder;
        if (str != null && str.length() != 0) {
            if (this.x == null) {
                SurfaceView surfaceView = this.y;
                if (surfaceView != null) {
                    holder = surfaceView.getHolder();
                } else {
                    holder = null;
                }
                this.x = holder;
            }
            File file = new File(str);
            boolean zExists = file.exists();
            boolean zIsGIF = FileUtils.isGIF(file);
            if (iVideoThemeLoadListener == null) {
                iVideoThemeLoadListener2 = this.r;
            } else {
                iVideoThemeLoadListener2 = iVideoThemeLoadListener;
            }
            this.r = iVideoThemeLoadListener2;
            this.p = null;
            if (zExists) {
                if (zIsGIF) {
                    this.n = true;
                    this.o = false;
                    this.p = Movie.decodeFile(str);
                } else {
                    this.o = true;
                    this.n = false;
                }
                this.b = str;
            } else {
                this.o = true;
                this.n = false;
                if (id != null && id.length() != 0) {
                    this.q = id;
                    if (VideoThemeDownloadManager.LIZLLL(id)) {
                        this.b = VideoThemeDownloadManager.LIZJ(id);
                    } else {
                        Intrinsics.checkNotNullParameter(id, "id");
                        if (VideoThemeDownloadManager.LIZIZ.containsKey(id)) {
                            VideoThemeDownloadManager.LJ(id, this.z);
                            return;
                        } else {
                            VideoThemeDownloadManager.LIZ(str, id, this.z);
                            return;
                        }
                    }
                } else {
                    return;
                }
            }
            this.f = true;
            String str2 = this.b;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && this.o) {
                try {
                    LIZIZ(this.b);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.rad.vid160", "stpl", "java/lang/Throwable", ProfileManager.VERSION);
                }
            } else {
                Movie movie = this.p;
                if (movie != null && this.n) {
                    this.f = true;
                    Intrinsics.checkNotNull(movie);
                    this.f6903m = movie.height();
                    Movie movie2 = this.p;
                    Intrinsics.checkNotNull(movie2);
                    this.l = movie2.width();
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this.B);
            C0QBJ c0qbj = this.f6904t;
            if (c0qbj != null) {
                QmiHandler.removeCallbacks2(this.s, c0qbj);
            }
            if (this.o) {
                C0QBJ c0qbj2 = this.f6904t;
                if (c0qbj2 != null) {
                    QmiHandler.removeCallbacks2(this.s, c0qbj2);
                }
                if (this.a == null) {
                    TTVideoEngine tTVideoEngine = new TTVideoEngine(getContext().getApplicationContext(), 0);
                    tTVideoEngine.setVideoEngineCallback(this.A);
                    tTVideoEngine.setVideoInfoListener(this.C);
                    this.a = tTVideoEngine;
                }
                TTVideoEngine tTVideoEngine2 = this.a;
                if (tTVideoEngine2 != null) {
                    tTVideoEngine2.setSurfaceHolder(this.x);
                }
                TTVideoEngine tTVideoEngine3 = this.a;
                if (tTVideoEngine3 != null) {
                    tTVideoEngine3.setLocalURL(this.b);
                }
                TTVideoEngine tTVideoEngine4 = this.a;
                if (tTVideoEngine4 != null) {
                    tTVideoEngine4.setIntOption(4, 1);
                }
                TTVideoEngine tTVideoEngine5 = this.a;
                if (tTVideoEngine5 != null) {
                    tTVideoEngine5.prepare();
                }
                TTVideoEngine tTVideoEngine6 = this.a;
                if (tTVideoEngine6 != null) {
                    tTVideoEngine6.setIsMute(true);
                }
                TTVideoEngine tTVideoEngine7 = this.a;
                if (tTVideoEngine7 != null) {
                    tTVideoEngine7.setLooping(true);
                }
                TTVideoEngine tTVideoEngine8 = this.a;
                if (tTVideoEngine8 != null) {
                    tTVideoEngine8.start();
                }
                if (iVideoThemeLoadListener != null) {
                    iVideoThemeLoadListener.onLoadComplete(str, id);
                }
            }
            if (this.n) {
                TTVideoEngine tTVideoEngine9 = this.a;
                if (tTVideoEngine9 != null) {
                    tTVideoEngine9.release();
                }
                Movie movie3 = this.p;
                Intrinsics.checkNotNull(movie3);
                this.p = movie3;
                this.u = 0L;
                C0QBJ c0qbj3 = this.f6904t;
                if (c0qbj3 != null) {
                    this.s.post(c0qbj3);
                }
            }
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("surfaceChanged width ; ");
        sb.append(i2);
        sb.append(" height : ");
        sb.append(i3);
        ALogger.d("VideoThemeView", StringBuilderCache.release(sb));
    }
}
