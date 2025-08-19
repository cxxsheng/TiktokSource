package com.ss.avframework.livestreamv2.utils;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes8.dex */
public class SladarBugReportUtils {
    public BugReportListener listener;

    public interface BugReportListener {
        void report(int i);

        void report(int i, Throwable th, String str);
    }

    public static class Instance {
        public static final SladarBugReportUtils instance = new SladarBugReportUtils();
    }

    public static SladarBugReportUtils getInstance() {
        return Instance.instance;
    }

    public SladarBugReportUtils() {
    }

    public static void unregisterReportListener() {
        getInstance().listener = null;
    }

    public static void registerReportListener(BugReportListener bugReportListener) {
        getInstance().listener = bugReportListener;
    }

    public void report(int i) {
        BugReportListener bugReportListener = this.listener;
        if (bugReportListener != null) {
            bugReportListener.report(i);
        }
    }

    private String getMessage(Throwable th, String str) {
        if (TextUtils.isEmpty(str)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveCore_Exception__");
            sb.append(th.getMessage());
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("LiveCore_Exception__");
        sb2.append(str);
        return StringBuilderCache.release(sb2);
    }

    public void report(int i, Throwable th, String str) {
        BugReportListener bugReportListener;
        if (th != null && (bugReportListener = this.listener) != null) {
            bugReportListener.report(i, th, getMessage(th, str));
        }
    }
}
