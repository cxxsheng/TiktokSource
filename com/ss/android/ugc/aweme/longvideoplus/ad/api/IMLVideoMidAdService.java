package com.ss.android.ugc.aweme.longvideoplus.ad.api;

import X.AnonymousClass1450;
import X.InterfaceC1684460tpJ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.EpisodeHighlight;
import java.util.List;
import kotlin.Pair;

/* loaded from: classes36.dex */
public interface IMLVideoMidAdService {
    Aweme LIZ(FragmentActivity fragmentActivity, Aweme aweme, String str);

    Pair<List<EpisodeHighlight>, Long> LIZIZ(Aweme aweme, long j, long j2);

    InterfaceC1684460tpJ LIZJ(FragmentActivity fragmentActivity, Aweme aweme, boolean z);

    InterfaceC1684460tpJ LIZLLL(AnonymousClass1450 anonymousClass1450, boolean z);

    void LJ(Aweme aweme, String str, String str2, String str3, boolean z);

    boolean LJFF();

    void LJI(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2);

    void LJII(FragmentActivity fragmentActivity, Aweme aweme);

    void LJIIIIZZ(FragmentActivity fragmentActivity, InterfaceC1684460tpJ interfaceC1684460tpJ);

    void LJIIIZ(Context context, Aweme aweme, View view, Aweme aweme2, View view2, View view3, boolean z, String str);

    Aweme LJIIJ(FragmentActivity fragmentActivity, Aweme aweme, String str);

    boolean LJIIJJI(Aweme aweme, String str);

    void LJIIL(FragmentActivity fragmentActivity, InterfaceC1684460tpJ interfaceC1684460tpJ);

    int LJIILIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i);

    void LJIILJJIL(FragmentActivity fragmentActivity, String str);

    boolean LJIILL(Aweme aweme, String str);

    String LJIILLIIL(FragmentActivity fragmentActivity, String str, Aweme aweme, int i, float f);

    String LJIIZILJ();

    float LJIJ(FragmentActivity fragmentActivity, String str, Aweme aweme, float f);

    void LJIJI(FragmentActivity fragmentActivity, Aweme aweme, String str);

    void LJIJJ(FragmentActivity fragmentActivity, Aweme aweme, String str);

    long LJIJJLI(FragmentActivity fragmentActivity, Aweme aweme, String str);

    boolean LJIL(FragmentActivity fragmentActivity, String str, Aweme aweme, Aweme aweme2);

    void LJJ(String str);
}
