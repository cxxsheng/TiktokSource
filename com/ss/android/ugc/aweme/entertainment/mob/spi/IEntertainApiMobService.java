package com.ss.android.ugc.aweme.entertainment.mob.spi;

import X.C03O2;
import X.C1695330u6q;
import X.InterfaceC1697110u9i;
import X.InterfaceC1697150u9m;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes28.dex */
public interface IEntertainApiMobService {
    InterfaceC1697110u9i LIZ();

    void LIZIZ(String str, EnterData enterData);

    InterfaceC1697150u9m LIZJ(String str);

    boolean LIZLLL(String str);

    void LJ(String str, List list, Map map, Aweme aweme);

    InterfaceC1697150u9m LJFF(String str, Function1<? super String, ? extends InterfaceC1697150u9m> function1);

    String LJI(String str, String str2);

    void LJII(String str);

    InterfaceC1697150u9m LJIIIIZZ();

    void LJIIIZ(String str, String str2, JSONObject jSONObject, boolean z, Aweme aweme);

    void LJIIJ(String str, String str2);

    void LJIIJJI(Map<String, String> map);

    InterfaceC1697150u9m LJIIL(String str, String str2, String str3);

    void LJIILIIL(String str, String str2, List<? extends C03O2> list, Map<String, String> map, Aweme aweme, Object obj);

    void LJIILJJIL(String str, String str2, String str3);

    void LJIILL(String str, String str2);

    Map<String, String> LJIILLIIL(String str, String str2, Map<String, String> map, Aweme aweme, List<String> list, Boolean bool, boolean z);

    void LJIIZILJ(Aweme aweme, String str, Map map);

    InterfaceC1697110u9i LJIJ(String str, String str2);

    void LJIJI(String str);

    void LJIJJ(String str, String str2, String str3);

    void LJIJJLI(InterfaceC1697150u9m interfaceC1697150u9m);

    void LJIL(String str, EnterData enterData);

    void LJJ(String str, Map<String, String> map);

    void LJJI(Map<String, String> map);

    void LJJIFFI(String str, String str2, Map<String, String> map, Aweme aweme, Object obj);

    Map LJJII(String str, C1695330u6q c1695330u6q);

    InterfaceC1697110u9i LJJIII();

    void LJJIIJ(Map<String, String> map);

    void LJJIIJZLJL(String str, Map<String, String> map);

    void LJJIIZ();

    String LJJIIZI(String str, String str2);

    void LJJIJ(String str);

    void LJJIJIIJI(String str, String str2);

    Map LJJIJIIJIL(String str, String str2, C1695330u6q c1695330u6q);

    void LJJIJIL(String str);

    void LJJIJL(String str);
}
