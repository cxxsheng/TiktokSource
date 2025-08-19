package com.ss.android.ugc.aweme.ml.video.channel.repository.strategy;

import X.InterfaceC19910312oU;
import X.InterfaceC2202891B3k;
import X.InterfaceC942300aWH;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.ml.video.channel.repository.pack.ElementPacker;
import com.ss.android.ugc.aweme.ml.video.channel.repository.transformer.ICardTransformer;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import java.util.List;

/* loaded from: classes42.dex */
public interface PageLayoutStrategy extends InterfaceC2202891B3k {
    List<ElementPacker> LIZ();

    @Override // X.InterfaceC2202891B3k
    List<Aweme> LIZIZ(List<? extends Aweme> list);

    List<ICardTransformer> LIZJ();

    InterfaceC19910312oU LIZLLL();

    @Override // X.InterfaceC2202891B3k
    List<C2Model> LJ(List<? extends Aweme> list);

    List<C2Model> LJIIIIZZ();

    List<Aweme> LJIIIZ(List<? extends C2Model> list, boolean z);

    List<InterfaceC942300aWH> LJIILLIIL(List<? extends C2Model> list, boolean z);

    void LJIIZILJ(InterfaceC19910312oU interfaceC19910312oU);

    int getCacheSize();

    int getStyle();
}
