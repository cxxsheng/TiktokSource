package com.ss.android.ad.splash.core.ui.material.view;

import X.AbstractC21344418Yd;
import X.AbstractC21377518eY;
import X.AnonymousClass0425;
import X.C0IOE;
import X.C0IOF;
import X.C0X7D;
import X.C0ZRF;
import X.C0ZRH;
import X.C0ZRI;
import X.C18WZ;
import X.C18X9;
import X.C18XT;
import X.C18YA;
import X.C18YD;
import X.C18YH;
import X.C18YX;
import X.C1CIH;
import X.C21342318Xi;
import X.C21342518Xk;
import X.C21344618Yf;
import X.C21345618Yp;
import X.InterfaceC21344318Yc;
import Y.ARunnableS175S0200000_44;
import android.content.Context;
import android.graphics.SurfaceTexture;
import android.os.Message;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.sdk.api.IAdTrackerDepend;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.model.AdTrackEventModel;
import com.bytedance.android.ad.sdk.spi.BaseSdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ad.splash.core.event.SplashAdViewEventDispatcher;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.core.ui.material.view.VideoSplashAdMaterialViewHolder;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes40.dex */
public final class VideoSplashAdMaterialViewHolder extends AbstractC21344418Yd {
    public final C0ZRH LIZJ;
    public final Lazy LIZLLL;
    public int LJ;
    public C18YD LJFF;
    public boolean LJI;
    public boolean LJII;
    public C0IOE LJIIIIZZ;
    public boolean LJIIIZ;

    @Override // X.C18ZU
    public final void LIZIZ() {
        LIZLLL().setMute(true);
    }

    public final InterfaceC21344318Yc LIZLLL() {
        return (InterfaceC21344318Yc) this.LIZLLL.getValue();
    }

    @Override // X.C18ZU
    public final void destroy() {
        LIZLLL().release();
        C0IOE c0ioe = this.LJIIIIZZ;
        if (c0ioe != null) {
            QmiHandler.removeMessages2(c0ioe, 1);
            this.LJIIIIZZ = null;
        }
    }

    @Override // X.C18ZU
    public final void LIZ() {
        int currentPosition;
        long jLJJIZ;
        C18YD c18yd = this.LJFF;
        if (c18yd == null) {
            return;
        }
        C21342518Xk c21342518Xk = c18yd.C;
        if (!this.LJI) {
            if (this.LJII || LIZLLL().isVideoPlaying()) {
                this.LJI = true;
                if (c18yd.LJJJJIZL()) {
                    jLJJIZ = c18yd.LJJIZ();
                } else {
                    if (LIZLLL().getCurrentPosition() > 0) {
                        currentPosition = LIZLLL().getCurrentPosition();
                    } else if (c21342518Xk != null) {
                        jLJJIZ = c21342518Xk.LJII;
                    } else {
                        currentPosition = 0;
                    }
                    Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
                    C18XT.LIZ().getClass();
                    SplashAdViewEventDispatcher.LJFF(currentPosition, c18yd);
                }
                currentPosition = (int) jLJJIZ;
                Lazy<SplashAdViewEventDispatcher> lazy2 = SplashAdViewEventDispatcher.LIZIZ;
                C18XT.LIZ().getClass();
                SplashAdViewEventDispatcher.LJFF(currentPosition, c18yd);
            }
        }
    }

    @Override // X.C18ZU
    public final void stop(int i) {
        this.LJ = i;
        LIZLLL().stop();
    }

