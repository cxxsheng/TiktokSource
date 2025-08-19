package com.bytedance.android.monitorV2.util;

import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.HashMap;

/* loaded from: classes48.dex */
public class ExceptionUtil {
    public static void handleException(Throwable th) {
        handleException("default_handle", th);
    }

    public static void handleException(String str, Throwable th) {
        HashMap map = new HashMap();
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        map.put("error_error_msg", stringWriter.toString());
        map.put("error_desc", str);
        InternalWatcher.LIZ(null, "internal_error", map, null);
        HybridMultiMonitor.getInstance().getClass();
    }
}
