package com.ss.avframework.livestreamv2.filter.bmf;

import android.content.Context;
import android.os.Handler;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class BmfNoiseEvaluateFilter {
    public static final String TAG = "BmfNoiseEvaluateFilter";
    public volatile int mCostMsAccum;
    public volatile int mCostMsCount;
    public volatile int mLastCode;
    public volatile float mNoiseValueAccum;
    public StringBuilder sb;
    public boolean mEnable = true;
    public volatile float mNoiseValueAvg = -1.0f;

    public abstract JSONObject getStatus();

    public abstract void process(int i, int i2, int i3);

    public abstract void release();

    public boolean enable() {
        return this.mEnable;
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

    public void onError(int i, String str, String str2, Throwable th) {
        this.mLastCode = i;
        printErrorLog(str, str2, th);
    }

    public static BmfNoiseEvaluateFilter Create(Context context, JSONObject jSONObject, Handler handler, Handler handler2) {
        if (context != null && jSONObject != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BmfNoiseEvaluateFilter.class.getPackage().getName());
                sb.append(".BmfNoiseEvaluateFilterImpl");
                return (BmfNoiseEvaluateFilter) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).getDeclaredConstructor(Context.class, JSONObject.class, Handler.class, Handler.class).newInstance(context, jSONObject, handler, handler2);
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfNoiseEvaluateFilter", "cre13", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                printErrorLog(TAG, "create BmfNoiseLiveFilter failed. ", e.getTargetException());
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfNoiseEvaluateFilter", "cre13", "java/lang/Throwable", ProfileManager.VERSION);
                printErrorLog(TAG, "reflect BmfNoiseLiveFilter failed. ", th);
                return null;
            }
        }
        return null;
    }
}
