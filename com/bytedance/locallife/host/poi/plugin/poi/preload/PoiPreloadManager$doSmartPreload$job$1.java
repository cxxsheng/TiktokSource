package com.bytedance.locallife.host.poi.plugin.poi.preload;

import X.C1903670zWs;
import android.app.Activity;
import com.ss.android.ugc.aweme.poi.bean.PreloadConfig;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager$doSmartPreload$job$1", f = "PoiPreloadManager.kt", i = {0, 0}, l = {520}, m = "invokeSuspend", n = {"cardPreloadConfig", "bizCode"}, s = {"L$0", "L$1"})
/* loaded from: classes32.dex */
public final class PoiPreloadManager$doSmartPreload$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Activity $activity;
    public final /* synthetic */ PreloadConfig $config;
    public final /* synthetic */ Map<String, String> $extraMobParams;
    public final /* synthetic */ boolean $pageStyleIsHalf;
    public final /* synthetic */ PoiBundle $poiBundle;
    public final /* synthetic */ C1903670zWs $preloadAssembler;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public Object L$5;
    public int label;
    public final /* synthetic */ PoiPreloadManager this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPreloadManager$doSmartPreload$job$1(PreloadConfig preloadConfig, PoiBundle poiBundle, C1903670zWs c1903670zWs, PoiPreloadManager poiPreloadManager, Map<String, String> map, Activity activity, boolean z, Continuation<? super PoiPreloadManager$doSmartPreload$job$1> continuation) {
        super(2, continuation);
        this.$config = preloadConfig;
        this.$poiBundle = poiBundle;
        this.$preloadAssembler = c1903670zWs;
        this.this$0 = poiPreloadManager;
        this.$extraMobParams = map;
        this.$activity = activity;
        this.$pageStyleIsHalf = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPreloadManager$doSmartPreload$job$1(this.$config, this.$poiBundle, this.$preloadAssembler, this.this$0, this.$extraMobParams, this.$activity, this.$pageStyleIsHalf, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:24:0x009b A[PHI: r4
      0x009b: PHI (r4v7 java.lang.String) = (r4v3 java.lang.String), (r4v8 java.lang.String) binds: [B:23:0x0099, B:21:0x0096] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r2v5, types: [T, kotlin.Pair] */
    /* JADX WARN: Type inference failed for: r2v8, types: [T, java.util.List] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r18) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 505
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.host.poi.plugin.poi.preload.PoiPreloadManager$doSmartPreload$job$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
