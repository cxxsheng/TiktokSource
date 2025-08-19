package com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui;

import X.C1382410ly8;
import android.content.Context;
import com.ss.android.ugc.aweme.tools.draftui.drafttrans.handler.DraftTransViewModel;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.ui.DraftTransMainScene$showTryAgainLaterDialog$1", f = "DraftTransActivity.kt", i = {}, l = {247}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class DraftTransMainScene$showTryAgainLaterDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ DraftTransMainScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftTransMainScene$showTryAgainLaterDialog$1(DraftTransMainScene draftTransMainScene, Continuation<? super DraftTransMainScene$showTryAgainLaterDialog$1> continuation) {
        super(2, continuation);
        this.this$0 = draftTransMainScene;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftTransMainScene$showTryAgainLaterDialog$1(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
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
            Context contextRequireSceneContext = this.this$0.requireSceneContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireSceneContext, "requireSceneContext(...)");
            String strIl1 = this.this$0.LLJJIJIIJIL().il1();
            this.label = 1;
            if (DraftTransDialog.LJI(contextRequireSceneContext, strIl1, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        if (this.this$0.LLJJIJIIJIL().e) {
            DraftTransViewModel draftTransViewModelLLJJIJIIJIL = this.this$0.LLJJIJIIJIL();
            draftTransViewModelLLJJIJIIJIL.f = false;
            draftTransViewModelLLJJIJIIJIL.g = false;
            draftTransViewModelLLJJIJIIJIL.h = new C1382410ly8("", -1, "android");
            draftTransViewModelLLJJIJIIJIL.i = 0;
            draftTransViewModelLLJJIJIIJIL.j.set(0);
            draftTransViewModelLLJJIJIIJIL.k.set(0);
            draftTransViewModelLLJJIJIIJIL.l.set(0);
            draftTransViewModelLLJJIJIIJIL.f13107m = null;
            draftTransViewModelLLJJIJIIJIL.n.set(0);
            draftTransViewModelLLJJIJIIJIL.o = true;
            draftTransViewModelLLJJIJIIJIL.p = false;
            draftTransViewModelLLJJIJIIJIL.q = false;
            draftTransViewModelLLJJIJIIJIL.f13106J = 0L;
            draftTransViewModelLLJJIJIIJIL.K = 0;
            draftTransViewModelLLJJIJIIJIL.L = 0L;
            draftTransViewModelLLJJIJIIJIL.M = 0;
            draftTransViewModelLLJJIJIIJIL.N = false;
            this.this$0.LLJJIJIIJIL().kl1();
        } else {
            this.this$0.LLJJIJIIJIL().hl1(true);
        }
        return Unit.INSTANCE;
    }
}
