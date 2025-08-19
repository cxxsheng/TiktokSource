package com.bytedance.android.shopping.api.mall;

import X.C0NEU;
import X.C583840MoN;
import X.C583870MoQ;
import X.C588060MvB;
import X.InterfaceC582490MmC;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes7.dex */
public interface IECNativeHomeContainer extends C0NEU {
    void Au();

    void C3(Map<String, ? extends Object> map);

    void EC(boolean z);

    void F8();

    void HB(Map<String, ? extends Object> map);

    void Hx(int i, boolean z);

    void LJJIIJZLJL(boolean z);

    void LJLZ(RecyclerView.OnScrollListener onScrollListener);

    View LLLLIIL();

    void LLLLLLLLLL(String str, boolean z);

    Pair<Boolean, String> LLLZIL(String str, Object obj, Map<String, ? extends Object> map, Map<String, Object> map2);

    void LLZZZIL();

    InterfaceC582490MmC Pe();

    void Y3(boolean z);

    void bottomTabChange(boolean z);

    boolean kc();

    void notifyMallBlockPopups(boolean z, String str);

    void pageRequestRetry();

    void parentControlVisible(boolean z);

    void parentPause();

    void parentResume();

    void qD(C583840MoN c583840MoN);

    void sd(String str, Map<String, ? extends Object> map, boolean z);

    C588060MvB se();

    void topTabChange(boolean z);

    void uk(Map<String, ? extends Object> map, boolean z, boolean z2, boolean z3, boolean z4, Function1<? super Boolean, Unit> function1);

    String wT();

    void z3(C583870MoQ c583870MoQ);

    void z6(Map<String, Object> map);
}
