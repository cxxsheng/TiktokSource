package com.ss.android.ugc.aweme.live.audiolive;

import X.C0XNL;
import X.C1621630sBy;
import X.C2351041Gtn;
import X.C648230PNy;
import X.C658120Pkt;
import X.C658130Pku;
import X.C658160Pkx;
import X.InterfaceC636810Orc;
import X.ViewTreeObserverOnGlobalLayoutListenerC658110Pks;
import android.content.Context;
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
import com.bytedance.android.livesdkapi.depend.model.live.audio.ThemeShowArea;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.depend.AbsDownloadListener;
import com.ss.android.socialbase.downloader.downloader.BaseDownloader;
import com.ss.android.socialbase.downloader.exception.BaseException;
import com.ss.android.socialbase.downloader.model.DownloadInfo;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.live.audiolive.VideoCustomThemeView;
import com.ss.android.ugc.aweme.live.audiolive.VideoThemeDownloadManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoInfoListener;
import com.ss.ttvideoengine.model.VideoModel;
import defpackage.v2;
import java.io.File;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class VideoCustomThemeView extends FrameLayout implements SurfaceHolder.Callback {
    public AsyncContext _async_context;
    public TTVideoEngine a;
    public String b;
    public ThemeShowArea c;
    public boolean d;
    public Rect e;
    public boolean f;
    public int g;
    public int h;
    public int i;
    public String j;
    public final SurfaceHolder k;
    public final SurfaceView l;

    /* renamed from: m, reason: collision with root package name */
    public final ViewTreeObserverOnGlobalLayoutListenerC658110Pks f11020m;
    public final C658130Pku n;
    public final C658120Pkt o;
    public final C658160Pkx p;

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceChanged(SurfaceHolder holder, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceDestroyed(SurfaceHolder holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        TTVideoEngine tTVideoEngine = this.a;
        if (tTVideoEngine != null) {
            tTVideoEngine.release();
        }
        this.a = null;
    }

    public final void LIZ() {
        ViewGroup.LayoutParams layoutParams;
        float h;
        int i;
        if (this.f && this.b != null) {
            int measuredWidth = getMeasuredWidth();
            int measuredHeight = getMeasuredHeight();
            SurfaceView surfaceView = this.l;
            if (surfaceView != null) {
                layoutParams = surfaceView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
            FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
            float w = 1.0f;
            if (this.d && (i = this.i) != 90 && i != 270 && this.h < this.g) {
                Intrinsics.checkNotNull(this.e);
                h = r0.height() / measuredHeight;
                Rect rect = this.e;
                Intrinsics.checkNotNull(rect);
                layoutParams2.topMargin = rect.top;
            } else {
                h = 1.0f;
            }
            if (this.c != null) {
                float f = 1;
                float f2 = 100000;
                w = f / (r2.getW() / f2);
                h = f / (r2.getH() / f2);
                SurfaceView surfaceView2 = this.l;
                if (surfaceView2 != null) {
                    surfaceView2.setTranslationX(0 - (((measuredWidth * w) * r2.getX()) / f2));
                }
                SurfaceView surfaceView3 = this.l;
                if (surfaceView3 != null) {
                    surfaceView3.setTranslationY(0 - (((measuredHeight * h) * r2.getY()) / f2));
                }
            }
            layoutParams2.height = (int) (measuredHeight * h);
            layoutParams2.width = (int) (measuredWidth * w);
            SurfaceView surfaceView4 = this.l;
            if (surfaceView4 != null) {
                surfaceView4.requestLayout();
            }
            this.f = false;
        }
    }

    public final void setDisplayWindowRect(Rect rect) {
        this.e = rect;
        if (rect != null) {
            this.d = true;
        }
    }

    public final void setShowArea(ThemeShowArea themeShowArea) {
        this.c = themeShowArea;
        this.f = true;
        TimonTransmit.android_view_View_post(this, new Runnable() { // from class: X.0Pkw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ();
            }
        });
    }

    @Override // android.view.SurfaceHolder.Callback
    public final void surfaceCreated(SurfaceHolder holder) {
        boolean zReplay = CallbackContextCarrier.replay(this._async_context);
        try {
            Intrinsics.checkNotNullParameter(holder, "holder");
            LIZIZ(this.b, this.j);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.l.audiolive.VideoCustomThemeView", "com_ss_android_ugc_aweme_live_audiolive_VideoCustomThemeView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0Pks] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0Pku] */
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Pkt] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Pkx] */
    public VideoCustomThemeView(Context context, AttributeSet attributeSet) throws Throwable {
        SurfaceHolder holder;
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = "";
        this.n = new InterfaceC636810Orc() { // from class: X.0Pku
            @Override // X.InterfaceC636810Orc
            public final void LIZ() {
            }

            @Override // X.InterfaceC636810Orc
            public final void LIZIZ(final String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                final VideoCustomThemeView videoCustomThemeView = this.LIZ;
                TimonTransmit.android_view_View_post(videoCustomThemeView, new Runnable() { // from class: X.0Pkv
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalArgumentException {
                        VideoCustomThemeView videoCustomThemeView2 = videoCustomThemeView;
                        videoCustomThemeView2.LIZIZ(path, videoCustomThemeView2.j);
                    }
                });
            }
        };
        this.o = new C2351041Gtn() { // from class: X.0Pkt
            @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
            public final void onPrepared(TTVideoEngine tTVideoEngine) {
                super.onPrepared(tTVideoEngine);
                if (tTVideoEngine != null) {
                    tTVideoEngine.start();
                }
            }

            @Override // X.C2351041Gtn, com.ss.ttvideoengine.VideoEngineCallback
            public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
                super.onVideoSizeChanged(tTVideoEngine, i, i2);
                VideoCustomThemeView videoCustomThemeView = this.a;
                videoCustomThemeView.g = i;
                videoCustomThemeView.h = i2;
            }
        };
        this.p = new VideoInfoListener() { // from class: X.0Pkx
            @Override // com.ss.ttvideoengine.VideoInfoListener
            public final boolean onFetchedVideoInfo(VideoModel videoModel) {
                this.a.LIZ();
                return false;
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d37e3, this, true);
        SurfaceView surfaceView = (SurfaceView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.zho);
        this.l = surfaceView;
        if (surfaceView != null) {
            holder = surfaceView.getHolder();
        } else {
            holder = null;
        }
        this.k = holder;
        this.f11020m = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Pks
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                this.a.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.getViewTreeObserver(), this.a.f11020m);
            }
        };
    }

    public final void LIZIZ(final String str, String id) throws IllegalArgumentException {
        ArrayList<WeakReference<InterfaceC636810Orc>> arrayList;
        C648230PNy c648230PNy;
        ArrayList<WeakReference<InterfaceC636810Orc>> arrayList2;
        int i;
        int i2;
        int i3;
        if (str != null && str.length() != 0) {
            if (new File(str).exists()) {
                SurfaceView surfaceView = this.l;
                if (surfaceView != null) {
                    surfaceView.setVisibility(0);
                }
                this.b = str;
            } else if (id != null && id.length() != 0) {
                this.j = id;
                SurfaceView surfaceView2 = this.l;
                if (surfaceView2 != null) {
                    surfaceView2.setVisibility(0);
                }
                Lazy lazy = VideoThemeDownloadManager.LIZ;
                Intrinsics.checkNotNullParameter(id, "id");
                if (new File(VideoThemeDownloadManager.LIZIZ(id)).exists()) {
                    this.b = VideoThemeDownloadManager.LIZIZ(id);
                } else {
                    HashMap<String, C648230PNy> map = VideoThemeDownloadManager.LIZIZ;
                    if (map.containsKey(id)) {
                        C658130Pku downloadStateListener = this.n;
                        Intrinsics.checkNotNullParameter(downloadStateListener, "downloadStateListener");
                        if (map.containsKey(id) && (c648230PNy = map.get(id)) != null && (arrayList2 = c648230PNy.LIZJ) != null) {
                            arrayList2.add(new WeakReference<>(downloadStateListener));
                            return;
                        }
                        return;
                    }
                    C658130Pku c658130Pku = this.n;
                    if (id.length() != 0 && !map.containsKey(id) && !new File(VideoThemeDownloadManager.LIZIZ(id)).exists() && str != null && str.length() != 0) {
                        map.put(id, new C648230PNy(str, id, new ArrayList()));
                        C648230PNy c648230PNy2 = map.get(id);
                        if (c648230PNy2 != null && (arrayList = c648230PNy2.LIZJ) != null) {
                            arrayList.add(new WeakReference<>(c658130Pku));
                        }
                        DownloadTask downloadTaskWith = BaseDownloader.with(C1621630sBy.LJI());
                        downloadTaskWith.url(str);
                        downloadTaskWith.name(String.valueOf(id.hashCode()));
                        downloadTaskWith.savePath(VideoThemeDownloadManager.LIZ());
                        downloadTaskWith.subThreadListener(new AbsDownloadListener() { // from class: X.0PNx
                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onSuccessed(DownloadInfo downloadInfo) {
                                super.onSuccessed(downloadInfo);
                                if (downloadInfo != null && downloadInfo.getUrl() != null) {
                                    String str2 = str;
                                    HashMap<String, C648230PNy> map2 = VideoThemeDownloadManager.LIZIZ;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry<String, C648230PNy> entry : map2.entrySet()) {
                                        if (Intrinsics.areEqual(entry.getValue().LIZ, str2)) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                        Iterator<WeakReference<InterfaceC636810Orc>> it = ((C648230PNy) entry2.getValue()).LIZJ.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            WeakReference<InterfaceC636810Orc> next = it.next();
                                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                            InterfaceC636810Orc interfaceC636810Orc = next.get();
                                            if (interfaceC636810Orc != null) {
                                                Lazy lazy2 = VideoThemeDownloadManager.LIZ;
                                                interfaceC636810Orc.LIZIZ(VideoThemeDownloadManager.LIZIZ(((C648230PNy) entry2.getValue()).LIZIZ));
                                            }
                                        }
                                        VideoThemeDownloadManager.LIZIZ.remove(entry2.getKey());
                                    }
                                }
                            }

                            @Override // com.ss.android.socialbase.downloader.depend.AbsDownloadListener, com.ss.android.socialbase.downloader.depend.IDownloadListener
                            public final void onFailed(DownloadInfo downloadInfo, BaseException baseException) {
                                super.onFailed(downloadInfo, baseException);
                                if (downloadInfo != null && downloadInfo.getUrl() != null) {
                                    String str2 = str;
                                    HashMap<String, C648230PNy> map2 = VideoThemeDownloadManager.LIZIZ;
                                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                                    for (Map.Entry<String, C648230PNy> entry : map2.entrySet()) {
                                        if (Intrinsics.areEqual(entry.getValue().LIZ, str2)) {
                                            linkedHashMap.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                    for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                                        Iterator<WeakReference<InterfaceC636810Orc>> it = ((C648230PNy) entry2.getValue()).LIZJ.iterator();
                                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                                        while (it.hasNext()) {
                                            WeakReference<InterfaceC636810Orc> next = it.next();
                                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                                            InterfaceC636810Orc interfaceC636810Orc = next.get();
                                            if (interfaceC636810Orc != null) {
                                                if (baseException != null) {
                                                    baseException.getErrorMessage();
                                                }
                                                interfaceC636810Orc.LIZ();
                                            }
                                        }
                                        VideoThemeDownloadManager.LIZIZ.remove(entry2.getKey());
                                    }
                                }
                            }
                        });
                        downloadTaskWith.download();
                        return;
                    }
                    return;
                }
            } else {
                return;
            }
            String str2 = this.b;
            if (str2 != null && !StringsKt__StringsKt.isBlank(str2)) {
                MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
                mediaMetadataRetriever.setDataSource(this.b);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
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
                } else {
                    i3 = 0;
                }
                this.i = i3;
                this.f = true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getViewTreeObserver(), this.f11020m);
            if (this.a == null) {
                TTVideoEngine tTVideoEngine = new TTVideoEngine(getContext().getApplicationContext(), 0);
                tTVideoEngine.setVideoEngineCallback(this.o);
                tTVideoEngine.setVideoInfoListener(this.p);
                this.a = tTVideoEngine;
            }
            TTVideoEngine tTVideoEngine2 = this.a;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.setSurfaceHolder(this.k);
            }
            TTVideoEngine tTVideoEngine3 = this.a;
            if (tTVideoEngine3 != null) {
                tTVideoEngine3.setDirectURL(this.b);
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
        }
    }
}
