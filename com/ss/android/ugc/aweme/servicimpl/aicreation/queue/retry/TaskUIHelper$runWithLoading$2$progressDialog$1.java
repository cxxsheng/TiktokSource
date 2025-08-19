package com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry;

import X.C1883160yzn;
import X.InterfaceC679930Qey;
import android.content.Context;
import android.content.DialogInterface;
import com.ss.android.ugc.aweme.shortvideo.uikit.CreativeStyleProgressBuilder;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleProgressFactory;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@DebugMetadata(c = "com.ss.android.ugc.aweme.servicimpl.aicreation.queue.retry.TaskUIHelper$runWithLoading$2$progressDialog$1", f = "TaskUIHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class TaskUIHelper$runWithLoading$2$progressDialog$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super InterfaceC679930Qey>, Object> {
    public final /* synthetic */ Context $context;
    public final /* synthetic */ CoroutineScope $coroutine;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TaskUIHelper$runWithLoading$2$progressDialog$1(Context context, CoroutineScope coroutineScope, Continuation<? super TaskUIHelper$runWithLoading$2$progressDialog$1> continuation) {
        super(2, continuation);
        this.$context = context;
        this.$coroutine = coroutineScope;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new TaskUIHelper$runWithLoading$2$progressDialog$1(this.$context, this.$coroutine, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super InterfaceC679930Qey> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Context context = this.$context;
            CreativeStyleProgressBuilder creativeStyleProgressBuilder = new CreativeStyleProgressBuilder();
            final CoroutineScope coroutineScope = this.$coroutine;
            C1883160yzn c1883160yzn = creativeStyleProgressBuilder.LIZ;
            c1883160yzn.LIZLLL = true;
            c1883160yzn.LJI = new DialogInterface.OnCancelListener() { // from class: X.08ww
                @Override // android.content.DialogInterface.OnCancelListener
                public final void onCancel(DialogInterface dialogInterface) {
                    CoroutineScopeKt.cancel$default(coroutineScope, null, 1, null);
                }
            };
            creativeStyleProgressBuilder.LIZ(CreativeStyleProgressBuilder.CancelType.GONE);
            InterfaceC679930Qey interfaceC679930QeyLIZ = CreativeStyleProgressFactory.LIZ(context, 1804, creativeStyleProgressBuilder);
            interfaceC679930QeyLIZ.show();
            return interfaceC679930QeyLIZ;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
