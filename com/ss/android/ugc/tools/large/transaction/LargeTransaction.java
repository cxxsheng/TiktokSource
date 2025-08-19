package com.ss.android.ugc.tools.large.transaction;

import X.C1898520zOZ;
import X.C1G59;
import X.C2268221DjV;
import X.C530450KkS;
import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.large.transaction.LargeTransaction;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.ALambdaS117S0101000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes32.dex */
public final class LargeTransaction {
    public static final LargeTransaction LIZ = new LargeTransaction();
    public static final Map<String, Bundle> LIZIZ = new ConcurrentHashMap();
    public static final Map<Context, String> LIZJ = new WeakHashMap();
    public static final Map<Context, String> LIZLLL = new WeakHashMap();
    public static final Map<Context, Boolean> LJ = new WeakHashMap();
    public static final KevaDiskCache LJFF = new KevaDiskCache();
    public static final List<Runnable> LJI = new ArrayList();
    public static final ExecutorService LJII = ThreadPoolHelper.getIOExecutor();
    public static CountDownLatch LJIIIIZZ = new CountDownLatch(1);

    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!((WeakHashMap) LJ).containsKey(context)) {
            WeakHashMap weakHashMap = (WeakHashMap) LIZJ;
            if (weakHashMap.containsKey(context)) {
                String str = (String) weakHashMap.get(context);
                TypeIntrinsics.asMutableMap(LIZIZ).remove(str);
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Large Transaction, remove memory cache uuid: ");
                sb.append(str);
                C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
            }
        }
    }

    public static void LJI(Intent intent) {
        Bundle extras;
        String string;
        if (intent != null && (extras = intent.getExtras()) != null && (string = extras.getString("activity_bundle_uuid")) != null && string.length() != 0) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) LIZIZ;
            Bundle bundle = (Bundle) concurrentHashMap.get(string);
            if (bundle != null) {
                intent.replaceExtras(C1898520zOZ.LIZ(C1898520zOZ.LIZIZ(bundle)));
                concurrentHashMap.remove(string);
            }
        }
    }

    public static void LIZIZ(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        Bundle extras = intent.getExtras();
        if (extras != null) {
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Large Transaction uuid: ");
            sb.append(string);
            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
            ((ConcurrentHashMap) LIZIZ).put(string, extras);
            Bundle bundle = new Bundle();
            bundle.putString("activity_bundle_uuid", string);
            intent.replaceExtras(bundle);
        }
    }

    public static void LIZJ(Intent intent, boolean z) {
        String className;
        int iDataSize;
        Intrinsics.checkNotNullParameter(intent, "intent");
        if (!z) {
            ComponentName component = intent.getComponent();
            if (component != null) {
                className = component.getClassName();
            } else {
                className = null;
            }
            if (!Intrinsics.areEqual(className, C2268221DjV.LIZ().LJIILLIIL().getVideoRecordActivityClass().getName())) {
                Bundle extras = intent.getExtras();
                if (extras != null) {
                    Parcel parcelObtain = Parcel.obtain();
                    Intrinsics.checkNotNullExpressionValue(parcelObtain, "obtain(...)");
                    parcelObtain.writeBundle(extras);
                    iDataSize = parcelObtain.dataSize();
                    parcelObtain.recycle();
                } else {
                    iDataSize = 0;
                }
                CreativeMonitorExperiment.LJII("tools_intent_transaction_data_size", new ALambdaS117S0101000_13(intent, iDataSize, 7));
                if (iDataSize >= 409600) {
                    C530450KkS c530450KkS = C530450KkS.LIZIZ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" Large Transaction, extra size too large: ");
                    sb.append(iDataSize);
                    sb.append(", intent: ");
                    sb.append(intent);
                    C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
                    LIZIZ(intent);
                    return;
                }
                return;
            }
        }
        LIZIZ(intent);
    }

    public static void LJIILIIL(Bundle bundle, final String str) throws InterruptedException {
        final byte[] bArrLIZIZ = C1898520zOZ.LIZIZ(bundle);
        if (bArrLIZIZ.length == 0) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0zOQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LargeTransaction.LJFF.LIZ(str, false, bArrLIZIZ);
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Large Transaction write disk uuid: ");
                sb.append(str);
                C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
                List<Runnable> list = LargeTransaction.LJI;
                ((ArrayList) list).remove(this);
                if (((ArrayList) list).isEmpty()) {
                    LargeTransaction.LJIIIIZZ.countDown();
                }
            }
        };
        if (LJIIIIZZ.getCount() == 0) {
            LJIIIIZZ = new CountDownLatch(1);
        }
        ((ArrayList) LJI).add(runnable);
        LJII.execute(runnable);
        if (!ActivityStack.isAppBackGround()) {
            return;
        }
        try {
            LJIIIIZZ.await(5000L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.t.lar5.tra17.lar6", "wrdis3ifnec", "java/lang/InterruptedException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIL(android.content.Context r5, android.os.Bundle r6) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.Map<android.content.Context, java.lang.String> r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZJ
            java.util.WeakHashMap r0 = (java.util.WeakHashMap) r0
            java.lang.Object r4 = r0.get(r5)
            java.lang.String r4 = (java.lang.String) r4
            if (r4 == 0) goto L58
            int r0 = r4.length()
            if (r0 == 0) goto L58
            java.util.Map<java.lang.String, android.os.Bundle> r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            java.lang.Object r3 = r0.get(r4)
            android.os.Bundle r3 = (android.os.Bundle) r3
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.property.ToolSingleCreationFixAnr.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.aweme.property.ToolSingleCreationFixAnr$Config r0 = (com.ss.android.ugc.aweme.property.ToolSingleCreationFixAnr.Config) r0
            boolean r0 = r0.getFixBundleStoreAnr()
            if (r0 != 0) goto L39
            if (r3 == 0) goto L58
            byte[] r0 = X.C1898520zOZ.LIZIZ(r3)
            android.os.Bundle r3 = X.C1898520zOZ.LIZ(r0)
        L39:
            if (r3 == 0) goto L58
            X.0KkS r2 = X.C530450KkS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Large Transaction, store uuid: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            com.ss.android.ugc.tools.large.transaction.LargeTransaction r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZ
            r0.getClass()
            LJIILIIL(r3, r4)
        L58:
            if (r6 == 0) goto Lb7
            android.os.Parcel r2 = android.os.Parcel.obtain()
            java.lang.String r0 = "obtain(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            r2.writeBundle(r6)
            int r1 = r2.dataSize()
            r2.recycle()
            r0 = 409600(0x64000, float:5.73972E-40)
            if (r1 < r0) goto Lb7
            java.util.UUID r0 = java.util.UUID.randomUUID()
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>(r6)
            java.util.Map<java.lang.String, android.os.Bundle> r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZIZ
            java.util.concurrent.ConcurrentHashMap r0 = (java.util.concurrent.ConcurrentHashMap) r0
            r0.put(r4, r3)
            java.util.Map<android.content.Context, java.lang.String> r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZLLL
            java.util.WeakHashMap r0 = (java.util.WeakHashMap) r0
            r0.put(r5, r4)
            r6.clear()
            java.lang.String r0 = "save_state_bundle_uuid"
            r6.putString(r0, r4)
            X.0KkS r2 = X.C530450KkS.LIZIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Large Transaction, store state uuid: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C1G59.LJIILIIL(r2, r0)
            com.ss.android.ugc.tools.large.transaction.LargeTransaction r0 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZ
            r0.getClass()
            LJIILIIL(r3, r4)
        Lb7:
            java.util.Map<android.content.Context, java.lang.Boolean> r1 = com.ss.android.ugc.tools.large.transaction.LargeTransaction.LJ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            java.util.WeakHashMap r1 = (java.util.WeakHashMap) r1
            r1.put(r5, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.large.transaction.LargeTransaction.LJIIL(android.content.Context, android.os.Bundle):void");
    }

    public final void LJ(Context context, Intent intent, Bundle bundle) {
        Intrinsics.checkNotNullParameter(context, "context");
        LIZLLL(context, intent, null, bundle, true);
    }

    public static void LJII(Activity context, int i, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        LIZJ(intent, false);
        context.setResult(i, intent);
    }

    public static void LJIIIIZZ(Context context, Intent intent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        LIZJ(intent, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
    }

    public static void LJIIJ(int i, Activity context, Intent intent, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        LIZJ(intent, z);
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(context, intent, i);
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x00a5 A[PHI: r1
      0x00a5: PHI (r1v8 java.lang.Object) = (r1v13 java.lang.Object), (r1v14 java.lang.Object) binds: [B:20:0x0073, B:28:0x00a3] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(final android.content.Context r11, android.content.Intent r12, android.content.Intent r13, android.os.Bundle r14, final boolean r15) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.tools.large.transaction.LargeTransaction.LIZLLL(android.content.Context, android.content.Intent, android.content.Intent, android.os.Bundle, boolean):void");
    }
}
