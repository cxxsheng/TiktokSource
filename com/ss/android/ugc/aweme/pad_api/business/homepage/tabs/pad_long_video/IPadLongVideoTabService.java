package com.ss.android.ugc.aweme.pad_api.business.homepage.tabs.pad_long_video;

import X.C14IH;
import X.C19249110Cg;
import X.C1B7H;
import X.InterfaceC1700550uFG;
import X.InterfaceC2202871B3i;
import android.content.Context;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* loaded from: classes49.dex */
public interface IPadLongVideoTabService {
    void LIZ(int i, String str);

    InterfaceC2202871B3i LIZIZ(int i, String str);

    InterfaceC1700550uFG LIZJ(Context context, Function2<Object, ? super Integer, Unit> function2, Function2<Object, ? super Integer, Unit> function22);

    InterfaceC1700550uFG LIZLLL(Context context, Function2<Object, ? super Integer, Unit> function2, Function2<Object, ? super Integer, Unit> function22);

    boolean LJ();

    int LJFF(String str);

    InterfaceC1700550uFG LJI(Context context, Function2<Object, ? super Integer, Unit> function2, Function2<Object, ? super Integer, Unit> function22, boolean z);

    boolean LJII();

    void LJIIIIZZ(Context context, String str, String str2, Map map);

    boolean LJIIIZ();

    boolean LJIIJ(Context context);

    void LJIIJJI();

    RecyclerView.LayoutManager LJIIL(Context context, C1B7H c1b7h, C19249110Cg c19249110Cg);

    <T> void LJIILIIL(float f, ArrayList<T> arrayList, boolean z, String str);

    void LJIILJJIL(int i);

    void LJIILL(int i);

    String LJIILLIIL();

    List<Aweme> LJIIZILJ();

    RecyclerView.LayoutManager LJIJ(Context context);

    boolean LJIJI();

    int LJIJJ();

    void LJIJJLI(C14IH c14ih);

    void LJIL(List list, boolean z);

    String LJJ();
}
