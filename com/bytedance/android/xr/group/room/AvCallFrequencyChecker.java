package com.bytedance.android.xr.group.room;

import X.C1820260xML;
import X.C1822560xQ3;
import X.DialogInterfaceOnDismissListenerC1820240xMJ;
import X.RunnableC1820230xMI;
import android.app.Dialog;
import android.content.DialogInterface;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.xferrari.context.XQContext;
import com.bytedance.android.xr.group.room.AvCallFrequencyChecker;
import com.bytedance.android.xr.log.XrRtcLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class AvCallFrequencyChecker {
    public static Dialog LIZJ;
    public static final ConcurrentHashMap<String, C1820260xML> LIZ = new ConcurrentHashMap<>();
    public static String LIZIZ = "";
    public static final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy((AvCallFrequencyChecker$showLoadingDialogRunnable$2) new Function0<Runnable>() { // from class: com.bytedance.android.xr.group.room.AvCallFrequencyChecker$showLoadingDialogRunnable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Runnable invoke() {
            return RunnableC1820230xMI.a;
        }
    });
    public static final DialogInterfaceOnDismissListenerC1820240xMJ LJ = new DialogInterface.OnDismissListener() { // from class: X.0xMJ
        @Override // android.content.DialogInterface.OnDismissListener
        public final void onDismiss(DialogInterface dialogInterface) {
            C1820260xML c1820260xML;
            ConcurrentHashMap<String, C1820260xML> concurrentHashMap = AvCallFrequencyChecker.LIZ;
            ConcurrentHashMap<String, C1820260xML> concurrentHashMap2 = AvCallFrequencyChecker.LIZ;
            if (concurrentHashMap.containsKey(AvCallFrequencyChecker.LIZIZ) && (c1820260xML = concurrentHashMap.get(AvCallFrequencyChecker.LIZIZ)) != null) {
                c1820260xML.LIZIZ = true;
            }
            if (Intrinsics.areEqual(AvCallFrequencyChecker.LIZJ, dialogInterface)) {
                AvCallFrequencyChecker.LIZJ = null;
            }
        }
    };

    public static boolean LIZ(String key, boolean z) {
        Dialog dialog;
        Intrinsics.checkNotNullParameter(key, "key");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkRequestFrequency key: ");
        sb.append(key);
        sb.append(", currentState: ");
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = LIZ;
        sb.append(concurrentHashMap.get(key));
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallFrequencyChecker", StringBuilderCache.release(sb), 1);
        Collection<C1820260xML> collectionValues = concurrentHashMap.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        long j = 0;
        while (it.hasNext()) {
            long j2 = ((C1820260xML) it.next()).LIZ;
            if (j2 > j) {
                j = j2;
            }
        }
        if (SystemClock.elapsedRealtime() - j < 800 || ((dialog = LIZJ) != null && dialog.isShowing())) {
            return false;
        }
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap2 = LIZ;
        concurrentHashMap2.clear();
        C1820260xML c1820260xML = new C1820260xML(0);
        c1820260xML.LIZ = SystemClock.elapsedRealtime();
        concurrentHashMap2.put(key, c1820260xML);
        LIZIZ = key;
        if (!z) {
            return true;
        }
        XQContext.INSTANCE.getMainHandler().postDelayed((Runnable) LIZLLL.getValue(), 800L);
        return true;
    }

    public static void LIZIZ(String key, Function1 callback, boolean z) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(callback, "callback");
        XrRtcLogger xrRtcLogger = XrRtcLogger.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateRequestResult key: ");
        sb.append(key);
        sb.append(", isSucceed: ");
        sb.append(z);
        sb.append(", currentState: ");
        ConcurrentHashMap<String, C1820260xML> concurrentHashMap = LIZ;
        sb.append(concurrentHashMap.get(key));
        C1822560xQ3.LIZLLL(xrRtcLogger, null, "AvCallFrequencyChecker", StringBuilderCache.release(sb), 1);
        C1820260xML c1820260xML = concurrentHashMap.get(key);
        if (c1820260xML == null) {
            return;
        }
        if (Intrinsics.areEqual(LIZIZ, key)) {
            QmiHandler.removeCallbacks2(XQContext.INSTANCE.getMainHandler(), (Runnable) LIZLLL.getValue());
            Dialog dialog = LIZJ;
            if (dialog != null && dialog.isShowing()) {
                Dialog dialog2 = LIZJ;
                if (dialog2 != null) {
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialog2, null);
                }
                Dialog dialog3 = LIZJ;
                if (dialog3 != null) {
                    dialog3.dismiss();
                }
                LIZJ = null;
            }
            concurrentHashMap.remove(key);
            callback.invoke(Boolean.valueOf(c1820260xML.LIZIZ));
            LIZIZ = "";
            return;
        }
        concurrentHashMap.remove(key);
        callback.invoke(Boolean.TRUE);
    }
}
