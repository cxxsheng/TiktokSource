package com.bytedance.sysoptimizer;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.PrintStream;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class TransactionTooLargeOpt {
    public static boolean sForceClear = false;
    public static boolean sRestartOnRestore = false;
    public static int sSaveRootBundleSize = 460800;
    public static boolean sStarted;
    public static List<String> sDisableActivities = Collections.EMPTY_LIST;
    public static final Map<String, Bundle> sKey2ContentMap = new HashMap();
    public static ILog sLog = new ILog() { // from class: com.bytedance.sysoptimizer.TransactionTooLargeOpt.1
        @Override // com.bytedance.sysoptimizer.TransactionTooLargeOpt.ILog
        public void d(String str, String str2) {
        }

        @Override // com.bytedance.sysoptimizer.TransactionTooLargeOpt.ILog
        public void e(String str, String str2) {
        }
    };
    public static final Application.ActivityLifecycleCallbacks ACTIVITY_LIFECYCLE_CALLBACKS = new Application.ActivityLifecycleCallbacks() { // from class: com.bytedance.sysoptimizer.TransactionTooLargeOpt.2
        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
            ILog iLog = TransactionTooLargeOpt.sLog;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityPaused() called with: activity = [");
            sb.append(activity);
            sb.append("]");
            iLog.d("TransactionTooLargeOpt", StringBuilderCache.release(sb));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            ILog iLog = TransactionTooLargeOpt.sLog;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityStopped() called with: activity = [");
            sb.append(activity);
            sb.append("]");
            iLog.d("TransactionTooLargeOpt", StringBuilderCache.release(sb));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            ILog iLog = TransactionTooLargeOpt.sLog;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityResumed() called with: activity = [");
            sb.append(activity);
            sb.append("], size = [");
            sb.append(TransactionTooLargeOpt.sKey2ContentMap.size());
            sb.append("]");
            iLog.d("TransactionTooLargeOpt", StringBuilderCache.release(sb));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            boolean z;
            Bundle bundleRemove = TransactionTooLargeOpt.sKey2ContentMap.remove(TransactionTooLargeOpt.getActivityKey(activity));
            ILog iLog = TransactionTooLargeOpt.sLog;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityStarted() called with: activity = [");
            sb.append(activity);
            sb.append("], remove bundle=[");
            if (bundleRemove != null) {
                z = true;
            } else {
                z = false;
            }
            sb.append(z);
            sb.append("]");
            iLog.d("TransactionTooLargeOpt", StringBuilderCache.release(sb));
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            boolean z;
            boolean zIsFinishing = activity.isFinishing();
            ILog iLog = TransactionTooLargeOpt.sLog;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivityDestroyed() called with: activity = [");
            sb.append(activity);
            sb.append("], finishing = [");
            sb.append(zIsFinishing);
            sb.append("]");
            iLog.d("TransactionTooLargeOpt", StringBuilderCache.release(sb));
            if (zIsFinishing) {
                Bundle bundleRemove = TransactionTooLargeOpt.sKey2ContentMap.remove(TransactionTooLargeOpt.getActivityKey(activity));
                ILog iLog2 = TransactionTooLargeOpt.sLog;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("onActivityDestroyed() called with: activity = [");
                sb2.append(activity);
                sb2.append("], remove bundle=[");
                if (bundleRemove != null) {
                    z = true;
                } else {
                    z = false;
                }
                sb2.append(z);
                sb2.append("]");
                iLog2.d("TransactionTooLargeOpt", StringBuilderCache.release(sb2));
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPostSaveInstanceState(Activity activity, Bundle bundle) {
            if (TransactionTooLargeOpt.isDisable(activity)) {
                ILog iLog = TransactionTooLargeOpt.sLog;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityPostSaveInstanceState disable for ");
                sb.append(activity);
                iLog.e("TransactionTooLargeOpt", StringBuilderCache.release(sb));
                return;
            }
            TransactionTooLargeOpt.saveRootBundle(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPreCreated(Activity activity, Bundle bundle) {
            if (bundle == null) {
                return;
            }
            if (TransactionTooLargeOpt.isDisable(activity)) {
                ILog iLog = TransactionTooLargeOpt.sLog;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onActivityPreCreated disable for ");
                sb.append(activity);
                iLog.e("TransactionTooLargeOpt", StringBuilderCache.release(sb));
                return;
            }
            TransactionTooLargeOpt.restoreRootBundle(activity, bundle);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
            ILog iLog = TransactionTooLargeOpt.sLog;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onActivitySaveInstanceState() called with: activity = [");
            sb.append(activity);
            sb.append("], outState = [");
            sb.append(bundle);
            sb.append("]");
            iLog.d("TransactionTooLargeOpt", StringBuilderCache.release(sb));
        }
    };

    public interface ILog {
        void d(String str, String str2);

        void e(String str, String str2);
    }

    public static byte[] bundle2Bytes(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.writeBundle(bundle);
            return parcelObtain.marshall();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.sys2.TransactionTooLargeOpt", "bundle2Bytes", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                parcelObtain.recycle();
                return null;
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    public static int bundleSize(Bundle bundle) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.setDataPosition(0);
            parcelObtain.writeBundle(bundle);
            return parcelObtain.dataSize();
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.b.sys2.TransactionTooLargeOpt", "bundleSize", "java/lang/Throwable", ProfileManager.VERSION);
                sLog.e("TransactionTooLargeOpt", Log.getStackTraceString(th));
                return 0;
            } finally {
                parcelObtain.recycle();
            }
        }
    }

    public static String getActivityKey(Activity activity) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(activity.getClass().getName());
        sb.append("@");
        sb.append(Integer.toHexString(activity.hashCode()));
        return StringBuilderCache.release(sb);
    }

    public static boolean isDisable(Activity activity) {
        String name = activity.getClass().getName();
        Iterator<String> it = sDisableActivities.iterator();
        while (it.hasNext()) {
            if (TextUtils.equals(it.next(), name)) {
                return true;
            }
        }
        return false;
    }

    public static void restart(Activity activity) {
        Application application = activity.getApplication();
        if (application == null) {
            sLog.e("TransactionTooLargeOpt", "application == null");
            return;
        }
        Intent intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage(application.getPackageManager(), application.getPackageName());
        if (intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage == null) {
            sLog.e("TransactionTooLargeOpt", "intent == null");
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(activity, Intent.makeRestartActivityTask(intentCom_ss_android_ugc_aweme_lancet_UserPrivacyLancet_getLaunchIntentForPackage.getComponent()));
        sLog.e("TransactionTooLargeOpt", "RestartActivity");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProcessLancet_runtimeExit(Runtime.getRuntime(), 0);
    }

    public static Bundle bytes2Bundle(byte[] bArr, ClassLoader classLoader) {
        Parcel parcelObtain = Parcel.obtain();
        try {
            parcelObtain.unmarshall(bArr, 0, bArr.length);
            parcelObtain.setDataPosition(0);
            return parcelObtain.readBundle(classLoader);
        } finally {
            parcelObtain.recycle();
        }
    }

    public static void saveRootBundle(Activity activity, Bundle bundle) {
        int iBundleSize = bundleSize(bundle);
        if (iBundleSize > sSaveRootBundleSize) {
            String activityKey = getActivityKey(activity);
            try {
                Bundle bundle2 = new Bundle();
                bundle2.putAll(bundle);
                sKey2ContentMap.put(activityKey, bundle2);
                bundle.clear();
                bundle.putString("TransactionTooLargeOptActivityRecordKey", activityKey);
            } finally {
                try {
                    bundle.putString("TransactionTooLargeOptActivityHashCode", activityKey);
                    sLog.d("TransactionTooLargeOpt", "saveRootBundle() called with: uuid = [" + activityKey + "], size=[" + iBundleSize + "]");
                    return;
                } catch (Throwable th) {
                }
            }
            bundle.putString("TransactionTooLargeOptActivityHashCode", activityKey);
            sLog.d("TransactionTooLargeOpt", "saveRootBundle() called with: uuid = [" + activityKey + "], size=[" + iBundleSize + "]");
            return;
        }
        sLog.d("TransactionTooLargeOpt", "saveRootBundle() called size = [" + iBundleSize + "]");
    }

    public static void restoreRootBundle(Activity activity, Bundle bundle) {
        Bundle bundleRemove;
        Object obj = bundle.get("TransactionTooLargeOptActivityRecordKey");
        if (obj instanceof String) {
            try {
                bundle.remove("TransactionTooLargeOptActivityRecordKey");
                bundleRemove = sKey2ContentMap.remove(obj);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sys2.TransactionTooLargeOpt", "restoreRootBundle", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            if (bundleRemove == null) {
                sLog.d("TransactionTooLargeOpt", "restoreRootBundle() called with: uuid = [" + obj + "], bundle == null");
                if (sRestartOnRestore) {
                    restart(activity);
                    return;
                }
                return;
            }
            bundle.putAll(bundleRemove);
            String string = bundle.getString("TransactionTooLargeOptActivityHashCode");
            sLog.d("TransactionTooLargeOpt", "restoreRootBundle() called with: uuid = [" + obj + "], activityHashCode=[" + string + "]");
            return;
        }
        sLog.e("TransactionTooLargeOpt", "restoreRootBundle() uuid = [" + obj + "]");
    }

    public static boolean start(ILog iLog, Application application, int i, boolean z, boolean z2, List<String> list) {
        int i2 = Build.VERSION.SDK_INT;
        if (i2 < 29) {
            PrintStream printStream = System.out;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Ignore for sdk ");
            sb.append(i2);
            printStream.println(StringBuilderCache.release(sb));
            return false;
        }
        if (sStarted) {
            System.out.println("Ignore for already started");
            return false;
        }
        sStarted = true;
        sSaveRootBundleSize = i;
        sForceClear = z;
        sRestartOnRestore = z2;
        sDisableActivities = list;
        sLog = iLog;
        application.registerActivityLifecycleCallbacks(ACTIVITY_LIFECYCLE_CALLBACKS);
        return true;
    }
}
