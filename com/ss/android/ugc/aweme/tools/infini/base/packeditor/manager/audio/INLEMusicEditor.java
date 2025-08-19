package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.audio;

import X.C712610Rqa;
import X.C712670Rqg;
import com.bytedance.ies.nle.editor_jni.NLEModel;
import com.bytedance.ies.nle.editor_jni.NLETrackSlot;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.AudioParams;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.audio.MusicParams;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes10.dex */
public interface INLEMusicEditor extends INLEEditor {
    C712670Rqg LIZIZ();

    AudioParams LIZJ(String str);

    List<C712610Rqa> LIZLLL();

    C712670Rqg LJJII(C712670Rqg c712670Rqg);

    String LJJIIZ(NLEModel nLEModel);

    void LJJIJLIJ(C712610Rqa c712610Rqa);

    NLEModel LJJJI(String str);

    void LJJJJIZL(int i);

    String LJJJJJ(String str, C712610Rqa c712610Rqa);

    void LJJJJJL(AudioParams.Type type, boolean z);

    void LJJJLIIL(NLEModel nLEModel);

    void LJJJLZIJ(AudioParams audioParams);

    void LJJLIIIJ();

    List<AudioParams> LJJLIIIJLLLLLLLZ();

    void LJJLJLI(String str, List list);

    boolean LJJLL(NLETrackSlot nLETrackSlot, NLETrackSlot nLETrackSlot2);

    MusicParams LJLJL(MusicParams musicParams, boolean z);

    void LJLJLJ(NLEModel nLEModel, List<Pair<String, String>> list, List<? extends AudioParams.Type> list2);

    void LJLLLL(AudioParams audioParams);

    String LLIIIJ(NLEModel nLEModel, List list);

    void LLIIIL(C712610Rqa c712610Rqa);

    String LLIIZ(AudioParams.Type type);

    AudioParams LLIL(String str);

    AudioParams LLILII(AudioParams.Type type);

    AudioParams LLILLJJLI(AudioParams audioParams, boolean z, boolean z2);

    void LLIZLLLIL(AudioParams audioParams);

    AudioParams get(String str);

    MusicParams getMusic();
}
