package com.ss.android.ugc.aweme.localize.debug;

import X.C374480EfT;
import X.C382360EsB;
import androidx.fragment.app.DialogFragment;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.LocalizeDebugFragment$showMoreDialog$1$3$1", f = "LocalizeDebugFragment.kt", i = {}, l = {97}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeDebugFragment$showMoreDialog$1$3$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DialogFragment $dialog;
    public int label;
    public final /* synthetic */ C382360EsB this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDebugFragment$showMoreDialog$1$3$1(DialogFragment dialogFragment, C382360EsB c382360EsB, Continuation<? super LocalizeDebugFragment$showMoreDialog$1$3$1> continuation) {
        super(2, continuation);
        this.$dialog = dialogFragment;
        this.this$0 = c382360EsB;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDebugFragment$showMoreDialog$1$3$1(this.$dialog, this.this$0, continuation);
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
            this.$dialog.dismissAllowingStateLoss();
            C374480EfT c374480EfT = this.this$0.d;
            this.label = 1;
            c374480EfT.getClass();
            Object objWithContext = BuildersKt.withContext(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), new LocalizeDebugVM$clearAllTableData$2(null), this);
            if (objWithContext != IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                objWithContext = Unit.INSTANCE;
            }
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C382360EsB c382360EsB = this.this$0;
        c382360EsB.uV(c382360EsB.c);
        return Unit.INSTANCE;
    }
}
