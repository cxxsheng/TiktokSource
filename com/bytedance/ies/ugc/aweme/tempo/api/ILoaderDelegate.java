package com.bytedance.ies.ugc.aweme.tempo.api;

import X.C1523420pdZ;
import X.C1868920ycp;
import com.bytedance.ies.ugc.aweme.evil.EvilView;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes32.dex */
public interface ILoaderDelegate {
    void LIZ();

    void LIZIZ(ITempoLoadListener iTempoLoadListener);

    boolean LIZJ();

    void LIZLLL();

    void LJ();

    void LJFF(String str, Map<String, ? extends Object> map);

    void LJI(C1523420pdZ c1523420pdZ);

    void LJII();

    void config(Function1<? super C1868920ycp, Unit> function1);

    LoadStatus getStatus();

    void load();

    EvilView realView();
}
