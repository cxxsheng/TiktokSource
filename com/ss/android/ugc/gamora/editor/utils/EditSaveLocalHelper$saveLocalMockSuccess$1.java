package com.ss.android.ugc.gamora.editor.utils;

import X.C709130Rky;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;

@DebugMetadata(c = "com.ss.android.ugc.gamora.editor.utils.EditSaveLocalHelper$saveLocalMockSuccess$1", f = "EditSaveLocalHelper.kt", i = {}, l = {30}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class EditSaveLocalHelper$saveLocalMockSuccess$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $forbidToast;
    public final /* synthetic */ int $quickSaveType;
    public final /* synthetic */ long $sceneTag;
    public int label;
    public final /* synthetic */ EditSaveLocalHelper this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditSaveLocalHelper$saveLocalMockSuccess$1(EditSaveLocalHelper editSaveLocalHelper, long j, int i, boolean z, Continuation<? super EditSaveLocalHelper$saveLocalMockSuccess$1> continuation) {
        super(2, continuation);
        this.this$0 = editSaveLocalHelper;
        this.$sceneTag = j;
        this.$quickSaveType = i;
        this.$forbidToast = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EditSaveLocalHelper$saveLocalMockSuccess$1(this.this$0, this.$sceneTag, this.$quickSaveType, this.$forbidToast, continuation);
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
            this.label = 1;
            if (DelayKt.delay(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String creationId = this.this$0.LIZIZ.getEditContextModel().getCreationId();
        if (creationId == null) {
            creationId = "";
        }
        EventBusWrapper.post(new C709130Rky(this.$quickSaveType, this.$sceneTag, creationId, this.$forbidToast));
        return Unit.INSTANCE;
    }
}
