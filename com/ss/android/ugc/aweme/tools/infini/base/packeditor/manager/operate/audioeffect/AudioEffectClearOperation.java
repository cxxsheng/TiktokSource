package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect;

import X.C712610Rqa;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEffectClearOperation extends BaseOperation {
    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Object next;
        Object next2;
        Object next3;
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        List<C712610Rqa> listLIZLLL = LJ().LIZIZ().LIZLLL();
        String strLLILZ = LJ().LIZJ().LLILZ();
        Object obj = null;
        if (strLLILZ != null) {
            Iterator<T> it = listLIZLLL.iterator();
            while (true) {
                if (it.hasNext()) {
                    next3 = it.next();
                    C712610Rqa c712610Rqa = (C712610Rqa) next3;
                    if (Intrinsics.areEqual(c712610Rqa.LIZIZ, strLLILZ) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa.LIZ)) {
                        break;
                    }
                } else {
                    next3 = null;
                    break;
                }
            }
            C712610Rqa c712610Rqa2 = (C712610Rqa) next3;
            if (c712610Rqa2 != null) {
                LJ().LIZIZ().LJJIJLIJ(c712610Rqa2);
            }
        }
        String strLLIIZ = LJ().LIZIZ().LLIIZ(AudioParams.Type.ORIGIN);
        if (strLLIIZ != null) {
            Iterator<T> it2 = listLIZLLL.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    C712610Rqa c712610Rqa3 = (C712610Rqa) next2;
                    if (Intrinsics.areEqual(c712610Rqa3.LIZIZ, strLLIIZ) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa3.LIZ)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            C712610Rqa c712610Rqa4 = (C712610Rqa) next2;
            if (c712610Rqa4 != null) {
                LJ().LIZIZ().LJJIJLIJ(c712610Rqa4);
            }
        }
        String strLLIIZ2 = LJ().LIZIZ().LLIIZ(AudioParams.Type.REVERSE_AUDIO);
        if (strLLIIZ2 != null) {
            Iterator<T> it3 = listLIZLLL.iterator();
            while (true) {
                if (it3.hasNext()) {
                    next = it3.next();
                    C712610Rqa c712610Rqa5 = (C712610Rqa) next;
                    if (Intrinsics.areEqual(c712610Rqa5.LIZIZ, strLLIIZ2) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa5.LIZ)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C712610Rqa c712610Rqa6 = (C712610Rqa) next;
            if (c712610Rqa6 != null) {
                LJ().LIZIZ().LJJIJLIJ(c712610Rqa6);
            }
        }
        String strLLIIZ3 = LJ().LIZIZ().LLIIZ(AudioParams.Type.DUB);
        if (strLLIIZ3 != null) {
            Iterator<T> it4 = listLIZLLL.iterator();
            while (true) {
                if (!it4.hasNext()) {
                    break;
                }
                Object next4 = it4.next();
                C712610Rqa c712610Rqa7 = (C712610Rqa) next4;
                if (Intrinsics.areEqual(c712610Rqa7.LIZIZ, strLLIIZ3) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa7.LIZ)) {
                    obj = next4;
                    break;
                }
            }
            C712610Rqa c712610Rqa8 = (C712610Rqa) obj;
            if (c712610Rqa8 != null) {
                LJ().LIZIZ().LJJIJLIJ(c712610Rqa8);
            }
        }
    }
}
