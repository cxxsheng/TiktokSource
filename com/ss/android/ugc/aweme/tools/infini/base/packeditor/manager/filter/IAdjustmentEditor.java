package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.filter;

import X.C712910Rr4;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes24.dex */
public interface IAdjustmentEditor extends INLEEditor {
    void LJIL(String str);

    void LJJJ();

    void LJJJJLI(boolean z);

    void LJJLIIIJILLIZJL(C712910Rr4 c712910Rr4);

    ConcurrentHashMap<String, List<C712910Rr4>> LJJLIIIJLJLI();

    List<C712910Rr4> LJJLIL(String str);

    void LJLL(String str, boolean z);

    void LLIIIZ(String str, C712910Rr4 c712910Rr4);

    void LLILLL(List<String> list, C712910Rr4 c712910Rr4);

    boolean LLILZIL(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2);
}
