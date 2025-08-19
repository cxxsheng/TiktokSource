package com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal;

import X.C2317371Fga;
import X.InterfaceC429150GlS;
import Y.AConsumerS97S0100000_9;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.draft.model.DraftLoadFrom;
import io.reactivex.functions.Action;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS185S1100000_9;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$singleSaveLocal$2", f = "DraftBoxSaveLocalViewModel.kt", i = {}, l = {260}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class DraftBoxSaveLocalViewModel$singleSaveLocal$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ AwemeDraft $newDraft;
    public final /* synthetic */ String $prefix;
    public int label;
    public final /* synthetic */ DraftBoxSaveLocalViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DraftBoxSaveLocalViewModel$singleSaveLocal$2(DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel, FragmentActivity fragmentActivity, AwemeDraft awemeDraft, String str, Continuation<? super DraftBoxSaveLocalViewModel$singleSaveLocal$2> continuation) {
        super(2, continuation);
        this.this$0 = draftBoxSaveLocalViewModel;
        this.$activity = fragmentActivity;
        this.$newDraft = awemeDraft;
        this.$prefix = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new DraftBoxSaveLocalViewModel$singleSaveLocal$2(this.this$0, this.$activity, this.$newDraft, this.$prefix, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws Throwable {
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
            DraftBoxSaveLocalViewModel draftBoxSaveLocalViewModel = this.this$0;
            FragmentActivity fragmentActivity = this.$activity;
            AwemeDraft awemeDraft = this.$newDraft;
            final ALambdaS185S1100000_9 aLambdaS185S1100000_9 = new ALambdaS185S1100000_9(draftBoxSaveLocalViewModel, this.$prefix, 7);
            this.label = 1;
            draftBoxSaveLocalViewModel.getClass();
            final SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this));
            C2317371Fga.LJJIII.LJLL().LIZIZ().LJ(new DraftLoadFrom(21, true), awemeDraft, false, fragmentActivity, System.currentTimeMillis(), new InterfaceC429150GlS() { // from class: X.0Gi4
                @Override // X.InterfaceC429150GlS
                public final void LIZ() {
                }

                @Override // X.InterfaceC429150GlS
                public final void onFailed(String str) {
                }

                @Override // X.InterfaceC429150GlS
                public final void onFinish() {
                }

                @Override // X.InterfaceC429150GlS
                public final void onSuccess(AwemeDraft awemeDraft2) {
                }
            }, false).subscribe(new Action() { // from class: X.024o
                @Override // io.reactivex.functions.Action
                public final void run() {
                    aLambdaS185S1100000_9.invoke();
                    Continuation<Unit> continuation = safeContinuation;
                    Unit unit = Unit.INSTANCE;
                    Result.m1866constructorimpl(unit);
                    continuation.resumeWith(unit);
                }
            }, new AConsumerS97S0100000_9((Function1) new Function1<Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.tools.draftui.draftbox.savelocal.DraftBoxSaveLocalViewModel$restoreDraft$2$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    Continuation<Unit> continuation = safeContinuation;
                    Intrinsics.checkNotNull(th2);
                    Object objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                    continuation.resumeWith(objCreateFailure);
                    return Unit.INSTANCE;
                }
            }, 89));
            Object orThrow = safeContinuation.getOrThrow();
            if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                DebugProbesKt.probeCoroutineSuspended(this);
            }
            if (orThrow != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                orThrow = Unit.INSTANCE;
            }
            if (orThrow == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
