package com.bytedance.minigame.merge.app.minigame.live.module.custom;

import X.C475030IdG;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.cpapi.apt.api.miniGame.builder.OnGameLiveStateChangedApiInvokeParamBuilder;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class GLiveGameCustomHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public volatile IApiRuntimeBase mCallbackRuntime;
    public volatile IApiRuntimeBase mCurrentRuntime;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final void onLiveStarted() {
        IApiRuntimeBase iApiRuntimeBase = this.mCurrentRuntime;
        IApiRuntimeBase iApiRuntimeBase2 = this.mCallbackRuntime;
        if (iApiRuntimeBase != null && iApiRuntimeBase2 != null) {
            BdpLogger.i("GLive.client.m.custom.api", "notify game:onLiveStarted");
            OnGameLiveStateChangedApiInvokeParamBuilder onGameLiveStateChangedApiInvokeParamBuilderCreate = OnGameLiveStateChangedApiInvokeParamBuilder.create();
            Intrinsics.checkNotNullExpressionValue(onGameLiveStateChangedApiInvokeParamBuilderCreate, "create()");
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            onGameLiveStateChangedApiInvokeParamBuilderCreate.state("started");
            onGameLiveStateChangedApiInvokeParamBuilderCreate.data(null);
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameLiveStateChangedApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.state(com.bytedan…ARTED).data(null).build()");
            iApiRuntimeBase2.handleApiInvoke(companion.create(iApiRuntimeBase, "onGameLiveStateChanged", bdpCpApiInvokeParamBuild).build());
        }
    }

    public final void onLiveStopped() {
        IApiRuntimeBase iApiRuntimeBase = this.mCurrentRuntime;
        IApiRuntimeBase iApiRuntimeBase2 = this.mCallbackRuntime;
        this.mCurrentRuntime = null;
        this.mCallbackRuntime = null;
        if (iApiRuntimeBase != null && iApiRuntimeBase2 != null) {
            BdpLogger.i("GLive.client.m.custom.api", "notify game:onLiveStopped");
            OnGameLiveStateChangedApiInvokeParamBuilder onGameLiveStateChangedApiInvokeParamBuilderCreate = OnGameLiveStateChangedApiInvokeParamBuilder.create();
            Intrinsics.checkNotNullExpressionValue(onGameLiveStateChangedApiInvokeParamBuilderCreate, "create()");
            ApiInvokeInfo.Builder.Companion companion = ApiInvokeInfo.Builder.Companion;
            onGameLiveStateChangedApiInvokeParamBuilderCreate.state("stopped");
            onGameLiveStateChangedApiInvokeParamBuilderCreate.data(null);
            BdpCpApiInvokeParam bdpCpApiInvokeParamBuild = onGameLiveStateChangedApiInvokeParamBuilderCreate.build();
            Intrinsics.checkNotNullExpressionValue(bdpCpApiInvokeParamBuild, "output.state(com.bytedan…OPPED).data(null).build()");
            iApiRuntimeBase2.handleApiInvoke(companion.create(iApiRuntimeBase, "onGameLiveStateChanged", bdpCpApiInvokeParamBuild).build());
        }
    }

    public GLiveGameCustomHelper(GameLiveServiceImpl service, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
    }

    public final void operateGameLive(IApiRuntimeBase currentRuntime, IApiRuntimeBase callbackRuntime, String operate, Function2<? super Integer, ? super Boolean, Unit> onResult) {
        Intrinsics.checkNotNullParameter(currentRuntime, "currentRuntime");
        Intrinsics.checkNotNullParameter(callbackRuntime, "callbackRuntime");
        Intrinsics.checkNotNullParameter(operate, "operate");
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        if (!this.service.isLiveAllowed$minigame_ext_live_stream_release()) {
            onResult.invoke(21101, Boolean.valueOf(this.service.isLiving()));
            StringBuilder sb = StringBuilderCache.get();
            sb.append("operate(");
            sb.append(operate);
            sb.append(") failed:game unsupported live");
            BdpLogger.d("GLive.client.m.custom.api", StringBuilderCache.release(sb));
            return;
        }
        if (Intrinsics.areEqual("query", operate)) {
            onResult.invoke(0, Boolean.valueOf(this.service.isLiving()));
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("operate(");
            sb2.append(operate);
            sb2.append(") succeed:");
            sb2.append(this.service.isLiving());
            BdpLogger.d("GLive.client.m.custom.api", StringBuilderCache.release(sb2));
            return;
        }
        if (!(Intrinsics.areEqual("start", operate) ^ this.service.isLiving())) {
            onResult.invoke(21103, Boolean.valueOf(this.service.isLiving()));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("soperate(");
            sb3.append(operate);
            sb3.append(") failed:useless");
            BdpLogger.d("GLive.client.m.custom.api", StringBuilderCache.release(sb3));
            return;
        }
        if (TimeMeter.nowDiff(C475030IdG.LIZ) > PageSessionHandleDelay.DEFAULT) {
            onResult.invoke(21102, Boolean.valueOf(this.service.isLiving()));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("operate(");
            sb4.append(operate);
            sb4.append(") failed:non-manual");
            BdpLogger.d("GLive.client.m.custom.api", StringBuilderCache.release(sb4));
            return;
        }
        this.mCallbackRuntime = callbackRuntime;
        this.mCurrentRuntime = currentRuntime;
        BdpPool.runOnMain(new ALambdaS140S1200000_11(this, (GLiveGameCustomHelper) operate, (String) onResult, (Function2<? super Integer, ? super Boolean, Unit>) 9));
    }
}
