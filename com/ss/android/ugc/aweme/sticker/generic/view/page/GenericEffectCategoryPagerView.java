package com.ss.android.ugc.aweme.sticker.generic.view.page;

import X.C2235351CUg;
import X.InterfaceC1826640xWd;
import X.InterfaceC1826720xWl;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectCategoryModel;
import com.ss.android.ugc.aweme.sticker.generic.model.GenericEffectPanelModel;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Optional;
import com.ss.android.ugc.aweme.sticker.generic.view.api.GenericEffectDependency$Required;
import com.ss.android.ugc.aweme.sticker.generic.view.api.IGenericEffectCategoryViewProvider;
import com.ss.android.ugc.aweme.sticker.generic.view.internal.viewmodel.IGenericEffectCategoryListViewModel;
import com.ss.android.ugc.aweme.sticker.generic.view.page.GenericEffectCategoryPagerView;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class GenericEffectCategoryPagerView implements InterfaceC1826640xWd {
    public final ViewPager a;
    public final IGenericEffectCategoryListViewModel b;
    public final GenericEffectDependency$Optional c;
    public final HashMap<Integer, InterfaceC1826720xWl<Fragment>> d;
    public final List<GenericEffectCategoryModel> e;
    public final Lazy f;
    public int g;
    public final PublishSubject<Integer> h;
    public final PublishSubject<Pair<Integer, Integer>> i;

    @Override // X.InterfaceC1826250xW0
    public final Observable<Integer> LLLLZI() {
        Observable<Integer> observableHide = this.h.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1826540xWT
    public final RecyclerView xO() {
        InterfaceC1826720xWl<Fragment> interfaceC1826720xWl = this.d.get(Integer.valueOf(this.g));
        if (interfaceC1826720xWl != null) {
            return interfaceC1826720xWl.QJ();
        }
        return null;
    }

    @Override // X.InterfaceC1826640xWd
    public final void LLLLL(final C2235351CUg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0xWk
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                listener.onPageScrollStateChanged(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                GenericEffectCategoryPagerView genericEffectCategoryPagerView = this;
                Function1<? super GenericEffectCategoryModel, Boolean> function1 = genericEffectCategoryPagerView.c.LJIIIIZZ;
                if (function1 != null && function1.invoke(CollectionsKt___CollectionsKt.getOrNull(genericEffectCategoryPagerView.e, i)).booleanValue()) {
                    return;
                }
                GenericEffectCategoryPagerView genericEffectCategoryPagerView2 = this;
                genericEffectCategoryPagerView2.i.onNext(TuplesKt.to(Integer.valueOf(genericEffectCategoryPagerView2.g), Integer.valueOf(i)));
                GenericEffectCategoryPagerView genericEffectCategoryPagerView3 = this;
                genericEffectCategoryPagerView3.g = i;
                ((C1826680xWh) genericEffectCategoryPagerView3.f.getValue()).b.LJ = Integer.valueOf(this.g);
                listener.onPageSelected(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                listener.onPageScrolled(i, f, i2);
            }
        });
    }

    @Override // X.InterfaceC1826550xWU
    public final void LIZ(List<? extends GenericEffectCategoryModel> list) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.a.getAdapter() != null) {
            this.a.setAdapter(null);
        }
        ((ArrayList) this.e).clear();
        ((ArrayList) this.e).addAll(list);
        this.a.setAdapter((PagerAdapter) this.f.getValue());
        this.a.setCurrentItem(this.b.Oa());
    }

    @Override // X.InterfaceC1826540xWT
    public final void Q0(int i, boolean z) throws Resources.NotFoundException {
        this.a.setCurrentItem(i, true);
    }

    @Override // X.InterfaceC1826540xWT
    public final void pA(GenericEffectCategoryModel genericEffectCategoryModel, boolean z) throws Resources.NotFoundException {
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends GenericEffectCategoryModel>) this.e, genericEffectCategoryModel);
        if (iIndexOf != -1) {
            this.a.setCurrentItem(iIndexOf, z);
        }
    }

    @Override // X.InterfaceC1826250xW0
    public final void ca(GenericEffectPanelModel target, int i) {
        Intrinsics.checkNotNullParameter(target, "target");
        InterfaceC1826720xWl<Fragment> interfaceC1826720xWl = this.d.get(Integer.valueOf(this.g));
        if (interfaceC1826720xWl != null) {
            interfaceC1826720xWl.ca(target, i);
        }
    }

    @Override // X.InterfaceC1826250xW0
    public final void l(int i, boolean z) {
        InterfaceC1826720xWl<Fragment> interfaceC1826720xWl = this.d.get(Integer.valueOf(this.g));
        if (interfaceC1826720xWl != null) {
            interfaceC1826720xWl.l(i, false);
        }
    }

    public GenericEffectCategoryPagerView(ViewPager viewPager, IGenericEffectCategoryListViewModel listViewModel, FragmentManager fragmentManager, GenericEffectDependency$Required requiredDependency, GenericEffectDependency$Optional optionalDependency, IGenericEffectCategoryViewProvider<?, Fragment> categoryProvider) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
        this.a = viewPager;
        this.b = listViewModel;
        this.c = optionalDependency;
        this.d = new HashMap<>();
        this.e = new ArrayList();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS155S0400000_36(this, (GenericEffectCategoryPagerView) fragmentManager, (FragmentManager) requiredDependency, (GenericEffectDependency$Required) categoryProvider, (IGenericEffectCategoryViewProvider<?, Fragment>) 19));
        this.f = lazy;
        this.g = -1;
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.h = publishSubjectCreate;
        PublishSubject<Pair<Integer, Integer>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.i = publishSubjectCreate2;
        viewPager.setAdapter((PagerAdapter) lazy.getValue());
    }
}
