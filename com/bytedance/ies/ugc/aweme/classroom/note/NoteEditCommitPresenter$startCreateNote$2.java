package com.bytedance.ies.ugc.aweme.classroom.note;

import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$startCreateNote$2", f = "NoteEditCommitPresenter.kt", i = {}, l = {94, BalanceExecutionNormalHighType0.ID, 100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class NoteEditCommitPresenter$startCreateNote$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ NoteEditCommitPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditCommitPresenter$startCreateNote$2(NoteEditCommitPresenter noteEditCommitPresenter, Continuation<? super NoteEditCommitPresenter$startCreateNote$2> continuation) {
        super(2, continuation);
        this.this$0 = noteEditCommitPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new NoteEditCommitPresenter$startCreateNote$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ac A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f9 A[Catch: Exception -> 0x0183, TryCatch #0 {Exception -> 0x0183, blocks: (B:34:0x00d4, B:35:0x00d7, B:36:0x00e0, B:38:0x00f9, B:39:0x0133, B:29:0x00ad, B:30:0x00b0, B:25:0x0090, B:26:0x0093, B:11:0x0021, B:12:0x0045, B:14:0x004b, B:16:0x0055, B:19:0x005b, B:20:0x005f, B:22:0x0067, B:31:0x00ba), top: B:64:0x000c }] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 543
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter$startCreateNote$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
