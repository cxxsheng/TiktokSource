package com.ss.android.ugc.aweme.localize.debug;

import androidx.fragment.app.DialogFragment;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$4$1", f = "LocalizeDebugTableFragment.kt", i = {}, l = {182}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeDebugTableFragment$showMoreDialog$1$4$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DialogFragment $dialog;
    public int label;
    public final /* synthetic */ LocalizeDebugTableFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDebugTableFragment$showMoreDialog$1$4$1(DialogFragment dialogFragment, LocalizeDebugTableFragment localizeDebugTableFragment, Continuation<? super LocalizeDebugTableFragment$showMoreDialog$1$4$1> continuation) {
        super(2, continuation);
        this.$dialog = dialogFragment;
        this.this$0 = localizeDebugTableFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDebugTableFragment$showMoreDialog$1$4$1(this.$dialog, this.this$0, continuation);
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
            LocalizeDebugTableFragment localizeDebugTableFragment = this.this$0;
            TableDataLoadVM tableDataLoadVM = localizeDebugTableFragment.d;
            String str = localizeDebugTableFragment.c;
            this.label = 1;
            if (tableDataLoadVM.LIZ(str, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Unit.INSTANCE;
    }
}
