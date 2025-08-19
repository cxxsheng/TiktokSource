package com.ss.android.ugc.aweme.lvideo.theater.repository.sub;

import X.C09I5;
import X.C2388009Hf;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LVTBaseResponse;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.LoadType;
import com.ss.android.ugc.aweme.lvideo.theater.model.BlockListResp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.lvideo.theater.repository.sub.EntityRepository$getEntity$1", f = "EntityRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class EntityRepository$getEntity$1 extends SuspendLambda implements Function2<C09I5<? extends BlockListResp>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LoadType $loadType;
    public final /* synthetic */ long $startTimeMills;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EntityRepository$getEntity$1(long j, LoadType loadType, Continuation<? super EntityRepository$getEntity$1> continuation) {
        super(2, continuation);
        this.$startTimeMills = j;
        this.$loadType = loadType;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        EntityRepository$getEntity$1 entityRepository$getEntity$1 = new EntityRepository$getEntity$1(this.$startTimeMills, this.$loadType, continuation);
        entityRepository$getEntity$1.L$0 = obj;
        return entityRepository$getEntity$1;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(C09I5<BlockListResp> c09i5, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c09i5, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(C09I5<? extends BlockListResp> c09i5, Continuation<? super Unit> continuation) {
        return invoke2((C09I5<BlockListResp>) c09i5, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        int i;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C09I5 c09i5 = (C09I5) this.L$0;
            LVTBaseResponse lVTBaseResponse = (LVTBaseResponse) com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZJ(c09i5);
            com.bytedance.ies.ugc.aha.util.coroutines.ResultKt.LIZLLL(c09i5);
            long jCurrentTimeMillis = System.currentTimeMillis() - this.$startTimeMills;
            if (this.$loadType == LoadType.REFRESH) {
                i = 1;
            } else {
                i = 2;
            }
            C2388009Hf.LJ("lvideo_block_load_result", lVTBaseResponse, jCurrentTimeMillis, i, new JSONObject());
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
