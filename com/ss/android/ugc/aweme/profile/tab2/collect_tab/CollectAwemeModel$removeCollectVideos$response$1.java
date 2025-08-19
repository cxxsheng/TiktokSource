package com.ss.android.ugc.aweme.profile.tab2.collect_tab;

import X.C084A;
import X.C09H3;
import com.ss.android.ugc.aweme.profile.tab.api.CollectAwemeRepo;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectAwemeModel$removeCollectVideos$response$1", f = "CollectAwemeModel.kt", i = {}, l = {295}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CollectAwemeModel$removeCollectVideos$response$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C084A>, Object> {
    public final /* synthetic */ String $aidsString;
    public final /* synthetic */ String $toString;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollectAwemeModel$removeCollectVideos$response$1(String str, String str2, Continuation<? super CollectAwemeModel$removeCollectVideos$response$1> continuation) {
        super(2, continuation);
        this.$aidsString = str;
        this.$toString = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CollectAwemeModel$removeCollectVideos$response$1(this.$aidsString, this.$toString, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C084A> continuation) {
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
            CollectAwemeRepo collectAwemeRepo = (CollectAwemeRepo) C09H3.LIZ(CollectAwemeRepo.class);
            String str = this.$aidsString;
            String str2 = this.$toString;
            this.label = 1;
            obj = collectAwemeRepo.cancelCollect(str, str2, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
