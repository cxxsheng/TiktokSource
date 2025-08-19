package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C1167404aj;
import X.C861260Xjl;
import X.C861490Xk8;
import X.RunnableC861280Xjn;
import android.view.View;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumEndMultiPhotoConsumePresenter extends SearchBasePresenter {
    public final C861260Xjl i = new C861260Xjl();
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 40));
    public final KFunction<Unit> k = new SearchPhotoAlbumEndMultiPhotoConsumePresenter$onRollToPlayRegionObserver$1(this);
    public final KFunction<Unit> l = new SearchPhotoAlbumEndMultiPhotoConsumePresenter$onRollOutPlayRegionObserver$1(this);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        QLiveData<Unit> qLiveData;
        QLiveData<Integer> qLiveData2;
        super.X();
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.j.getValue();
        if (c861490Xk8 != null && (qLiveData2 = c861490Xk8.d) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), new C1167404aj((Function1) this.k));
        }
        C861490Xk8 c861490Xk82 = (C861490Xk8) this.j.getValue();
        if (c861490Xk82 != null && (qLiveData = c861490Xk82.h) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), new C1167404aj((Function1) this.l));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        C861260Xjl c861260Xjl = this.i;
        Aweme aweme = model.f8617m;
        View view = getView();
        String eventType = model.getEventType();
        c861260Xjl.getClass();
        Intrinsics.checkNotNullParameter(view, "view");
        c861260Xjl.LIZ = aweme;
        c861260Xjl.LIZIZ = eventType;
        c861260Xjl.LIZJ = false;
        c861260Xjl.LIZLLL = false;
        ThreadUtils.runOnUiThread(new RunnableC861280Xjn(view, c861260Xjl));
    }
}
