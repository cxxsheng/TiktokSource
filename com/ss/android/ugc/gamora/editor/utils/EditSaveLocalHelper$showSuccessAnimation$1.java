package com.ss.android.ugc.gamora.editor.utils;

import X.C2268221DjV;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.aweme.shortvideo.uikit.factory.CreativeStyleToastFactory;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS162S0101000_17;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper$showSuccessAnimation$1", f = "EditSaveLocalHelper.kt", i = {}, l = {48}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class EditSaveLocalHelper$showSuccessAnimation$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $forbidToast;
    public final /* synthetic */ int $quickSaveType;
    public int label;
    public final /* synthetic */ EditSaveLocalHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditSaveLocalHelper$showSuccessAnimation$1(int i, boolean z, EditSaveLocalHelper editSaveLocalHelper, Continuation<? super EditSaveLocalHelper$showSuccessAnimation$1> continuation) {
        super(2, continuation);
        this.$quickSaveType = i;
        this.$forbidToast = z;
        this.this$0 = editSaveLocalHelper;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditSaveLocalHelper$showSuccessAnimation$1(this.$quickSaveType, this.$forbidToast, this.this$0, continuation);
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
            final int i2 = this.$quickSaveType;
            final boolean z = this.$forbidToast;
            ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper$showSuccessAnimation$1.1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    if (i2 != 1 && !z) {
                        CreativeStyleToastFactory.LIZJ(C2268221DjV.LIZIZ(), "已保存");
                    }
                    return Unit.INSTANCE;
                }
            });
            ThreadExtensionKt.LIZLLL(0L, new ALambdaS162S0101000_17(this.this$0, this.$quickSaveType, 4));
            this.label = 1;
            if (DelayKt.delay(PageSessionHandleDelay.DEFAULT, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        ThreadExtensionKt.LIZLLL(100L, new ALambdaS162S0101000_17(this.this$0, this.$quickSaveType, 5));
        return Unit.INSTANCE;
    }
}
