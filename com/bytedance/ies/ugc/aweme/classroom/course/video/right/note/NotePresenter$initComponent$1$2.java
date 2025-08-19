package com.bytedance.ies.ugc.aweme.classroom.course.video.right.note;

import X.AbstractC844450Wxk;
import X.C844480Wxn;
import X.C844500Wxp;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.right.note.NotePresenter$initComponent$1$2", f = "NotePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes6.dex */
public final class NotePresenter$initComponent$1$2 extends SuspendLambda implements Function2<AbstractC844450Wxk, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NotePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotePresenter$initComponent$1$2(NotePresenter notePresenter, Continuation<? super NotePresenter$initComponent$1$2> continuation) {
        super(2, continuation);
        this.this$0 = notePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NotePresenter$initComponent$1$2 notePresenter$initComponent$1$2 = new NotePresenter$initComponent$1$2(this.this$0, continuation);
        notePresenter$initComponent$1$2.L$0 = obj;
        return notePresenter$initComponent$1$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(AbstractC844450Wxk abstractC844450Wxk, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(abstractC844450Wxk, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            AbstractC844450Wxk abstractC844450Wxk = (AbstractC844450Wxk) this.L$0;
            if ((abstractC844450Wxk instanceof C844480Wxn) && (abstractC844450Wxk.LIZ instanceof C844500Wxp)) {
                this.this$0.v0();
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
