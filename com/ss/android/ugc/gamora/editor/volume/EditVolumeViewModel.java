package com.ss.android.ugc.gamora.editor.volume;

import X.C693740R2z;
import X.C732240Sh9;
import X.InterfaceC716050Rw8;
import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS373S0000000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class EditVolumeViewModel extends JediViewModel<EditVolumeState> implements InterfaceC716050Rw8 {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new EditVolumeState(null, null, null, new C693740R2z());
    }

    @Override // X.InterfaceC716050Rw8
    public final void show() {
        setState(AFLambdaS373S0000000_17.get$arr$(360));
    }

    @Override // X.InterfaceC716050Rw8
    public final void As0(final int i, final boolean z) {
        setState(new Function1<EditVolumeState, EditVolumeState>() { // from class: com.ss.android.ugc.gamora.editor.volume.EditVolumeViewModel$setMusicVolume$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ EditVolumeState invoke(EditVolumeState editVolumeState) {
                EditVolumeState setState = editVolumeState;
                Intrinsics.checkNotNullParameter(setState, "$this$setState");
                return setState.copy(setState.musicTitle, setState.voiceTitle, new C732240Sh9(i, z), setState.ui);
            }
        });
    }
}
