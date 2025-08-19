package com.ss.android.ugc.aweme.im.business.filepreviewpage.biz;

import X.C579600MhX;
import androidx.fragment.app.FragmentActivity;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.filepreviewpage.biz.FileManageUtil$startFileChoose$1", f = "FileManageUtil.kt", i = {}, l = {118}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class FileManageUtil$startFileChoose$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ FragmentActivity $activity;
    public final /* synthetic */ Function1<List<C579600MhX>, Unit> $onChosen;
    public Object L$0;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public FileManageUtil$startFileChoose$1(Function1<? super List<C579600MhX>, Unit> function1, FragmentActivity fragmentActivity, Continuation<? super FileManageUtil$startFileChoose$1> continuation) {
        super(2, continuation);
        this.$onChosen = function1;
        this.$activity = fragmentActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new FileManageUtil$startFileChoose$1(this.$onChosen, this.$activity, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Function1 function1;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                function1 = (Function1) this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            function1 = this.$onChosen;
            FileManageUtil fileManageUtil = FileManageUtil.LIZ;
            FragmentActivity fragmentActivity = this.$activity;
            this.L$0 = function1;
            this.label = 1;
            obj = fileManageUtil.LIZIZ(fragmentActivity, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        function1.invoke(obj);
        return Unit.INSTANCE;
    }
}
