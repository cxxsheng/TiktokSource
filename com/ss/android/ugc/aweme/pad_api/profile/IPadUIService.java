package com.ss.android.ugc.aweme.pad_api.profile;

import X.C13KS;
import X.C1B4Y;
import X.C1B7N;
import X.C2391509Io;
import X.C814970VrI;
import X.InterfaceC19450710wY;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pad_impl.profile.PadUIService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public interface IPadUIService {
    public static final Companion LIZ = Companion.$$INSTANCE;

    boolean LIZ();

    boolean LIZIZ();

    int LIZJ();

    void LIZLLL(RecyclerView recyclerView, boolean z);

    C1B4Y LJ();

    boolean LJFF();

    C13KS LJI();

    void LJII(View view, ConstraintLayout constraintLayout, View view2);

    C1B7N LJIIIIZZ();

    C814970VrI LJIIIZ();

    boolean LJIIJ();

    InterfaceC19450710wY LJIIJJI();

    int LJIIL(BreakPointClass breakPointClass, String str);

    boolean LJIILIIL();

    boolean LJIILJJIL();

    void LJIILL(RecyclerView recyclerView, boolean z);

    void LJIILLIIL(RecyclerView recyclerView, C2391509Io c2391509Io);

    void LJIIZILJ(RecyclerView recyclerView, View view);

    void LJIJ(RecyclerView recyclerView, boolean z, Integer num);

    boolean isFold();

    boolean isPad();

    /* loaded from: classes33.dex */
    public static final class Companion {
        public static final /* synthetic */ Companion $$INSTANCE = new Companion();

        public final IPadUIService getInstance() {
            IPadUIService iPadUIServiceLJIJI;
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadUIService.class, false);
            if (serviceFromMap != null) {
                iPadUIServiceLJIJI = (IPadUIService) serviceFromMap;
            } else {
                iPadUIServiceLJIJI = PadUIService.LJIJI();
            }
            Intrinsics.checkNotNullExpressionValue(iPadUIServiceLJIJI, "getService(...)");
            return iPadUIServiceLJIJI;
        }
    }
}
