package com.ss.android.ugc.aweme.privacy.service;

import X.AnonymousClass1149;
import X.AnonymousClass1167;
import X.C1FTD;
import X.InterfaceC1024670cf8;
import X.InterfaceC1232160i3n;
import X.InterfaceC1921550zzi;
import X.InterfaceC19301810Wn;
import X.InterfaceC748960TJj;
import X.InterfaceC821760W5j;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.jvm.functions.Function2;

/* loaded from: classes33.dex */
public interface IPrivacyService {
    void LIZ(String str);

    void LIZIZ(Triple<Integer, Integer, Boolean> triple, Triple<Integer, Integer, Boolean> triple2, boolean z, Pair<Boolean, Boolean> pair, String str, String str2, String str3, String str4);

    InterfaceC748960TJj LIZJ();

    void LIZLLL(String str, String str2, List list);

    boolean LJ(Aweme aweme, String str);

    Observable<Boolean> LJFF();

    boolean LJI(Aweme aweme);

    void LJII(String str, List list);

    InterfaceC1024670cf8 LJIIIIZZ();

    InterfaceC1232160i3n LJIIIZ();

    boolean LJIIJ(Aweme aweme, String str);

    InterfaceC821760W5j LJIIJJI();

    void LJIIL(C1FTD c1ftd, Integer num, Integer num2, Integer num3, String str);

    boolean LJIILIIL();

    boolean LJIILJJIL();

    boolean LJIILL();

    AnonymousClass1149 LJIILLIIL();

    String LJIIZILJ();

    boolean LJIJ(Aweme aweme, String str);

    InterfaceC19301810Wn LJIJI();

    boolean LJIJJ();

    String LJIJJLI();

    void LJIL(int i, int i2, String str);

    boolean LJJ();

    void LJJI(InterfaceC1921550zzi interfaceC1921550zzi, String str, Function2 function2);

    AnonymousClass1167 LJJIFFI();

    Map<String, String> getDefaultMapForMoment();

    String replaceBrand(String str, Map<String, String> map);
}
