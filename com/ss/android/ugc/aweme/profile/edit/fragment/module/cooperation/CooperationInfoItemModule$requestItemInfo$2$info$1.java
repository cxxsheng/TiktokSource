package com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation;

import X.C414920G8p;
import androidx.core.view.MotionEventCompat;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.profile.edit.fragment.module.cooperation.CooperationInfoItemModule$requestItemInfo$2$info$1", f = "CooperationInfoItemModule.kt", i = {}, l = {MotionEventCompat.AXIS_GENERIC_16}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class CooperationInfoItemModule$requestItemInfo$2$info$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super C414920G8p>, Object> {
    public int label;

    public CooperationInfoItemModule$requestItemInfo$2$info$1(Continuation<? super CooperationInfoItemModule$requestItemInfo$2$info$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CooperationInfoItemModule$requestItemInfo$2$info$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super C414920G8p> continuation) {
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
            CooperationItemRepo.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://creator.amemv.com").build().create(CooperationItemRepo.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            this.label = 1;
            obj = ((CooperationItemRepo) objCreate).getCooperationItemInfo(this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return obj;
    }
}
