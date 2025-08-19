package com.bytedance.ies.popviewmanager;

import X.C19522511Jk;
import X.C19527511Li;
import X.C19820912a4;
import X.InterfaceC19527211Lf;
import android.os.Handler;
import com.bytedance.ies.popviewmanager.PopViewManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class IExceptionHandlerKt {
    public static final void LIZIZ(String errorScene, Throwable throwable, boolean z) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(errorScene, "errorScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorScene);
        sb.append(" failed.");
        LIZ(new C19522511Jk(throwable, StringBuilderCache.release(sb)), errorScene, z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void LIZ(C19522511Jk c19522511Jk, String str, boolean z) throws Throwable {
        C19527511Li.LIZ(new ALambdaS215S1100000_39(str, c19522511Jk, 31));
        final ALambdaS215S1100000_39 aLambdaS215S1100000_39 = new ALambdaS215S1100000_39(str, c19522511Jk, 32);
        PopViewManager.LIZ.getClass();
        Handler handler = PopViewManager.LIZIZ().LJI;
        if (handler != null) {
            handler.post(new Runnable() { // from class: X.0Uvi
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strInvoke = aLambdaS215S1100000_39.invoke();
                    PopViewManager.LIZ.getClass();
                    PopViewManager.LIZIZ().LJ.invoke(strInvoke);
                }
            });
        } else {
            PopViewManager.LIZIZ().LJ.invoke(aLambdaS215S1100000_39.invoke());
        }
        InterfaceC19527211Lf interfaceC19527211Lf = PopViewManager.LIZIZ().LJII;
        if (interfaceC19527211Lf != null) {
            interfaceC19527211Lf.LIZ(c19522511Jk);
        }
        if (z && PopViewManager.LIZIZ().LIZ) {
            throw c19522511Jk.LIZ;
        }
    }

    public static final void LIZJ(C19820912a4 c19820912a4, Throwable throwable, String errorScene) {
        Intrinsics.checkNotNullParameter(c19820912a4, "<this>");
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        Intrinsics.checkNotNullParameter(errorScene, "errorScene");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger ");
        sb.append(c19820912a4.LIZLLL.getTag());
        sb.append(" task ");
        sb.append(c19820912a4.LIZIZ);
        sb.append(' ');
        sb.append(errorScene);
        sb.append(" failed.");
        LIZ(new C19522511Jk(throwable, StringBuilderCache.release(sb)), errorScene, true);
    }
}
