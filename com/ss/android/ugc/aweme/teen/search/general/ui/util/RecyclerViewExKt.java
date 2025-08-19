package com.ss.android.ugc.aweme.teen.search.general.ui.util;

import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class RecyclerViewExKt {
    public static final List<View> LIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        return LIZIZ(recyclerView, AFLambdaS355S0000000_3.get$arr$(678));
    }

    public static final List<View> LIZJ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
        return LIZIZ(recyclerView, AFLambdaS355S0000000_3.get$arr$(679));
    }

    public static final List<View> LIZIZ(RecyclerView recyclerView, Function1<? super LinearLayoutManager, Pair<Integer, Integer>> function1) {
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        if ((layoutManager instanceof LinearLayoutManager) && layoutManager != null) {
            ArrayList arrayList = new ArrayList();
            Pair<Integer, Integer> pairInvoke = function1.invoke(layoutManager);
            int iMin = Math.min(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue());
            int iMax = Math.max(pairInvoke.getFirst().intValue(), pairInvoke.getSecond().intValue());
            if (iMin <= iMax) {
                while (true) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(iMin);
                    if (viewFindViewByPosition != null) {
                        arrayList.add(viewFindViewByPosition);
                    }
                    if (iMin == iMax) {
                        break;
                    }
                    iMin++;
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }
}
