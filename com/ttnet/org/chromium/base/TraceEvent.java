package com.ttnet.org.chromium.base;

import android.app.Activity;
import android.content.res.Resources;
import android.os.Looper;
import android.os.MessageQueue;
import android.util.Printer;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.live.browser.jsbridge.newmethods.FetchV3Method;
import com.bytedance.memoryx.StringBuilderCache;
import com.ttnet.org.chromium.base.TraceEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.lang.reflect.Method;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes49.dex */
public class TraceEvent implements AutoCloseable {
    public static ATrace sATrace;
    public static volatile boolean sEnabled;
    public static boolean sEventNameFilteringEnabled;
    public static AtomicBoolean sNativeTracingReady = new AtomicBoolean();
    public static AtomicBoolean sUiThreadReady = new AtomicBoolean();
    public final String mName;

    public interface Natives {
        void addViewDump(int i, int i2, boolean z, boolean z2, String str, String str2, long j);

        void begin(String str, String str2);

        void beginToplevel(String str);

        void end(String str, String str2);

        void endToplevel(String str);

        void finishAsync(String str, long j);

        void initViewHierarchyDump();

        void instant(String str, String str2);

        void instantAndroidIPC(String str, long j);

        void registerEnabledObserver();

        void setupATraceStartupTrace(String str);

        void startATrace(String str);

        long startActivityDump(String str, long j);

        void startAsync(String str, long j);

        void stopATrace();

        boolean viewHierarchyDumpEnabled();
    }

    public static final class IdleTracingLooperMonitor extends BasicLooperMonitor implements MessageQueue.IdleHandler {
        public boolean mIdleMonitorAttached;
        public long mLastIdleStartedAt;
        public long mLastWorkStartedAt;
        public int mNumIdlesSeen;
        public int mNumTasksSeen;
        public int mNumTasksSinceLastIdle;

        public IdleTracingLooperMonitor() {
        }

