package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C0LML;
import X.C1319610kKq;
import X.C1319820kLB;
import X.C509550Jrq;
import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import Y.AUListenerS36S0110000_1;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.detail.ui.fragment.DetailBottomManagerFragment;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import kotlin.jvm.internal.ALambdaS486S0200000_13;
import kotlin.jvm.internal.ALambdaS501S0200000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotDetailBottomCommentPresenter extends AbstractC1319510kKg {
    public C1319610kKq a;
    public ValueAnimator b;
    public boolean c;

    public static View W(C1319820kLB c1319820kLB) {
        if (BravoCommentDetailFeedInputOptAB.LIZIZ()) {
            DetailBottomManagerFragment detailBottomManagerFragment = c1319820kLB.e.r;
            if (detailBottomManagerFragment != null) {
                return detailBottomManagerFragment.getView();
            }
            return null;
        }
        C0LML c0lmlLLLLILI = c1319820kLB.e.LLLLILI();
        if (c0lmlLLLLILI != null) {
            return c0lmlLLLLILI.getView();
        }
        return null;
    }

    public final void X(boolean z) {
        if (getView().getVisibility() == 0 && getView().getAlpha() == 1.0f) {
            if (z) {
                ViewUtils.LJIILJJIL(false, getView());
                this.c = true;
                return;
            }
        } else if (z) {
            return;
        }
        if (this.c) {
            ViewUtils.LJIILJJIL(true, getView());
        }
        this.c = false;
    }

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        hotSpotDetailPageContext.getClass();
        C1319610kKq c1319610kKq = hotSpotDetailPageContext.h;
        this.a = c1319610kKq;
        MutableLiveData<Integer> mutableLiveData = c1319610kKq.o;
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        Intrinsics.checkNotNull(fragmentActivity);
        mutableLiveData.observe(fragmentActivity, new Observer() { // from class: X.03Bx
            @Override // androidx.lifecycle.Observer
            public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
            }
        });
        C1319610kKq c1319610kKq2 = this.a;
        C1319610kKq c1319610kKq3 = null;
        if (c1319610kKq2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
            c1319610kKq2 = null;
        }
        c1319610kKq2.h.observe(hotSpotDetailPageContext.b, new C509550Jrq(new ALambdaS486S0200000_13(this, hotSpotDetailPageContext, 38)));
        C1319610kKq c1319610kKq4 = this.a;
        if (c1319610kKq4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("stateViewModel");
        } else {
            c1319610kKq3 = c1319610kKq4;
        }
        c1319610kKq3.a.observe(hotSpotDetailPageContext.b, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 9));
        hotSpotDetailPageContext.h.d.observe(hotSpotDetailPageContext.b, new C509550Jrq(new ALambdaS501S0200000_28(hotSpotDetailPageContext, this, 35)));
        hotSpotDetailPageContext.h.l.observe(hotSpotDetailPageContext.a, new C509550Jrq(new ALambdaS501S0200000_28(hotSpotDetailPageContext, this, 36)));
        hotSpotDetailPageContext.i.b.observe(hotSpotDetailPageContext.a, new AObjectS83S0200000_28(this, hotSpotDetailPageContext, 10));
        hotSpotDetailPageContext.h.w.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C509550Jrq(new ALambdaS912S0100000_28(hotSpotDetailPageContext, 163)));
        hotSpotDetailPageContext.h.p.observe(hotSpotDetailPageContext.b, new AObjectS165S0100000_28(this, 65));
        hotSpotDetailPageContext.h.q.observe(hotSpotDetailPageContext.b, new C509550Jrq(new ALambdaS912S0100000_28(this, 164)));
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        HotSpotDetailPageFragment hotSpotDetailPageFragment = hotSpotDetailPageContext.a;
        String eventType = hotSpotDetailPageContext.c.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        iCleanModeExecutorLJJIIJ.observeNonHolderClean(hotSpotDetailPageFragment, eventType, new AObjectS165S0100000_28(this, 64));
    }

    public final void V(View view, boolean z) {
        ValueAnimator valueAnimator = this.b;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        if (view == null) {
            return;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS36S0110000_1(view, z, 0));
        valueAnimatorOfFloat.start();
        this.b = valueAnimatorOfFloat;
    }
}
