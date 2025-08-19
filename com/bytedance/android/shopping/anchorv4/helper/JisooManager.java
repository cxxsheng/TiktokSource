package com.bytedance.android.shopping.anchorv4.helper;

import X.C328370CnI;
import X.C336520D1b;
import X.C336530D1c;
import X.C336540D1d;
import Y.AConsumerS95S0100000_7;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.commerce.base.rxjava.scheduler.SchedulerUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedList;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class JisooManager {
    public static Disposable LIZ;
    public static final LinkedList<C328370CnI> LIZIZ = new LinkedList<>();
    public static boolean LIZJ;
    public static C336530D1c LIZLLL;
    public static final JisooManager$loopAction$1 LJ;

    /* JADX WARN: Type inference failed for: r0v5, types: [com.bytedance.android.shopping.anchorv4.helper.JisooManager$loopAction$1] */
    static {
        C336530D1c c336530D1c;
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest()) {
            c336530D1c = C336520D1b.LIZ();
        } else {
            c336530D1c = new C336530D1c(false, "", false, 3);
        }
        LIZLLL = c336530D1c;
        LJ = new Runnable() { // from class: com.bytedance.android.shopping.anchorv4.helper.JisooManager$loopAction$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                JisooManager.LIZLLL();
                if (JisooManager.LIZJ) {
                    JisooManager.LIZIZ(new ALambdaS838S0100000_7(this, 385));
                }
            }
        };
        C336530D1c.LJ = AFLambdaS303S0000000_7.get$arr$(311);
    }

    public static void LIZJ() {
        if (!LIZJ && LIZLLL.LIZ() && LIZLLL.LIZIZ() && LIZIZ.size() > 0) {
            LIZJ = true;
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LIZIZ().post(LJ);
            LIZ("start loop...");
        }
    }

    public static void LIZLLL() {
        if (!LIZLLL.LIZ() || !LIZLLL.LIZIZ() || LIZIZ.size() == 0) {
            Lazy lazy = UIUtils.LIZ;
            QmiHandler.removeCallbacks2(UIUtils.LIZIZ(), LJ);
            LIZJ = false;
            LIZ("stop loop...");
        }
    }

    public static void LIZ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ECLogService.INSTANCE.tag("JisooManager").i(msg);
    }

    public static void LIZIZ(Function0 function0) {
        Disposable disposable = LIZ;
        if (disposable != null) {
            disposable.dispose();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start request, uid=");
        sb.append(LIZLLL.LIZLLL());
        LIZ(StringBuilderCache.release(sb));
        if (LIZLLL.LIZLLL().length() == 0) {
            return;
        }
        JisooApi.LIZ.getClass();
        LIZ = SchedulerUtilKt.io2main(C336540D1d.LIZIZ.requestPack(LIZLLL.LIZLLL())).subscribe(new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(function0, (Function0<Unit>) 163), 29), new AConsumerS95S0100000_7((Function1) new ALambdaS891S0100000_7(function0, (Function0<Unit>) 164), 29));
    }
}
