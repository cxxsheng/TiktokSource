package com.ss.android.ugc.aweme.memories.utils;

import X.C2317371Fga;
import X.C761090Tma;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.memories.utils.AnnualMemoryDataUtil$preloadRemoteVideo$1$2", f = "AnnualMemoryDataUtil.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class AnnualMemoryDataUtil$preloadRemoteVideo$1$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<String> $models;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnualMemoryDataUtil$preloadRemoteVideo$1$2(List<String> list, Continuation<? super AnnualMemoryDataUtil$preloadRemoteVideo$1$2> continuation) {
        super(2, continuation);
        this.$models = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AnnualMemoryDataUtil$preloadRemoteVideo$1$2(this.$models, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String[] strArr;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C2317371Fga.LIZLLL(true);
            if (!DownloadableModelSupport.isInitialized()) {
                C761090Tma.LIZJ.LJIIJ("[preFetch] not init ep!");
                return Unit.INSTANCE;
            }
            final long jCurrentTimeMillis = System.currentTimeMillis();
            DownloadableModelSupport downloadableModelSupport = DownloadableModelSupport.getInstance();
            List<String> list = this.$models;
            if (list == null || (strArr = (String[]) list.toArray(new String[0])) == null) {
                strArr = new String[0];
            }
            downloadableModelSupport.fetchResourcesWithModelNames(0, strArr, new FetchResourcesListener() { // from class: X.0LGk
                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onSuccess() {
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C1776240wDL c1776240wDL = C1776240wDL.LIZJ;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("[preFetch] fetch success! cost:");
                    sb.append(jCurrentTimeMillis2);
                    c1776240wDL.LJIIJ(StringBuilderCache.release(sb));
                }

                @Override // com.ss.android.ugc.effectmanager.algorithm.FetchResourcesListener
                public final void onFailed(Exception exc) {
                    C761090Tma.LIZJ.LJI("[preFetch]", exc);
                }
            });
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
