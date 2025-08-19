package com.ss.android.ugc.aweme.sidebar.entrance;

import X.C788130Up6;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.main.base.IScrollSwitchAbility;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sidebar.entrance.HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$5", f = "HomeSideBarContainerViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$5 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $mainActivity;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$5(FragmentActivity fragmentActivity, Continuation<? super HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$5> continuation) {
        super(2, continuation);
        this.$mainActivity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeSideBarContainerViewModel$isBusinessInSideBarSuspendInner$5(this.$mainActivity, continuation);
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
            C788130Up6 c788130Up6 = C788130Up6.LIZ;
            FragmentActivity fragmentActivity = this.$mainActivity;
            c788130Up6.getClass();
            IScrollSwitchAbility iScrollSwitchAbility = (IScrollSwitchAbility) C788130Up6.LJFF(IScrollSwitchAbility.class, fragmentActivity);
            if (iScrollSwitchAbility != null) {
                iScrollSwitchAbility.g41("page_side_bar");
                return Unit.INSTANCE;
            }
            return null;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
