package com.ss.android.ugc.aweme.search.common.aisearch;

import X.C1181180gjZ;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.search.common.ECSearchViewModel;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.search.common.aisearch.ECAISearchEditViewPresenter$startDelayDismiss$1", f = "ECAISearchEditViewPresenter.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes20.dex */
public final class ECAISearchEditViewPresenter$startDelayDismiss$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ ECAISearchEditViewPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAISearchEditViewPresenter$startDelayDismiss$1(ECAISearchEditViewPresenter eCAISearchEditViewPresenter, Continuation<? super ECAISearchEditViewPresenter$startDelayDismiss$1> continuation) {
        super(2, continuation);
        this.this$0 = eCAISearchEditViewPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECAISearchEditViewPresenter$startDelayDismiss$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            ECSearchViewModel eCSearchViewModel = this.this$0.LIZJ;
            if (eCSearchViewModel != null) {
                str = eCSearchViewModel.b;
            } else {
                str = null;
            }
        } catch (CancellationException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.aisearch.ECAISearchEditViewPresenter$startDelayDismiss$1", "invokeSuspend", "java/util/concurrent/CancellationException", ProfileManager.VERSION);
        }
        if ((!StringExtKt.isNotNullOrEmpty(str) || Intrinsics.areEqual(this.this$0.LJIIJJI.d.getValue(), "诉求很多？展开说说")) && !Intrinsics.areEqual(this.this$0.LJIIJJI.c.getValue(), Boxing.boxBoolean(true))) {
            C1181180gjZ c1181180gjZ = this.this$0.LJIIJJI;
            c1181180gjZ.getClass();
            c1181180gjZ.d.setValue("");
            this.this$0.LJIIIIZZ = true;
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }
}
