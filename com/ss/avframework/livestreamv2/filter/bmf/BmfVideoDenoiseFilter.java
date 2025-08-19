package com.ss.avframework.livestreamv2.filter.bmf;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.avframework.utils.AVLog;
import java.lang.reflect.InvocationTargetException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public abstract class BmfVideoDenoiseFilter {
    public static final String TAG = "BmfVideoDenoiseFilter";
    public volatile int mLastCode;
    public int mMask;

    public interface Callback {
        int getCameraFacing();

        int getCameraISO();

        int[] getPushStreamSize();

        void onBitrateRatioChange(float f);
    }

    public abstract JSONObject getStatus();

    public abstract boolean isInplaceProcess2D();

    public abstract int process(int i, boolean z, int i2, int i3, float[] fArr, int[] iArr);

    public abstract void release();

    public abstract void updateParams(JSONObject jSONObject);

    public boolean enable() {
        if (this.mMask == 0) {
            return true;
        }
        return false;
    }

    public void enable(boolean z, int i) {
        int i2;
        if (z) {
            i2 = this.mMask & (~i);
        } else {
            i2 = this.mMask | i;
        }
        this.mMask = i2;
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

    public static BmfVideoDenoiseFilter Create(Context context, JSONObject jSONObject, Callback callback) {
        if (jSONObject != null) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(BmfVideoDenoiseFilter.class.getPackage().getName());
                sb.append(".BmfVideoDenoiseFilterImpl");
                return (BmfVideoDenoiseFilter) GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(StringBuilderCache.release(sb)).getDeclaredConstructor(Context.class, JSONObject.class, Callback.class).newInstance(context, jSONObject, callback);
            } catch (InvocationTargetException e) {
                CatcherTrace.reportThrowable(e, "c.s.av.liv2.fi.bm.BmfVideoDenoiseFilter", "cre13", "java/lang/reflect/InvocationTargetException", ProfileManager.VERSION);
                printErrorLog(TAG, "create BmfVideoDenoiseFilterImpl failed. ", e.getTargetException());
                return null;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.av.liv2.fi.bm.BmfVideoDenoiseFilter", "cre13", "java/lang/Throwable", ProfileManager.VERSION);
                printErrorLog(TAG, "reflect BmfVideoDenoiseFilterImpl failed. ", th);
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
