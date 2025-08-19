package com.ss.android.ugc.aweme.ml.video.channel.pad.v1.repository.pack.base;

import X.C1CY7;
import X.InterfaceC2384161IEp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.concurrent.ConcurrentLinkedDeque;

/* loaded from: classes49.dex */
public interface PadElementPacker {
    int LIZ();

    boolean LIZIZ();

    boolean LIZJ(Aweme aweme);

    void LIZLLL();

    void LJ(Aweme aweme);

    String LJFF();

    ArrayList<Aweme> LJI();

    boolean LJII();

    String LJIIIIZZ(InterfaceC2384161IEp interfaceC2384161IEp);

    boolean LJIIIZ();

    void LJIIJ();

    void LJIIJJI();

    int LJIIL(InterfaceC2384161IEp interfaceC2384161IEp);

    void LJIILIIL();

    C1CY7 LJIILJJIL(InterfaceC2384161IEp interfaceC2384161IEp, String str);

    void clear();

    String getKey();

    ConcurrentLinkedDeque<Aweme> getList();

    int getPriority();
}
