package com.ss.android.ugc.aweme.partshow.helper.delegate;

import X.AbstractC1178090gea;
import X.C1163530gH6;
import X.C1176750gcQ;
import X.C880720Ya3;
import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager.widget.ViewPager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.ui.CanSetDragLazyRtlViewPager;
import com.ss.android.ugc.aweme.partshow.widget.SearchPartShowLayout;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchPartShowFixFullScreenDelegate extends AbstractC1178090gea {
    public SearchIntermediateViewModel b;
    public CanSetDragLazyRtlViewPager c;
    public SearchPartShowLayout d;
    public boolean e;
    public final AObjectS164S0100000_26 f;
    public final C1176750gcQ g;
    public final Function0<Unit> h;

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onDestroy() {
        NextLiveData<Integer> nextLiveDataYl1;
        SearchIntermediateViewModel searchIntermediateViewModel = this.b;
        if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
            nextLiveDataYl1.removeObserver(this.f);
        }
        CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager = this.c;
        if (canSetDragLazyRtlViewPager != null) {
            canSetDragLazyRtlViewPager.removeOnPageChangeListener(this.g);
        }
    }

    @Override // X.AbstractC1178090gea, X.InterfaceC1176720gcN
    public final void onStart() {
        if (!this.e) {
            CanSetDragLazyRtlViewPager canSetDragLazyRtlViewPager = (CanSetDragLazyRtlViewPager) this.a.findViewById(R.id._4t1_res_0x7f0ac7d0);
            this.c = canSetDragLazyRtlViewPager;
            if (canSetDragLazyRtlViewPager != null) {
                canSetDragLazyRtlViewPager.addOnPageChangeListener(this.g);
            }
            this.e = true;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0gcQ] */
    public SearchPartShowFixFullScreenDelegate(FragmentActivity activity) {
        super(activity);
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.f = new AObjectS164S0100000_26(this, 98);
        this.g = new ViewPager.OnPageChangeListener() { // from class: X.0gcQ
            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrollStateChanged(int i) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageScrolled(int i, float f, int i2) {
            }

            @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
            public final void onPageSelected(int i) {
                C1178010geS searchPartShowGestureHandleManager;
                SearchPartShowLayout searchPartShowLayout = this.a.d;
                if (searchPartShowLayout != null && (searchPartShowGestureHandleManager = searchPartShowLayout.getSearchPartShowGestureHandleManager()) != null) {
                    searchPartShowGestureHandleManager.LIZ();
                }
            }
        };
        this.h = new ALambdaS857S0100000_26(this, 439);
    }

    @Override // X.InterfaceC1176720gcN
    public final void onCreate(Bundle bundle) {
        this.d = (SearchPartShowLayout) this.a.findViewById(R.id.xdp);
        SearchIntermediateViewModel.Companion companion = SearchIntermediateViewModel.Companion;
        FragmentActivity fragmentActivity = this.a;
        companion.getClass();
        SearchIntermediateViewModel searchIntermediateViewModelLIZIZ = SearchIntermediateViewModel.Companion.LIZIZ(fragmentActivity);
        searchIntermediateViewModelLIZIZ.yl1().observe(this.a, this.f);
        this.b = searchIntermediateViewModelLIZIZ;
        C1163530gH6 c1163530gH6LIZ = C880720Ya3.LIZ(this.a);
        if (c1163530gH6LIZ != null) {
            c1163530gH6LIZ.d = this.h;
        }
    }
}
