package com.ss.ugc.android.editor.core.handler.real;

import X.C0SHZ;
import X.C0SKW;
import X.C0SKX;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS315S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class KeyframeEditor extends BaseNLEHandler implements C0SKX {
    public final Lazy g;

    @Override // X.C0SKX
    public final void LJJIJIIJI() {
    }

    @Override // X.C0SKX
    public final boolean LIZ() {
        ArrayList<NLETrackSlot> arrayListLJJL;
        NLETrackSlot nLETrackSlotLJJLIIIJILLIZJL = LJJLIIIJILLIZJL();
        if (nLETrackSlotLJJLIIIJILLIZJL != null && (arrayListLJJL = nLETrackSlotLJJLIIIJILLIZJL.LJJL()) != null) {
            return !arrayListLJJL.isEmpty();
        }
        return false;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KeyframeEditor(C0SHZ editorContext) {
        super(editorContext);
        Intrinsics.checkNotNullParameter(editorContext, "editorContext");
        this.g = LazyKt__LazyJVMKt.lazy(AFLambdaS315S0000000_17.get$arr$(444));
        new C0SKW();
    }
}
