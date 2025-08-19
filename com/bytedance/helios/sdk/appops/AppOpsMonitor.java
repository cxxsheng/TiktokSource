package com.bytedance.helios.sdk.appops;

import X.C1247580iSf;
import X.C1247720iSt;
import X.HandlerThreadC1247410iSO;
import X.RunnableC1247270iSA;
import android.app.AppOpsManager;
import android.app.AsyncNotedAppOp;
import android.app.SyncNotedAppOp;
import android.content.Context;
import com.bytedance.helios.sdk.appops.AppOpsHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class AppOpsMonitor {
    public static final String[] LJ = {"android:camera", "android:record_audio"};
    public static AppOpsMonitor LJFF;
    public final AppOpsManager LIZ;
    public final Context LIZIZ;
    public final AppOpsMonitor$mOpActiveListener$1 LIZJ = new AppOpsManager.OnOpActiveChangedListener() { // from class: com.bytedance.helios.sdk.appops.AppOpsMonitor$mOpActiveListener$1
        @Override // android.app.AppOpsManager.OnOpActiveChangedListener
        public void onOpActiveChanged(final String str, int i, String str2, final boolean z) {
            String str3;
            String str4;
            Set<String> set = AppOpsHandler.LIZ;
            final Throwable th = new Throwable();
            HandlerThreadC1247410iSO.LJ().post(new Runnable() { // from class: X.0iSN
                public CallbackRunnable _d_p;
                public final /* synthetic */ int c = 3;

                @Override // java.lang.Runnable
                public final void run() {
                    Set<String> set2 = AppOpsHandler.LIZ;
                    AppOpsHandler.LIZ(this.c, !z ? 1 : 0, str, th);
                }
            });
            if (ArraysKt___ArraysKt.contains(AppOpsMonitor.LJ, str)) {
                if (Intrinsics.areEqual(str, "android:camera")) {
                    if (z) {
                        str4 = "open";
                    } else {
                        str4 = "close";
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ops_");
                    sb.append(str4);
                    String strRelease = StringBuilderCache.release(sb);
                    C1247720iSt c1247720iStLIZLLL = C1247720iSt.LIZLLL("helios_av_statistics");
                    c1247720iStLIZLLL.LIZ(strRelease, "camera");
                    C1247580iSf.LIZIZ(c1247720iStLIZLLL);
                    return;
                }
                if (!Intrinsics.areEqual(str, "android:record_audio")) {
                    return;
                }
                if (z) {
                    str3 = "start";
                } else {
                    str3 = "stop";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("ops_");
                sb2.append(str3);
                String strRelease2 = StringBuilderCache.release(sb2);
                C1247720iSt c1247720iStLIZLLL2 = C1247720iSt.LIZLLL("helios_av_statistics");
                c1247720iStLIZLLL2.LIZ(strRelease2, "audio");
                C1247580iSf.LIZIZ(c1247720iStLIZLLL2);
            }
        }
    };
    public final AppOpsMonitor$mOnOpNotedCallback$1 LIZLLL = new AppOpsManager.OnOpNotedCallback() { // from class: com.bytedance.helios.sdk.appops.AppOpsMonitor$mOnOpNotedCallback$1
        @Override // android.app.AppOpsManager.OnOpNotedCallback
        public void onAsyncNoted(AsyncNotedAppOp asyncNotedAppOp) {
            Set<String> set = AppOpsHandler.LIZ;
            String op = asyncNotedAppOp.getOp();
            Intrinsics.checkExpressionValueIsNotNull(op, "asyncOp.op");
            HandlerThreadC1247410iSO.LJ().post(new RunnableC1247270iSA(op, new Throwable(), 2));
        }

        @Override // android.app.AppOpsManager.OnOpNotedCallback
        public void onNoted(SyncNotedAppOp syncNotedAppOp) {
            Set<String> set = AppOpsHandler.LIZ;
            String op = syncNotedAppOp.getOp();
            Intrinsics.checkExpressionValueIsNotNull(op, "op.op");
            HandlerThreadC1247410iSO.LJ().post(new RunnableC1247270iSA(op, new Throwable(), 0));
        }

        @Override // android.app.AppOpsManager.OnOpNotedCallback
        public void onSelfNoted(SyncNotedAppOp syncNotedAppOp) {
            Set<String> set = AppOpsHandler.LIZ;
            String op = syncNotedAppOp.getOp();
            Intrinsics.checkExpressionValueIsNotNull(op, "op.op");
            HandlerThreadC1247410iSO.LJ().post(new RunnableC1247270iSA(op, new Throwable(), 1));
        }
    };

    /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.helios.sdk.appops.AppOpsMonitor$mOpActiveListener$1] */
    /* JADX WARN: Type inference failed for: r0v1, types: [com.bytedance.helios.sdk.appops.AppOpsMonitor$mOnOpNotedCallback$1] */
    public AppOpsMonitor(Context context) {
        this.LIZIZ = context.getApplicationContext();
        Object systemService = context.getSystemService("appops");
        if (systemService != null) {
            this.LIZ = (AppOpsManager) systemService;
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type android.app.AppOpsManager");
    }
}
