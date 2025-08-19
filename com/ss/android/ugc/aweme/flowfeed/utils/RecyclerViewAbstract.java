package com.ss.android.ugc.aweme.flowfeed.utils;

import X.C0ZIV;
import android.content.Context;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.search.api.business.OnScrollListenerOnce;
import java.util.HashMap;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public interface RecyclerViewAbstract {
    int LIZIZ();

    int LIZLLL();

    void LJ(Runnable runnable);

    void LJI(OnScrollListenerOnce onScrollListenerOnce);

    int LJII();

    int LJIIIIZZ(int i);

    void LJIIIZ(a0.b bVar);

    void LJIIJ(View.OnLayoutChangeListener onLayoutChangeListener);

    int LJIIJJI();

    void LJIIL(w wVar);

    void LJIILIIL(C0ZIV c0ziv);

    void LJIILJJIL(HashMap<Integer, Integer> map, Function0<Unit> function0);

    int LJIILL();

    void LJIILLIIL(w wVar);

    int LJIIZILJ(int i);

    boolean LJIJ();

    void LJIJI(Runnable runnable);

    boolean canScrollVertically();

    int computeVerticalScrollOffset();

    Context getContext();

    int getFirstVisibleItemPosition();

    int getOrientation();

    int getPaddingTop();

    @Deprecated(message = "")
    RecyclerView getRecyclerView();

    public static final class DefaultImpls {
        public static void LIZ(HashMap map, Function0 triggerUpdate) {
            Intrinsics.checkNotNullParameter(map, "map");
            Intrinsics.checkNotNullParameter(triggerUpdate, "triggerUpdate");
        }

        public static void addOnScrollListenerOnce(RecyclerViewAbstract recyclerViewAbstract, OnScrollListenerOnce listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        public static int getLastCompletelyVisibleItemPosition(RecyclerViewAbstract recyclerViewAbstract) {
            return -1;
        }

        public static Context getContext(RecyclerViewAbstract recyclerViewAbstract) {
            RecyclerView recyclerView = recyclerViewAbstract.getRecyclerView();
            if (recyclerView != null) {
                return recyclerView.getContext();
            }
            return null;
        }
    }
}
