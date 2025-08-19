package com.ss.android.ugc.gamora.editor.image.bean;

import com.bytedance.jedi.arch.JediViewModel;
import com.bytedance.jedi.arch.State;
import kotlin.jvm.internal.ALambdaS27S0010000_17;

/* loaded from: classes10.dex */
public final class ImageEditingRootViewModel extends JediViewModel<ImageEditingRootState> {
    @Override // com.bytedance.jedi.arch.JediViewModel
    public final State defaultState() {
        return new ImageEditingRootState(false);
    }

    public final void Yk1(boolean z) {
        setState(new ALambdaS27S0010000_17(z, 22));
    }
}
