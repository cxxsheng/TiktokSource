package com.bytedance.platform.ka;

import O.O;
import X.C440770HAa;
import X.C450810HfI;
import X.C450830HfK;
import android.app.Application;
import android.content.ComponentName;
import android.os.Bundle;
import android.system.ErrnoException;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.push.ThreadPlus;
import com.bytedance.common.support.PushCommonSupport;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.ka.FileUtils;
import com.bytedance.platform.ka.KASoLoader;
import com.bytedance.platform.ka.UnDeadLog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.message.log.PushLog;
import com.ss.android.message.util.ToolUtils;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.Arrays;
import java.util.Observable;
import java.util.Observer;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class ServiceImpl extends C450810HfI implements Observer {
    public final IKAServiceDepend c;
    public final long[] d;
    public boolean e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public Bundle j;
    public ComponentName k;
    public final InstrumentationServiceImpl l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8104m;
    public IKADepend mIKADepend;
    public final C450830HfK mInstrConfig;
    public int n;
    public final SysPlatform platform;

    public final boolean LIZ() {
        IKADepend iKADependLIZ = this.mInstrConfig.LIZ();
        if ((iKADependLIZ == null || !iKADependLIZ.enableIfTelephoneInDevMode()) && (this.e || this.h || this.g || !this.f || this.i)) {
            return false;
        }
        return true;
    }

    @Override // X.C450810HfI, com.bytedance.platform.ka.IKAInternalApi
    public boolean start() throws ErrnoException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("set argv address ");
        sb.append(Arrays.toString(this.d));
        UnDeadLog.d(StringBuilderCache.release(sb));
        super.start();
        if (!this.c.isEnabled()) {
            UnDeadLog.d("ServiceImpl", "enable = false");
            return false;
        }
        if (this.l == null) {
            UnDeadLog.d("ServiceImpl", "mCommonInstrumentationService = null");
            return false;
        }
        boolean zOnlyWorkInBackground = this.mIKADepend.onlyWorkInBackground();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onlyWorkInBackground:");
        sb2.append(zOnlyWorkInBackground);
        UnDeadLog.d("ServiceImpl", StringBuilderCache.release(sb2));
        if (zOnlyWorkInBackground) {
            C440770HAa.LIZJ().LJ(new Runnable() { // from class: X.0HfN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean zLIZLLL = C0HBG.LIZLLL();
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("inBackGround:");
                    sb3.append(zLIZLLL);
                    UnDeadLog.d("ServiceImpl", StringBuilderCache.release(sb3));
                    if (zLIZLLL) {
                        this.a.startInternal();
                    }
                    C0HBG.LIZ().addObserver(this.a);
                }
            }, 5000L);
            return true;
        }
        return startInternal();
    }

    public synchronized boolean stopInternal() {
        if (!this.f8104m) {
            return false;
        }
        int iLJ = this.mInstrConfig.LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("proc type = ");
        sb.append(iLJ);
        sb.append(", version = ");
        sb.append("3.9.17-rc.0-bugfix");
        UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb));
        if (iLJ != 1) {
            if (iLJ == 2) {
                int i = this.n;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("UnLock locked ");
                sb2.append(i);
                UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb2));
                int iLIZLLL = this.platform.LIZLLL(i);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("unLockF result:");
                sb3.append(iLIZLLL);
                UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb3));
            }
        } else {
            IKADepend iKADependLIZ = this.mInstrConfig.LIZ();
            if (iKADependLIZ != null && iKADependLIZ.doubleCheck()) {
                int i2 = this.n;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("UnLock locked ");
                sb4.append(i2);
                UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb4));
                int iLIZLLL2 = this.platform.LIZLLL(i2);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("unLockF result:");
                sb5.append(iLIZLLL2);
                UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb5));
            }
        }
        this.f8104m = false;
        return false;
    }

    public synchronized boolean startInternal() {
        boolean zDoubleCheck;
        boolean zLIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startInternal,isRunning:");
        sb.append(this.f8104m);
        UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb));
        if (this.f8104m) {
            return true;
        }
        int iLJ = this.mInstrConfig.LJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("proc type = ");
        sb2.append(iLJ);
        sb2.append(", version = ");
        sb2.append("3.9.17-rc.0-bugfix");
        UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb2));
        IKADepend iKADependLIZ = this.mInstrConfig.LIZ();
        boolean z = false;
        if (iKADependLIZ != null) {
            zDoubleCheck = iKADependLIZ.doubleCheck();
        } else {
            zDoubleCheck = false;
        }
        if (iLJ != 1) {
            if (iLJ == 2) {
                if (!zDoubleCheck) {
                    zLIZIZ = false;
                } else {
                    FileUtils.createNewFile(this.mInstrConfig.LIZIZ());
                    zLIZIZ = LIZIZ(this.mInstrConfig.LJFF(), this.mInstrConfig.LIZIZ());
                }
                FileUtils.createNewFile(this.mInstrConfig.LIZLLL());
                String strLIZJ = this.mInstrConfig.LIZJ();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("Try locked ");
                sb3.append(strLIZJ);
                UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb3));
                int iLIZJ = this.platform.LIZJ(strLIZJ);
                this.n = iLIZJ;
                if (iLIZJ > 0 && zLIZIZ) {
                    z = true;
                }
                final String strLIZLLL = this.mInstrConfig.LIZLLL();
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HfL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        int i = 0;
                        while (FileUtils.isExists(strLIZLLL)) {
                            UnDeadLog.i("ServiceImpl", O.C("StartSuccessFlag is exist, wait ka start success,flag is ", strLIZLLL));
                            try {
                                Thread.sleep(PageSessionHandleDelay.DEFAULT);
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.pla.ka.ServiceImpl$3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            i++;
                            if (i >= 10) {
                                UnDeadLog.e("ServiceImpl", O.C("detect StartSuccessFlag timeout, start ka failed,flag is ", strLIZLLL));
                                this.b.mIKADepend.getEventCallback().onStartFailed("start timeout");
                                return;
                            }
                        }
                        UnDeadLog.i("ServiceImpl", O.C("StartSuccessFlag is not exist,start ka success,flag is ", strLIZLLL));
                        this.b.mIKADepend.getEventCallback().onStartSuccess(this.b.mIKADepend.useNativeMode());
                    }
                });
            }
        } else {
            boolean zLIZIZ2 = LIZIZ(this.mInstrConfig.LIZJ(), this.mInstrConfig.LIZLLL());
            if (zDoubleCheck) {
                String strLJFF = this.mInstrConfig.LJFF();
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("Try locked ");
                sb4.append(strLJFF);
                UnDeadLog.i("ServiceImpl", StringBuilderCache.release(sb4));
                int iLIZJ2 = this.platform.LIZJ(strLJFF);
                this.n = iLIZJ2;
                if (iLIZJ2 > 0 && zLIZIZ2) {
                    z = true;
                }
                final String strLIZIZ = this.mInstrConfig.LIZIZ();
                ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HfL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws InterruptedException {
                        int i = 0;
                        while (FileUtils.isExists(strLIZIZ)) {
                            UnDeadLog.i("ServiceImpl", O.C("StartSuccessFlag is exist, wait ka start success,flag is ", strLIZIZ));
                            try {
                                Thread.sleep(PageSessionHandleDelay.DEFAULT);
                            } catch (InterruptedException e) {
                                CatcherTrace.reportThrowable(e, "c.b.pla.ka.ServiceImpl$3", "ru", "java/lang/InterruptedException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                            i++;
                            if (i >= 10) {
                                UnDeadLog.e("ServiceImpl", O.C("detect StartSuccessFlag timeout, start ka failed,flag is ", strLIZIZ));
                                this.b.mIKADepend.getEventCallback().onStartFailed("start timeout");
                                return;
                            }
                        }
                        UnDeadLog.i("ServiceImpl", O.C("StartSuccessFlag is not exist,start ka success,flag is ", strLIZIZ));
                        this.b.mIKADepend.getEventCallback().onStartSuccess(this.b.mIKADepend.useNativeMode());
                    }
                });
            } else {
                z = zLIZIZ2;
            }
        }
        this.f8104m = true;
        return z;
    }

    public static void onKaResultEvent(boolean z) throws JSONException {
        Application application = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", z);
            jSONObject.put("cur_process", ToolUtils.LJIIJ(application));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.ServiceImpl", "onKaResultEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        PushLog.onEventNow("bdpush_ka_restart_result", jSONObject);
    }

    @Override // java.util.Observer
    public void update(Observable observable, Object obj) {
        final boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C440770HAa.LIZJ().LIZLLL(new Runnable() { // from class: X.0HfM
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("on app status update,isInBackGround:");
                sb.append(zBooleanValue);
                UnDeadLog.d("ServiceImpl", StringBuilderCache.release(sb));
                if (zBooleanValue) {
                    this.b.startInternal();
                    return;
                }
                C450830HfK c450830HfK = this.b.mInstrConfig;
                c450830HfK.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(c450830HfK.LJI());
                sb2.append("/top.flag");
                FileUtils.createNewFile(StringBuilderCache.release(sb2));
                this.b.stopInternal();
            }
        });
    }

    public static void onInitResultEvent(boolean z, String str) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", z);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.ServiceImpl", "onInitResultEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        PushLog.onEventNow("bdpush_ka_init_result", jSONObject);
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0209  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x020c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(java.lang.String r28, java.lang.String r29) {
        /*
            Method dump skipped, instructions count: 631
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.platform.ka.ServiceImpl.LIZIZ(java.lang.String, java.lang.String):boolean");
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0HfO] */
    public ServiceImpl(StrategyConfig strategyConfig, IKAServiceDepend iKAServiceDepend, long[] jArr) {
        super(strategyConfig);
        this.n = -1;
        this.c = iKAServiceDepend;
        this.d = jArr;
        C450830HfK c450830HfK = new C450830HfK(iKAServiceDepend);
        this.mInstrConfig = c450830HfK;
        Application application = c450830HfK.LIZIZ;
        final KASoLoader.SoLoader soLoader = (KASoLoader.SoLoader) iKAServiceDepend.getConfig("so_loader");
        this.platform = new SysPlatform(application, new KASoLoader.SoLoader(soLoader) { // from class: X.0HfO
            public final KASoLoader.SoLoader LIZ;

            {
                this.LIZ = soLoader;
            }

            @Override // com.bytedance.platform.ka.KASoLoader.SoLoader
            public final boolean loadLibrary(Application application2, String str) {
                try {
                    KASoLoader.SoLoader soLoader2 = this.LIZ;
                    if (soLoader2 != null) {
                        if (soLoader2.loadLibrary(application2, str)) {
                            return true;
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.pla.ka.PluginSoLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
                try {
                    UnDeadLog.i(O.C("load failed with custom soLoader, use default impl to load ", str));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                    return true;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.pla.ka.PluginSoLoader", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    return false;
                }
            }
        });
        this.mIKADepend = c450830HfK.LIZ();
        this.l = InstrumentationServiceImpl.getInstance();
    }

    public static void onKaFailedEvent(boolean z, boolean z2, boolean z3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        Application application = PushCommonSupport.getInstance().getPushConfigurationService().getPushCommonConfiguration().mApplication;
        try {
            jSONObject.put("result", false);
            jSONObject.put("should_active", z);
            jSONObject.put("is_enable", z2);
            jSONObject.put("is_app_on_top", z3);
            jSONObject.put("cur_process", ToolUtils.LJIIJ(application));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.pla.ka.ServiceImpl", "onKaFailedEvent", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        PushLog.onEventNow("bdpush_ka_restart_result", jSONObject);
    }
}
