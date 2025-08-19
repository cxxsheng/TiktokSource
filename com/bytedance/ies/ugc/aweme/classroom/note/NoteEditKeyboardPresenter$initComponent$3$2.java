package com.bytedance.ies.ugc.aweme.classroom.note;

import X.C0X00;
import com.bytedance.ies.ugc.aweme.classroom.course.video.note.DialogType;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditKeyboardPresenter$initComponent$3$2", f = "NoteEditKeyboardPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class NoteEditKeyboardPresenter$initComponent$3$2 extends SuspendLambda implements Function2<DialogType, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NoteEditKeyboardPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditKeyboardPresenter$initComponent$3$2(NoteEditKeyboardPresenter noteEditKeyboardPresenter, Continuation<? super NoteEditKeyboardPresenter$initComponent$3$2> continuation) {
        super(2, continuation);
        this.this$0 = noteEditKeyboardPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NoteEditKeyboardPresenter$initComponent$3$2 noteEditKeyboardPresenter$initComponent$3$2 = new NoteEditKeyboardPresenter$initComponent$3$2(this.this$0, continuation);
        noteEditKeyboardPresenter$initComponent$3$2.L$0 = obj;
        return noteEditKeyboardPresenter$initComponent$3$2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(DialogType dialogType, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(dialogType, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        NoteEditKeyboardPresenter noteEditKeyboardPresenter;
        C0X00 c0x00;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.L$0;
            if ((obj2 == DialogType.LEAVE_CONFIRM || obj2 == DialogType.CLEAR_CONFIRM) && (c0x00 = (noteEditKeyboardPresenter = this.this$0).A) != null && c0x00.LJFF) {
                noteEditKeyboardPresenter.s = true;
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
