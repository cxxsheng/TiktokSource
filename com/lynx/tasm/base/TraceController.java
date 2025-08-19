package com.lynx.tasm.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Process;
import android.os.Trace;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.lang.reflect.Field;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

/* loaded from: classes35.dex */
public class TraceController {
    public static boolean isTraceEnvInit;
    public static boolean mTracingStarted;
    public static boolean sNativeTracingOnly;
    public TraceBroadcastReceiver mBroadcastReceiver;
    public List<CompleteCallback> mCompleteCallbacks;
    public Context mContext;
    public long mNativeTraceController;
    public String traceFilePath;
    public int tracingSession;

    public interface CompleteCallback {
        void onComplete(String str);
    }

    public static class TraceControllerLoader {
        public static final TraceController INSTANCE = new TraceController();
    }

    private native long nativeCreateTraceController();

    private native void nativeStartStartupTracingIfNeeded(long j);

    private native int nativeStartTracing(long j, int i, String[] strArr, String[] strArr2, String str, boolean z);

    private native void nativeStopTracing(long j, int i);

    public void recordClockSyncMarker(String str) {
    }

    public static TraceController getInstance() {
        return TraceControllerLoader.INSTANCE;
    }

    public static boolean isNativeTracingOnly() {
        return sNativeTracingOnly;
    }

    public static boolean isTracingStarted() {
        return mTracingStarted;
    }

    public long getNativeTraceController() {
        return this.mNativeTraceController;
    }

