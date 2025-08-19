package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect;

import X.C712020Rpd;
import X.C714660Rtt;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect.AudioEffectAddConversionOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect.AudioEffectAddOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect.AudioEffectCleanConversionOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect.AudioEffectClearOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect.AudioEffectUpdateConversationOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect.AudioEffectVolumeConversationOperation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class NLEAudioEffectEditorImpl implements INLEAudioEffectEditor {
    public final NLEModel LIZ;
    public Function1<? super BaseOperation, Unit> LIZIZ;

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final void LJJIJIL() {
        LLJILJIL().invoke(new AudioEffectCleanConversionOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final void LJJZZI() {
        LLJILJIL().invoke(new AudioEffectUpdateConversationOperation());
    }

    public final Function1<BaseOperation, Unit> LLJILJIL() {
        Function1 function1 = this.LIZIZ;
        if (function1 != null) {
            return function1;
        }
        Intrinsics.throwUninitializedPropertyAccessException("handleOperation");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final void LLZLLLL() {
        LLJILJIL().invoke(new AudioEffectClearOperation());
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final boolean LJJIL() {
        ArrayList<NLETrack> arrayListLJJLIIIJL = this.LIZ.LJJLIIIJL();
        Intrinsics.checkNotNullExpressionValue(arrayListLJJLIIIJL, "getTracks(...)");
        if (!(arrayListLJJLIIIJL instanceof Collection) || !arrayListLJJLIIIJL.isEmpty()) {
            Iterator<NLETrack> it = arrayListLJJLIIIJL.iterator();
            while (it.hasNext()) {
                NLETrack next = it.next();
                Intrinsics.checkNotNull(next);
                if (Intrinsics.areEqual(C712020Rpd.LIZIZ(next), "ORIGIN_VOICE_CONVERSION")) {
                    return true;
                }
            }
        }
        return false;
    }

    public NLEAudioEffectEditorImpl(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        this.LIZ = nleModel;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final void LJJIJIIJI(float f) {
        LLJILJIL().invoke(new AudioEffectVolumeConversationOperation(f));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final void LJJLJ(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LLJILJIL().invoke(new AudioEffectAddConversionOperation(path));
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audioeffect.INLEAudioEffectEditor
    public final void LJLJJL(C714660Rtt audioEffectParams) {
        Intrinsics.checkNotNullParameter(audioEffectParams, "audioEffectParams");
        LLJILJIL().invoke(new AudioEffectAddOperation(audioEffectParams));
    }
}
