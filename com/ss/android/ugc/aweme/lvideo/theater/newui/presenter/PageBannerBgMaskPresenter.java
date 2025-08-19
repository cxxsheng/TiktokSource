package com.ss.android.ugc.aweme.lvideo.theater.newui.presenter;

import X.C09HY;
import X.C1689230tx0;
import Y.AObjectS144S0100000_4;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.MutableLiveData;
import androidx.viewpager2.widget.ViewPager2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter;
import com.ss.android.ugc.aweme.lvideo.EntItemStruct;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.PageState;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class PageBannerBgMaskPresenter extends QFragmentPresenter {
    public List<EntItemStruct> a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final Lazy f;
    public AObjectS144S0100000_4 g;
    public View h;
    public View i;
    public final PageBannerBgMaskPresenter$pageScrollObserver$1 j;

    public final float LLJJL() {
        if (TiktokSkinHelper.isNightMode()) {
            return 0.8f;
        }
        return 0.3f;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        this.a = null;
        if (this.g != null) {
            MutableLiveData<PageState> mutableLiveData = ((C09HY) this.d.getValue()).h;
            AObjectS144S0100000_4 aObjectS144S0100000_4 = this.g;
            Intrinsics.checkNotNull(aObjectS144S0100000_4);
            mutableLiveData.removeObserver(aObjectS144S0100000_4);
            MutableLiveData<PageState> mutableLiveData2 = ((C09HY) this.e.getValue()).h;
            AObjectS144S0100000_4 aObjectS144S0100000_42 = this.g;
            Intrinsics.checkNotNull(aObjectS144S0100000_42);
            mutableLiveData2.removeObserver(aObjectS144S0100000_42);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageBannerBgMaskPresenter$pageScrollObserver$1] */
    public PageBannerBgMaskPresenter(final Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.b = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 542));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 545));
        this.d = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 544));
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(fragment, 543));
        this.f = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(734));
        this.j = new ViewPager2.OnPageChangeCallback() { // from class: com.ss.android.ugc.aweme.lvideo.theater.newui.presenter.PageBannerBgMaskPresenter$pageScrollObserver$1
            public float a;
            public float b;

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageSelected(int i) {
                List<EntItemStruct> list = this.c.a;
                if (list != null && !list.isEmpty() && ((C1689230tx0) this.c.b.getValue()).g == 0) {
                    int size = (i - 1) % list.size();
                    int size2 = (i + 1) % list.size();
                    LIZIZ(list, fragment, this.c, size);
                    LIZIZ(list, fragment, this.c, size2);
                }
            }

            @Override // androidx.viewpager2.widget.ViewPager2.OnPageChangeCallback
            public final void onPageScrolled(int i, float f, int i2) {
                int size;
                float f2;
                int size2;
                List<EntItemStruct> list = this.c.a;
                if (list != null && !list.isEmpty() && ((C1689230tx0) this.c.b.getValue()).g == 0) {
                    int size3 = i % list.size();
                    if (f >= this.a) {
                        size2 = (i + 1) % list.size();
                        f2 = f;
                        size = size3;
                    } else {
                        size = (i + 1) % list.size();
                        f2 = 1 - f;
                        size2 = size3;
                    }
                    this.a = f;
                    if (Math.abs(this.b - f) > 0.1d) {
                        this.b = f;
                        LifecycleOwnerKt.getLifecycleScope(fragment).launchWhenResumed(new PageBannerBgMaskPresenter$pageScrollObserver$1$onPageScrolled$1(this.c, list, size, size2, f2, null));
                    }
                }
            }

            public static final void LIZIZ(List<EntItemStruct> list, Fragment fragment2, PageBannerBgMaskPresenter pageBannerBgMaskPresenter, int i) {
                if (i >= 0 && i < list.size()) {
                    LifecycleOwnerKt.getLifecycleScope(fragment2).launchWhenResumed(new PageBannerBgMaskPresenter$pageScrollObserver$1$onPageSelected$preLoadColor$1(pageBannerBgMaskPresenter, list, i, null));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        View viewViewNullable = getQuery().find(R.id.bob).viewNullable();
        if (viewViewNullable == null) {
            return;
        }
        this.h = viewViewNullable;
        View viewViewNullable2 = getQuery().find(R.id.boa).viewNullable();
        if (viewViewNullable2 == null) {
            return;
        }
        this.i = viewViewNullable2;
        this.g = new AObjectS144S0100000_4(this, 244);
        MutableLiveData<PageState> mutableLiveData = ((C09HY) this.d.getValue()).h;
        LifecycleOwner lifecycleOwner = getQContext().lifecycleOwner();
        AObjectS144S0100000_4 aObjectS144S0100000_4 = this.g;
        Intrinsics.checkNotNull(aObjectS144S0100000_4);
        mutableLiveData.observe(lifecycleOwner, aObjectS144S0100000_4);
        MutableLiveData<PageState> mutableLiveData2 = ((C09HY) this.e.getValue()).h;
        LifecycleOwner lifecycleOwner2 = getQContext().lifecycleOwner();
        AObjectS144S0100000_4 aObjectS144S0100000_42 = this.g;
        Intrinsics.checkNotNull(aObjectS144S0100000_42);
        mutableLiveData2.observe(lifecycleOwner2, aObjectS144S0100000_42);
    }
}
