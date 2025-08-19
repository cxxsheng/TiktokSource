package com.ss.android.ugc.aweme.pizza_impl.data;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.IRetrofitFactory;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.homepage.touch.ab.MsgReachOptimizeLinkAB;
import com.ss.android.ugc.aweme.pizza_impl.net.GlobalComponentsApi;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.pizza_impl.data.PzConfigDataRemoteSource$fetchData$2", f = "PzConfigDataRemoteSource.kt", i = {}, l = {15}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PzConfigDataRemoteSource$fetchData$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super String>, Object> {
    public final /* synthetic */ Map<String, Object> $params;
    public final /* synthetic */ String $scene;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PzConfigDataRemoteSource$fetchData$2(Map<String, ? extends Object> map, String str, Continuation<? super PzConfigDataRemoteSource$fetchData$2> continuation) {
        super(2, continuation);
        this.$params = map;
        this.$scene = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PzConfigDataRemoteSource$fetchData$2(this.$params, this.$scene, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super String> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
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
            Map<String, Object> map = this.$params;
            String str = null;
            if (map != null) {
                obj2 = map.get("domain_data_hash");
            } else {
                obj2 = null;
            }
            if (obj2 instanceof String) {
                str = (String) obj2;
            }
            String str2 = "";
            if (str == null) {
                str = "";
            }
            final String str3 = this.$scene;
            this.label = 1;
            IRetrofitFactory iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("https://");
            sb.append("aweme.snssdk.com");
            GlobalComponentsApi.Api api = (GlobalComponentsApi.Api) iRetrofitFactoryCreateIRetrofitFactorybyMonsterPlugin.createBuilder(StringBuilderCache.release(sb)).build().create(GlobalComponentsApi.Api.class);
            boolean zLIZ = MsgReachOptimizeLinkAB.LIZ();
            try {
                Object second = BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.pizza_impl.net.GlobalComponentsApi$fetchGlobalComponents$req$1
                    @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                    public final int triggerType() {
                        return Intrinsics.areEqual(str3, "account_changed") ? 1 : 0;
                    }
                }).second;
                Intrinsics.checkNotNullExpressionValue(second, "second");
                str2 = (String) second;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.piz.ne.glo22", "gretag", "java/lang/Exception", ProfileManager.VERSION);
            }
            Deferred<String> globalComponentsAsync = api.getGlobalComponentsAsync(str2, "v2", str, zLIZ ? 1 : 0);
            globalComponentsAsync.start();
            obj = globalComponentsAsync.await(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
