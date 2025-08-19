package com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter;

import X.C972830bJW;
import X.C980630bW6;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheData;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.DiamondPropsCacheManager;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.locallife.aweme.groupon.bizmodule.diamond.presenter.GrouponDiamondCardPresenter$cacheDiamondInfo$1", f = "GrouponDiamondCardPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class GrouponDiamondCardPresenter$cacheDiamondInfo$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DiamondPropsCacheData $diamondPropsData;
    public int label;
    public final /* synthetic */ GrouponDiamondCardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GrouponDiamondCardPresenter$cacheDiamondInfo$1(GrouponDiamondCardPresenter grouponDiamondCardPresenter, DiamondPropsCacheData diamondPropsCacheData, Continuation<? super GrouponDiamondCardPresenter$cacheDiamondInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = grouponDiamondCardPresenter;
        this.$diamondPropsData = diamondPropsCacheData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new GrouponDiamondCardPresenter$cacheDiamondInfo$1(this.this$0, this.$diamondPropsData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C972830bJW<DiamondPropsCacheManager> c972830bJW = DiamondPropsCacheManager.LJFF;
            DiamondPropsCacheManager diamondPropsCacheManagerLIZ = C980630bW6.LIZ(this.this$0.c.LIZ.getPageType());
            if (diamondPropsCacheManagerLIZ != null) {
                diamondPropsCacheManagerLIZ.LIZIZ(this.$diamondPropsData, false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
