package com.bytedance.ies.ugc.aweme.classroom.note;

import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.note.NoteEditCommitPresenter", f = "NoteEditCommitPresenter.kt", i = {}, l = {158}, m = "commitNote", n = {}, s = {})
/* loaded from: classes14.dex */
public final class NoteEditCommitPresenter$commitNote$1 extends ContinuationImpl {
    public int label;
    public /* synthetic */ Object result;
    public final /* synthetic */ NoteEditCommitPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NoteEditCommitPresenter$commitNote$1(NoteEditCommitPresenter noteEditCommitPresenter, Continuation<? super NoteEditCommitPresenter$commitNote$1> continuation) {
        super(continuation);
        this.this$0 = noteEditCommitPresenter;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.y0(this);
    }
}
