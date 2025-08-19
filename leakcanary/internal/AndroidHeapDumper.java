package leakcanary.internal;

import X.C1267490iym;
import X.C1269180j1V;
import X.C1269460j1x;
import X.C1269470j1y;
import X.C1269500j21;
import X.C1EIH;
import X.InterfaceC1269410j1s;
import X.InterfaceC1269420j1t;
import X.InterfaceC1269430j1u;
import android.app.Activity;
import android.app.Application;
import android.app.NotificationManager;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.io.FilenameFilter;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Date;
import java.util.Locale;
import java.util.concurrent.TimeUnit;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import leakcanary.internal.AndroidHeapDumper;
import leakcanary.internal.InternalLeakCanary;

/* loaded from: classes21.dex */
public final class AndroidHeapDumper implements InterfaceC1269430j1u {
    public static final C1269500j21 Companion = new Object() { // from class: X.0j21
    };
    public final Context context;
    public final C1269460j1x leakDirectoryProvider;
    public final Handler mainHandler;
    public Activity resumedActivity;

    @Override // X.InterfaceC1269430j1u
    public InterfaceC1269420j1t dumpHeap() {
        boolean z;
        C1269460j1x c1269460j1x = this.leakDirectoryProvider;
        C1267490iym c1267490iym = new FilenameFilter() { // from class: X.0iym
            @Override // java.io.FilenameFilter
            public final boolean accept(File file, String name) {
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                return StringsKt__StringsJVMKt.endsWith$default(name, ".hprof", false, 2, null);
            }
        };
        if (!c1269460j1x.LIZIZ()) {
            c1269460j1x.LIZLLL.invoke().booleanValue();
        }
        ArrayList arrayList = new ArrayList();
        File[] fileArrListFiles = c1269460j1x.LIZ().listFiles(c1267490iym);
        if (fileArrListFiles != null) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, fileArrListFiles);
        }
        File[] fileArrListFiles2 = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c1269460j1x.LIZ), "leakcanary").listFiles(c1267490iym);
        if (fileArrListFiles2 != null) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, fileArrListFiles2);
        }
        int iIntValue = c1269460j1x.LIZJ.invoke().intValue();
        if (iIntValue >= 1) {
            int size = arrayList.size() - iIntValue;
            if (size > 0) {
                InterfaceC1269410j1s interfaceC1269410j1s = C1269180j1V.LIZ;
                if (interfaceC1269410j1s != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Removing ");
                    sb.append(size);
                    sb.append(" heap dumps");
                    interfaceC1269410j1s.d(StringBuilderCache.release(sb));
                }
                CollectionsKt__MutableCollectionsJVMKt.sortWith(arrayList, new Comparator<File>() { // from class: X.02QY
                    @Override // java.util.Comparator
                    public final int compare(File file, File file2) {
                        return (file.lastModified() > file2.lastModified() ? 1 : (file.lastModified() == file2.lastModified() ? 0 : -1));
                    }
                });
                int i = 0;
                do {
                    String absolutePath = ((File) arrayList.get(i)).getAbsolutePath();
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete((File) arrayList.get(i))) {
                        ((ArrayList) C1269460j1x.LJ).add(absolutePath);
                    } else {
                        InterfaceC1269410j1s interfaceC1269410j1s2 = C1269180j1V.LIZ;
                        if (interfaceC1269410j1s2 != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("Could not delete old hprof file ");
                            sb2.append(((File) arrayList.get(i)).getPath());
                            interfaceC1269410j1s2.d(StringBuilderCache.release(sb2));
                        }
                    }
                    i++;
                } while (i < size);
            }
            File fileLIZ = c1269460j1x.LIZ();
            if ((fileLIZ.mkdirs() || fileLIZ.exists()) && fileLIZ.canWrite()) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                if (!c1269460j1x.LIZIZ()) {
                    if (c1269460j1x.LIZLLL.invoke().booleanValue()) {
                        InterfaceC1269410j1s interfaceC1269410j1s3 = C1269180j1V.LIZ;
                        if (interfaceC1269410j1s3 != null) {
                            interfaceC1269410j1s3.d("WRITE_EXTERNAL_STORAGE permission not granted, requesting");
                        }
                    } else {
                        InterfaceC1269410j1s interfaceC1269410j1s4 = C1269180j1V.LIZ;
                        if (interfaceC1269410j1s4 != null) {
                            interfaceC1269410j1s4.d("WRITE_EXTERNAL_STORAGE permission not granted, ignoring");
                        }
                    }
                } else {
                    String strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState();
                    if (!Intrinsics.areEqual("mounted", strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState)) {
                        InterfaceC1269410j1s interfaceC1269410j1s5 = C1269180j1V.LIZ;
                        if (interfaceC1269410j1s5 != null) {
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("External storage not mounted, state: ");
                            sb3.append(strCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalStorageState);
                            interfaceC1269410j1s5.d(StringBuilderCache.release(sb3));
                        }
                    } else {
                        InterfaceC1269410j1s interfaceC1269410j1s6 = C1269180j1V.LIZ;
                        if (interfaceC1269410j1s6 != null) {
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("Could not create heap dump directory in external storage: [");
                            sb4.append(fileLIZ.getAbsolutePath());
                            sb4.append(']');
                            interfaceC1269410j1s6.d(StringBuilderCache.release(sb4));
                        }
                    }
                }
                fileLIZ = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(c1269460j1x.LIZ), "leakcanary");
                if ((!fileLIZ.mkdirs() && !fileLIZ.exists()) || !fileLIZ.canWrite()) {
                    InterfaceC1269410j1s interfaceC1269410j1s7 = C1269180j1V.LIZ;
                    if (interfaceC1269410j1s7 != null) {
                        StringBuilder sb5 = StringBuilderCache.get();
                        sb5.append("Could not create heap dump directory in app storage: [");
                        sb5.append(fileLIZ.getAbsolutePath());
                        sb5.append(']');
                        interfaceC1269410j1s7.d(StringBuilderCache.release(sb5));
                    }
                    return null;
                }
            }
            final File file = new File(fileLIZ, new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss_SSS'.hprof'", Locale.US).format(new Date()));
            C1269470j1y<Toast> c1269470j1y = new C1269470j1y<>();
            showToast(c1269470j1y);
            try {
                if (!c1269470j1y.LIZIZ.await(5L, TimeUnit.SECONDS)) {
                    InterfaceC1269410j1s interfaceC1269410j1s8 = C1269180j1V.LIZ;
                    if (interfaceC1269410j1s8 != null) {
                        interfaceC1269410j1s8.d("Did not dump heap, too much time waiting for Toast.");
                    }
                    return null;
                }
                Object systemService = this.context.getSystemService("notification");
                if (systemService != null) {
                    final NotificationManager notificationManager = (NotificationManager) systemService;
                    if (c1269470j1y.LIZIZ.getCount() <= 0) {
                        final Toast toast = c1269470j1y.LIZ.get();
                        return new InterfaceC1269420j1t() { // from class: X.0j1z
                            @Override // X.InterfaceC1269420j1t
                            public final File LIZ() {
                                return file;
                            }

                            @Override // X.InterfaceC1269420j1t
                            public final void LIZIZ() {
                                this.LIZ.cancelToast(toast);
                                notificationManager.cancel(-1000000);
                            }
                        };
                    }
                    throw new IllegalStateException("Call wait() and check its result");
                }
                throw new TypeCastException("null cannot be cast to non-null type android.app.NotificationManager");
            } catch (InterruptedException e) {
                throw new RuntimeException("Did not expect thread to be interrupted", e);
            }
        }
        throw new IllegalArgumentException("maxStoredHeapDumps must be at least 1");
    }

    private final void showToast(C1269470j1y<Toast> c1269470j1y) {
        this.mainHandler.post(new C1EIH(this, c1269470j1y));
    }

    public final void cancelToast(final Toast toast) {
        if (toast == null) {
            return;
        }
        this.mainHandler.post(new Runnable() { // from class: X.0j20
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                toast.cancel();
            }
        });
    }

    public AndroidHeapDumper(Context context, C1269460j1x c1269460j1x) {
        this.leakDirectoryProvider = c1269460j1x;
        Context applicationContext = context.getApplicationContext();
        Intrinsics.checkExpressionValueIsNotNull(applicationContext, "context.applicationContext");
        this.context = applicationContext;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AndroidHeapDumper_<init>_mainHandler");
        this.mainHandler = transmitHandler;
        Context applicationContext2 = context.getApplicationContext();
        if (applicationContext2 != null) {
            ((Application) applicationContext2).registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.0j1G
                public final /* synthetic */ Application.ActivityLifecycleCallbacks a;

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityCreated(Activity activity, Bundle bundle) {
                    this.a.onActivityCreated(activity, bundle);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityDestroyed(Activity activity) {
                    this.a.onActivityDestroyed(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
                    this.a.onActivitySaveInstanceState(activity, bundle);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStarted(Activity activity) {
                    this.a.onActivityStarted(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityStopped(Activity activity) {
                    this.a.onActivityStopped(activity);
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityResumed(Activity activity) {
                    this.b.resumedActivity = activity;
                }

                @Override // android.app.Application.ActivityLifecycleCallbacks
                public final void onActivityPaused(Activity activity) {
                    AndroidHeapDumper androidHeapDumper = this.b;
                    if (androidHeapDumper.resumedActivity == activity) {
                        androidHeapDumper.resumedActivity = null;
                    }
                }

                {
                    Application application = InternalLeakCanary.application;
                    Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(Application.ActivityLifecycleCallbacks.class.getClassLoader(), new Class[]{Application.ActivityLifecycleCallbacks.class}, C1269020j1F.a);
                    if (objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance != null) {
                        this.a = (Application.ActivityLifecycleCallbacks) objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance;
                        return;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type android.app.Application.ActivityLifecycleCallbacks");
                }
            });
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.Application");
    }
}
