package com.ss.avframework.livestreamv2.filter.bmf;

import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class BmfColorHistFilter {
    public static final String TAG = "BmfColorHistFilter";
    public boolean mEnable = true;
    public volatile int mLastCode;

    public interface ResultCallback {
        void onResult(JSONObject jSONObject, long j);
    }

    public abstract JSONObject getStatus();

    public abstract void process(int i, boolean z, int i2, int i3, float[] fArr, long j);

    public abstract void release();

    public boolean enable() {
        return this.mEnable;
    }

    public void enable(boolean z) {
        this.mEnable = z;
    }

    public static BmfColorHistFilter Create(JSONObject jSONObject, ResultCallback resultCallback) {
        if (jSONObject != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BmfColorHistFilter.class.getPackage().getName());
                sb.append(".BmfColorHistFilterImpl");
                return (BmfColorHistFilter) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).getDeclaredConstructor(JSONObject.class, ResultCallback.class).newInstance(jSONObject, resultCallback);
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfColorHistFilter", "cre13", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                printErrorLog(TAG, "create BmfColorHistFilterImpl failed. ", e.getTargetException());
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfColorHistFilter", "cre13", "java/lang/Throwable", ProfileManager.VERSION);
                printErrorLog(TAG, "reflect BmfColorHistFilterImpl failed. ", th);
                return null;
            }
        }
        return null;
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
}
