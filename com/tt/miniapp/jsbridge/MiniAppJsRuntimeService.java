package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.base.AbsPkgSource;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.unisus.uniservice.base_bundle.BaseBundleModel;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class MiniAppJsRuntimeService extends JsRuntimeService {
    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public JsRuntime getJsRuntime() {
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null) {
            return value.getV();
        }
        return null;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public boolean isWorkerInjectReady() {
        TMARuntime tMARuntime;
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        JsRuntime v = null;
        if (value != null) {
            v = value.getV();
        }
        if ((v instanceof TMARuntime) && (tMARuntime = (TMARuntime) v) != null) {
            return tMARuntime.isWorkerInjectReady();
        }
        return false;
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService, com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
        JsRuntime v;
        super.onDestroy();
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null && (v = value.getV()) != null) {
            v.release();
        } else {
            logInfo(getTAG(), "#JsRuntime destroy jsc is null");
        }
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public BaseBundleModel selectBaseBundle() {
        MiniAppBaseBundleManager.INSTANCE.getClass();
        if (((Boolean) MiniAppBaseBundleManager.LJIIIIZZ.getValue()).booleanValue()) {
            BaseBundleModel preloadBaseBundle = JsRuntimeCache.INSTANCE.getPreloadBaseBundle();
            if (preloadBaseBundle == null) {
                return MiniAppBaseBundleManager.LIZJ(getAppContext().getApplicationContext(), true);
            }
            return preloadBaseBundle;
        }
        return MiniAppBaseBundleManager.LIZJ(getAppContext().getApplicationContext(), true);
    }

    @Override // com.tt.miniapp.jsbridge.JsRuntimeService
    public Chain<JsRuntime> loadJsRuntime() {
        AbsentValue<JsRuntime>.Value<JsRuntime> value = getMJsRuntimeValue().getValue();
        if (value != null) {
            return Chain.Companion.simple(value.getV());
        }
        BaseBundleModel baseBundle = getBaseBundle();
        if (baseBundle != null && getHasInit() && !getAppContext().isDestroyed()) {
            Chain<MiniAppFileDao> chainLoadMiniAppFileDao = ((AbsPkgSource) getAppContext().getService(AbsPkgSource.class)).loadMiniAppFileDao();
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.onCPU();
            builder.priority(BdpTask.Priority.V_HIGH);
            chainLoadMiniAppFileDao.runOnAsync(builder);
            chainLoadMiniAppFileDao.trace("take js runtime");
            return chainLoadMiniAppFileDao.mapIfAbsent(getMJsRuntimeValue(), new ALambdaS587S0200000_11(this, baseBundle, 232)).map(new ALambdaS948S0100000_11(this, 566));
        }
        return Chain.Companion.create().map(new ALambdaS587S0200000_11(baseBundle, this, 231));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppJsRuntimeService(MiniAppContext appContext) {
        super(appContext);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
    }

    public final void reportJscPoint(final String str, final TMARuntime tMARuntime, final MiniAppFileDao miniAppFileDao) {
        final boolean zIsJscReady = tMARuntime.isJscReady();
        final boolean zIsIndustrySdkReady = tMARuntime.isIndustrySdkReady();
        Chain<Event> chainJscReady = tMARuntime.jscReady();
        chainJscReady.postOnCPU();
        chainJscReady.lock(tMARuntime);
        Chain<N> chainCertain = chainJscReady.certain(new Function3<Flow, Event, Throwable, Throwable>() { // from class: com.tt.miniapp.jsbridge.MiniAppJsRuntimeService.reportJscPoint.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r11v1, types: [java.lang.Throwable] */
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Throwable invoke(Flow flow, Event event, Throwable th) {
                Flow certain = flow;
                Event event2 = event;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (event2 == null) {
                    event2 = th2;
                }
                if (event2 == null) {
                    ((PageTimeline) this.getAppContext().getService(PageTimeline.class)).jscReady(str, tMARuntime.getJscCreateInfo(), tMARuntime.newPdfPkgInfo.get(miniAppFileDao.cachePkgId), zIsJscReady, zIsIndustrySdkReady, tMARuntime.isLynxMergeRuntime());
                }
                return event2;
            }
        });
        chainCertain.unlock(tMARuntime);
        chainCertain.start();
    }
}
