package com.ss.android.ugc.aweme.tools.infini.music.edit.panel;

import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.Iterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes10.dex */
public /* synthetic */ class InfiniMusicPanelComponent$sceneActions$1$13 extends FunctionReferenceImpl implements Function0<Boolean> {
    public InfiniMusicPanelComponent$sceneActions$1$13(Object obj) {
        super(0, obj, InfiniMusicPanelComponent.class, "checkHasAdvanceAudioInfo", "checkHasAdvanceAudioInfo()Z", 0);
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // kotlin.jvm.functions.Function0
    public final Boolean invoke() {
        Iterator<T> it = ((InfiniMusicPanelComponent) this.receiver).W0().r5().getEditor().LJIIJJI().LJJLIIIJLLLLLLLZ().iterator();
        boolean z = false;
        while (it.hasNext()) {
            if (((AudioParams) it.next()).LIZ == AudioParams.Type.EDITOR_MUSIC) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }
}
