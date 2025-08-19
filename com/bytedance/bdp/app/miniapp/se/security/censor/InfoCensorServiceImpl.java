package com.bytedance.bdp.app.miniapp.se.security.censor;

import X.C2227451Bzw;
import X.C476860IgD;
import X.C476870IgE;
import X.C476880IgF;
import X.C780620Ucz;
import X.InterfaceC2227461Bzx;
import androidx.lifecycle.Lifecycle;
import com.bytedance.bdp.app.miniapp.business.security.censor.InfoCensorService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.netapi.apt.commonBasic.service.AbsInfoCensorRequester;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS345S0000000_47;
import kotlin.jvm.internal.ALambdaS622S0200000_47;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS983S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class InfoCensorServiceImpl extends InfoCensorService {
    public static final C2227451Bzw Companion = new C2227451Bzw();
    public static final Lazy<ConcurrentHashMap<String, InterfaceC2227461Bzx>> listenerMap$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS345S0000000_47.get$arr$(27));
    public final AtomicInteger a;
    public final Lazy b;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        super.onDestroy();
        if (this.a.get() != 0) {
            BdpPool.cancelTask(this.a.get());
            this.a.set(0);
        }
        Companion.getClass();
        C2227451Bzw.LIZ().clear();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InfoCensorServiceImpl(BdpAppContext bdpAppContext) {
        super(bdpAppContext);
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        this.a = new AtomicInteger();
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(bdpAppContext, 224));
    }

    public final void loopGetCensorResult(final long j) {
        if (getAppContext().isDestroyed()) {
            BdpLogger.i("InfoCensorServiceImpl", "loopGetCensorResult:canceled, app destroyed!");
            return;
        }
        Companion.getClass();
        if (C2227451Bzw.LIZ().isEmpty()) {
            BdpLogger.i("InfoCensorServiceImpl", "loopGetCensorResult:canceled, no listener");
            return;
        }
        if (this.a.get() != 0) {
            BdpPool.cancelTask(this.a.get());
            this.a.set(0);
        }
        if (j <= 0) {
            BdpLogger.i("InfoCensorServiceImpl", "loopGetCensorResult:canceled, interval valid!");
        } else {
            this.a.set(BdpPool.postLogic(j, new Runnable() { // from class: X.1Bzy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.delayGetCensorResult(j);
                }
            }));
        }
    }

    public final void delayGetCensorResult(long j) {
        if (getAppContext().isDestroyed()) {
            BdpLogger.i("InfoCensorServiceImpl", "delayGetCensorResult:canceled, app destroyed!");
            return;
        }
        if (getAppContext().getLifecycle().getCurrentState() != Lifecycle.State.RESUMED) {
            BdpLogger.i("InfoCensorServiceImpl", "delayGetCensorResult:canceled, app stopped, retry!");
            loopGetCensorResult(j);
            return;
        }
        Companion.getClass();
        if (C2227451Bzw.LIZ().isEmpty()) {
            BdpLogger.i("InfoCensorServiceImpl", "delayGetCensorResult:canceled, no listener");
            return;
        }
        AbsInfoCensorRequester absInfoCensorRequester = (AbsInfoCensorRequester) this.b.getValue();
        Enumeration enumerationKeys = C2227451Bzw.LIZ().keys();
        Intrinsics.checkNotNullExpressionValue(enumerationKeys, "listenerMap.keys()");
        ArrayList list = Collections.list(enumerationKeys);
        Intrinsics.checkNotNullExpressionValue(list, "list(...)");
        absInfoCensorRequester.LIZ(new C476870IgE(new C476860IgD(list))).map(new ALambdaS983S0100000_47(this, 2)).start();
    }

    @Override // com.bytedance.bdp.app.miniapp.business.security.censor.InfoCensorService
    public void censorInfo(InfoCensorService.Companion.CensorScene scene, List<String> list, List<String> list2, InterfaceC2227461Bzx listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        AbsInfoCensorRequester absInfoCensorRequester = (AbsInfoCensorRequester) this.b.getValue();
        C780620Ucz c780620Ucz = new C780620Ucz(scene.getScene());
        c780620Ucz.LIZJ = list;
        c780620Ucz.LIZIZ = list2;
        absInfoCensorRequester.LIZIZ(new C476880IgF(c780620Ucz)).map(new ALambdaS622S0200000_47(listener, this, 0)).start();
    }

    public final void callbackLoopResult(InterfaceC2227461Bzx interfaceC2227461Bzx, long j, List<String> list, List<String> list2, String str) {
        if (j == 1) {
            interfaceC2227461Bzx.onSuccess(list, list2, str);
            return;
        }
        if (j == 2) {
            interfaceC2227461Bzx.onFail(str);
        } else {
            if (j == 0) {
                return;
            }
            if (j == 3) {
                interfaceC2227461Bzx.onCensorError(str);
            } else {
                interfaceC2227461Bzx.onFail(str);
            }
        }
    }
}
