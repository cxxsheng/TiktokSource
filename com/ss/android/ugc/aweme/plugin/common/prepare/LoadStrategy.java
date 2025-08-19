package com.ss.android.ugc.aweme.plugin.common.prepare;

import X.AbstractC2318991FjC;
import X.AbstractC2319081FjL;
import X.C2319051FjI;
import X.C2319091FjM;
import X.C2319101FjN;
import X.InterfaceC1301270jrG;
import X.InterfaceC1301460jrZ;
import X.InterfaceC2318981FjB;
import X.InterfaceC2319181FjV;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.plugin.trace.IPluginTraceService;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadFailCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.plugin.common.service.IPluginEntrance;
import com.ss.android.ugc.aweme.plugin.common.trace.PluginTraceService;
import com.ss.android.ugc.aweme.plugin.common.util.PluginLogger;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class LoadStrategy {
    public final String LIZ;
    public final List<String> LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final InterfaceC2319181FjV LJFF;
    public final InterfaceC1301270jrG LJI;
    public final boolean LJII;
    public volatile boolean LJIIIIZZ;
    public final Executor LJIIIZ;
    public final Executor LJIIJ;
    public final List<PluginLoadSuccessCallback> LJIIJJI;
    public final List<PluginLoadFailCallback> LJIIL;
    public final String LJIILIIL;
    public final InterfaceC2318981FjB<AbstractC2319081FjL> LJIILJJIL;
    public final Lazy LJIILL;

    public final List<String> LIZ() {
        return (List) this.LJIILL.getValue();
    }

    public final void LJ() {
        try {
            Iterator it = ((ArrayList) this.LJIIJJI).iterator();
            while (it.hasNext()) {
                ((PluginLoadSuccessCallback) it.next()).onSuccess(this.LIZLLL);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.plu.com.prepare.LoadStrategy", "tryNotifySuccess", "java/lang/Exception", ProfileManager.VERSION);
            LIZIZ(-5, null, null, e);
        }
    }

    public final void LIZLLL(final boolean z) {
        this.LJIILJJIL.LIZIZ(new C2319101FjN(z), false);
        if (this.LJIIIIZZ) {
            return;
        }
        synchronized (this) {
            if (this.LJIIIIZZ) {
                return;
            }
            this.LJIIIIZZ = true;
            String str = this.LJIILIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZLLL);
            sb.append("] onSuccess: callbackScheduler execute");
            PluginLogger.LIZLLL(str, StringBuilderCache.release(sb));
            this.LJIIJ.execute(new Runnable() { // from class: X.1FjF
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str2 = this.a.LJIILIIL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(this.a.LIZLLL);
                    sb2.append("] onSuccess: really execute");
                    PluginLogger.LIZLLL(str2, StringBuilderCache.release(sb2));
                    this.a.LJIILJJIL.LIZIZ(new C2319111FjO(z), false);
                    this.a.LJ();
                }
            });
        }
    }

    public final void LIZIZ(final int i, final String str, final Integer num, final Throwable th) {
        final String string;
        final String message;
        InterfaceC2318981FjB<AbstractC2319081FjL> interfaceC2318981FjB = this.LJIILJJIL;
        final String strValueOf = String.valueOf(i);
        if (num == null || (string = num.toString()) == null) {
            string = "";
        }
        if (th == null || (message = th.getMessage()) == null) {
            message = "";
        }
        interfaceC2318981FjB.LIZIZ(new AbstractC2319081FjL(strValueOf, string, message) { // from class: X.1FjK

            @SerializedName(MiPushCommandMessage.KEY_REASON)
            @Expose
            public final String LIZIZ;

            @SerializedName("internal_reason")
            @Expose
            public final String LIZJ;

            @SerializedName("error_msg")
            @Expose
            public final String LIZLLL;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(6);
                Intrinsics.checkNotNullParameter(strValueOf, "reason");
                Intrinsics.checkNotNullParameter(string, "internalReason");
                Intrinsics.checkNotNullParameter(message, "errorMsg");
                this.LIZIZ = strValueOf;
                this.LIZJ = string;
                this.LIZLLL = message;
            }
        }, false);
        InterfaceC2319181FjV interfaceC2319181FjV = this.LJFF;
        if (interfaceC2319181FjV != null) {
            interfaceC2319181FjV.LIZ(i);
        }
        if (this.LJIIIIZZ) {
            return;
        }
        synchronized (this) {
            if (this.LJIIIIZZ) {
                return;
            }
            this.LJIIIIZZ = true;
            String str2 = this.LJIILIIL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('[');
            sb.append(this.LIZLLL);
            sb.append("] onFail: callbackScheduler execute");
            PluginLogger.LIZLLL(str2, StringBuilderCache.release(sb));
            this.LJIIJ.execute(new Runnable() { // from class: X.1F8D
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String str3 = this.a.LJIILIIL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append('[');
                    sb2.append(this.a.LIZLLL);
                    sb2.append("] onFail: really execute");
                    PluginLogger.LIZLLL(str3, StringBuilderCache.release(sb2));
                    Iterator it = ((ArrayList) this.a.LJIIL).iterator();
                    while (it.hasNext()) {
                        PluginLoadFailCallback pluginLoadFailCallback = (PluginLoadFailCallback) it.next();
                        pluginLoadFailCallback.onFail(this.a.LIZLLL, i);
                        pluginLoadFailCallback.onInternalFail(str, num, th);
                    }
                }
            });
        }
    }

    public LoadStrategy(String pkgName, List<String> list, C2319051FjI builder, final boolean z, String track) {
        InterfaceC2319181FjV interfaceC2319181FjVLIZ;
        IPluginTraceService iPluginTraceServiceLIZIZ;
        InterfaceC1301460jrZ interfaceC1301460jrZ;
        Intrinsics.checkNotNullParameter(pkgName, "pkgName");
        Intrinsics.checkNotNullParameter(builder, "builder");
        Intrinsics.checkNotNullParameter(track, "track");
        this.LIZ = pkgName;
        this.LIZIZ = list;
        this.LIZJ = z;
        this.LIZLLL = track;
        this.LJIILIIL = "plugin/call";
        final int i = builder.LIZJ;
        if (i == 0) {
            if (z) {
                i = 4;
            } else {
                i = 1;
            }
        }
        this.LJ = i;
        if (z && (interfaceC1301460jrZ = builder.LIZIZ) != null) {
            interfaceC2319181FjVLIZ = interfaceC1301460jrZ.LIZ();
        } else {
            interfaceC2319181FjVLIZ = null;
        }
        this.LJFF = interfaceC2319181FjVLIZ;
        IPluginEntrance.LIZ.getClass();
        this.LJI = C2319091FjM.LIZ().LIZIZ(this);
        this.LJII = builder.LJIIIIZZ;
        this.LJIIJJI = builder.LIZLLL;
        this.LJIIL = builder.LJ;
        Executor iOExecutor = builder.LJFF;
        if (iOExecutor == null) {
            iOExecutor = ThreadPoolHelper.getIOExecutor();
            Intrinsics.checkNotNullExpressionValue(iOExecutor, "getIOExecutor(...)");
        }
        this.LJIIIZ = iOExecutor;
        Executor executor = builder.LJI;
        this.LJIIJ = executor != null ? executor : iOExecutor;
        AbstractC2318991FjC<AbstractC2319081FjL> abstractC2318991FjC = new AbstractC2318991FjC<AbstractC2319081FjL>(i, z) { // from class: X.1FjJ

            @SerializedName("update_method")
            @Expose
            public final int LIZJ;

            @SerializedName("immediately")
            @Expose
            public final boolean LIZLLL;

            {
                super("call", "plugin_call_state");
                this.LIZJ = i;
                this.LIZLLL = z;
            }
        };
        Boolean bool = Boolean.TRUE;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPluginTraceService.class, false);
        if (serviceFromMap != null) {
            iPluginTraceServiceLIZIZ = (IPluginTraceService) serviceFromMap;
        } else {
            iPluginTraceServiceLIZIZ = PluginTraceService.LIZIZ();
        }
        this.LJIILJJIL = iPluginTraceServiceLIZIZ.LIZ(abstractC2318991FjC, track, bool);
        this.LJIILL = LazyKt__LazyJVMKt.lazy(new ALambdaS878S0100000_47(this, 196));
    }
}
