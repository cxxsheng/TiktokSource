package com.ss.android.ugc.aweme.commercialize.search.service;

import X.C1FFE;
import X.C1FFF;
import X.C951690alQ;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class SearchViewCheckShowService implements ISearchViewCheckShowService {
    public static volatile SearchViewCheckShowService LIZ;

    public static SearchViewCheckShowService LJII() {
        if (LIZ == null) {
            synchronized (SearchViewCheckShowService.class) {
                if (LIZ == null) {
                    LIZ = new SearchViewCheckShowService();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService
    public final void LIZJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
    }

    public static ISearchViewCheckShowService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchViewCheckShowService.class, false);
        if (serviceFromMap != null) {
            return (ISearchViewCheckShowService) serviceFromMap;
        }
        return LJII();
    }

    public static C1FFE LJIIIIZZ(View view) {
        ViewModelProvider viewModelProviderLIZIZ;
        Context context = view.getContext();
        if ((context instanceof FragmentActivity) && (viewModelProviderLIZIZ = C951690alQ.LIZIZ((FragmentActivity) context, null, true)) != null) {
            return (C1FFE) viewModelProviderLIZIZ.get(C1FFE.class);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService
    public final void LIZIZ(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1FFE c1ffeLJIIIIZZ = LJIIIIZZ(recyclerView);
        if (c1ffeLJIIIIZZ != null) {
            recyclerView.removeOnScrollListener(c1ffeLJIIIIZZ.c);
            ((ArrayList) c1ffeLJIIIIZZ.a).remove(recyclerView);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService
    public final void LJ(FragmentActivity activity) {
        C1FFE c1ffe;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(activity, null, true);
        if (viewModelProviderLIZIZ != null && (c1ffe = (C1FFE) viewModelProviderLIZIZ.get(C1FFE.class)) != null) {
            c1ffe.Yk1();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService
    public final void LJFF(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        C1FFE c1ffeLJIIIIZZ = LJIIIIZZ(recyclerView);
        if (c1ffeLJIIIIZZ != null) {
            ((ArrayList) c1ffeLJIIIIZZ.a).add(recyclerView);
            recyclerView.addOnScrollListener(c1ffeLJIIIIZZ.c);
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService
    public final void LIZ(FragmentActivity activity) {
        C1FFE c1ffe;
        Intrinsics.checkNotNullParameter(activity, "activity");
        ViewModelProvider viewModelProviderLIZIZ = C951690alQ.LIZIZ(activity, null, true);
        if (viewModelProviderLIZIZ != null && (c1ffe = (C1FFE) viewModelProviderLIZIZ.get(C1FFE.class)) != null) {
            Collection<C1FFF> collectionValues = c1ffe.b.values();
            Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
            for (C1FFF c1fff : collectionValues) {
                ThreadUtils.LIZ(c1fff.h);
                c1fff.a.removeOnAttachStateChangeListener(c1fff);
            }
            c1ffe.b.clear();
            ((ArrayList) c1ffe.a).clear();
        }
    }

    @Override // com.ss.android.ugc.aweme.commercialize.search.service.ISearchViewCheckShowService
    public final void LIZLLL(View view, Runnable callback) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C1FFE c1ffeLJIIIIZZ = LJIIIIZZ(view);
        if (c1ffeLJIIIIZZ != null) {
            C1FFF c1fff = c1ffeLJIIIIZZ.b.get(view);
            if (c1fff != null) {
                ThreadUtils.LIZ(c1fff.h);
                c1fff.a.removeOnAttachStateChangeListener(c1fff);
            }
            c1ffeLJIIIIZZ.b.put(view, new C1FFF(view, callback));
            c1ffeLJIIIIZZ.Yk1();
        }
    }
}
