package com.bytedance.ies.ugc.aweme.classroom.course.video.right.note;

import X.C842180Wu5;
import X.C844120WxD;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.right.note.NotePresenter$initComponent$3$2", f = "NotePresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class NotePresenter$initComponent$3$2 extends SuspendLambda implements Function2<Boolean, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NotePresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotePresenter$initComponent$3$2(NotePresenter notePresenter, Continuation<? super NotePresenter$initComponent$3$2> continuation) {
        super(2, continuation);
        this.this$0 = notePresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NotePresenter$initComponent$3$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(bool.booleanValue(), continuation);
    }

    public final Object invoke(boolean z, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Boolean.valueOf(z), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            if (C842180Wu5.LIZJ(this.this$0)) {
                NotePresenter notePresenter = this.this$0;
                if (!notePresenter.p && notePresenter.U(notePresenter.e0())) {
                    C844120WxD.LJIIL("show", this.this$0.o0().Zk1());
                    this.this$0.p = true;
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
