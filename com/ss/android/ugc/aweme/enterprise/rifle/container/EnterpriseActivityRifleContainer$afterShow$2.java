package com.ss.android.ugc.aweme.enterprise.rifle.container;

import X.C1541590q6s;
import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.android.rifle.container.RifleContainerView;
import com.bytedance.ies.android.rifle.container.prerender.RiflePreRenderContainerActivity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.enterprise.rifle.container.EnterpriseActivityRifleContainer$afterShow$2", f = "EnterpriseActivityRifleContainer.kt", i = {}, l = {64}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes17.dex */
public final class EnterpriseActivityRifleContainer$afterShow$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ EnterpriseActivityRifleContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EnterpriseActivityRifleContainer$afterShow$2(EnterpriseActivityRifleContainer enterpriseActivityRifleContainer, Continuation<? super EnterpriseActivityRifleContainer$afterShow$2> continuation) {
        super(2, continuation);
        this.this$0 = enterpriseActivityRifleContainer;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EnterpriseActivityRifleContainer$afterShow$2(this.this$0, continuation);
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
            this.label = 1;
            if (DelayKt.delay(100L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        if (appMonitor.getCurrentActivity() instanceof RiflePreRenderContainerActivity) {
            Activity currentActivity = appMonitor.getCurrentActivity();
            if (currentActivity == 0) {
                return Unit.INSTANCE;
            }
            RifleContainerView rifleContainerView = this.this$0.l;
            if (rifleContainerView != null) {
                rifleContainerView.setActivityWrapper(new C1541590q6s(currentActivity));
            }
            ((LifecycleOwner) currentActivity).getLifecycle().addObserver(this.this$0);
        }
        return Unit.INSTANCE;
    }
}