    @Override // X.AbstractC21344418Yd
    public final boolean LIZJ(final C18YD splashAd) {
        final boolean z;
        int i;
        String strLJIJI;
        boolean z2;
        String str;
        ViewStub viewStub;
        ViewGroup viewGroup;
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        final C21342518Xk c21342518Xk = splashAd.C;
        if (c21342518Xk == null) {
            return false;
        }
        this.LJFF = splashAd;
        this.LIZ.LIZLLL();
        if (splashAd.L == -100) {
            i = C18WZ.LIZLLL().LJIILJJIL;
            if (i != 0) {
                this.LIZ.LJI();
                z = true;
            } else {
                z = false;
            }
        } else {
            z = false;
            i = 0;
        }
        if (c21342518Xk.LJIIIZ) {
            strLJIJI = C21342318Xi.LJIIIIZZ(c21342518Xk);
        } else if (z) {
            strLJIJI = c21342518Xk.getDownloadUrl();
        } else {
            strLJIJI = C21342318Xi.LJIJI(c21342518Xk);
        }
        if (strLJIJI == null) {
            return false;
        }
        Context context = this.LIZJ.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "mSplashVideoView.context");
        C21344618Yf c21344618Yf = new C21344618Yf(this.LIZIZ, context);
        C18YA c18ya = splashAd.s;
        C18YH c18yh = splashAd.f4462t;
        final InterfaceC21344318Yc videoController = LIZLLL();
        Intrinsics.checkNotNullParameter(videoController, "videoController");
        if (c18yh != null && (viewStub = c21344618Yf.LIZIZ) != null && viewStub.getParent() != null && c18yh.LIZ == 1) {
            ViewStub viewStub2 = c21344618Yf.LIZIZ;
            if (viewStub2 != null && (viewGroup = (ViewGroup) C0X7D.LJIIIIZZ(viewStub2, new FrameLayout(c21344618Yf.LIZ))) != null) {
                if (c18ya == null) {
                    SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdVideoMaterialManager", "背景层数据为空", 0L, 4, null);
                } else {
                    AnonymousClass0425 anonymousClass0425LIZ = new C21345618Yp(null).LIZ(c21344618Yf.LIZ, c18ya);
                    if (anonymousClass0425LIZ == null) {
                        SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdVideoMaterialManager", "背景层加载失败", 0L, 4, null);
                    } else {
                        final C0ZRH c0zrh = new C0ZRH(c21344618Yf.LIZ);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c0zrh, new FrameLayout.LayoutParams(-1, -1));
                        if (c21342518Xk.LJIIIIZZ) {
                            int i2 = c21342518Xk.LJFF;
                            int i3 = c21342518Xk.LJ;
                            C0ZRF c0zrf = c0zrh.a;
                            if (c0zrf != null) {
                                c0zrf.g = i2;
                                c0zrf.h = i3;
                                c0zrf.requestLayout();
                            }
                        }
                        c0zrh.setSurfaceViewVisibility(4);
                        c0zrh.setVideoViewCallback(new C0ZRI() { // from class: X.18Ye
                            @Override // X.C0ZRI
                            public final boolean onSurfaceTextureDestroyed(SurfaceTexture surfaceTexture) {
                                return false;
                            }

                            @Override // X.C0ZRI
                            public final void onSurfaceTextureAvailable(SurfaceTexture surfaceTexture, int i4, int i5) {
                                videoController.LIZ(c0zrh.getSurface());
                            }
                        });
                        c0zrh.setSurfaceLayoutParams(new FrameLayout.LayoutParams(-1, -1));
                        viewGroup.addView(c0zrh);
                        C18X9 c18x9 = C18WZ.LJJIZ;
                        if (c18x9 == null || !((C1CIH) c18x9).LIZ(c0zrh)) {
                            viewGroup.addView(anonymousClass0425LIZ);
                        }
                        TimonTransmit.android_view_View_post(c0zrh, new ARunnableS175S0200000_44(c0zrh, c21342518Xk, 40));
                        z2 = true;
                    }
                }
            } else {
                SplashAdLogger.aLogD$default(SplashAdLogger.SHOW, "SplashAdVideoMaterialManager", "背景层容器加载失败", 0L, 4, null);
            }
            z2 = false;
        } else {
            z2 = false;
        }
        this.LJIIIZ = z2;
        if (z2) {
            this.LIZJ.setAlpha(0.0f);
        }
        this.LIZJ.setVisibility(0);
        if (c21342518Xk.LJIIIIZZ) {
            C0ZRH c0zrh2 = this.LIZJ;
            int i4 = c21342518Xk.LJFF;
            int i5 = c21342518Xk.LJ;
            C0ZRF c0zrf2 = c0zrh2.a;
            if (c0zrf2 != null) {
                c0zrf2.g = i4;
                c0zrf2.h = i5;
                c0zrf2.requestLayout();
            }
        }
        LIZLLL().LIZLLL(new AbstractC21377518eY(splashAd, this, z) { // from class: X.18YW
            public boolean LIZ;
            public long LIZIZ;
            public final long LIZJ = System.currentTimeMillis();
            public final boolean LIZLLL;
            public final boolean LJ;
            public final /* synthetic */ C18YD LJI;
            public final /* synthetic */ VideoSplashAdMaterialViewHolder LJII;
            public final /* synthetic */ boolean LJIIIIZZ;

            @Override // X.AbstractC21377518eY
            public final void LJ(int i6) {
                this.LIZIZ = System.currentTimeMillis();
                if (this.LJI.LJJJJIZL()) {
                    this.LJII.LIZ.LJII(this.LJI.LJJIZ(), false);
                } else {
                    this.LJII.LIZ.LJII(i6, false);
                }
                this.LJII.LIZ.LIZ();
                if (this.LJIIIIZZ) {
                    Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                    SplashMonitorEventManager splashMonitorEventManagerLIZ = C21331618Tf.LIZ();
                    splashMonitorEventManagerLIZ.getClass();
                    int i7 = C18WZ.LIZLLL().LJIILL;
                    HashMap map = new HashMap();
                    map.put("first_frame_time", Long.valueOf(System.currentTimeMillis() - splashMonitorEventManagerLIZ.LIZLLL));
                    map.put("cache_time", Integer.valueOf(i7));
                    SplashMonitorEventManager.LIZ("bdas_semi_realtime_play", map);
                    VideoSplashAdMaterialViewHolder videoSplashAdMaterialViewHolder = this.LJII;
                    C0IOE c0ioe = videoSplashAdMaterialViewHolder.LJIIIIZZ;
                    if (c0ioe != null) {
                        QmiHandler.removeMessages2(c0ioe, 1);
                        videoSplashAdMaterialViewHolder.LJIIIIZZ = null;
                    }
                }
            }

            @Override // X.AbstractC21377518eY
            public final void LIZJ(boolean z3) {
                String launchModel;
                int i6;
                Object obj;
                Object obj2;
                Object obj3;
                Object obj4;
                IAdTrackerDepend iAdTrackerDepend;
                Object obj5;
                Object obj6;
                Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
                SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
                C18YD splash = this.LJI;
                splashAdViewEventDispatcherLIZ.getClass();
                Intrinsics.checkNotNullParameter(splash, "splash");
                String str2 = "0";
                if (splash.L == -101) {
                    Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                    C21331618Tf.LIZ().getClass();
                    SplashMonitorEventManager.LIZLLL(splash, "bdas_play");
                } else {
                    HashMap<String, Object> map = new HashMap<>();
                    HashMap<String, Object> map2 = new HashMap<>();
                    map.put("show_expected", Integer.valueOf(splash.j));
                    map.put("show_type", "not_real_time");
                    map.put("ad_platform", Integer.valueOf(splash.u2));
                    C18XO.LIZ().getClass();
                    int iLIZIZ = C18XO.LIZIZ(splash);
                    map.put("compliance_type", Integer.valueOf(iLIZIZ));
                    map.put("real_compliance_type", Integer.valueOf(SplashAdViewEventDispatcher.LIZJ(splash.p, iLIZIZ)));
                    C1571770qtY c1571770qtY = C1571770qtY.a;
                    IAppContextDepend iAppContextDepend = (IAppContextDepend) BaseSdkServiceManager.getService$default(c1571770qtY, IAppContextDepend.class, null, 2, null);
                    if (iAppContextDepend == null || (launchModel = iAppContextDepend.getLaunchModel()) == null) {
                        launchModel = "";
                    }
                    map.put("launch_mode", launchModel);
                    if (C18WZ.LJIJ == 1) {
                        i6 = 1;
                    } else {
                        i6 = 2;
                    }
                    map.put("awemelaunch", Integer.valueOf(i6));
                    if (!splash.L1) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map.put("is_rt_creative", obj);
                    if (splash.P1) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map.put("is_cache_show", obj2);
                    if (!splash.T1) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    map.put("is_from_realtime_v1", obj3);
                    map.put("load_type", Integer.valueOf(splash.F));
                    if (!splash.LJJJJI()) {
                        obj4 = "0";
                    } else {
                        obj4 = ProfileManager.VERSION;
                    }
                    map.put("is_topview", obj4);
                    map.put("ad_sequence", Integer.valueOf(C18WR.LJII().LJIIJ()));
                    SplashAdViewEventDispatcher.LIZ(map, splash);
                    C18XO.LIZ().LIZLLL(splash, 0L, "play", map2, map);
                    C21342518Xk c21342518Xk2 = splash.C;
                    if (c21342518Xk2 != null && (iAdTrackerDepend = (IAdTrackerDepend) BaseSdkServiceManager.getService$default(c1571770qtY, IAdTrackerDepend.class, null, 2, null)) != null) {
                        iAdTrackerDepend.onC2SEvent(new AdTrackEventModel("play", c21342518Xk2.LIZ, splash.k, splash.getLogExtra(), null, true, -1L, null));
                    }
                    SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[play]埋点", splash.k);
                }
                VideoSplashAdMaterialViewHolder videoSplashAdMaterialViewHolder = this.LJII;
                if (videoSplashAdMaterialViewHolder.LJIIIZ) {
                    videoSplashAdMaterialViewHolder.LIZJ.setAlpha(1.0f);
                    new C21544219Cz(0).LIZJ(this.LJII.LIZJ, true);
                }
                this.LIZ = true;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZIZ;
                SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ2 = C18XT.LIZ();
                C18YD splashAd2 = this.LJI;
                boolean z4 = this.LJ;
                boolean zLIZIZ = this.LJII.LIZLLL().LIZIZ();
                int iLIZLLL = (int) C1787070wUo.LIZLLL(C21342318Xi.LJIJI(this.LJI.C));
                boolean z5 = this.LIZLLL;
                splashAdViewEventDispatcherLIZ2.getClass();
                Intrinsics.checkNotNullParameter(splashAd2, "splashAd");
                C21342518Xk c21342518Xk3 = splashAd2.C;
                HashMap<String, Object> map3 = new HashMap<>();
                if (c21342518Xk3 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(c21342518Xk3.LJFF);
                    sb.append('x');
                    sb.append(c21342518Xk3.LJ);
                    map3.put("video_density", StringBuilderCache.release(sb));
                }
                String str3 = splashAd2.u1;
                Intrinsics.checkNotNullExpressionValue(str3, "splashAd.displayDensity");
                map3.put("display_density", str3);
                map3.put("is_tt_player", ProfileManager.VERSION);
                if (!z4) {
                    obj5 = "0";
                } else {
                    obj5 = ProfileManager.VERSION;
                }
                map3.put("is_encrypt", obj5);
                if (!zLIZIZ) {
                    obj6 = "0";
                } else {
                    obj6 = ProfileManager.VERSION;
                }
                map3.put("is_nssr", obj6);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(iLIZLLL);
                sb2.append("");
                map3.put("cache_size", StringBuilderCache.release(sb2));
                if (z5) {
                    str2 = ProfileManager.VERSION;
                }
                map3.put("is_h265", str2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(jCurrentTimeMillis);
                sb3.append("");
                map3.put("render_duration", StringBuilderCache.release(sb3));
                C18XO.LIZ().LIZLLL(splashAd2, 0L, "splash_video_quality", null, map3);
            }

            @Override // X.AbstractC21377518eY
            public final void LIZ(int i6, boolean z3) {
                VideoSplashAdMaterialViewHolder videoSplashAdMaterialViewHolder = this.LJII;
                videoSplashAdMaterialViewHolder.LJII = true;
                videoSplashAdMaterialViewHolder.LIZ.LIZJ();
            }

            @Override // X.AbstractC21377518eY
            public final void LJI(int i6, int i7) {
                Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
                SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
                C18YD c18yd = this.LJI;
                int i8 = this.LJII.LJ;
                splashAdViewEventDispatcherLIZ.getClass();
                SplashAdViewEventDispatcher.LJIIIIZZ(c18yd, i6, i7, i8);
            }

            @Override // X.AbstractC21377518eY
            public final void LIZIZ(int i6, String str2, boolean z3) {
                Object obj;
                Object obj2;
                Object obj3;
                VideoSplashAdMaterialViewHolder videoSplashAdMaterialViewHolder;
                C0IOE c0ioe;
                String str3 = str2;
                boolean z4 = this.LJFF.LJIIIIZZ;
                Lazy<SplashAdViewEventDispatcher> lazy = SplashAdViewEventDispatcher.LIZIZ;
                SplashAdViewEventDispatcher splashAdViewEventDispatcherLIZ = C18XT.LIZ();
                C18YD splashAd2 = this.LJI;
                boolean z5 = this.LJ;
                boolean zLIZIZ = this.LJII.LIZLLL().LIZIZ();
                int iLIZLLL = (int) C1787070wUo.LIZLLL(C21342318Xi.LJIJI(this.LJI.C));
                boolean z6 = this.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis() - this.LIZJ;
                splashAdViewEventDispatcherLIZ.getClass();
                Intrinsics.checkNotNullParameter(splashAd2, "splashAd");
                if (splashAd2.L == -101) {
                    Lazy<SplashMonitorEventManager> lazy2 = SplashMonitorEventManager.LJ;
                    C21331618Tf.LIZ().getClass();
                    SplashMonitorEventManager.LIZLLL(splashAd2, "bdas_play_fail");
                } else {
                    C21342518Xk c21342518Xk2 = splashAd2.C;
                    HashMap<String, Object> map = new HashMap<>();
                    if (c21342518Xk2 != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(c21342518Xk2.LJFF);
                        sb.append('x');
                        sb.append(c21342518Xk2.LJ);
                        map.put("video_density", StringBuilderCache.release(sb));
                    }
                    String str4 = splashAd2.u1;
                    Intrinsics.checkNotNullExpressionValue(str4, "splashAd.displayDensity");
                    map.put("display_density", str4);
                    String str5 = ProfileManager.VERSION;
                    map.put("is_tt_player", ProfileManager.VERSION);
                    if (!z5) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map.put("is_encrypt", obj);
                    if (!zLIZIZ) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map.put("is_nssr", obj2);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iLIZLLL);
                    sb2.append("");
                    map.put("cache_size", StringBuilderCache.release(sb2));
                    if (!z6) {
                        obj3 = "0";
                    } else {
                        obj3 = ProfileManager.VERSION;
                    }
                    map.put("play_success", obj3);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(jCurrentTimeMillis);
                    sb3.append("");
                    map.put("duration", StringBuilderCache.release(sb3));
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append(100);
                    sb4.append("");
                    map.put("percent", StringBuilderCache.release(sb4));
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append(i6);
                    sb5.append("");
                    map.put("errorCode", StringBuilderCache.release(sb5));
                    if (str3 == null) {
                        str3 = "";
                    }
                    map.put("errorDesc", str3);
                    if (!z4) {
                        str5 = "0";
                    }
                    map.put("is_h265", str5);
                    C18XO.LIZ().LIZLLL(splashAd2, 0L, "play_fail", new HashMap<>(), map);
                    SplashAdLogger.DEFAULT.aLogI("SplashAdViewEventDispatcher", "上报[play_fail]埋点", splashAd2.k);
                }
                this.LJII.LIZ.LJ();
                if (this.LJIIIIZZ && (c0ioe = (videoSplashAdMaterialViewHolder = this.LJII).LJIIIIZZ) != null) {
                    QmiHandler.removeMessages2(c0ioe, 1);
                    videoSplashAdMaterialViewHolder.LJIIIIZZ = null;
                }
            }

            {
                this.LJI = splashAd;
                this.LJII = this;
                this.LJIIIIZZ = z;
                this.LIZLLL = this.LJFF.LJIIIIZZ;
                this.LJ = this.LJFF.LJIIIZ;
            }
        });
        InterfaceC21344318Yc interfaceC21344318YcLIZLLL = LIZLLL();
        if (c21342518Xk.LJIIIZ) {
            str = c21342518Xk.LJI;
        } else {
            str = "";
        }
        boolean zLIZJ = interfaceC21344318YcLIZLLL.LIZJ(strLJIJI, C18WZ.LJJIIZ, c21342518Xk.LJIIIIZZ, splashAd.LJJJJIZL(), str, i);
        if (zLIZJ) {
            TimonTransmit.android_view_View_post(this.LIZJ, new ARunnableS175S0200000_44(this, c21342518Xk, 7));
            if (z) {
                C0IOE c0ioe = new C0IOE(new C0IOF() { // from class: X.18YZ
                    @Override // X.C0IOF
                    public final void handleMsg(Message message) {
                        VideoSplashAdMaterialViewHolder this$0 = this.a;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        this$0.LIZ.LJ();
                        this$0.LIZLLL().release();
                    }
                });
                QmiHandler.setName2(c0ioe, "VideoSplashAdMaterialViewHolder_handleRealtimeDirectlyPlay");
                C0IOE c0ioe2 = c0ioe;
                c0ioe2.sendEmptyMessageDelayed(1, splashAd.LJJIZ() / 2);
                this.LJIIIIZZ = c0ioe2;
            }
        }
        return zLIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoSplashAdMaterialViewHolder(C0ZRH mSplashVideoView, C18YX materialViewObserver) {
        super(materialViewObserver);
        Intrinsics.checkNotNullParameter(mSplashVideoView, "mSplashVideoView");
        Intrinsics.checkNotNullParameter(materialViewObserver, "materialViewObserver");
        this.LIZJ = mSplashVideoView;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 53));
        this.LJ = -1;
    }
}
