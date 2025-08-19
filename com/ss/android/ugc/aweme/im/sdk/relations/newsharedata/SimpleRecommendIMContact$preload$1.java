package com.ss.android.ugc.aweme.im.sdk.relations.newsharedata;

import X.C0FQF;
import X.C0FRT;
import X.C1855070yGU;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.parser.ShareIMContactConfigParser;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.Collection;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.relations.newsharedata.SimpleRecommendIMContact$preload$1", f = "SimpleRecommendIMContact.kt", i = {0, 0}, l = {151}, m = "invokeSuspend", n = {"monitotr", "startTime"}, s = {"L$0", "J$0"})
/* loaded from: classes54.dex */
public final class SimpleRecommendIMContact$preload$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public long J$0;
    public Object L$0;
    public int label;

    public SimpleRecommendIMContact$preload$1(Continuation<? super SimpleRecommendIMContact$preload$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SimpleRecommendIMContact$preload$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C0FQF c0fqf;
        long jCurrentTimeMillis;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                jCurrentTimeMillis = this.J$0;
                c0fqf = (C0FQF) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            c0fqf = new C0FQF("SimpleRecommendIMContact", "preload");
            c0fqf.LIZ();
            if (SimpleRecommendIMContact.LIZ()) {
                jCurrentTimeMillis = System.currentTimeMillis();
                RelationFilterParams relationFilterParams = new RelationFilterParams(1, false);
                relationFilterParams.LJFF = false;
                relationFilterParams.LJI = true;
                relationFilterParams.LJIJJ = false;
                relationFilterParams.LJJIIZ = C1855070yGU.LIZIZ.LIZJ().LJIIL(C0FRT.LIZ);
                relationFilterParams.LJJIFFI = true;
                ShareIMContactConfigParser shareIMContactConfigParser = new ShareIMContactConfigParser(ShareConfigRepo.LJII(relationFilterParams, 30000, false, ""));
                this.L$0 = c0fqf;
                this.J$0 = jCurrentTimeMillis;
                this.label = 1;
                obj = shareIMContactConfigParser.LIZIZ(25, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        c0fqf.LIZIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt__IterablesKt.flatten((Iterable) obj)).size());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load share list: preload, 耗时");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append("ms");
        IMLog.LIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }
}
