package com.ss.android.ugc.aweme.lvideo.theater.dynamic.presenter;

import X.C09HY;
import X.C09LB;
import X.C09LC;
import Y.AObserverS238S0100000_4;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.widget.NestedScrollingRecyclerView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.theater.dynamic.exp.LvTheaterDynamicABExp;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDataVM;
import com.ss.android.ugc.aweme.lvideo.theater.newui.viewmodel.TheaterDynamicDataVM;
import java.lang.reflect.GenericDeclaration;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class TheaterGuideDynamicPresenter extends QFragmentPresenter {
    public final Lazy a;
    public final Lazy b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TheaterGuideDynamicPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 533));
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 534));
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        ViewModelProvider viewModelProviderOf;
        GenericDeclaration genericDeclaration;
        NestedScrollingRecyclerView nestedScrollingRecyclerView = (NestedScrollingRecyclerView) getQuery().find(R.id.sy5).viewNullable();
        if (nestedScrollingRecyclerView == null) {
            return;
        }
        ((C09LB) this.a.getValue()).b.observe(getFragment(), new AObserverS238S0100000_4(nestedScrollingRecyclerView, 88));
        if (LvTheaterDynamicABExp.LIZ()) {
            viewModelProviderOf = ViewModelProviders.of(getFragment());
            genericDeclaration = TheaterDynamicDataVM.class;
        } else {
            viewModelProviderOf = ViewModelProviders.of(getFragment());
            genericDeclaration = TheaterDataVM.class;
        }
        C09HY c09hy = (C09HY) viewModelProviderOf.get((Class) genericDeclaration);
        c09hy.h.observe(getQContext().lifecycleOwner(), new C09LC(new ALambdaS477S0200000_4(this, (TheaterGuideDynamicPresenter) c09hy, (C09HY<? extends Object, ? extends Object>) 88)));
    }
}
