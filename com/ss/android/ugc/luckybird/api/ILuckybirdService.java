package com.ss.android.ugc.luckybird.api;

import X.C0WDB;
import X.C1132320fSl;
import X.C1134720fWd;
import X.InterfaceC1106450en2;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes19.dex */
public interface ILuckybirdService {
    boolean LIZJ();

    void LIZLLL(C1132320fSl c1132320fSl);

    void LJ();

    <T extends C0WDB> T LJFF(Class<T> cls, boolean z);

    void LJI(Object obj);

    void LJII(String str, String str2, boolean z);

    C1134720fWd LJIIIIZZ();

    boolean LJIIIZ();

    void LJIIJ(String str);

    void LJIIJJI(String str);

    void LJIIL(String str, float f, boolean z);

    void LJIILIIL(FragmentActivity fragmentActivity, String str);

    Pair<Integer, String> LJIILJJIL();

    void LJIILL();

    void LJIILLIIL(InterfaceC1106450en2 interfaceC1106450en2);

    void LJIIZILJ(String str, C1134720fWd c1134720fWd, Function0<Unit> function0);

    void LJIJ(String str, C1134720fWd c1134720fWd, Function0<Unit> function0);

    void LJIJI(InterfaceC1106450en2 interfaceC1106450en2);

    void LJIJJ(String str, boolean z);

    boolean LJIJJLI();

    void LJIL(Aweme aweme);

    float getPendantOriginTopMargin();

    void init(int i);
}
