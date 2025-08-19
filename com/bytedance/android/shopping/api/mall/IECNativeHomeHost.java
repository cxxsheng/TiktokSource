package com.bytedance.android.shopping.api.mall;

import X.C0OCF;
import X.C587220Mtp;
import X.InterfaceC564930Lyy;
import android.view.View;
import android.widget.FrameLayout;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECNativeHomeHost {
    void CB(String str);

    String DS();

    FrameLayout E7();

    Map<String, Object> G9();

    View J0(String str, String str2);

    boolean JB();

    void Jo();

    void Jv();

    void Jw();

    void L1();

    void LJJJJZ(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map map);

    void LJJLIIIIJ(String str, List<String> list, Long l, String str2, JSONObject jSONObject);

    C587220Mtp LLIIIL();

    void LLJJIJIL(Object obj);

    View LLLLII();

    void LLLZI(String str);

    Pair<Boolean, String> LLLZIL(String str, Object obj, Map<String, ? extends Object> map, Map<String, Object> map2);

    void Lm();

    void MC(Function1<? super Boolean, Unit> function1);

    void O2(Object obj);

    void O3(boolean z);

    void Qg();

    void RE();

    void Uh();

    void Vs();

    void Zv(int i);

    void aN(Function1<? super Boolean, Unit> function1);

    void f2(boolean z, String str, String str2, String str3, int i, int i2, int i3, Function0<Unit> function0, Function1<? super String, Unit> function1);

    void firstScreenInteractive();

    boolean gD();

    Map<String, Object> getPageInfo();

    Map<String, Object> getQueryMap();

    boolean isDarkMode();

    void j3(int i);

    InterfaceC564930Lyy j6();

    C0OCF ks();

    void mn();

    void notifySearchCardHeight(int i);

    boolean oO();

    void onNAStraightOutRenderEnd();

    Map<String, Object> p0(String str);

    void p3(String str, Boolean bool, JSONObject jSONObject);

    void pg();

    void s7(Map<String, ? extends Object> map, Set<String> set);

    void showError(Function0<Unit> function0);

    void showLoading();

    void showNormal();

    void ue();

    void v5();

    boolean w2();

    void xh();
}
