package com.bytedance.ies.ugc.aweme.classroom.note;

import com.bytedance.ies.ugc.aweme.classroom.note.view.VideoTimestampView;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditInputPresenter$initComponent$5$2", f = "NoteEditInputPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class NoteEditInputPresenter$initComponent$5$2 extends SuspendLambda implements Function2<Long, Continuation<? super Unit>, Object> {
    public /* synthetic */ long J$0;
    public int label;
    public final /* synthetic */ NoteEditInputPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditInputPresenter$initComponent$5$2(NoteEditInputPresenter noteEditInputPresenter, Continuation<? super NoteEditInputPresenter$initComponent$5$2> continuation) {
        super(2, continuation);
        this.this$0 = noteEditInputPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NoteEditInputPresenter$initComponent$5$2 noteEditInputPresenter$initComponent$5$2 = new NoteEditInputPresenter$initComponent$5$2(this.this$0, continuation);
        noteEditInputPresenter$initComponent$5$2.J$0 = ((Number) obj).longValue();
        return noteEditInputPresenter$initComponent$5$2;
    }

    public final Object invoke(long j, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(Long.valueOf(j), continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Long l, Continuation<? super Unit> continuation) {
        return invoke(l.longValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            long j = this.J$0;
            VideoTimestampView videoTimestampView = this.this$0.f7636t;
            if (videoTimestampView != null) {
                videoTimestampView.LIZ(j, true);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
