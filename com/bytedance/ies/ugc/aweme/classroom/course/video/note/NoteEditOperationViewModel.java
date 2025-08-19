package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import X.AbstractC374180Eez;
import kotlin.jvm.internal.AFLambdaS304S0000000_8;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.MutableSharedFlow;
import kotlinx.coroutines.flow.SharedFlowKt;

/* loaded from: classes54.dex */
public final class NoteEditOperationViewModel extends AbstractC374180Eez<NoteEditOperationState> {
    public final MutableSharedFlow<NoteEditOperationState> b;
    public final MutableSharedFlow<NoteEditOperationState> c;

    @Override // X.AbstractC374180Eez
    public final MutableSharedFlow<NoteEditOperationState> Yk1() {
        return this.c;
    }

    public final void gl1() {
        el1(AFLambdaS304S0000000_8.get$arr$(91));
    }

    public final void hl1() {
        el1(AFLambdaS304S0000000_8.get$arr$(92));
    }

    public final void il1() {
        el1(AFLambdaS304S0000000_8.get$arr$(93));
    }

    public NoteEditOperationViewModel() {
        MutableSharedFlow<NoteEditOperationState> MutableSharedFlow = SharedFlowKt.MutableSharedFlow(1, 63, BufferOverflow.SUSPEND);
        this.b = MutableSharedFlow;
        this.c = MutableSharedFlow;
    }
}
