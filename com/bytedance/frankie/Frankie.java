package com.bytedance.frankie;

import X.C1G6V;
import X.C1G7I;
import X.C1G83;
import X.C1G87;
import X.C20036013Kx;
import X.C2330991G6c;
import X.C2331081G6l;
import X.C2331181G6v;
import X.C2331191G6w;
import X.C440270H8c;
import X.C444720HPf;
import X.InterfaceC2330981G6b;
import android.app.Application;
import android.content.SharedPreferences;
import android.os.Looper;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frankie.model.PatchFetchInfo;
import com.bytedance.frankie.secondary.MonitorService;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.common.utils.DigestUtils;
import com.bytedance.hotfix.common.utils.ProcessUtils;
import com.bytedance.hotfix.runtime.Options;
import com.bytedance.hotfix.runtime.PatchEventReporter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public class Frankie {
    public static volatile Frankie sInstance = null;
    public static long sRequestInterval = 5000;
    public IFrankieConfig mConfig;
    public Application mContext;
    public C1G83 mEventReporter;
    public volatile boolean mInited;
    public boolean mIsInitOpt;
    public volatile long mLastRequestTime;
    public Options mOptions;
    public C2331181G6v mPatchUpdateManager;
    public boolean mSubProcessSwitch = true;
    public String mServerUrl = "https://security.snssdk.com/api/plugin/config/v3/";

    public static String getDefaultPatchDir(Application application) {
        return "";
    }

    public Application getApplication() {
        return this.mContext;
    }

    public C1G83 getEventReporter() {
        return this.mEventReporter;
    }

    public IFrankieConfig getFrankieConfig() {
        return this.mConfig;
    }

    public String getServerUrl() {
        return this.mServerUrl;
    }

    public void loadRemotePatch() throws JSONException {
        loadRemotePatch(null);
    }

    private Options getOptions() {
        if (this.mOptions == null) {
            this.mOptions = new Options();
        }
        return this.mOptions;
    }

    public boolean isHotFixReady() {
        if (this.mInited && this.mPatchUpdateManager.LJFF) {
            return true;
        }
        return false;
    }

    public static Frankie getInstance() {
        if (sInstance == null) {
            synchronized (Frankie.class) {
                if (sInstance == null) {
                    sInstance = new Frankie();
                }
            }
        }
        return sInstance;
    }

    public void disableSubProcess() {
        this.mSubProcessSwitch = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("disableSubProcess:");
        sb.append(this.mSubProcessSwitch);
        C20036013Kx.LIZIZ("Frankie", StringBuilderCache.release(sb));
    }

    public void enableSubProcess() {
        this.mSubProcessSwitch = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSubProcess:");
        sb.append(this.mSubProcessSwitch);
        C20036013Kx.LIZIZ("Frankie", StringBuilderCache.release(sb));
    }

    public Frankie() {
        if (C2331181G6v.LJII == null) {
            synchronized (C2331181G6v.class) {
                if (C2331181G6v.LJII == null) {
                    C2331181G6v.LJII = new C2331181G6v();
                }
            }
        }
        this.mPatchUpdateManager = C2331181G6v.LJII;
    }

    public void clearPatchForCrash() {
        C2331181G6v c2331181G6v = this.mPatchUpdateManager;
        if (c2331181G6v.LJFF) {
            C1G87 c1g87 = c2331181G6v.LIZJ;
            c1g87.getClass();
            C444720HPf.LIZIZ(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c1g87.LIZ), "hotfix-root"));
            C1G6V c1g6vLIZJ = C1G6V.LIZJ();
            if (c1g6vLIZJ.LIZJ) {
                c1g6vLIZJ.LIZLLL.LIZ(true);
            }
        }
    }

    public void rescueIfNeed() throws JSONException {
        String string;
        if (this.mInited) {
            Application application = this.mContext;
            if (C440270H8c.LIZJ == null) {
                synchronized (C440270H8c.LIZLLL) {
                    if (C440270H8c.LIZJ == null) {
                        C440270H8c.LIZJ = new C440270H8c(application);
                    }
                }
            }
            C440270H8c c440270H8c = C440270H8c.LIZJ;
            c440270H8c.getClass();
            long jCurrentTimeMillis = System.currentTimeMillis();
            long j = jCurrentTimeMillis - 15000;
            ((ArrayList) c440270H8c.LIZIZ).add(Long.valueOf(jCurrentTimeMillis));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("rescueIfNeeded: now=");
            sb.append(jCurrentTimeMillis);
            sb.append(", timeSectionAgo=");
            sb.append(j);
            C20036013Kx.LIZ.e("FrankieCrashRescuer", StringBuilderCache.release(sb));
            List<Long> list = c440270H8c.LIZIZ;
            int i = 0;
            if (list != null && !((ArrayList) list).isEmpty()) {
                StringBuilder sb2 = new StringBuilder();
                int size = ((ArrayList) c440270H8c.LIZIZ).size();
                for (int i2 = 0; i2 < size; i2++) {
                    if (((ArrayList) c440270H8c.LIZIZ).get(i2) != null) {
                        if (i2 != 0) {
                            sb2.append(";");
                        }
                        sb2.append(((Long) ((ArrayList) c440270H8c.LIZIZ).get(i2)).toString());
                    }
                }
                string = sb2.toString();
            } else {
                string = "";
            }
            SharedPreferences.Editor editorEdit = c440270H8c.LIZ.edit();
            editorEdit.putString("crash_time", string);
            editorEdit.commit();
            Iterator it = ((ArrayList) c440270H8c.LIZIZ).iterator();
            while (it.hasNext()) {
                long jLongValue = ((Long) it.next()).longValue();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("crash time: ");
                sb3.append(jLongValue);
                C20036013Kx.LIZ.e("FrankieCrashRescuer", StringBuilderCache.release(sb3));
                if (jLongValue >= j) {
                    i++;
                }
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("crashCount: ");
            sb4.append(i);
            C20036013Kx.LIZ.e("FrankieCrashRescuer", StringBuilderCache.release(sb4));
            if (i >= 2) {
                getInstance().clearPatchForCrash();
            }
        }
    }

    public void setEventReport(C1G83 c1g83) {
        this.mEventReporter = c1g83;
    }

    public void setIsInitOpt(boolean z) {
        this.mIsInitOpt = z;
    }

    public void setOptions(Options options) {
        this.mOptions = options;
    }

    public void setRequestInterval(long j) {
        sRequestInterval = j;
    }

    public void setPatchInfoImplName(String str) {
        getOptions().patchesInfoImplClassFullName = str;
    }

    public void addFrankieListener(InterfaceC2330981G6b interfaceC2330981G6b) {
        C1G6V c1g6vLIZJ = C1G6V.LIZJ();
        C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
        if (c2330991G6c != null) {
            synchronized (c2330991G6c.LJIIIZ) {
                ((ArrayList) c2330991G6c.LJIIIZ).add(interfaceC2330981G6b);
            }
            return;
        }
        ((CopyOnWriteArrayList) c1g6vLIZJ.LJ).add(interfaceC2330981G6b);
    }

    public void removeFrankieListener(InterfaceC2330981G6b interfaceC2330981G6b) {
        C1G6V c1g6vLIZJ = C1G6V.LIZJ();
        C2330991G6c c2330991G6c = c1g6vLIZJ.LIZLLL;
        if (c2330991G6c != null) {
            synchronized (c2330991G6c.LJIIIZ) {
                ((ArrayList) c2330991G6c.LJIIIZ).add(interfaceC2330981G6b);
            }
        }
        ((CopyOnWriteArrayList) c1g6vLIZJ.LJ).remove(interfaceC2330981G6b);
    }

    public void setServerUrl(String str) {
        if (!TextUtils.isEmpty(str)) {
            this.mServerUrl = str;
            return;
        }
        throw new IllegalArgumentException("url is empty");
    }

    private void checkParameters(IFrankieConfig iFrankieConfig) {
        if (iFrankieConfig != null) {
            if (iFrankieConfig.getApplication() != null) {
                if (iFrankieConfig.getUpdateVersionCode() != null) {
                    return;
                } else {
                    throw new IllegalArgumentException("IFrankieConfig.getUpdateVersionCode() can not be null!");
                }
            }
            throw new IllegalArgumentException("IFrankieConfig.getApplication() can not be null!");
        }
        throw new IllegalArgumentException("IFrankieConfig can not be null!");
    }

    public synchronized void init(IFrankieConfig iFrankieConfig) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!iFrankieConfig.isMainProcess() && !this.mSubProcessSwitch) {
            return;
        }
        if (this.mInited) {
            return;
        }
        try {
            initInternal(iFrankieConfig);
            this.mInited = true;
            Event eventLIZIZ = C1G7I.LIZIZ(true);
            eventLIZIZ.LIZLLL = jCurrentTimeMillis;
            eventLIZIZ.LJFF = true;
            eventLIZIZ.LJIIIIZZ();
            this.mPatchUpdateManager.LIZIZ().execute(new Runnable() { // from class: X.1G7O
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    try {
                        C2331161G6t.LIZ(-1, false);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.fra4.secondary.AppMonitorService", "reportLocalPatchList", "java/lang/Throwable", ProfileManager.VERSION);
                        C20036013Kx.LIZ("AppMonitorService", "report local patch list failed. ", th);
                    }
                }
            });
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.fra4.Frankie", "in", "java/lang/Throwable", ProfileManager.VERSION);
            C20036013Kx.LIZ("Frankie", "init failed. ", th);
            Event eventLIZIZ2 = C1G7I.LIZIZ(false);
            eventLIZIZ2.LIZLLL = jCurrentTimeMillis;
            eventLIZIZ2.LJII = th;
            eventLIZIZ2.LJIIIIZZ();
        }
    }

    public void loadRemotePatch(final JSONObject jSONObject) throws JSONException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("now = ");
        sb.append(jCurrentTimeMillis);
        sb.append(", last = ");
        sb.append(this.mLastRequestTime);
        sb.append(" inter = ");
        sb.append(sRequestInterval);
        C20036013Kx.LIZIZ("Frankie", StringBuilderCache.release(sb));
        if (jCurrentTimeMillis - this.mLastRequestTime > sRequestInterval) {
            this.mLastRequestTime = jCurrentTimeMillis;
            final C2331181G6v c2331181G6v = this.mPatchUpdateManager;
            if (c2331181G6v.LJFF && c2331181G6v.LJ) {
                if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
                    c2331181G6v.LIZIZ().execute(new Runnable() { // from class: X.1G7u
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() throws JSONException {
                            c2331181G6v.LJI(jSONObject);
                        }
                    });
                    return;
                } else {
                    c2331181G6v.LJI(jSONObject);
                    return;
                }
            }
            return;
        }
        C20036013Kx.LIZIZ("Frankie", " not load");
    }

    public void updateFromLocal(File file) {
        if (this.mInited) {
            if (C444720HPf.LJ(file)) {
                clearPatchForCrash();
                PatchFetchInfo patchFetchInfo = new PatchFetchInfo();
                patchFetchInfo.setVersionCode(1);
                patchFetchInfo.setPatchName(file.getName());
                patchFetchInfo.setHostAppVersion(this.mConfig.getUpdateVersionCode());
                patchFetchInfo.setMd5(DigestUtils.md5Hex(file));
                patchFetchInfo.setSupportSubProcess(true);
                patchFetchInfo.setPatchId(-1);
                if (this.mPatchUpdateManager.LJFF) {
                    C1G6V.LIZJ().LJI(patchFetchInfo.convertToUpdateRequest(file, null));
                    return;
                }
                return;
            }
            throw new IllegalArgumentException("patch file not exist.");
        }
    }

    private synchronized void initInternal(final IFrankieConfig iFrankieConfig) {
        checkParameters(iFrankieConfig);
        this.mConfig = iFrankieConfig;
        final Application application = iFrankieConfig.getApplication();
        this.mContext = application;
        if (this.mIsInitOpt) {
            ExecutorService executorServiceLIZIZ = this.mPatchUpdateManager.LIZIZ();
            Event.LJIILL = application;
            C2331081G6l.LIZ = C20036013Kx.LIZ;
            C2331191G6w c2331191G6w = new C2331191G6w();
            C1G7I.LIZ = c2331191G6w;
            PatchEventReporter.LIZIZ = c2331191G6w;
            executorServiceLIZIZ.execute(new Runnable() { // from class: X.1G7S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    MonitorService.LIZJ(application, iFrankieConfig.getDeviceId(), iFrankieConfig.getAppId(), iFrankieConfig.getChannel(), iFrankieConfig.getUpdateVersionCode());
                }
            });
        } else {
            final String deviceId = iFrankieConfig.getDeviceId();
            final String appId = iFrankieConfig.getAppId();
            final String channel = iFrankieConfig.getChannel();
            final String updateVersionCode = iFrankieConfig.getUpdateVersionCode();
            ExecutorService executorServiceLIZIZ2 = this.mPatchUpdateManager.LIZIZ();
            String currentProcessName = ProcessUtils.getCurrentProcessName(application);
            boolean zIsMainProcess = ProcessUtils.isMainProcess(application);
            Event.LJIILIIL = currentProcessName;
            Event.LJIILJJIL = Boolean.valueOf(zIsMainProcess);
            C2331081G6l.LIZ = C20036013Kx.LIZ;
            C2331191G6w c2331191G6w2 = new C2331191G6w();
            C1G7I.LIZ = c2331191G6w2;
            PatchEventReporter.LIZIZ = c2331191G6w2;
            executorServiceLIZIZ2.execute(new Runnable() { // from class: X.13KY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    MonitorService.LIZJ(application, deviceId, appId, channel, updateVersionCode);
                }
            });
        }
        this.mPatchUpdateManager.LIZLLL(this.mContext, iFrankieConfig, iFrankieConfig.isMainProcess(), iFrankieConfig.getUpdateVersionCode(), getOptions());
    }

    public boolean clearPatchForCrash(Application application, String str) {
        clearPatchForCrash();
        return true;
    }
}
