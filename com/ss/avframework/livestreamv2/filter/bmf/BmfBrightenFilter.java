package com.ss.avframework.livestreamv2.filter.bmf;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import com.ss.avframework.utils.LibraryLoader;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class BmfBrightenFilter {
    public static final String TAG = "BmfBrightenFilter";
    public volatile int mCostMsAccum;
    public volatile int mCostMsCount;
    public volatile int mLastCode;
    public long mLastReportTime;
    public StringBuilder sb;
    public volatile boolean mEnable = true;
    public final String[] mSoNames = {"hmp", "bmf_module_sdk", "bmf_hydra"};

    public interface Listener {
        void onEvent(int i, int i2, String str, Throwable th);
    }

    public abstract int process(int i, int i2, int i3, int i4, long j);

    public abstract void release();

    public boolean enable() {
        return this.mEnable;
    }

    public JSONObject getStatus() throws JSONException {
        int iRound;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("last_code", this.mLastCode);
            synchronized (this) {
                if (this.mCostMsCount > 0) {
                    iRound = Math.round((this.mCostMsAccum * 1.0f) / this.mCostMsCount);
                } else {
                    iRound = 0;
                }
                jSONObject.put("avg_cost_time", iRound);
                this.mCostMsAccum = 0;
                this.mCostMsCount = 0;
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfBrightenFilter", "gsta", "java/lang/Exception", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public int loadBmfSos() {
        boolean zLoadLibrary;
        String strRelease;
        if (this.mLastCode != 0) {
            return this.mLastCode;
        }
        for (String str : this.mSoNames) {
            try {
                zLoadLibrary = LibraryLoader.loadLibrary(str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LibraryLoader.loadLibrary(");
                sb.append(str);
                sb.append("): ");
                sb.append(zLoadLibrary);
                strRelease = StringBuilderCache.release(sb);
                AVLog.ioi(TAG, strRelease);
            } catch (Throwable th) {
                String str2 = "c.s.av.liv2.fi.bm.BmfBrightenFilter";
                String str3 = "loadBmfSos";
                String str4 = "java/lang/Throwable";
                String str5 = ProfileManager.VERSION;
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfBrightenFilter", "loadBmfSos", "java/lang/Throwable", ProfileManager.VERSION);
                String str6 = TAG;
                printErrorLog(str6, "", th);
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary(str);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("System.loadLibrary(");
                    sb2.append(str);
                    sb2.append(") success");
                    AVLog.ioi(str6, StringBuilderCache.release(sb2));
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, str2, str3, str4, str5);
                    String str7 = TAG;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("load library (");
                    sb3.append(str);
                    sb3.append(") failed. ");
                    onError(-1, str7, StringBuilderCache.release(sb3), th2);
                }
            }
            if (!zLoadLibrary) {
                throw new Exception(strRelease);
            }
        }
        return this.mLastCode;
    }

    public void enable(boolean z) {
        this.mEnable = z;
    }

    public static void printErrorLog(String str, String str2, Throwable th) {
        if (th != null) {
            if (th instanceof InvocationTargetException) {
                th = ((InvocationTargetException) th).getTargetException();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append(" stack: ");
            sb.append(Log.getStackTraceString(th));
            str2 = StringBuilderCache.release(sb);
        }
        AVLog.ioe(str, str2);
    }

    public static BmfBrightenFilter Create(Context context, JSONObject jSONObject, Listener listener) {
        if (context != null && jSONObject != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BmfBrightenFilter.class.getPackage().getName());
                sb.append(".BmfDirectBrightenFilter");
                return (BmfBrightenFilter) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).getDeclaredConstructor(Context.class, JSONObject.class, Listener.class).newInstance(context, jSONObject, listener);
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfBrightenFilter", "cre13", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                printErrorLog(TAG, "create BmfDirectBrightenFilter failed. ", e.getTargetException());
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfBrightenFilter", "cre13", "java/lang/Throwable", ProfileManager.VERSION);
                printErrorLog(TAG, "reflect BmfDirectBrightenFilter failed. ", th);
                return null;
            }
        }
        return null;
    }

    public void onError(int i, String str, String str2, Throwable th) {
        this.mLastCode = i;
        printErrorLog(str, str2, th);
    }
}
