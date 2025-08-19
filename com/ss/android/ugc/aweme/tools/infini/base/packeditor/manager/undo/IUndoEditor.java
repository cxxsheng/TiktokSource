package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo;

import X.C0SMA;
import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes10.dex */
public interface IUndoEditor extends INLEEditor {
    void LJLLI(Function1<? super Boolean, Unit> function1);

    void LJLZ(Object obj, String str, String str2);

    boolean LJZ();

    void LLFF();

    boolean LLIILII(NLETrack nLETrack, NLETrack nLETrack2);

    void LLJIJIL(C0SMA c0sma);

    void beginTransaction();

    void endTransaction();
}
