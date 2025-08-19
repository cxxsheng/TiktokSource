package com.ss.android.ugc.aweme.sticker.view.internal.pager;

import X.C0RSW;
import X.C1825260xUP;
import X.C2235351CUg;
import X.InterfaceC1825350xUY;
import X.InterfaceC1826650xWe;
import X.InterfaceC1826730xWm;
import X.InterfaceC700250RSa;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.sticker.view.internal.pager.StickerCategoryPagerView;
import com.ss.android.ugc.effectmanager.effect.model.EffectCategoryModel;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS155S0400000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class StickerCategoryPagerView implements InterfaceC1826650xWe {
    public final ViewPager a;
    public final InterfaceC700250RSa b;
    public final C1825260xUP c;
    public final Function1<EffectCategoryModel, Boolean> d;
    public final HashMap<Integer, InterfaceC1826730xWm<Fragment>> e;
    public final List<EffectCategoryModel> f;
    public final Lazy g;
    public int h;
    public final PublishSubject<Integer> i;
    public final PublishSubject<Pair<Integer, Integer>> j;

    @Override // X.C0RS6
    public final Observable<Integer> LLLLZI() {
        Observable<Integer> observableHide = this.i.hide();
        Intrinsics.checkNotNullExpressionValue(observableHide, "hide(...)");
        return observableHide;
    }

    @Override // X.InterfaceC1826650xWe
    public final void LLLLL(final C2235351CUg listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0xWj
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                listener.onPageScrollStateChanged(i);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) throws Resources.NotFoundException {
                StickerCategoryPagerView stickerCategoryPagerView = this;
                Function1<EffectCategoryModel, Boolean> function1 = stickerCategoryPagerView.d;
                if (function1 != 0 && ((Boolean) function1.invoke(((ArrayList) stickerCategoryPagerView.f).get(i))).booleanValue()) {
                    StickerCategoryPagerView stickerCategoryPagerView2 = this;
                    stickerCategoryPagerView2.a.setCurrentItem(stickerCategoryPagerView2.h);
                    return;
                }
                StickerCategoryPagerView stickerCategoryPagerView3 = this;
                stickerCategoryPagerView3.j.onNext(TuplesKt.to(Integer.valueOf(stickerCategoryPagerView3.h), Integer.valueOf(i)));
                StickerCategoryPagerView stickerCategoryPagerView4 = this;
                stickerCategoryPagerView4.h = i;
                ((C1826690xWi) stickerCategoryPagerView4.g.getValue()).b.LJ = Integer.valueOf(this.h);
                listener.onPageSelected(i);
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
                listener.onPageScrolled(i, f, i2);
            }
        });
    }

    @Override // X.C0RS7
    public final void LIZ(List<? extends EffectCategoryModel> list) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(list, "list");
        if (this.a.getAdapter() != null) {
            this.a.setAdapter(null);
        }
        ((ArrayList) this.f).clear();
        ((ArrayList) this.f).addAll(list);
        this.a.setAdapter((PagerAdapter) this.g.getValue());
        this.a.setCurrentItem(this.b.Oa());
    }

    @Override // X.C0RS8
    public final void Q0(int i, boolean z) throws Resources.NotFoundException {
        this.a.setCurrentItem(i, z);
    }

    @Override // X.C0RS6
    public final void l(int i, boolean z) {
        InterfaceC1826730xWm<Fragment> interfaceC1826730xWm = this.e.get(Integer.valueOf(this.h));
        if (interfaceC1826730xWm != null) {
            interfaceC1826730xWm.l(0, z);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public StickerCategoryPagerView(ViewPager viewPager, InterfaceC700250RSa listViewModel, FragmentManager fragmentManager, C0RSW requiredDependency, C1825260xUP optionalDependency, InterfaceC1825350xUY<?, Fragment> categoryProvider, Function1<? super EffectCategoryModel, Boolean> function1) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(viewPager, "viewPager");
        Intrinsics.checkNotNullParameter(listViewModel, "listViewModel");
        Intrinsics.checkNotNullParameter(fragmentManager, "fragmentManager");
        Intrinsics.checkNotNullParameter(requiredDependency, "requiredDependency");
        Intrinsics.checkNotNullParameter(optionalDependency, "optionalDependency");
        Intrinsics.checkNotNullParameter(categoryProvider, "categoryProvider");
        this.a = viewPager;
        this.b = listViewModel;
        this.c = optionalDependency;
        this.d = function1;
        this.e = new HashMap<>();
        this.f = new ArrayList();
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS155S0400000_36(this, (StickerCategoryPagerView) fragmentManager, (FragmentManager) requiredDependency, (C0RSW) categoryProvider, (InterfaceC1825350xUY<?, Fragment>) 20));
        this.g = lazy;
        this.h = -1;
        PublishSubject<Integer> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.i = publishSubjectCreate;
        PublishSubject<Pair<Integer, Integer>> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.j = publishSubjectCreate2;
        viewPager.setAdapter((PagerAdapter) lazy.getValue());
    }
}
