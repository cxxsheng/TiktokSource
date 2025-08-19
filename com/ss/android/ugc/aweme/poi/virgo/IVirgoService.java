package com.ss.android.ugc.aweme.poi.virgo;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes19.dex */
public interface IVirgoService {
    <T> boolean LIZ(String str, T t2, VirgoCharacterType virgoCharacterType);

    Map<String, Object> LIZIZ(String str, VirgoStrategyType virgoStrategyType);

    <T> T LIZJ(String str, T t2, VirgoCharacterType virgoCharacterType);

    boolean LIZLLL(String str);

    boolean LJ(String str, VirgoStrategyType virgoStrategyType, Function1<? super Map<String, Object>, Unit> function1);

    void LJFF(String str);

    void LJI(String str);

    void LJII(String str, Function1<? super Map<String, ? extends Object>, Unit> function1);
}
