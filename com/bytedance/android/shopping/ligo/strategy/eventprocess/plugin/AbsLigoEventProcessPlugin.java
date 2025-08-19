package com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin;

import X.C1880990ywI;
import X.C2236301CXx;
import X.InterfaceC624390OUg;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionCallback;
import com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionHandler;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionDsl;
import com.bytedance.android.shopping.api.ligo.strategy.decision.dsl.LigoDecisionSchedulerDsl;
import com.bytedance.android.shopping.api.ligo.strategy.eventprocess.plugin.ILigoEventProcessPlugin;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS321S0300000_48;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public abstract class AbsLigoEventProcessPlugin implements ILigoEventProcessPlugin {
    public static final ExecutorService LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final String LIZ;
    public final ILigoDecisionHandler LIZIZ;
    public final boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;

    public abstract List<String> LIZIZ();

    public abstract void onEvent(String str, JSONObject jSONObject);

    @Override // com.bytedance.android.shopping.api.ligo.strategy.eventprocess.plugin.ILigoEventProcessPlugin
    public final String getRuleName() {
        return this.LIZ;
    }

    @Override // com.bytedance.android.shopping.api.ligo.strategy.eventprocess.plugin.ILigoEventProcessPlugin
    public final void onEventReceived(final String eventName, final JSONObject params) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!((List) this.LJ.getValue()).contains(eventName)) {
            return;
        }
        if (this.LIZJ) {
            LJFF.execute(new Runnable() { // from class: X.0lLF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.onEvent(eventName, params);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.sh.lig.str.eve7.plu.AbsLigoEventProcessPlugin$onEventReceived$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        ECExceptionMonitor.ensureNotReachHere(th);
                    }
                }
            });
            return;
        }
        try {
            onEvent(eventName, params);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.lig.str.eve7.plu.abs55", "oerec3", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
    }

    public AbsLigoEventProcessPlugin(String ruleName, ILigoDecisionHandler decisionHandler, boolean z) {
        Intrinsics.checkNotNullParameter(ruleName, "ruleName");
        Intrinsics.checkNotNullParameter(decisionHandler, "decisionHandler");
        this.LIZ = ruleName;
        this.LIZIZ = decisionHandler;
        this.LIZJ = z;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy((AbsLigoEventProcessPlugin$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AbsLigoEventProcessPlugin$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 7));
    }

    public static void LIZ(final AbsLigoEventProcessPlugin absLigoEventProcessPlugin, LigoDecisionDsl decision, LigoDecisionSchedulerDsl ligoDecisionSchedulerDsl, final Function0 function0, final Function0 function02, int i) {
        final Function0 function03 = null;
        if ((i & 2) != 0) {
            ligoDecisionSchedulerDsl = null;
        }
        if ((i & 4) != 0) {
            function0 = null;
        }
        if ((i & 8) != 0) {
            function02 = null;
        }
        absLigoEventProcessPlugin.getClass();
        Intrinsics.checkNotNullParameter(decision, "decision");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("execute action(rule=");
        sb.append(absLigoEventProcessPlugin.LIZ);
        sb.append("): ");
        sb.append(decision);
        sb.append(", scheduler=");
        sb.append(ligoDecisionSchedulerDsl);
        C1880990ywI.LIZIZ(StringBuilderCache.release(sb));
        InterfaceC624390OUg interfaceC624390OUgLIZ = C2236301CXx.LIZ(ligoDecisionSchedulerDsl, false, null);
        if (interfaceC624390OUgLIZ != null) {
            interfaceC624390OUgLIZ.LIZ(new ALambdaS321S0300000_48(absLigoEventProcessPlugin, decision, new ILigoDecisionCallback() { // from class: com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin$createCallback$1
                @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionCallback
                public final void onSuccess() {
                    C1880990ywI.LIZ(new ALambdaS858S0100000_27(absLigoEventProcessPlugin, 9));
                    Function0<Unit> function04 = function0;
                    if (function04 != null) {
                        function04.invoke();
                    }
                }

                @Override // com.bytedance.android.shopping.api.ligo.strategy.ILigoDecisionCallback
                public final void onFail(final int i2, final String str) {
                    if (i2 == 1) {
                        C1880990ywI.LIZ(new ALambdaS858S0100000_27(absLigoEventProcessPlugin, 8));
                        Function0<Unit> function04 = function03;
                        if (function04 != null) {
                            function04.invoke();
                            return;
                        }
                        return;
                    }
                    final AbsLigoEventProcessPlugin absLigoEventProcessPlugin2 = absLigoEventProcessPlugin;
                    C1880990ywI.LIZ(new Function0<String>() { // from class: com.bytedance.android.shopping.ligo.strategy.eventprocess.plugin.AbsLigoEventProcessPlugin$createCallback$1$onFail$2
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(0);
                        }

                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ String invoke() {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("..execute action fail! (rule=");
                            sb2.append(absLigoEventProcessPlugin2.LIZ);
                            sb2.append(", code=");
                            sb2.append(i2);
                            sb2.append(", msg=");
                            sb2.append(str);
                            sb2.append(')');
                            return StringBuilderCache.release(sb2);
                        }
                    });
                    Function0<Unit> function05 = function02;
                    if (function05 == null) {
                        return;
                    }
                    function05.invoke();
                }
            }, 0));
        }
    }
}
