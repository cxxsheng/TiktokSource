package com.bytedance.bdp.app.miniapp.anniex.runtime;

import X.C0IYF;
import X.InterfaceC2292721Ehv;
import X.InterfaceC490160J3z;
import android.content.Context;
import com.bytedance.bdp.app.miniapp.anniex.AnnieContainerContextService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.he.jsbinding.JsEngine;
import com.lynx.tasm.LynxBackgroundRuntime;
import com.lynx.tasm.LynxBackgroundRuntimeOptions;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.tt.miniapp.jsbridge.TMARuntime;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class TMALynxBackgroundRuntime extends TMARuntime implements InterfaceC490160J3z, InterfaceC2292721Ehv {
    public static volatile int LJIIIIZZ = 1;
    public final LynxBackgroundRuntimeOptions LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final LynxBackgroundRuntime LJ;
    public final int LJFF;
    public volatile boolean LJI;
    public final String LJII;

    @Override // X.InterfaceC490160J3z
    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
    }

    @Override // X.InterfaceC490160J3z
    public final void destroy() {
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void setupThread() {
    }

    @Override // X.InterfaceC490160J3z
    public final String LIZIZ() {
        return this.LIZIZ;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final String getMJscPortIdStr() {
        return this.LJII;
    }

    @Override // X.InterfaceC490160J3z
    public final LynxBackgroundRuntimeOptions getOptions() {
        return this.LIZ;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime, X.InterfaceC490160J3z
    public final boolean isLynxMergeRuntime() {
        return this.LIZLLL;
    }

    @Override // com.tt.miniapp.jsbridge.TMARuntime
    public final void loadLynxCoreIfNeeded() {
        if (!this.LJI) {
            this.LJ.transitionToFullRuntime();
            this.LJI = true;
        }
    }

    @Override // X.InterfaceC2292721Ehv
    public final void onRuntimeDetach() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRuntimeDetach: ");
        sb.append(hashCode());
        sb.append(' ');
        BdpLogger.i("TMALynxBackgroundRuntime", StringBuilderCache.release(sb));
        cleanup();
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntime
    public final void stopThread() {
        BdpAppContext appContext = getAppContext();
        if (appContext != null) {
            Chain<N> map = ((AnnieContainerContextService) appContext.getService(AnnieContainerContextService.class)).waitForAllLynxViewDestroy().map(new ALambdaS948S0100000_11(this, 74));
            map.postOnCPU(5000L);
            map.map(new ALambdaS948S0100000_11(this, 75)).start();
            return;
        }
        this.LJ.destroy();
    }

    @Override // X.InterfaceC2292721Ehv
    public final void onRuntimeAttach(long j) throws SecurityException, IllegalArgumentException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRuntimeAttach: ");
        sb.append(this.LJFF);
        sb.append(" nativeNapiEnvPtr: ");
        sb.append(j);
        sb.append(' ');
        sb.append(ThreadMethodProxy.currentThread().getName());
        sb.append(", dur: ");
        sb.append(jCurrentTimeMillis - getJscCreateInfo().getJsCoreStartTs());
        BdpLogger.i("TMALynxBackgroundRuntime", StringBuilderCache.release(sb));
        boolean zCheckNapiTypeIsV8 = JsEngine.checkNapiTypeIsV8(j);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onRuntimeAttach: check ");
        sb2.append(zCheckNapiTypeIsV8);
        BdpLogger.i("TMALynxBackgroundRuntime", StringBuilderCache.release(sb2));
        if (!zCheckNapiTypeIsV8) {
            getMJscLoadValue().setError(new Throwable("merge runtime napi is not v8"));
            return;
        }
        setup(new JsEngine(j));
        setMJsThread(ThreadMethodProxy.currentThread());
        if (this.LIZJ) {
            BdpLogger.i("TMALynxBackgroundRuntime", "onRuntimeAttach: transitionToFullRuntime");
            this.LJ.transitionToFullRuntime();
            this.LJI = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TMALynxBackgroundRuntime(Context context, LynxBackgroundRuntimeOptions options, BaseBundleModel baseBundle, String lynxGroupID, boolean z, boolean z2, boolean z3) {
        super(context, baseBundle, z, z2, TMARuntime.JsRuntimeType.NORMAL);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(options, "options");
        Intrinsics.checkNotNullParameter(baseBundle, "baseBundle");
        Intrinsics.checkNotNullParameter(lynxGroupID, "lynxGroupID");
        this.LIZ = options;
        this.LIZIZ = lynxGroupID;
        this.LIZJ = z3;
        this.LIZLLL = true;
        baseBundle.getBaseBundleModel().getVersionInfo().getUpdateVersionInt();
        int i = LJIIIIZZ;
        LJIIIIZZ = i + 1;
        this.LJFF = i;
        getJscCreateInfo().setLynxRuntimeCreateTs(System.currentTimeMillis());
        LynxBackgroundRuntime lynxBackgroundRuntime = new LynxBackgroundRuntime(context, this.LIZ);
        lynxBackgroundRuntime.addLynxBackgroundRuntimeClient(C0IYF.LIZ);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("create LynxBackgroundRuntime: ");
        sb.append(i);
        sb.append(",  lynxGroupId: ");
        sb.append(lynxGroupID);
        BdpLogger.i("TMALynxBackgroundRuntime", StringBuilderCache.release(sb));
        lynxBackgroundRuntime.addRuntimeLifecycleListener(this);
        this.LJ = lynxBackgroundRuntime;
        System.currentTimeMillis();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("lynx_jsc:");
        sb2.append(this.jscPortId);
        this.LJII = StringBuilderCache.release(sb2);
    }
}
