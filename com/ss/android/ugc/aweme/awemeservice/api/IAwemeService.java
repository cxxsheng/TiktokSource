package com.ss.android.ugc.aweme.awemeservice.api;

import com.ss.android.ugc.aweme.awemeservice.api.IAwemeCollectEventDispatcher;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;

/* loaded from: classes33.dex */
public interface IAwemeService {
    void LIZ(List<Aweme> list);

    void LIZIZ(int i, Aweme aweme);

    void LIZJ(int i, String str);

    void LIZLLL();

    boolean LJ(Aweme aweme);

    Aweme LJFF(String str, Aweme aweme);

    Aweme LJI(String str);

    void LJII(String str);

    Aweme LJIIIIZZ(int i, String str);

    Aweme LJIIIZ(Aweme aweme, String str, String str2);

    void LJIIJ(int i, Aweme aweme);

    Aweme LJIIJJI(String str);

    void LJIIL();

    void LJIILIIL(Aweme aweme);

    Aweme LJIILJJIL(Aweme aweme, String str);

    void LJIILL(Aweme aweme, int i, IAwemeCollectEventDispatcher.CollectEventReason collectEventReason);

    void LJIILLIIL(long j, String str);

    void LJIIZILJ(int i, List list);

    Aweme LJIJ(int i, Aweme aweme);

    Aweme LLIIIZ(Aweme aweme);

    Aweme LLIIJI(String str);

    void clearCache();

    Aweme getAwemeById(String str);

    Aweme updateAweme(Aweme aweme, int i);
}
