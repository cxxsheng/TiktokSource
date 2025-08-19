package com.ss.android.ugc.aweme.homepage.combine.data;

import X.C0AAJ;
import X.C790860UtV;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineApi;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.android.ugc.quota.IBDNetworkTagContextProvider;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "com.ss.android.ugc.aweme.homepage.combine.data.HomeCombineApi$fetchData$2", f = "HomeCombineApi.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class HomeCombineApi$fetchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ Map<String, C0AAJ> $params;
    public final /* synthetic */ IBDNetworkTagContextProvider $provider;
    public final /* synthetic */ String $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeCombineApi$fetchData$2(String str, Map<String, C0AAJ> map, IBDNetworkTagContextProvider iBDNetworkTagContextProvider, Continuation<? super HomeCombineApi$fetchData$2> continuation) {
        super(2, continuation);
        this.$scene = str;
        this.$params = map;
        this.$provider = iBDNetworkTagContextProvider;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeCombineApi$fetchData$2(this.$scene, this.$params, this.$provider, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            String str = this.$scene;
            Map<String, C0AAJ> map = this.$params;
            IBDNetworkTagContextProvider iBDNetworkTagContextProvider = this.$provider;
            this.label = 1;
            C790860UtV c790860UtV = C790860UtV.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("postHomeCombineData in ");
            sb.append(ThreadMethodProxy.currentThread().getName());
            c790860UtV.LIZLLL("HomeCombineApi", StringBuilderCache.release(sb));
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("https://");
            sb2.append("aweme.snssdk.com");
            HomeCombineApi.Api api = (HomeCombineApi.Api) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb2)).build().create(HomeCombineApi.Api.class);
            String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(iBDNetworkTagContextProvider).second;
            Intrinsics.checkNotNull(str2);
            Deferred<String> deferredPostHomeCombineData = api.postHomeCombineData(str2, str, map);
            deferredPostHomeCombineData.start();
            obj = deferredPostHomeCombineData.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
