package com.ttnet.org.chromium.base.compat;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.hardware.biometrics.BiometricManager;
import android.net.NetworkCapabilities;
import android.net.TransportInfo;
import android.net.Uri;
import android.os.FileUtils;
import android.os.PowerManager;
import android.provider.MediaStore;
import android.telephony.CellInfo;
import android.telephony.TelephonyManager;
import android.view.MotionEvent;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import com.ttnet.org.chromium.base.Callback;
import com.ttnet.org.chromium.base.task.AsyncTask;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* loaded from: classes3.dex */
public final class ApiHelperForQ {
    public static void android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
        if (cellInfoCallback != null) {
            CallbackContextCarrier.captureAndSet(cellInfoCallback);
        }
        m1080x453d130(telephonyManager, executor, cellInfoCallback);
    }

    /* renamed from: com_ttnet_org_chromium_base_compat_ApiHelperForQ_-97083264_android_telephony_TelephonyManager_requestCellInfoUpdate, reason: not valid java name */
    public static void m1080x453d130(TelephonyManager telephonyManager, Executor executor, TelephonyManager.CellInfoCallback cellInfoCallback) {
        if (HeliosOptimize.shouldSkip(100910, telephonyManager)) {
            telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
            return;
        }
        Object[] objArr = {executor, cellInfoCallback};
        if (HeliosOptimize.shouldSkip(100910, telephonyManager, objArr)) {
            telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/util/concurrent/Executor;Landroid/telephony/TelephonyManager$CellInfoCallback;)V");
        extraInfo.setHashTokenValue(-97083264);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100910, "android/telephony/TelephonyManager", "requestCellInfoUpdate", telephonyManager, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        telephonyManager.requestCellInfoUpdate(executor, cellInfoCallback);
    }

    public static int canAuthenticate(BiometricManager biometricManager) {
        return biometricManager.canAuthenticate();
    }

    public static int getClassification(MotionEvent motionEvent) {
        return motionEvent.getClassification();
    }

    public static int getCurrentThermalStatus(PowerManager powerManager) {
        return powerManager.getCurrentThermalStatus();
    }

    public static Set<String> getExternalVolumeNames(Context context) {
        return MediaStore.getExternalVolumeNames(context);
    }

    public static TransportInfo getTransportInfo(NetworkCapabilities networkCapabilities) {
        return networkCapabilities.getTransportInfo();
    }

    public static Uri setIncludePending(Uri uri) {
        return MediaStore.setIncludePending(uri);
    }

    public static BiometricManager getBiometricManagerSystemService(Context context) {
        return (BiometricManager) context.getSystemService(BiometricManager.class);
    }

    public static long copy(InputStream inputStream, OutputStream outputStream) {
        return FileUtils.copy(inputStream, outputStream);
    }

    public static void requestCellInfoUpdate(TelephonyManager telephonyManager, final Callback<List<CellInfo>> callback) {
        android_telephony_TelephonyManager_fork_by_transmit_requestCellInfoUpdate(telephonyManager, AsyncTask.THREAD_POOL_EXECUTOR, new TelephonyManager.CellInfoCallback() { // from class: com.ttnet.org.chromium.base.compat.ApiHelperForQ.1
            public AsyncContext _async_context;

            @Override // android.telephony.TelephonyManager.CellInfoCallback
            public void onCellInfo(List<CellInfo> list) {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    com_ttnet_org_chromium_base_compat_ApiHelperForQ$1_fork_by_transmit_onCellInfo(list);
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            public void com_ttnet_org_chromium_base_compat_ApiHelperForQ$1_fork_by_transmit_onCellInfo(List<CellInfo> list) {
                callback.onResult(list);
            }
        });
    }

    public static void startForeground(Service service, int i, Notification notification, int i2) {
        service.startForeground(i, notification, i2);
    }

    public static void updateServiceGroup(Context context, ServiceConnection serviceConnection, int i, int i2) {
        context.updateServiceGroup(serviceConnection, i, i2);
    }

    public static boolean bindIsolatedService(Context context, Intent intent, int i, String str, Executor executor, ServiceConnection serviceConnection) {
        return context.bindIsolatedService(intent, i, str, executor, serviceConnection);
    }
}
