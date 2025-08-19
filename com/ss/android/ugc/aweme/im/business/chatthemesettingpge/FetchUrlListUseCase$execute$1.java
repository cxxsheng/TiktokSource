package com.ss.android.ugc.aweme.im.business.chatthemesettingpge;

import X.C408980Fu1;
import X.C549830Lac;
import java.util.List;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.FlowCollector;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchUrlListUseCase$execute$1", f = "ChatThemeDataUseCase.kt", i = {1, 1, 1, 1}, l = {229, 463, 255}, m = "invokeSuspend", n = {"$this$flow", "results", "parameters", "$completion$iv"}, s = {"L$0", "L$1", "L$3", "L$4"})
/* loaded from: classes6.dex */
public final class FetchUrlListUseCase$execute$1 extends SuspendLambda implements Function2<FlowCollector<? super Result<? extends List<? extends C408980Fu1>>>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ List<C549830Lac> $parameters;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public Object L$4;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FetchUrlListUseCase$execute$1(List<C549830Lac> list, Continuation<? super FetchUrlListUseCase$execute$1> continuation) {
        super(2, continuation);
        this.$parameters = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        FetchUrlListUseCase$execute$1 fetchUrlListUseCase$execute$1 = new FetchUrlListUseCase$execute$1(this.$parameters, continuation);
        fetchUrlListUseCase$execute$1.L$0 = obj;
        return fetchUrlListUseCase$execute$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super Result<? extends List<? extends C408980Fu1>>> flowCollector, Continuation<? super Unit> continuation) {
        return invoke2((FlowCollector<? super Result<? extends List<C408980Fu1>>>) flowCollector, continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(FlowCollector<? super Result<? extends List<C408980Fu1>>> flowCollector, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Code restructure failed: missing block: B:37:0x00f0, code lost:
    
        if (r13 != r6) goto L27;
     */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x00e0 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00ff  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:18:0x0073 -> B:30:0x00fb). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0079 -> B:30:0x00fb). Please report as a decompilation issue!!! */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 287
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.business.chatthemesettingpge.FetchUrlListUseCase$execute$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
