package com.bytedance.ies.nle.editor_jni;

import java.util.HashMap;

/* loaded from: classes10.dex */
public interface INLEMediaSession {
    INLEMVInfo LIZ();

    HashMap<String, NLEEventTrace> LIZIZ(String str);

    INLEStickerRuntime LIZJ();

    INLEEffectRuntime LIZLLL();

    INLEFilterRuntime LJ();

    INLEMediaSettings LJFF();

    INLEMediaRuntime LJI();

    void LJII(NLEEditor nLEEditor);

    INLEPlayer LJIIIIZZ();

    void LJIIIZ(NLEModel nLEModel);

    INLEExporter LJIIJ();

    INLERhythmPointRuntime LJIIJJI();

    INLEBrushRuntime LJIIL();

    NLEModel getDataSource();
}
