package com.bytedance.minigame;

import android.content.Context;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.AbsentValue;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService;
import com.bytedance.minigame.webglgame.launch.UnityWebGLResLoader;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.tt.miniapp.jsbridge.JsRuntime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS109S1300000_11;
import kotlin.jvm.internal.ALambdaS187S0400000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpUnityGameSdkServiceImpl implements BdpUnityGameSdkService {
    public static final Companion Companion = new Companion();
    public static final String TAG = "BdpUnityGameSdkServiceImpl";
    public JsRuntime mUnityPreloadedJsRuntime;
    public final Lazy useLynxKrypton$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(250));
    public final Lazy useKryptonAB$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(249));
    public final Object mLoadUnityScriptLock = new Object();

    public static final class Companion {
    }

    private final boolean getUseKryptonAB() {
        return ((Boolean) this.useKryptonAB$delegate.getValue()).booleanValue();
    }

    private final boolean getUseLynxKrypton() {
        return ((Boolean) this.useLynxKrypton$delegate.getValue()).booleanValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0058, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual("helium", r2) == false) goto L14;
     */
    @Override // com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType getUnityWebGLEngineType() {
        /*
            r8 = this;
            java.lang.String r1 = "use_webgl2"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r7 = X.C472370IXo.LIZ(r1, r0)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            r6 = 1
            java.lang.Object[] r2 = new java.lang.Object[r6]
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "useWebGL2-->"
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r5 = 0
            r2[r5] = r0
            java.lang.String r3 = "BdpUnityGameSdkServiceImpl"
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r2)
            com.bytedance.minigame.webglgame.settings.StarkWebGLSettings r4 = com.bytedance.minigame.webglgame.settings.StarkWebGLSettings.INSTANCE
            com.bytedance.minigame.webglgame.config.StarkWebGLConfig r0 = r4.getWebGLConfig()
            r2 = 0
            if (r0 == 0) goto L5d
            java.lang.String r1 = r0.getEngine()
        L34:
            java.lang.String r0 = "krypton"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 != 0) goto L5a
            java.lang.String r0 = "useWebGL2"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r7, r0)
            boolean r0 = r7.booleanValue()
            if (r0 == 0) goto L5f
            com.bytedance.minigame.webglgame.config.StarkWebGLConfig r0 = r4.getWebGLConfig()
            if (r0 == 0) goto L52
            java.lang.String r2 = r0.getEngine()
        L52:
            java.lang.String r0 = "helium"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r2)
            if (r0 != 0) goto L5f
        L5a:
            com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType r0 = com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType.LYNX_KRYPTON
            return r0
        L5d:
            r1 = r2
            goto L34
        L5f:
            boolean r0 = r8.getUseKryptonAB()
            if (r0 == 0) goto L71
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "not webgl2, but use lynx krypton due to fall into AB"
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r1)
            com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType r0 = com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType.LYNX_KRYPTON
            return r0
        L71:
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "use HeliumEngine"
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.i(r3, r1)
            com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType r0 = com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType.HELIUM
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.minigame.BdpUnityGameSdkServiceImpl.getUnityWebGLEngineType():com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService
    public void checkUnityScriptLoadState(JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("current jsRuntime -->");
        sb.append(jsRuntime);
        sb.append(",cached jsRuntime -->");
        sb.append(this.mUnityPreloadedJsRuntime);
        BdpLogger.d(TAG, StringBuilderCache.release(sb));
        synchronized (this.mLoadUnityScriptLock) {
            JsRuntime jsRuntime2 = this.mUnityPreloadedJsRuntime;
            if (jsRuntime2 != null && !Intrinsics.areEqual(jsRuntime2, jsRuntime)) {
                this.mUnityPreloadedJsRuntime = null;
                BdpLogger.i(TAG, "reset unity preload state");
            }
        }
    }

    public final Chain<Throwable> startWebGLGamePreloaded(JsRuntime jsRuntime) {
        String message;
        Intrinsics.checkNotNull(jsRuntime, "null cannot be cast to non-null type com.minigame.merge.miniapp.jsbridge.TMGRuntime");
        TMGRuntime tMGRuntime = (TMGRuntime) jsRuntime;
        AbsentValue<Throwable>.Value<Throwable> value = tMGRuntime.LJJIIZ.getValue();
        if (value != null) {
            Object[] objArr = new Object[2];
            objArr[0] = "startWebGLGame already execute";
            Throwable v = value.getV();
            if (v != null) {
                message = v.getMessage();
            } else {
                message = null;
            }
            objArr[1] = message;
            BdpLogger.i(TAG, objArr);
            return Chain.Companion.simple(value.getV());
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        chainCreate.trace("startWebGLGamePreloaded");
        return chainCreate.joinIfAbsent(tMGRuntime.LJJIIZ, new ALambdaS948S0100000_11(jsRuntime, 227));
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService
    public void preloadUnityJsCore(Context context, JsRuntime jsRuntime) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        UnityWebGLResLoader.INSTANCE.preloadUnityJsCore(context, (TMGRuntime) jsRuntime);
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.unity.BdpUnityGameSdkService
    public Chain<Throwable> loadUnityGameScript(String entry, JsRuntime jsRuntime, Function0<Unit> jsCoreLoadSuccess) {
        Intrinsics.checkNotNullParameter(entry, "entry");
        Intrinsics.checkNotNullParameter(jsRuntime, "jsRuntime");
        Intrinsics.checkNotNullParameter(jsCoreLoadSuccess, "jsCoreLoadSuccess");
        TMGRuntime tMGRuntime = (TMGRuntime) jsRuntime;
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.trace("loadGameScript");
        chainCreate.runOnIO();
        chainCreate.lock(this.mLoadUnityScriptLock);
        Chain<Throwable> chainCertain = chainCreate.join(new ALambdaS109S1300000_11(entry, tMGRuntime, this, jsRuntime, 6)).certain(new ALambdaS187S0400000_11(tMGRuntime, (TMGRuntime) this, (BdpUnityGameSdkServiceImpl) jsRuntime, (JsRuntime) jsCoreLoadSuccess, (Function0<Unit>) 1));
        chainCertain.unlock(this.mLoadUnityScriptLock);
        return chainCertain;
    }
}
