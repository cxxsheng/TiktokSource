package com.ss.android.ugc.aweme.feed.viewholder.preload;

import X.C926040a63;
import X.C926060a65;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

/* loaded from: classes16.dex */
public final class LivePreviewWidgetPreloadHelper {
    public static final LivePreviewWidgetPreloadHelper LIZ = new LivePreviewWidgetPreloadHelper();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);
    public static final AtomicInteger LIZLLL = new AtomicInteger(0);
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(836));
    public static final TransmitHandler LJFF;
    public static C926040a63 LJI;
    public static final Lazy LJII;

    public static C926060a65 LIZ() {
        return (C926060a65) LJ.getValue();
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LivePreviewWidgetPreloadHelper_<clinit>_mainHandler");
        LJFF = transmitHandler;
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(837));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:19:0x008b A[Catch: all -> 0x0093, PHI: r0
      0x008b: PHI (r0v36 X.0a63) = (r0v35 X.0a63), (r0v37 X.0a63) binds: [B:15:0x007f, B:17:0x0087] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {all -> 0x0093, blocks: (B:14:0x007d, B:16:0x0081, B:20:0x008f, B:19:0x008b), top: B:51:0x007d }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00fb A[PHI: r6
      0x00fb: PHI (r6v2 X.0a63) = (r6v5 X.0a63), (r6v6 X.0a63) binds: [B:35:0x00f1, B:37:0x00f9] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.ss.android.ugc.aweme.live.preload.TriggerType r13) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper.LIZIZ(com.ss.android.ugc.aweme.live.preload.TriggerType):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final com.ss.android.ugc.aweme.live.preload.TriggerType r6, int r7) {
        /*
            java.lang.String r0 = "triggerType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.0a65 r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewWidgetPreloadExp.LIZ
            X.0a65 r0 = com.ss.android.ugc.aweme.feed.experiments.LivePreviewWidgetPreloadExp.LIZ()
            java.util.List r1 = r0.LJI()
            r3 = 0
            r2 = 1
            if (r1 == 0) goto Lbf
            java.lang.String r0 = r6.getSource()
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto Lbf
            java.util.concurrent.atomic.AtomicInteger r0 = com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper.LIZLLL
            int r1 = r0.get()
            X.0a65 r0 = LIZ()
            int r0 = r0.LJ()
            if (r1 < r0) goto L33
            java.lang.String r0 = "触发次数已达上限"
            X.C926030a62.LIZIZ(r0)
            return
        L33:
            com.ss.android.ugc.aweme.live.preload.TriggerType r0 = com.ss.android.ugc.aweme.live.preload.TriggerType.GET_CACHE
            if (r6 == r0) goto L5b
            com.ss.android.ugc.aweme.live.preload.TriggerType r0 = com.ss.android.ugc.aweme.live.preload.TriggerType.LIVETAB_ENTER
            if (r6 == r0) goto L5b
            java.util.concurrent.atomic.AtomicBoolean r0 = com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper.LIZJ
            boolean r0 = r0.compareAndSet(r3, r2)
            if (r0 != 0) goto L5b
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "has trigger, task from: "
            r1.append(r0)
            java.lang.String r0 = r6.getSource()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C926030a62.LIZIZ(r0)
            return
        L5b:
            int[] r1 = X.C926070a66.LIZ
            int r0 = r6.ordinal()
            r1 = r1[r0]
            r4 = 0
            if (r1 == r2) goto L9f
            r0 = 2
            if (r1 == r0) goto La9
            r0 = 3
            if (r1 == r0) goto L96
            r2 = 0
        L6f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "run task from: "
            r1.append(r0)
            java.lang.String r0 = r6.getSource()
            r1.append(r0)
            java.lang.String r0 = ", delay: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C926030a62.LIZIZ(r0)
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 != 0) goto Lb4
            LIZIZ(r6)
            return
        L96:
            X.0a65 r0 = LIZ()
            long r2 = r0.LIZIZ()
            goto L6f
        L9f:
            long r2 = (long) r7
            X.0a65 r0 = LIZ()
            long r0 = r0.LIZLLL()
            goto Lb2
        La9:
            long r2 = (long) r7
            X.0a65 r0 = LIZ()
            long r0 = r0.LJFF()
        Lb2:
            long r2 = r2 * r0
            goto L6f
        Lb4:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper.LJFF
            X.0a68 r0 = new X.0a68
            r0.<init>()
            r1.postDelayed(r0, r2)
            return
        Lbf:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "can not trigger: "
            r1.append(r0)
            java.lang.String r0 = r6.getSource()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C926030a62.LIZIZ(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.viewholder.preload.LivePreviewWidgetPreloadHelper.LIZJ(com.ss.android.ugc.aweme.live.preload.TriggerType, int):void");
    }
}
