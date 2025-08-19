package com.ss.android.ugc.aweme.livewallpaper;

import X.C1785050wRY;
import X.C20801216Lf;
import X.C2222151BrO;
import X.C2222161BrP;
import X.InterfaceC2222071BrG;
import X.InterfaceC2222111BrK;
import X.RunnableC1785040wRX;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.graphics.Rect;
import android.media.MediaPlayer;
import android.service.wallpaper.WallpaperService;
import android.text.TextUtils;
import android.util.Pair;
import android.view.Surface;
import android.view.SurfaceHolder;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.lifecycle.ServiceLifecycleHook;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes43.dex */
public class AmeLiveWallpaper extends WallpaperService implements InterfaceC2222071BrG {
    public static String g;
    public int a;
    public int b;
    public String c;
    public final ArrayList<C2222161BrP> d = new ArrayList<>();
    public ContentResolver e;
    public InterfaceC2222111BrK f;

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onDestroy() {
        super.onDestroy();
    }

    @Override // android.service.wallpaper.WallpaperService
    public final WallpaperService.Engine onCreateEngine() {
        C2222161BrP c2222161BrP = new C2222161BrP(this);
        this.d.add(c2222161BrP);
        return c2222161BrP;
    }

    @Override // android.service.wallpaper.WallpaperService, android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.e = getContentResolver();
        this.f = (InterfaceC2222111BrK) C20801216Lf.LIZ(ApplicationHolder.getApplication(), InterfaceC2222111BrK.class);
    }

    @Override // android.app.Service, android.content.ContextWrapper
    public final void attachBaseContext(Context context) {
        if (!AppMonitor.INSTANCE.isAppBackground() && JatoBoostLancet.isEnable("serviceAttachBaseContext")) {
            PlayerJatoHelper.onStartService();
        }
        super.attachBaseContext(context);
    }

    public final void LIZ(boolean z) {
        ContentResolver contentResolver;
        if (z && FileHelper.LIZ(g)) {
            return;
        }
        ContentResolver contentResolver2 = this.e;
        if (contentResolver2 != null) {
            g = contentResolver2.getType(WallPaperDataProvider.CONTENT_URI_VIDEO_PATH);
        }
        if (TextUtils.isEmpty(g)) {
            g = this.f.LJI();
        }
        if (!FileHelper.LIZ(g) && (contentResolver = this.e) != null) {
            g = contentResolver.getType(WallPaperDataProvider.CONTENT_URI_FALL_BACK_VIDEO_PATH);
        }
    }

    public final void LIZIZ(boolean z) {
        if (z && this.a > 0 && this.b > 0) {
            return;
        }
        ContentResolver contentResolver = this.e;
        if (contentResolver != null) {
            try {
                this.a = Integer.parseInt(contentResolver.getType(WallPaperDataProvider.CONTENT_URI_VIDEO_WIDTH));
            } catch (NumberFormatException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.ame", "extvisi", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
            try {
                this.b = Integer.parseInt(this.e.getType(WallPaperDataProvider.CONTENT_URI_VIDEO_HEIGHT));
            } catch (NumberFormatException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.liv14.ame", "extvisi", "java/lang/NumberFormatException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            }
        }
        try {
            if (this.a <= 0) {
                this.a = this.f.Z0();
            }
            if (this.b <= 0) {
                this.b = this.f.LIZ();
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.liv14.ame", "extvisi", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e3);
        }
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i, int i2) throws IllegalStateException, IOException, SecurityException, IllegalArgumentException {
        ServiceLifecycleHook.onStartCommand(this, intent, i, i2);
        if (intent != null) {
            String stringExtra = intent.getStringExtra("video_path");
            if (!TextUtils.isEmpty(stringExtra)) {
                g = stringExtra;
            }
            this.a = intent.getIntExtra("video_width", 0);
            this.b = intent.getIntExtra("video_height", 0);
            this.c = intent.getStringExtra("source");
        }
        LIZ(true);
        LIZIZ(true);
        if (TextUtils.isEmpty(this.c)) {
            ContentResolver contentResolver = this.e;
            if (contentResolver != null) {
                this.c = contentResolver.getType(WallPaperDataProvider.CONTENT_URI_SOURCE);
            }
            if (TextUtils.isEmpty(this.c)) {
                this.c = this.f.getSource();
            }
        }
        Iterator<C2222161BrP> it = this.d.iterator();
        while (it.hasNext()) {
            C2222161BrP next = it.next();
            if (!TextUtils.isEmpty(next.LIZIZ.c)) {
                final C2222151BrO c2222151BrO = next.LIZ;
                AmeLiveWallpaper ameLiveWallpaper = next.LIZIZ;
                c2222151BrO.LJI = ameLiveWallpaper.c;
                String str = g;
                int i3 = ameLiveWallpaper.a;
                int i4 = ameLiveWallpaper.b;
                if (!FileHelper.LIZ(str)) {
                    c2222151BrO.LIZIZ("onRefresh video is not exists", false);
                } else {
                    SurfaceHolder surfaceHolder = c2222151BrO.LJ;
                    if (surfaceHolder != null) {
                        Surface surface = surfaceHolder.getSurface();
                        Rect surfaceFrame = c2222151BrO.LJ.getSurfaceFrame();
                        int iHeight = surfaceFrame.height();
                        int iWidth = surfaceFrame.width();
                        Pair<Float, Float> pairLIZ = C2222151BrO.LIZ(iWidth, iHeight, i3, i4);
                        MediaPlayer mediaPlayer = c2222151BrO.LIZJ;
                        if (mediaPlayer != null) {
                            mediaPlayer.release();
                            c2222151BrO.LIZJ = null;
                        }
                        Surface surface2 = c2222151BrO.LJFF;
                        if (surface2 != null) {
                            surface2.release();
                            c2222151BrO.LJFF = null;
                        }
                        RunnableC1785040wRX runnableC1785040wRX = c2222151BrO.LIZLLL;
                        if (runnableC1785040wRX != null) {
                            runnableC1785040wRX.LJFF();
                        }
                        C1785050wRY c1785050wRY = c2222151BrO.LIZIZ;
                        if (c1785050wRY != null) {
                            c1785050wRY.release();
                        }
                        RunnableC1785040wRX runnableC1785040wRX2 = new RunnableC1785040wRX(surface);
                        c2222151BrO.LIZLLL = runnableC1785040wRX2;
                        runnableC1785040wRX2.s = pairLIZ;
                        runnableC1785040wRX2.f.sendEmptyMessage(5);
                        C1785050wRY c1785050wRYLIZIZ = c2222151BrO.LIZLLL.LIZIZ();
                        c2222151BrO.LIZIZ = c1785050wRYLIZIZ;
                        if (c1785050wRYLIZIZ != null) {
                            c1785050wRYLIZIZ.setDefaultBufferSize(iWidth, iHeight);
                            surface = new Surface(c2222151BrO.LIZIZ);
                        }
                        c2222151BrO.LJFF = surface;
                        MediaPlayer mediaPlayer2 = new MediaPlayer();
                        c2222151BrO.LIZJ = mediaPlayer2;
                        try {
                            mediaPlayer2.setSurface(surface);
                            c2222151BrO.LIZJ.setDataSource(str);
                            c2222151BrO.LIZJ.setLooping(true);
                            c2222151BrO.LIZJ.setVolume(0.0f, 0.0f);
                            c2222151BrO.LIZJ.prepare();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_simradar_lancet_MediaPlayerLancet_start(c2222151BrO.LIZJ);
                            c2222151BrO.LIZJ.setOnInfoListener(new MediaPlayer.OnInfoListener() { // from class: X.1BrS
                                @Override // android.media.MediaPlayer.OnInfoListener
                                public final boolean onInfo(MediaPlayer mediaPlayer3, int i5, int i6) {
                                    if (i5 == 3) {
                                        c2222151BrO.LIZIZ("", true);
                                        return false;
                                    }
                                    return false;
                                }
                            });
                            c2222151BrO.LIZJ.setOnErrorListener(new MediaPlayer.OnErrorListener() { // from class: X.1BrR
                                @Override // android.media.MediaPlayer.OnErrorListener
                                public final boolean onError(MediaPlayer mediaPlayer3, int i5, int i6) {
                                    C2222151BrO c2222151BrO2 = c2222151BrO;
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("media play error what = ");
                                    sb.append(i5);
                                    sb.append(" extra = ");
                                    sb.append(i6);
                                    c2222151BrO2.LIZIZ(StringBuilderCache.release(sb), false);
                                    return false;
                                }
                            });
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.liv14.wal3", "oref", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("media play exception ");
                            sb.append(e.getMessage());
                            c2222151BrO.LIZIZ(StringBuilderCache.release(sb), false);
                            CrashlyticsWrapper.logException(new Exception("WallPaperPlayerEngine", e));
                        }
                    }
                }
            }
        }
        int iOnStartCommand = super.onStartCommand(intent, i, i2);
        if (ComplianceBusinessServiceImpl.LIZ().isNeedHookService(getClass().getName())) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(getClass().getName());
            sb2.append("： hook onStartCommand, return START_NOT_STICKY");
            ALog.i("KeepAliveLancet", StringBuilderCache.release(sb2));
            return 2;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(getClass().getName());
        sb3.append("： didn't hook onStartCommand");
        ALog.i("KeepAliveLancet", StringBuilderCache.release(sb3));
        return iOnStartCommand;
    }
}
