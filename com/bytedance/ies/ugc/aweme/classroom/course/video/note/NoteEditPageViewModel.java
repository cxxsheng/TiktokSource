package com.bytedance.ies.ugc.aweme.classroom.course.video.note;

import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import kotlin.jvm.internal.ALambdaS30S0010000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class NoteEditPageViewModel extends BaseStateViewModel<NoteEditPageState> {
    public final NoteEditPageState c = new NoteEditPageState(0, "", false, false, DialogType.NONE, false);

    @Override // com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel
    public final NoteEditPageState gl1() {
        return this.c;
    }

    public final void jl1(CharSequence text) {
        Intrinsics.checkNotNullParameter(text, "text");
        il1(new ALambdaS904S0100000_20(text, 52));
    }

    public final void kl1(boolean z) {
        il1(new ALambdaS30S0010000_20(z, 0));
    }

    public final void ll1(boolean z) {
        il1(new ALambdaS30S0010000_20(z, 1));
    }

    public final void ml1(DialogType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        il1(new ALambdaS904S0100000_20(type, 53));
    }
}
