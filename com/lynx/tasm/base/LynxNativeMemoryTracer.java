package com.lynx.tasm.base;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lancet.JatoBoostLancet;
import com.ss.android.ugc.aweme.simradar.lancet.AudioManagerLancet;
import com.ss.android.ugc.aweme.simradar.lancet.LocationManagerLancet;
import com.ss.android.ugc.aweme.video.experiment.PlayerJatoHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import java.io.File;

/* loaded from: classes3.dex */
public class LynxNativeMemoryTracer {
    public static boolean sInstalled = false;
    public static int sMinWatchedSize = 1;
    public static int sNextReportIndex;
    public static boolean sStarted;

    public static native void nativeStartTracing(int i);

    public static native void nativeStopTracing();

    public static native void nativeWriteRecordsToFile(String str);

    public static void startTracing() {
        startTracing(sMinWatchedSize);
    }

    public static void stopTracing() {
        if (!sStarted) {
            return;
        }
        nativeStopTracing();
        sStarted = false;
    }

    public static void startTracing(int i) {
        if (!sInstalled) {
            return;
        }
        sNextReportIndex = 0;
        nativeStartTracing(i);
        sStarted = true;
    }

    public static void setup(Context context) {
        IntentFilter intentFilter = new IntentFilter();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(context.getPackageName());
        sb.append(".");
        sb.append("LYNX_MEMORY_TRACING_START");
        intentFilter.addAction(StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(context.getPackageName());
        sb2.append(".");
        sb2.append("LYNX_MEMORY_TRACING_STOP");
        intentFilter.addAction(StringBuilderCache.release(sb2));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(context.getPackageName());
        sb3.append(".");
        sb3.append("LYNX_MEMORY_TRACING_REPORT");
        intentFilter.addAction(StringBuilderCache.release(sb3));
        TracingBroadcastReceiver tracingBroadcastReceiver = new TracingBroadcastReceiver();
        if (Build.VERSION.SDK_INT >= 34 && context.getApplicationInfo().targetSdkVersion >= 34) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, tracingBroadcastReceiver, intentFilter, 4);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ReceiverTarget34Lancet_registerReceiver_com_ss_android_ugc_aweme_lancet_ReceiverLeakOptLancet_registerReceiver_com_bytedance_sysoptimizer_ReceiverRegisterLancet_registerReceiver(context, tracingBroadcastReceiver, intentFilter);
        }
        sInstalled = true;
    }

    public static void writeMemoryRecordsToFile(String str) {
        if (!sStarted) {
            return;
        }
        if (str != null) {
            File file = new File(str);
            if (file.exists() && !file.isDirectory()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(" is not a directory");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            if (!file.exists() && !file.mkdirs()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("can not create directory '");
                sb2.append(str);
                sb2.append("'");
                throw new IllegalArgumentException(StringBuilderCache.release(sb2));
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(file.getPath());
            sb3.append("/lynx-native-memory-report-");
            sb3.append(sNextReportIndex);
            String strRelease = StringBuilderCache.release(sb3);
            sNextReportIndex++;
            nativeWriteRecordsToFile(strRelease);
            return;
        }
        throw new NullPointerException("filePath is null");
    }

    public static void setup(Context context, int i) {
        if (i > 0) {
            sMinWatchedSize = i;
            setup(context);
            return;
        }
        throw new IllegalArgumentException("min watched size should be greater than 0");
    }

    public static class TracingBroadcastReceiver extends BroadcastReceiver {
        public AsyncContext _async_context;

        public void com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver_fork_by_transmit_onReceive(Context context, Intent intent) {
            com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(this, context, intent);
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            boolean zReplay = CallbackContextCarrier.replay(this._async_context);
            try {
                com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver_fork_by_transmit_onReceive(context, intent);
            } finally {
                CallbackContextCarrier.restore(zReplay);
            }
        }

        public void com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver__onReceive$___twin___(Context context, Intent intent) {
            if (intent.getAction().endsWith("LYNX_MEMORY_TRACING_START")) {
                int intExtra = intent.getIntExtra("min_watched_size", -1);
                if (intExtra > 0) {
                    LynxNativeMemoryTracer.startTracing(intExtra);
                    return;
                } else {
                    LynxNativeMemoryTracer.startTracing();
                    return;
                }
            }
            if (intent.getAction().endsWith("LYNX_MEMORY_TRACING_STOP")) {
                LynxNativeMemoryTracer.stopTracing();
                return;
            }
            if (!intent.getAction().endsWith("LYNX_MEMORY_TRACING_REPORT")) {
                return;
            }
            String stringExtra = intent.getStringExtra("report_dir");
            if (stringExtra == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(context, null).getPath());
                sb.append("/memory-reports");
                stringExtra = StringBuilderCache.release(sb);
            }
            LynxNativeMemoryTracer.writeMemoryRecordsToFile(stringExtra);
        }

        public static void com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver_com_ss_android_ugc_aweme_simradar_lancet_ReceiverLancet_onReceive(TracingBroadcastReceiver tracingBroadcastReceiver, Context context, Intent intent) {
            AudioManagerLancet.dealWithVolumeChangedActionReceive(intent);
            LocationManagerLancet.dealWithLocationEnableChanged(intent);
            com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(tracingBroadcastReceiver, context, intent);
        }

        public static void com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_onBroadcastReceiverReceive(TracingBroadcastReceiver tracingBroadcastReceiver, Context context, Intent intent) {
            if (!AppMonitor.INSTANCE.isAppBackground() && intent != null && !JatoBoostLancet.ignoreActionList.contains(intent.getAction()) && JatoBoostLancet.isEnable("onBroadcastReceiverReceive")) {
                PlayerJatoHelper.onReceiverReceive();
            }
            tracingBroadcastReceiver.com_lynx_tasm_base_LynxNativeMemoryTracer$TracingBroadcastReceiver__onReceive$___twin___(context, intent);
        }
    }
}
