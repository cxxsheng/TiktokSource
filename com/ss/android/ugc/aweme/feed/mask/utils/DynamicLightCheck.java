package com.ss.android.ugc.aweme.feed.mask.utils;

import X.C14AO;
import X.C20091813cf;
import X.InterfaceC791210Uu4;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ad.feed.IVideoLuminanceService;
import com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class DynamicLightCheck {
    public static Function1<? super C14AO, Unit> LIZJ;
    public static C14AO LIZLLL;
    public static Aweme LJ;
    public static WeakReference<View> LJFF;
    public static IVideoLuminanceService LJII;
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(418));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(417));
    public static float LJI = 0.5f;

    public static Handler LIZ() {
        return (Handler) LIZIZ.getValue();
    }

    static {
        C20091813cf c20091813cf = C20091813cf.LJIJI;
        c20091813cf.LIZLLL.LIZIZ(new InterfaceC791210Uu4() { // from class: X.14AM
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                String aid;
                C20057113Ta c20057113Ta = (C20057113Ta) obj;
                Log log = Log.INSTANCE;
                Lazy lazy = DynamicLightCheck.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("thread: ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append("  || sourceId: ");
                sb.append(c20057113Ta.LIZIZ);
                sb.append(" ,playing");
                log.d("DynamicLightCheck", StringBuilderCache.release(sb));
                String str = c20057113Ta.LIZIZ;
                Aweme aweme = DynamicLightCheck.LJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid)) {
                    DynamicLightCheck.LIZIZ();
                }
            }
        });
        c20091813cf.LJ.LIZIZ(new InterfaceC791210Uu4() { // from class: X.14AK
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                String aid;
                C20082613bB c20082613bB = (C20082613bB) obj;
                Log log = Log.INSTANCE;
                Lazy lazy = DynamicLightCheck.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("thread: ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append("  || sourceId: ");
                sb.append(c20082613bB.LIZIZ);
                sb.append(" ,pause");
                log.d("DynamicLightCheck", StringBuilderCache.release(sb));
                String str = c20082613bB.LIZIZ;
                Aweme aweme = DynamicLightCheck.LJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid)) {
                    QmiHandler.removeMessages2(DynamicLightCheck.LIZ(), 1);
                }
            }
        });
        c20091813cf.LJFF.LIZIZ(new InterfaceC791210Uu4() { // from class: X.14AL
            @Override // X.InterfaceC791210Uu4
            public final void accept(Object obj) {
                String aid;
                C13TZ c13tz = (C13TZ) obj;
                Log log = Log.INSTANCE;
                Lazy lazy = DynamicLightCheck.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("thread: ");
                sb.append(ThreadMethodProxy.currentThread().getName());
                sb.append("  || sourceId: ");
                sb.append(c13tz.LIZIZ);
                sb.append(" ,stop");
                log.d("DynamicLightCheck", StringBuilderCache.release(sb));
                String str = c13tz.LIZIZ;
                Aweme aweme = DynamicLightCheck.LJ;
                if (aweme != null) {
                    aid = aweme.getAid();
                } else {
                    aid = null;
                }
                if (TextUtils.equals(str, aid)) {
                    QmiHandler.removeMessages2(DynamicLightCheck.LIZ(), 1);
                }
            }
        });
        Log.INSTANCE.d("DynamicLightCheck", "init VideoMaskChecker");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ() {
        /*
            bytekn.foundation.logger.Log r6 = bytekn.foundation.logger.Log.INSTANCE
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendDynamicMessage: mDynamicCheckInitData = "
            r1.append(r0)
            X.14AO r0 = com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZLLL
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r5 = "DynamicLightCheck"
            r6.d(r5, r0)
            X.14AO r7 = com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZLLL
            if (r7 == 0) goto L80
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendDynamicMessage: checkResult = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.d(r5, r0)
            boolean r0 = r7.LIZLLL
            if (r0 != 0) goto L80
            boolean r0 = r7.LIZ
            if (r0 != 0) goto L80
            java.lang.Boolean r1 = r7.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L80
            java.lang.Long r8 = r7.LIZJ
            if (r8 == 0) goto L80
            long r9 = r8.longValue()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LJ
            if (r1 == 0) goto L8c
            java.lang.Integer r0 = r1.duration
            if (r0 == 0) goto L81
            int r3 = r0.intValue()
        L56:
            r1 = 1
            int r0 = (r1 > r9 ? 1 : (r1 == r9 ? 0 : -1))
            r4 = 1
            if (r0 > 0) goto L80
            long r1 = (long) r3
            int r0 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r0 >= 0) goto L80
            long r2 = r8.longValue()
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "sendDynamicMessage=====================,check data = "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r6.d(r5, r0)
            android.os.Handler r0 = LIZ()
            r0.sendEmptyMessageDelayed(r4, r2)
        L80:
            return
        L81:
            com.ss.android.ugc.aweme.feed.model.Video r0 = r1.getVideo()
            if (r0 == 0) goto L8c
            int r3 = r0.getDuration()
            goto L56
        L8c:
            r3 = 0
            goto L56
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.mask.utils.DynamicLightCheck.LIZIZ():void");
    }

    public static void LIZJ(String str) {
        String aid;
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("stopDynamicLightCheck=====================,sourceId = ");
        sb.append(str);
        log.d("DynamicLightCheck", StringBuilderCache.release(sb));
        Aweme aweme = LJ;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (TextUtils.equals(str, aid)) {
            LJ = null;
            LIZJ = null;
            LIZLLL = null;
            WeakReference<View> weakReference = LJFF;
            if (weakReference != null) {
                weakReference.clear();
            }
            IVideoLuminanceService iVideoLuminanceService = LJII;
            if (iVideoLuminanceService != null) {
                iVideoLuminanceService.LIZ();
            }
            LJII = null;
            QmiHandler.removeMessages2(LIZ(), 1);
        }
    }

    public static void LIZLLL(String sourceId, C14AO result) {
        Intrinsics.checkNotNullParameter(sourceId, "sourceId");
        Intrinsics.checkNotNullParameter(result, "result");
        C14AO c14ao = LIZLLL;
        if (c14ao != null) {
            Aweme aweme = LJ;
            String aid = null;
            if (aweme != null) {
                aid = aweme.getAid();
            }
            if (TextUtils.equals(sourceId, aid) && !Intrinsics.areEqual(c14ao.LJFF, result.LJFF)) {
                Log log = Log.INSTANCE;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("change dynamic check init data,origin = ");
                sb.append(c14ao);
                sb.append(",new = ");
                sb.append(result);
                log.d("DynamicLightCheck", StringBuilderCache.release(sb));
                LIZLLL = result;
            }
        }
    }
}
