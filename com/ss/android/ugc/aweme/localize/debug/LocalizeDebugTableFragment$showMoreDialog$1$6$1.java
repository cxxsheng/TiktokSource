package com.ss.android.ugc.aweme.localize.debug;

import androidx.fragment.app.DialogFragment;
import com.ss.android.ugc.aweme.localize.core.datacheck.report.LocalizeDataReportManager;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.localize.debug.LocalizeDebugTableFragment$showMoreDialog$1$6$1", f = "LocalizeDebugTableFragment.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LocalizeDebugTableFragment$showMoreDialog$1$6$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ DialogFragment $dialog;
    public int label;
    public final /* synthetic */ LocalizeDebugTableFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LocalizeDebugTableFragment$showMoreDialog$1$6$1(DialogFragment dialogFragment, LocalizeDebugTableFragment localizeDebugTableFragment, Continuation<? super LocalizeDebugTableFragment$showMoreDialog$1$6$1> continuation) {
        super(2, continuation);
        this.$dialog = dialogFragment;
        this.this$0 = localizeDebugTableFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LocalizeDebugTableFragment$showMoreDialog$1$6$1(this.$dialog, this.this$0, continuation);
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
            this.$dialog.dismissAllowingStateLoss();
            TableDataLoadVM tableDataLoadVM = this.this$0.d;
            tableDataLoadVM.getClass();
            LocalizeDataReportManager localizeDataReportManager = LocalizeDataReportManager.LIZ;
            List listListOf = CollectionsKt__CollectionsJVMKt.listOf(tableDataLoadVM.LIZIZ);
            localizeDataReportManager.getClass();
            LocalizeDataReportManager.LIZLLL(listListOf);
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
