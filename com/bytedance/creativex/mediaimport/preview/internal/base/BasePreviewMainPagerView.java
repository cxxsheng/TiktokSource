package com.bytedance.creativex.mediaimport.preview.internal.base;

import X.C1370380lej;
import X.C568500MBh;
import X.InterfaceC1360770lPE;
import androidx.viewpager.widget.PagerAdapter;
import androidx.viewpager.widget.ViewPager;
import com.bytedance.creativex.mediaimport.preview.internal.base.BasePreviewMainPagerView;
import com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialPagerView;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class BasePreviewMainPagerView<DATA> extends BaseMaterialPagerView<DATA> {
    public final List<C568500MBh<DATA>> LIZJ;
    public final PublishSubject<Pair<C568500MBh<DATA>, Integer>> LIZLLL;
    public final PublishSubject<Integer> LJ;
    public final Lazy LJFF;
    public final C1370380lej LJI;

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialPagerView
    public final List<C568500MBh<DATA>> LIZ() {
        return this.LIZJ;
    }

    @Override // com.bytedance.creativex.mediaimport.view.internal.base.BaseMaterialPagerView
    public final PagerAdapter LIZIZ() {
        return ((InterfaceC1360770lPE) this.LJFF.getValue()).LIZIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0lej, androidx.viewpager.widget.ViewPager$OnPageChangeListener] */
    public BasePreviewMainPagerView(ViewPager innerViewPager) {
        super(innerViewPager);
        Intrinsics.checkNotNullParameter(innerViewPager, "innerViewPager");
        this.LIZJ = new ArrayList();
        PublishSubject<Pair<C568500MBh<DATA>, Integer>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZLLL = publishSubjectCreate;
        PublishSubject<Integer> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LJ = publishSubjectCreate2;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29((BasePreviewMainPagerView) this, 54));
        ?? r0 = new ViewPager.SimpleOnPageChangeListener(this) { // from class: X.0lej
            public final /* synthetic */ BasePreviewMainPagerView<DATA> a;

            {
                this.a = this;
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
                this.a.LJ.onNext(Integer.valueOf(i));
            }

            @Override // androidx.viewpager.widget.ViewPager.SimpleOnPageChangeListener, androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                Object orNull = CollectionsKt___CollectionsKt.getOrNull(this.a.LIZJ, i);
                if (orNull != null) {
                    this.a.LIZLLL.onNext(TuplesKt.to(orNull, Integer.valueOf(i)));
                }
            }
        };
        this.LJI = r0;
        innerViewPager.addOnPageChangeListener(r0);
    }
}
