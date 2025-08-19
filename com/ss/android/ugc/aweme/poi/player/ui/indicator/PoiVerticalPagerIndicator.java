package com.ss.android.ugc.aweme.poi.player.ui.indicator;

import X.C0LZB;
import X.C0XNL;
import X.C10926048z;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.poi.player.ui.indicator.PoiVerticalPagerIndicator;
import defpackage.v2;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;

/* loaded from: classes6.dex */
public final class PoiVerticalPagerIndicator extends LinearLayout {
    public static final /* synthetic */ int l = 0;
    public final View a;
    public final PoiRecyclerPagerIndicator b;
    public final VerticalScrollTextView c;
    public final DmtTextView d;
    public final DmtTextView e;
    public ViewPager2 f;
    public final CoroutineScope g;
    public Job h;
    public int i;
    public final Lazy j;
    public final C0LZB k;

    static {
        new C10926048z();
    }

    private final PoiVerticalPagerIndicator$mPageChangeCallback$2$1 getMPageChangeCallback() {
        return (PoiVerticalPagerIndicator$mPageChangeCallback$2$1) this.j.getValue();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        Job job;
        Job job2;
        RecyclerView.Adapter adapter;
        Object objCreateFailure;
        super.onDetachedFromWindow();
        Job job3 = this.h;
        if ((job3 == null || !job3.isCompleted()) && (job = this.h) != null && !job.isCancelled() && (job2 = this.h) != null) {
            Job.DefaultImpls.cancel$default(job2, (CancellationException) null, 1, (Object) null);
        }
        ViewPager2 viewPager2 = this.f;
        if (viewPager2 != null) {
            viewPager2.unregisterOnPageChangeCallback(getMPageChangeCallback());
        }
        ViewPager2 viewPager22 = this.f;
        if (viewPager22 != null && (adapter = viewPager22.getAdapter()) != null) {
            try {
                adapter.unregisterAdapterDataObserver(this.k);
                objCreateFailure = Unit.INSTANCE;
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.ui.ind1.poi57", "odet2fwi", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.pl.ui.ind1.poi57", "com_ss_android_ugc_aweme_poi_player_ui_indicator_PoiVerticalPagerIndicator_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(ViewPager2 pager) {
        int itemCount;
        Intrinsics.checkNotNullParameter(pager, "pager");
        RecyclerView.Adapter adapter = pager.getAdapter();
        if (adapter != null && (itemCount = adapter.getItemCount()) != 0) {
            this.i = itemCount;
            pager.registerOnPageChangeCallback(getMPageChangeCallback());
            RecyclerView.Adapter adapter2 = pager.getAdapter();
            if (adapter2 != null) {
                adapter2.registerAdapterDataObserver(this.k);
            }
            getMPageChangeCallback().onPageScrollStateChanged(0);
            this.b.LIZ(pager);
            this.f = pager;
            this.c.LIZJ(String.valueOf(pager.getCurrentItem() + 1), 0.0f, "");
            this.e.setText(String.valueOf(itemCount));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v18, types: [X.0LZB] */
    public PoiVerticalPagerIndicator(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        setOrientation(0);
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d29c4, this);
        this.a = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t7b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (PoiRecyclerPagerIndicator) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t7d);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (VerticalScrollTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.t7c);
        DmtTextView dmtTextView = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        try {
            dmtTextView.setTypeface(C10926048z.LIZ(context));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.pl.ui.ind1.poi57", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "apply(...)");
        this.d = dmtTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a, R.id.t7e);
        DmtTextView dmtTextView2 = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        try {
            dmtTextView2.setTypeface(C10926048z.LIZ(context));
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.pl.ui.ind1.poi57", "<i", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th2));
        }
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "apply(...)");
        this.e = dmtTextView2;
        this.g = CoroutineScopeKt.MainScope();
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 656));
        this.k = new RecyclerView.AdapterDataObserver() { // from class: X.0LZB
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                int itemCount;
                RecyclerView.Adapter adapter;
                super.onChanged();
                PoiVerticalPagerIndicator poiVerticalPagerIndicator = this.LIZ;
                ViewPager2 viewPager2 = poiVerticalPagerIndicator.f;
                if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                poiVerticalPagerIndicator.i = itemCount;
                PoiVerticalPagerIndicator poiVerticalPagerIndicator2 = this.LIZ;
                poiVerticalPagerIndicator2.e.setText(String.valueOf(poiVerticalPagerIndicator2.i));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeInserted(int i, int i2) {
                int itemCount;
                RecyclerView.Adapter adapter;
                super.onItemRangeInserted(i, i2);
                PoiVerticalPagerIndicator poiVerticalPagerIndicator = this.LIZ;
                ViewPager2 viewPager2 = poiVerticalPagerIndicator.f;
                if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                poiVerticalPagerIndicator.i = itemCount;
                PoiVerticalPagerIndicator poiVerticalPagerIndicator2 = this.LIZ;
                poiVerticalPagerIndicator2.e.setText(String.valueOf(poiVerticalPagerIndicator2.i));
            }

            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onItemRangeRemoved(int i, int i2) {
                int itemCount;
                RecyclerView.Adapter adapter;
                super.onItemRangeRemoved(i, i2);
                PoiVerticalPagerIndicator poiVerticalPagerIndicator = this.LIZ;
                ViewPager2 viewPager2 = poiVerticalPagerIndicator.f;
                if (viewPager2 != null && (adapter = viewPager2.getAdapter()) != null) {
                    itemCount = adapter.getItemCount();
                } else {
                    itemCount = 0;
                }
                poiVerticalPagerIndicator.i = itemCount;
                PoiVerticalPagerIndicator poiVerticalPagerIndicator2 = this.LIZ;
                poiVerticalPagerIndicator2.e.setText(String.valueOf(poiVerticalPagerIndicator2.i));
            }
        };
    }
}