        private final void syncIdleMonitoring() {
            if (TraceEvent.sEnabled && !this.mIdleMonitorAttached) {
                this.mLastIdleStartedAt = TimeUtils.elapsedRealtimeMillis();
                Looper.myQueue().addIdleHandler(this);
                this.mIdleMonitorAttached = true;
            } else {
                if (!this.mIdleMonitorAttached || TraceEvent.sEnabled) {
                    return;
                }
                Looper.myQueue().removeIdleHandler(this);
                this.mIdleMonitorAttached = false;
            }
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jElapsedRealtimeMillis = TimeUtils.elapsedRealtimeMillis();
            if (this.mLastIdleStartedAt == 0) {
                this.mLastIdleStartedAt = jElapsedRealtimeMillis;
            }
            long j = jElapsedRealtimeMillis - this.mLastIdleStartedAt;
            this.mNumIdlesSeen++;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.mNumTasksSinceLastIdle);
            sb.append(" tasks since last idle.");
            TraceEvent.begin("Looper.queueIdle", StringBuilderCache.release(sb));
            if (j > 48) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(this.mNumTasksSeen);
                sb2.append(" tasks and ");
                sb2.append(this.mNumIdlesSeen);
                sb2.append(" idles processed so far, ");
                sb2.append(this.mNumTasksSinceLastIdle);
                sb2.append(" tasks bursted and ");
                sb2.append(j);
                sb2.append("ms elapsed since last idle");
                traceAndLog(3, StringBuilderCache.release(sb2));
            }
            this.mLastIdleStartedAt = jElapsedRealtimeMillis;
            this.mNumTasksSinceLastIdle = 0;
            return true;
        }

        @Override // com.ttnet.org.chromium.base.TraceEvent.BasicLooperMonitor
        public final void beginHandling(String str) {
            if (this.mNumTasksSinceLastIdle == 0) {
                TraceEvent.end("Looper.queueIdle");
            }
            this.mLastWorkStartedAt = TimeUtils.elapsedRealtimeMillis();
            syncIdleMonitoring();
            super.beginHandling(str);
        }

        @Override // com.ttnet.org.chromium.base.TraceEvent.BasicLooperMonitor
        public final void endHandling(String str) {
            long jElapsedRealtimeMillis = TimeUtils.elapsedRealtimeMillis() - this.mLastWorkStartedAt;
            if (jElapsedRealtimeMillis > 16) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("observed a task that took ");
                sb.append(jElapsedRealtimeMillis);
                sb.append("ms: ");
                sb.append(str);
                traceAndLog(5, StringBuilderCache.release(sb));
            }
            super.endHandling(str);
            syncIdleMonitoring();
            this.mNumTasksSeen++;
            this.mNumTasksSinceLastIdle++;
        }

        public static void traceAndLog(int i, String str) {
            TraceEvent.instant("TraceEvent.LooperMonitor:IdleStats", str);
        }
    }

    public static final class ViewHierarchyDumper implements MessageQueue.IdleHandler {
        public static boolean sEnabled;
        public static ViewHierarchyDumper sInstance;
        public long mLastDumpTs;

        public static void disable() {
            ThreadUtils.assertOnUiThread();
            if (sEnabled) {
                Looper.myQueue().removeIdleHandler(sInstance);
                sEnabled = false;
            }
        }

        public static void enable() {
            ThreadUtils.assertOnUiThread();
            if (!sEnabled) {
                Looper.myQueue().addIdleHandler(sInstance);
                sEnabled = true;
            }
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() {
            long jElapsedRealtimeMillis = TimeUtils.elapsedRealtimeMillis();
            long j = this.mLastDumpTs;
            if (j == 0 || jElapsedRealtimeMillis - j > 1000) {
                this.mLastDumpTs = jElapsedRealtimeMillis;
                TraceEventJni.get().initViewHierarchyDump();
                return true;
            }
            return true;
        }

        public static void updateEnabledState() {
            if (!ThreadUtils.runningOnUiThread()) {
                ThreadUtils.postOnUiThread(new Runnable() { // from class: X.1I18
                    @Override // java.lang.Runnable
                    public final void run() {
                        TraceEvent.ViewHierarchyDumper.updateEnabledState();
                    }
                });
                return;
            }
            if (TraceEventJni.get().viewHierarchyDumpEnabled()) {
                if (sInstance == null) {
                    sInstance = new ViewHierarchyDumper();
                }
                enable();
            } else {
                if (sInstance == null) {
                    return;
                }
                disable();
            }
        }

        public static void dumpView(int i, View view, long j) throws Resources.NotFoundException {
            String resourceName;
            ThreadUtils.assertOnUiThread();
            int id = view.getId();
            try {
                if (view.getResources() != null) {
                    if (id != 0) {
                        resourceName = view.getResources().getResourceName(id);
                    } else {
                        resourceName = "__no_id__";
                    }
                } else {
                    resourceName = "__no_resources__";
                }
            } catch (Resources.NotFoundException unused) {
                resourceName = "__name_not_found__";
            }
            TraceEventJni.get().addViewDump(id, i, view.isShown(), view.isDirty(), view.getClass().getSimpleName(), resourceName, j);
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                for (int i2 = 0; i2 < viewGroup.getChildCount(); i2++) {
                    dumpView(id, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, i2), j);
                }
            }
        }
    }

    public static boolean enabled() {
        return sEnabled;
    }

    public static boolean eventNameFilteringEnabled() {
        return sEventNameFilteringEnabled;
    }

    public static class ATrace implements MessageQueue.IdleHandler {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public Method mAsyncTraceBeginMethod;
        public Method mAsyncTraceEndMethod;
        public Method mGetSystemPropertyMethod;
        public boolean mIdleHandlerRegistered;
        public Method mIsTraceTagEnabledMethod;
        public boolean mShouldWriteToSystemTrace;
        public Class<?> mSystemPropertiesClass;
        public Method mTraceBeginMethod;
        public Class<?> mTraceClass;
        public Method mTraceEndMethod;
        public final long mTraceTag;
        public final AtomicBoolean mNativeTracingReady = new AtomicBoolean();
        public final AtomicBoolean mUiThreadReady = new AtomicBoolean();
        public final AtomicBoolean mTraceTagActive = new AtomicBoolean();

        private void disableNativeATrace() {
            TraceEventJni.get().stopATrace();
        }

        public boolean hasActiveSession() {
            return this.mTraceTagActive.get();
        }

        @Override // android.os.MessageQueue.IdleHandler
        public final boolean queueIdle() throws NumberFormatException {
            lambda$onNativeTracingReady$0();
            return true;
        }

        public static class CategoryConfig {
            public String filter;
            public boolean shouldWriteToATrace;

            public CategoryConfig() {
                this.filter = "";
                this.shouldWriteToATrace = true;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: startPolling, reason: merged with bridge method [inline-methods] */
        public void lambda$onUiThreadReady$1() throws NumberFormatException {
            ThreadUtils.assertOnUiThread();
            if (!this.mIdleHandlerRegistered) {
                Looper.myQueue().addIdleHandler(this);
                this.mIdleHandlerRegistered = true;
            }
            lambda$onNativeTracingReady$0();
        }

        public void onNativeTracingReady() {
            this.mNativeTracingReady.set(true);
            this.mTraceTagActive.set(false);
            if (this.mUiThreadReady.get()) {
                ThreadUtils.postOnUiThread(new Runnable() { // from class: X.1I17
                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        this.a.lambda$onNativeTracingReady$0();
                    }
                });
            }
        }

        public void onUiThreadReady() throws NumberFormatException {
            this.mUiThreadReady.set(true);
            if (!ThreadUtils.runningOnUiThread()) {
                ThreadUtils.postOnUiThread(new Runnable() { // from class: X.1I16
                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        this.a.lambda$onUiThreadReady$1();
                    }
                });
            } else {
                lambda$onUiThreadReady$1();
            }
        }

        public void traceEnd() {
            if (!this.mShouldWriteToSystemTrace) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mTraceEndMethod, this.mTraceClass, new Object[]{Long.valueOf(this.mTraceTag)});
            } catch (Exception unused) {
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: pollConfig, reason: merged with bridge method [inline-methods] */
        public boolean lambda$onNativeTracingReady$0() throws NumberFormatException {
            boolean z = this.mTraceTagActive.get();
            boolean zIsTraceTagEnabled = isTraceTagEnabled(this.mTraceTag);
            if (z == zIsTraceTagEnabled) {
                return false;
            }
            this.mTraceTagActive.set(zIsTraceTagEnabled);
            if (!zIsTraceTagEnabled) {
                EarlyTraceEvent.disable();
                disableNativeATrace();
                this.mShouldWriteToSystemTrace = false;
                ThreadUtils.getUiThreadLooper().setMessageLogging(null);
                return true;
            }
            CategoryConfig categoryConfigFromATrace = getCategoryConfigFromATrace();
            this.mShouldWriteToSystemTrace = false;
            if (this.mNativeTracingReady.get()) {
                if (categoryConfigFromATrace.shouldWriteToATrace) {
                    enableNativeATrace(categoryConfigFromATrace.filter);
                } else {
                    setupATraceStartupTrace(categoryConfigFromATrace.filter);
                }
            } else if (categoryConfigFromATrace.shouldWriteToATrace) {
                this.mShouldWriteToSystemTrace = true;
            } else {
                EarlyTraceEvent.enable();
            }
            if (!categoryConfigFromATrace.shouldWriteToATrace) {
                ThreadUtils.getUiThreadLooper().setMessageLogging(LooperMonitorHolder.sInstance);
            }
            return true;
        }

        private CategoryConfig getCategoryConfigFromATrace() throws NumberFormatException {
            CategoryConfig categoryConfig = new CategoryConfig();
            Integer integerSystemProperty = getIntegerSystemProperty("debug.atrace.app_number");
            if (integerSystemProperty != null && integerSystemProperty.intValue() > 0 && ContextUtils.getApplicationContext() != null) {
                String packageName = ContextUtils.getApplicationContext().getPackageName();
                for (int i = 0; i < integerSystemProperty.intValue(); i++) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("debug.atrace.app_");
                    sb.append(i);
                    String systemProperty = getSystemProperty(StringBuilderCache.release(sb));
                    if (systemProperty != null && systemProperty.startsWith(packageName)) {
                        String strSubstring = systemProperty.substring(packageName.length());
                        if (strSubstring.startsWith("/")) {
                            for (String str : strSubstring.substring(1).split(Constants.COLON_SEPARATOR)) {
                                if (str.equals("-atrace")) {
                                    categoryConfig.shouldWriteToATrace = false;
                                } else {
                                    if (categoryConfig.filter.length() > 0) {
                                        StringBuilder sb2 = StringBuilderCache.get();
                                        sb2.append(categoryConfig.filter);
                                        sb2.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                                        categoryConfig.filter = StringBuilderCache.release(sb2);
                                    }
                                    StringBuilder sb3 = StringBuilderCache.get();
                                    sb3.append(categoryConfig.filter);
                                    sb3.append(str);
                                    categoryConfig.filter = StringBuilderCache.release(sb3);
                                }
                            }
                        }
                    }
                }
            }
            return categoryConfig;
        }

        private void enableNativeATrace(String str) {
            TraceEventJni.get().startATrace(str);
        }

        private void setupATraceStartupTrace(String str) {
            TraceEventJni.get().setupATraceStartupTrace(str);
        }

        private Integer getIntegerSystemProperty(String str) throws NumberFormatException {
            String systemProperty = getSystemProperty(str);
            Integer numDecode = null;
            if (systemProperty == null) {
                return null;
            }
            try {
                numDecode = Integer.decode(systemProperty);
                return numDecode;
            } catch (NumberFormatException unused) {
                return numDecode;
            }
        }

        private String getSystemProperty(String str) {
            try {
                return (String) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mGetSystemPropertyMethod, this.mSystemPropertiesClass, new Object[]{str});
            } catch (Exception unused) {
                return null;
            }
        }

        private boolean isTraceTagEnabled(long j) {
            try {
                return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mIsTraceTagEnabledMethod, this.mTraceClass, new Object[]{Long.valueOf(j)})).booleanValue();
            } catch (Exception unused) {
                return false;
            }
        }

        public void traceBegin(String str) {
            if (!this.mShouldWriteToSystemTrace) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mTraceBeginMethod, this.mTraceClass, new Object[]{Long.valueOf(this.mTraceTag), str});
            } catch (Exception unused) {
            }
        }

        public ATrace(long j) throws NumberFormatException {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.Trace");
                this.mTraceClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                Class<?> cls = Long.TYPE;
                this.mIsTraceTagEnabledMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getMethod("isTagEnabled", cls);
                this.mTraceBeginMethod = this.mTraceClass.getMethod("traceBegin", cls, String.class);
                this.mTraceEndMethod = this.mTraceClass.getMethod("traceEnd", cls);
                Class<?> cls2 = this.mTraceClass;
                Class<?> cls3 = Integer.TYPE;
                this.mAsyncTraceBeginMethod = cls2.getMethod("asyncTraceBegin", cls, String.class, cls3);
                this.mAsyncTraceEndMethod = this.mTraceClass.getMethod("asyncTraceEnd", cls, String.class, cls3);
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.os.SystemProperties");
                this.mSystemPropertiesClass = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2;
                this.mGetSystemPropertyMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.getMethod(FetchV3Method.METHOD_GET, String.class);
            } catch (Exception e) {
                Log.w("ATrace", "Reflection error", e);
                this.mIsTraceTagEnabledMethod = null;
            }
            this.mTraceTag = j;
            lambda$onNativeTracingReady$0();
        }

        public void asyncTraceBegin(String str, int i) {
            if (!this.mShouldWriteToSystemTrace) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mAsyncTraceBeginMethod, this.mTraceClass, new Object[]{Long.valueOf(this.mTraceTag), str, Integer.valueOf(i)});
            } catch (Exception unused) {
            }
        }

        public void asyncTraceEnd(String str, int i) {
            if (!this.mShouldWriteToSystemTrace) {
                return;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(this.mAsyncTraceEndMethod, this.mTraceClass, new Object[]{Long.valueOf(this.mTraceTag), str, Integer.valueOf(i)});
            } catch (Exception unused) {
            }
        }
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        end(this.mName);
    }

    public static final class LooperMonitorHolder {
        public static final BasicLooperMonitor sInstance;

        static {
            BasicLooperMonitor basicLooperMonitor;
            if (CommandLine.getInstance().hasSwitch("enable-idle-tracing")) {
                basicLooperMonitor = new IdleTracingLooperMonitor();
            } else {
                basicLooperMonitor = new BasicLooperMonitor();
            }
            sInstance = basicLooperMonitor;
        }
    }

    public static void onNativeTracingReady() {
        sNativeTracingReady.set(true);
        TraceEventJni.get().registerEnabledObserver();
        ATrace aTrace = sATrace;
        if (aTrace != null) {
            aTrace.onNativeTracingReady();
        }
    }

    public static void onUiThreadReady() throws NumberFormatException {
        sUiThreadReady.set(true);
        ATrace aTrace = sATrace;
        if (aTrace != null) {
            aTrace.onUiThreadReady();
        }
        if (sEnabled) {
            ViewHierarchyDumper.updateEnabledState();
        }
    }

    public static void setEventNameFilteringEnabled(boolean z) {
        sEventNameFilteringEnabled = z;
    }

    public static void begin(String str) {
        begin(str, null);
    }

    public static void end(String str) {
        end(str, null);
    }

    public static TraceEvent scoped(String str) {
        return scoped(str, null);
    }

    public static class BasicLooperMonitor implements Printer {
        public static final /* synthetic */ boolean $assertionsDisabled = false;
        public static final int SHORTEST_LOG_PREFIX_LENGTH = 18;
        public String mCurrentTarget;

        @Override // android.util.Printer
        public void println(String str) {
            if (str.startsWith(">")) {
                beginHandling(str);
            } else {
                endHandling(str);
            }
        }

        public static String getTarget(String str) {
            int iIndexOf;
            int iIndexOf2 = str.indexOf(40, SHORTEST_LOG_PREFIX_LENGTH);
            if (iIndexOf2 != -1 && (iIndexOf = str.indexOf(41, iIndexOf2)) != -1) {
                return str.substring(iIndexOf2 + 1, iIndexOf);
            }
            return "";
        }

        public static String getTargetName(String str) {
            int length;
            int iIndexOf = str.indexOf(125, SHORTEST_LOG_PREFIX_LENGTH);
            if (iIndexOf == -1 || (length = str.indexOf(58, iIndexOf)) == -1) {
                length = str.length();
            }
            if (iIndexOf != -1) {
                return str.substring(iIndexOf + 2, length);
            }
            return "";
        }

        public static String getTraceEventName(String str) {
            if (TraceEvent.sEventNameFilteringEnabled) {
                return "Looper.dispatch: EVENT_NAME_FILTERED";
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Looper.dispatch: ");
            sb.append(getTarget(str));
            sb.append("(");
            sb.append(getTargetName(str));
            sb.append(")");
            return StringBuilderCache.release(sb);
        }

        public void beginHandling(String str) {
            boolean zEnabled = EarlyTraceEvent.enabled();
            if (TraceEvent.sEnabled || zEnabled) {
                this.mCurrentTarget = getTraceEventName(str);
                if (TraceEvent.sEnabled) {
                    TraceEventJni.get().beginToplevel(this.mCurrentTarget);
                } else {
                    EarlyTraceEvent.begin(this.mCurrentTarget, true);
                }
            }
        }

        public void endHandling(String str) {
            boolean zEnabled = EarlyTraceEvent.enabled();
            if ((TraceEvent.sEnabled || zEnabled) && this.mCurrentTarget != null) {
                if (TraceEvent.sEnabled) {
                    TraceEventJni.get().endToplevel(this.mCurrentTarget);
                } else {
                    EarlyTraceEvent.end(this.mCurrentTarget, true);
                }
            }
            this.mCurrentTarget = null;
        }
    }

    public static void instant(String str) {
        if (sEnabled) {
            TraceEventJni.get().instant(str, null);
        }
    }

    public static void dumpViewHierarchy(long j) throws Resources.NotFoundException {
        if (!ApplicationStatus.isInitialized()) {
            return;
        }
        for (Activity activity : ApplicationStatus.getRunningActivities()) {
            ViewHierarchyDumper.dumpView(0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow()).getRootView(), TraceEventJni.get().startActivityDump(activity.getClass().getName(), j));
        }
    }

    public static void setEnabled(boolean z) {
        BasicLooperMonitor basicLooperMonitor;
        if (z) {
            EarlyTraceEvent.disable();
        }
        if (sEnabled != z) {
            sEnabled = z;
            ATrace aTrace = sATrace;
            if (aTrace == null || !aTrace.hasActiveSession()) {
                Looper uiThreadLooper = ThreadUtils.getUiThreadLooper();
                if (z) {
                    basicLooperMonitor = LooperMonitorHolder.sInstance;
                } else {
                    basicLooperMonitor = null;
                }
                uiThreadLooper.setMessageLogging(basicLooperMonitor);
            }
        }
        if (sUiThreadReady.get()) {
            ViewHierarchyDumper.updateEnabledState();
        }
    }

    public TraceEvent(String str, String str2) {
        this.mName = str;
        begin(str, str2);
    }

    public static void instant(String str, String str2) {
        if (sEnabled) {
            TraceEventJni.get().instant(str, str2);
        }
    }

    public static void instantAndroidIPC(String str, long j) {
        if (sEnabled) {
            TraceEventJni.get().instantAndroidIPC(str, j);
        }
    }

    public static void begin(String str, String str2) {
        EarlyTraceEvent.begin(str, false);
        if (sEnabled) {
            TraceEventJni.get().begin(str, str2);
            return;
        }
        ATrace aTrace = sATrace;
        if (aTrace == null) {
            return;
        }
        aTrace.traceBegin(str);
    }

    public static void end(String str, String str2) {
        EarlyTraceEvent.end(str, false);
        if (sEnabled) {
            TraceEventJni.get().end(str, str2);
            return;
        }
        ATrace aTrace = sATrace;
        if (aTrace == null) {
            return;
        }
        aTrace.traceEnd();
    }

    public static void finishAsync(String str, long j) {
        EarlyTraceEvent.finishAsync(str, j);
        if (sEnabled) {
            TraceEventJni.get().finishAsync(str, j);
            return;
        }
        ATrace aTrace = sATrace;
        if (aTrace == null) {
            return;
        }
        aTrace.asyncTraceEnd(str, (int) j);
    }

    public static TraceEvent scoped(String str, String str2) {
        if (!EarlyTraceEvent.enabled() && !enabled()) {
            return null;
        }
        return new TraceEvent(str, str2);
    }

    public static void startAsync(String str, long j) {
        EarlyTraceEvent.startAsync(str, j);
        if (sEnabled) {
            TraceEventJni.get().startAsync(str, j);
            return;
        }
        ATrace aTrace = sATrace;
        if (aTrace == null) {
            return;
        }
        aTrace.asyncTraceBegin(str, (int) j);
    }

    public static void maybeEnableEarlyTracing(long j, boolean z) throws NumberFormatException {
        if (z) {
            EarlyTraceEvent.maybeEnableInBrowserProcess();
        }
        if (j != 0) {
            sATrace = new ATrace(j);
            if (sNativeTracingReady.get()) {
                sATrace.onNativeTracingReady();
            }
            if (sUiThreadReady.get()) {
                sATrace.onUiThreadReady();
            }
        }
        if (EarlyTraceEvent.enabled()) {
            ATrace aTrace = sATrace;
            if (aTrace == null || !aTrace.hasActiveSession()) {
                ThreadUtils.getUiThreadLooper().setMessageLogging(LooperMonitorHolder.sInstance);
            }
        }
    }
}
