package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audioeffect;

import X.C712610Rqa;
import X.C714660Rtt;
import com.bytedance.ies.nle.editor_jni.NLEEditorJniJNI;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class AudioEffectAddOperation extends BaseOperation {
    public final C714660Rtt LIZLLL;

    public final void LJIIIIZZ() {
        String strLLIIZ = LJ().LIZIZ().LLIIZ(AudioParams.Type.ORIGIN);
        if (strLLIIZ == null) {
            strLLIIZ = LJ().LIZJ().LLILZ();
        }
        List<C712610Rqa> listLIZLLL = LJ().LIZIZ().LIZLLL();
        C714660Rtt c714660Rtt = this.LIZLLL;
        boolean z = false;
        C712610Rqa c712610Rqa = null;
        if (strLLIIZ != null) {
            boolean z2 = false;
            C712610Rqa c712610Rqa2 = null;
            for (C712610Rqa c712610Rqa3 : listLIZLLL) {
                if (Intrinsics.areEqual(strLLIIZ, c712610Rqa3.LIZIZ) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa3.LIZ)) {
                    z2 = true;
                    c712610Rqa2 = c712610Rqa3;
                }
            }
            if (c712610Rqa2 == null) {
                c712610Rqa2 = new C712610Rqa(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
            }
            c712610Rqa2.LIZLLL = c714660Rtt.LIZ;
            c712610Rqa2.LJ = 0L;
            c712610Rqa2.LJFF = Long.valueOf(LJ().LIZJ().getDuration());
            if (z2) {
                LJ().LIZIZ().LLIIIL(c712610Rqa2);
            } else {
                LJ().LIZIZ().LJJJJJ(strLLIIZ, c712610Rqa2);
            }
        }
        C714660Rtt c714660Rtt2 = this.LIZLLL;
        String strLLILZ = LJ().LIZJ().LLILZ();
        if (!Intrinsics.areEqual(strLLILZ, strLLIIZ) && strLLILZ != null && strLLILZ.length() != 0) {
            boolean z3 = false;
            C712610Rqa c712610Rqa4 = null;
            for (C712610Rqa c712610Rqa5 : listLIZLLL) {
                if (Intrinsics.areEqual(strLLILZ, c712610Rqa5.LIZIZ) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa5.LIZ)) {
                    z3 = true;
                    c712610Rqa4 = c712610Rqa5;
                }
            }
            if (c712610Rqa4 == null) {
                c712610Rqa4 = new C712610Rqa(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
            }
            c712610Rqa4.LIZLLL = c714660Rtt2.LIZ;
            c712610Rqa4.LJ = 0L;
            c712610Rqa4.LJFF = Long.valueOf(LJ().LIZJ().getDuration());
            if (z3) {
                LJ().LIZIZ().LLIIIL(c712610Rqa4);
            } else {
                LJ().LIZIZ().LJJJJJ(strLLILZ, c712610Rqa4);
            }
        }
        C714660Rtt c714660Rtt3 = this.LIZLLL;
        String strLLIIZ2 = LJ().LIZIZ().LLIIZ(AudioParams.Type.REVERSE_AUDIO);
        if (strLLIIZ2 != null) {
            boolean z4 = false;
            C712610Rqa c712610Rqa6 = null;
            for (C712610Rqa c712610Rqa7 : LJ().LIZIZ().LIZLLL()) {
                if (Intrinsics.areEqual(strLLIIZ2, c712610Rqa7.LIZIZ) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa7.LIZ)) {
                    z4 = true;
                    c712610Rqa6 = c712610Rqa7;
                }
            }
            if (c712610Rqa6 == null) {
                c712610Rqa6 = new C712610Rqa(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
            }
            c712610Rqa6.LIZLLL = c714660Rtt3.LIZ;
            c712610Rqa6.LJ = 0L;
            c712610Rqa6.LJFF = Long.valueOf(LJ().LIZJ().getDuration());
            if (z4) {
                LJ().LIZIZ().LLIIIL(c712610Rqa6);
            } else {
                LJ().LIZIZ().LJJJJJ(strLLIIZ2, c712610Rqa6);
            }
        }
        C714660Rtt c714660Rtt4 = this.LIZLLL;
        String strLLIIZ3 = LJ().LIZIZ().LLIIZ(AudioParams.Type.DUB);
        if (strLLIIZ3 != null) {
            for (C712610Rqa c712610Rqa8 : listLIZLLL) {
                if (Intrinsics.areEqual(c712610Rqa8.LIZIZ, strLLIIZ3) && Intrinsics.areEqual(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER(), c712610Rqa8.LIZ)) {
                    z = true;
                    c712610Rqa = c712610Rqa8;
                }
            }
            if (c712610Rqa == null) {
                c712610Rqa = new C712610Rqa(NLEEditorJniJNI.NLEFilterName_getAUDIO_COMMON_FILTER());
            }
            c712610Rqa.LIZLLL = c714660Rtt4.LIZ;
            c712610Rqa.LJ = 0L;
            c712610Rqa.LJFF = Long.valueOf(LJ().LIZJ().getDuration());
            if (z) {
                LJ().LIZIZ().LLIIIL(c712610Rqa);
            } else {
                LJ().LIZIZ().LJJJJJ(strLLIIZ3, c712610Rqa);
            }
        }
    }

    public AudioEffectAddOperation(C714660Rtt params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.LIZLLL = params;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.BaseOperation
    public final void LIZJ(NLEModel nleModel) {
        Intrinsics.checkNotNullParameter(nleModel, "nleModel");
        if (LJ().LIZIZ().LLILII(AudioParams.Type.ORIGIN_VOICE_CONVERSION) == null) {
            LJIIIIZZ();
        } else {
            LJ().LIZ().LJJIJIL();
            LJIIIIZZ();
        }
    }
}
