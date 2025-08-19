package com.ss.android.ugc.aweme.trends.presenter;

import android.content.Context;
import com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.trends.presenter.TrendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3", f = "TrendsDetailMaterialCardShootBtnPresenter.kt", i = {}, l = {119}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class TrendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3 extends SuspendLambda implements Function2<String, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $context;
    public /* synthetic */ Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3(Context context, Continuation<? super TrendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        TrendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3 trendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3 = new TrendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3(this.$context, continuation);
        trendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3.L$0 = obj;
        return trendsDetailMaterialCardShootBtnPresenter$Companion$jumpShoot$3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(String str, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(str, continuation)).invokeSuspend(Unit.INSTANCE);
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
            String str = (String) this.L$0;
            TrendsDetailMaterialCardShootBtnPresenter.Companion companion = TrendsDetailMaterialCardShootBtnPresenter.i;
            Context context = this.$context;
            this.label = 1;
            if (companion.LIZ(context, str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
