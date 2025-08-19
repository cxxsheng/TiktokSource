package com.bytedance.keva.ext.fast;

import android.content.Context;
import android.net.Uri;
import com.bytedance.keva.Keva;
import com.bytedance.keva.ext.fast.KevaMultiProcessFast;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes21.dex */
public class KevaMultiProcessFast {
    public static Uri CALL_URI;
    public static final Map<String, Keva> KEVA_MAP = new ConcurrentHashMap();
    public static Context sContext;
    public static KevaMultiProcessFastMonitor sMonitor;

    public static /* synthetic */ void lambda$init$0(String str, String str2, Throwable th) {
    }

    public static void forceInit() {
        Keva.forceInit();
    }

    public static Context getContext() {
        return sContext;
    }

    public static KevaMultiProcessFastMonitor getMonitor() {
        return sMonitor;
    }

    public static boolean enable() {
        if (sContext != null && sMonitor != null) {
            return true;
        }
        return false;
    }

    public static Keva getRepo(String str) {
        return getKeva(str, false, false);
    }

    public static Keva getRepoSync(String str) {
        return getKeva(str, false, true);
    }

    public static boolean isRepoPorted(String str) {
        return Keva.isRepoPorted(str);
    }

    public static Keva getRepoFromSp(Context context, String str) {
        return getKeva(str, true, false);
    }

    public static Keva getRepoFromSpSync(Context context, String str) {
        return getKeva(str, true, true);
    }

    public static synchronized void init(Context context, KevaMultiProcessFastMonitor kevaMultiProcessFastMonitor) {
        if (sContext == null) {
            sContext = context;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("content://");
            sb.append(context.getApplicationInfo().packageName);
            sb.append(".fast.KevaMultiProcessContentProvider");
            CALL_URI = Uri.parse(StringBuilderCache.release(sb));
            if (kevaMultiProcessFastMonitor != null) {
                sMonitor = kevaMultiProcessFastMonitor;
            } else {
                sMonitor = new KevaMultiProcessFastMonitor() { // from class: X.0imJ
                    @Override // com.bytedance.keva.ext.fast.KevaMultiProcessFastMonitor
                    public final void monitor(String str, String str2, Throwable th) {
                        KevaMultiProcessFast.lambda$init$0(str, str2, th);
                    }
                };
            }
        }
    }

    public static Keva getKeva(String str, boolean z, boolean z2) {
        KevaMultiProcessFastImpl kevaMultiProcessFastImpl;
        Map<String, Keva> map = KEVA_MAP;
        Keva keva = map.get(str);
        if (keva == null) {
            synchronized (KevaMultiProcessFast.class) {
                kevaMultiProcessFastImpl = new KevaMultiProcessFastImpl(str, z, z2);
                map.put(str, kevaMultiProcessFastImpl);
            }
            return kevaMultiProcessFastImpl;
        }
        return keva;
    }
}
