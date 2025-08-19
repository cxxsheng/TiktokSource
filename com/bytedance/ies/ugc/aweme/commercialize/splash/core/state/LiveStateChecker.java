package com.bytedance.ies.ugc.aweme.commercialize.splash.core.state;

import X.C18U6;
import X.C304500zw;
import X.C786390UmI;
import X.InterfaceC934490aJg;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.ALambdaS8S0200200_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes16.dex */
public final class LiveStateChecker {
    public static void LIZIZ(C18U6 model, InterfaceC934490aJg callback) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(callback, "callback");
        long jLIZ = C304500zw.LIZ();
        if (jLIZ <= 0) {
            callback.onFallback();
            return;
        }
        Long l = model.LJIILJJIL;
        if (l != null && l.longValue() > 0) {
            LIZ(l.longValue(), jLIZ, callback);
        } else {
            SplashAdLogger.PICK.i("LiveStateChecker", "not live user");
            callback.onFallback();
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        if (((com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo.LiveTimeInfo) r10) == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0148, code lost:
    
        if (((com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo.LiveTimeInfo) r10) == null) goto L72;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.InterfaceC1569450qpo r16, X.C934520aJj r17) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.commercialize.splash.core.state.LiveStateChecker.LIZJ(X.0qpo, X.0aJj):void");
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [T, io.reactivex.disposables.Disposable] */
    public static void LIZ(long j, long j2, final InterfaceC934490aJg interfaceC934490aJg) {
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Runnable runnable = new Runnable() { // from class: X.0aJf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Disposable disposable = objectRef.element;
                if (disposable != null) {
                    disposable.dispose();
                }
                interfaceC934490aJg.LIZ(new C934460aJd("timeout", null, 0L, 5));
            }
        };
        if (j2 > 0) {
            ThreadUtils.LIZJ(j2, runnable);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        objectRef.element = C786390UmI.LIZ(j, new ALambdaS8S0200200_22(j2, runnable, interfaceC934490aJg, jCurrentTimeMillis, 0), new ALambdaS8S0200200_22(j2, runnable, interfaceC934490aJg, jCurrentTimeMillis, 1));
    }
}
