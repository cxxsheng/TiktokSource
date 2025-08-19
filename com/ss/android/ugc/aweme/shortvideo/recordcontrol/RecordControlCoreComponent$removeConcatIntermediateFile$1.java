package com.ss.android.ugc.aweme.shortvideo.recordcontrol;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.shortvideo.WorkSpace.Workspace;
import java.io.File;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.recordcontrol.RecordControlCoreComponent$removeConcatIntermediateFile$1", f = "RecordControlCoreComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes9.dex */
public final class RecordControlCoreComponent$removeConcatIntermediateFile$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ RecordControlCoreComponent<T> this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordControlCoreComponent$removeConcatIntermediateFile$1(RecordControlCoreComponent<T> recordControlCoreComponent, Continuation<? super RecordControlCoreComponent$removeConcatIntermediateFile$1> continuation) {
        super(2, continuation);
        this.this$0 = recordControlCoreComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RecordControlCoreComponent$removeConcatIntermediateFile$1(this.this$0, continuation);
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
            Workspace workspace = this.this$0.e.j;
            File fileSv = workspace.sv();
            if (fileSv.exists()) {
                Boxing.boxBoolean(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileSv));
            }
            File fileM4 = workspace.M4();
            if (fileM4.exists()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileM4);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
