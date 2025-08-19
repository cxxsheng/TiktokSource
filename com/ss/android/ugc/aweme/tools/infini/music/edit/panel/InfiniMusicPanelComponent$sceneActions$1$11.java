package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import X.C0SGT;
import X.C692300Qyv;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$11 extends FunctionReferenceImpl implements Function0<AVMusic> {
    public InfiniMusicPanelComponent$sceneActions$1$11(Object obj) {
        super(0, obj, InfiniMusicPanelComponent.class, "checkHasTemplateMusic", "checkHasTemplateMusic()Lcom/ss/android/ugc/aweme/shortvideo/AVMusic;", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function0
    public final AVMusic invoke() {
        C692300Qyv c692300QyvXl0;
        C0SGT c0sgtI0 = ((InfiniMusicPanelComponent) this.receiver).I0();
        if (c0sgtI0 != null && (c692300QyvXl0 = c0sgtI0.Xl0()) != null) {
            return (AVMusic) c692300QyvXl0.getValue();
        }
        return null;
    }
}
