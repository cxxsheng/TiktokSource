package com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component;

import X.C0N6L;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ab.MallIndustryMultiTabConfigModel;
import com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.MallFollowContext;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.commerce.sdk.mall.categotytab.channel.follow.component.MallFollowSkylightComponent$launchRefreshJob$1", f = "MallFollowSkylightComponent.kt", i = {}, l = {193}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes7.dex */
public final class MallFollowSkylightComponent$launchRefreshJob$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ MallFollowSkylightComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MallFollowSkylightComponent$launchRefreshJob$1(MallFollowSkylightComponent mallFollowSkylightComponent, Continuation<? super MallFollowSkylightComponent$launchRefreshJob$1> continuation) {
        super(2, continuation);
        this.this$0 = mallFollowSkylightComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MallFollowSkylightComponent$launchRefreshJob$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Multi-variable type inference failed */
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
            long subTabSkylightRefreshTs = ((MallIndustryMultiTabConfigModel) ((MallFollowContext) this.this$0.LIZLLL()).LJIILJJIL.getValue()).getSubTabSkylightRefreshTs() * 1000;
            this.label = 1;
            if (DelayKt.delay(subTabSkylightRefreshTs, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MallFollowSkylightComponent mallFollowSkylightComponent = this.this$0;
        if (!mallFollowSkylightComponent.k.a && ((MallFollowContext) mallFollowSkylightComponent.LIZLLL()).LIZIZ()) {
            ((C0N6L) this.this$0.getViewModel()).j.setValue(Boxing.boxLong(System.currentTimeMillis()));
        }
        return Unit.INSTANCE;
    }
}