    private String generateTracingFileDir() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.mContext, null).getPath();
    }

    public static boolean isTraceEnvInited() {
        boolean z = isTraceEnvInit;
        if (z) {
            return z;
        }
        boolean zInit = LynxTraceEnv.inst().init();
        isTraceEnvInit = zInit;
        return zInit;
    }

    public String generateTracingFileName() {
        return getFile().getPath();
    }

    public void onTerminate() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_unregisterReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_unregisterReceiver(this.mContext, this.mBroadcastReceiver);
        this.mContext = null;
    }

    public void startStartupTracingIfNeeded() {
        long j = this.mNativeTraceController;
        if (j != 0) {
            nativeStartStartupTracingIfNeeded(j);
        }
    }

    public void stopTrace() {
        stopTracing();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "Trace stopped", 0));
    }

    public TraceController() {
        this.mCompleteCallbacks = new ArrayList();
        this.mNativeTraceController = 0L;
        this.tracingSession = -1;
        try {
            if (isTraceEnvInited()) {
                this.mNativeTraceController = nativeCreateTraceController();
            }
        } catch (Exception | UnsatisfiedLinkError unused) {
        }
    }

    private void refreshATraceTags() {
        try {
            Field declaredField = Trace.class.getDeclaredField("sEnabledTags");
            declaredField.setAccessible(true);
            declaredField.setLong(null, 134217727L);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public String startTrace() {
        File file = getFile();
        String path = file.getPath();
        startTracing(40960, null, null, path, false);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Trace started at: ");
        sb.append(path);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, StringBuilderCache.release(sb), 0));
        return file.getAbsolutePath();
    }

    public void stopTracing() {
        long j = this.mNativeTraceController;
        if (j != 0 && mTracingStarted) {
            mTracingStarted = false;
            nativeStopTracing(j, this.tracingSession);
            if (!this.traceFilePath.isEmpty()) {
                onTracingComplete(this.traceFilePath);
                this.traceFilePath = "";
            }
        }
    }

    private File getFile() {
        int iMyPid = Process.myPid();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd-HHmmss", Locale.US);
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.mContext, null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lynx-profile-trace-");
        sb.append(iMyPid);
        sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        sb.append(simpleDateFormat.format(new Date()));
        return new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir, StringBuilderCache.release(sb));
    }

    private void setIsTracingStarted(boolean z) {
        mTracingStarted = z;
    }

    public class TraceBroadcastReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_lynx_tasm_base_TraceController$TraceBroadcastReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_lynx_tasm_base_TraceController$TraceBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_lynx_tasm_base_TraceController$TraceBroadcastReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public TraceBroadcastReceiver() {
        }

        public void com_lynx_tasm_base_TraceController$TraceBroadcastReceiver__onReceive$___twin___(Context context, Intent intent) {
            String[] strArrSplit;
            if (intent.getAction().endsWith("LYNX_TRACE_START")) {
                String stringExtra = intent.getStringExtra("categories");
                String stringExtra2 = intent.getStringExtra("file");
                int intExtra = intent.getIntExtra("buffer", 40960);
                TraceController.sNativeTracingOnly = intent.getBooleanExtra("nativeOnly", false);
                if (stringExtra2 == null) {
                    stringExtra2 = TraceController.this.generateTracingFileName();
                }
                TraceController traceController = TraceController.this;
                if (stringExtra != null) {
                    strArrSplit = stringExtra.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                } else {
                    strArrSplit = null;
                }
                traceController.startTracing(intExtra, strArrSplit, null, stringExtra2, false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Trace started at: ");
                sb.append(stringExtra2);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, StringBuilderCache.release(sb), 0));
                return;
            }
            if (!intent.getAction().endsWith("LYNX_TRACE_STOP")) {
                return;
            }
            TraceController.sNativeTracingOnly = false;
            TraceController.this.stopTracing();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(context, "Trace stopped", 0));
        }

        public static void com_lynx_tasm_base_TraceController$TraceBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(TraceBroadcastReceiver traceBroadcastReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_lynx_tasm_base_TraceController$TraceBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(traceBroadcastReceiver, context, intent);
        }

        public static void com_lynx_tasm_base_TraceController$TraceBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(TraceBroadcastReceiver traceBroadcastReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            traceBroadcastReceiver.com_lynx_tasm_base_TraceController$TraceBroadcastReceiver__onReceive$___twin___(context, intent);
        }
    }

    public void onTracingComplete(String str) {
        Iterator<CompleteCallback> it = this.mCompleteCallbacks.iterator();
        while (it.hasNext()) {
            it.next().onComplete(str);
        }
        this.mCompleteCallbacks.clear();
    }

    public static class TraceIntentFilter extends IntentFilter {
        public TraceIntentFilter(Context context) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(context.getPackageName());
            sb.append(".");
            sb.append("LYNX_TRACE_START");
            addAction(StringBuilderCache.release(sb));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(context.getPackageName());
            sb2.append(".");
            sb2.append("LYNX_TRACE_STOP");
            addAction(StringBuilderCache.release(sb2));
        }
    }

    public void init(Context context) {
        this.mContext = context;
        this.mBroadcastReceiver = new TraceBroadcastReceiver();
        TraceIntentFilter traceIntentFilter = new TraceIntentFilter(this.mContext);
        if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.mBroadcastReceiver, traceIntentFilter, 4);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(this.mContext, this.mBroadcastReceiver, traceIntentFilter);
        }
    }

    public void startTracing(CompleteCallback completeCallback, String str) {
        this.mCompleteCallbacks.add(completeCallback);
        startTracing(40960, null, null, generateTracingFileName(), false);
    }

    public void startTracing(CompleteCallback completeCallback, Map<String, String> map) throws NumberFormatException {
        int i;
        this.mCompleteCallbacks.add(completeCallback);
        String strGenerateTracingFileName = generateTracingFileName();
        Boolean boolValueOf = Boolean.FALSE;
        if (map.containsKey("trace_file")) {
            strGenerateTracingFileName = map.get("trace_file");
        }
        if (map.containsKey("buffer_size")) {
            i = Integer.parseInt(map.get("buffer_size"));
        } else {
            i = 40960;
        }
        if (map.containsKey("enable_systrace")) {
            boolValueOf = Boolean.valueOf(Boolean.parseBoolean(map.get("enable_systrace")));
        }
        startTracing(i, null, null, strGenerateTracingFileName, boolValueOf.booleanValue());
    }

    public void startTracing(int i, String[] strArr, String[] strArr2, String str, boolean z) {
        String path = str;
        if (mTracingStarted) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(this.mContext, "Trace already started, please stop it first", 0));
            return;
        }
        if (this.mNativeTraceController == 0) {
            return;
        }
        mTracingStarted = true;
        if (path.isEmpty()) {
            path = getFile().getPath();
        }
        this.traceFilePath = path;
        this.tracingSession = nativeStartTracing(this.mNativeTraceController, i, strArr, strArr2, path, z);
        HashMap map = new HashMap();
        map.put("Version", "3.3.4-pgo");
        TraceEvent.instant(1L, "Version", map);
    }
}
