package com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.maintrack;

import X.C503050JhM;
import X.InterfaceC732090Sgu;
import X.InterfaceC762350Toc;
import android.content.Context;
import com.ss.android.ugc.aweme.tools.biz.render.RenderBuz;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.INLEEditor;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.decoration.INLEDecoration;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.CanvasClip;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.MainTrackMode;
import com.ss.android.ugc.aweme.tools.infini.base.scenario.model.PreviewFrameConfig;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes11.dex */
public interface INLETrackEditor extends INLEEditor {
    void LJIILL(String str);

    InterfaceC762350Toc LJJIII();

    String LJJIIJ();

    void LJJIIZI(int i, int i2);

    String LJJJJI(CanvasClip canvasClip, int i, RenderBuz renderBuz);

    void LJJJJL(List<? extends Class<? extends INLEDecoration>> list);

    List LJJJJLL(int i, List list);

    String LJJJJZ(int i, CanvasClip canvasClip);

    InterfaceC732090Sgu LJJLIIJ(String str);

    void LJLIIIL(int i);

    String LJLIIL(List list);

    void LJLILLLLZI(List<? extends CanvasClip> list, List<String> list2, RenderBuz renderBuz);

    float LJLLJ();

    void LLD();

    void LLF(MainTrackMode mainTrackMode);

    InterfaceC732090Sgu LLII(long j);

    Observable<C503050JhM> LLIIII(Context context, PreviewFrameConfig previewFrameConfig);

    String LLILZ();

    List<InterfaceC732090Sgu> LLJ();

    int getClipCount();

    int getDuration();
}
