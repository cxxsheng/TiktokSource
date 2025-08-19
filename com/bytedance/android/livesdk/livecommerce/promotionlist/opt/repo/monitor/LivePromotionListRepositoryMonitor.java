package com.bytedance.android.livesdk.livecommerce.promotionlist.opt.repo.monitor;

import X.AbstractC2211121BZb;
import X.AbstractC2346201Glz;
import X.InterfaceC2214391Bes;
import android.util.LruCache;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.Stack;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS320S0300000_47;
import kotlin.jvm.internal.ALambdaS572S0200000_47;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LivePromotionListRepositoryMonitor implements InterfaceC2214391Bes {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(179));
    public final LruCache<String, Stack<AbstractC2211121BZb>> LIZIZ = new LruCache<>(10);

    @Override // X.InterfaceC2214391Bes
    public final void clear() {
        LIZJ(new ALambdaS878S0100000_47(this, 14));
    }

    @Override // X.InterfaceC2214391Bes
    public final void LIZ(AbstractC2211121BZb node) {
        Intrinsics.checkNotNullParameter(node, "node");
        LIZJ(new ALambdaS572S0200000_47(node, this, 1));
    }

    public static void LIZJ(Function0 function0) {
        try {
            function0.invoke();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.pro23.op.rep3.mon.liv746", "safinv1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // X.InterfaceC2214391Bes
    public final void LIZIZ(AbstractC2346201Glz action, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(action, "action");
        LIZJ(new ALambdaS320S0300000_47(this, (LivePromotionListRepositoryMonitor) action, (AbstractC2346201Glz) map, (Map<String, String>) 0));
    }
}
