package com.ss.android.ugc.aweme.hotspot.quick.presenter;

import X.AbstractC1319510kKg;
import X.C1319610kKq;
import X.C1319820kLB;
import X.C509570Jrs;
import Y.AObjectS126S0300000_22;
import Y.AObjectS160S0100000_22;
import Y.AObjectS165S0100000_28;
import Y.AObjectS78S0200000_22;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.cleanmode.ICleanModeExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.hotspot.HotSpotDetailPageFragment;
import com.ss.android.ugc.aweme.hotspot.ui.indicator.HotSpotVideoNumIndicatorView;
import io.reactivex.disposables.Disposable;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS245S0300000_22;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class HotSpotVideoNumPresenter extends AbstractC1319510kKg {
    public int a;
    public int b;
    public Disposable c;
    public Disposable d;
    public String e;
    public boolean f;

    public final void V(boolean z) {
        if (getView().getVisibility() == 0 && getView().getAlpha() == 1.0f) {
            if (z) {
                ViewUtils.LJIILJJIL(!z, getView());
                this.f = true;
                return;
            }
        } else if (z) {
            return;
        }
        if (this.f) {
            ViewUtils.LJIILJJIL(true, getView());
        }
        this.f = false;
    }

    @Override // X.AbstractC1319510kKg
    public final void U(C1319820kLB hotSpotDetailPageContext) {
        MutableLiveData<Pair<Integer, Integer>> mutableLiveData;
        Intrinsics.checkNotNullParameter(hotSpotDetailPageContext, "hotSpotDetailPageContext");
        FragmentActivity fragmentActivity = hotSpotDetailPageContext.b;
        if (fragmentActivity == null) {
            return;
        }
        HotSpotVideoNumIndicatorView hotSpotVideoNumIndicatorView = (HotSpotVideoNumIndicatorView) getQuery().find(R.id.kvj).view();
        C1319610kKq c1319610kKq = hotSpotDetailPageContext.h;
        if (c1319610kKq != null && (mutableLiveData = c1319610kKq.u) != null) {
            mutableLiveData.observe(fragmentActivity, new C509570Jrs(new ALambdaS245S0300000_22(hotSpotDetailPageContext, this, hotSpotVideoNumIndicatorView, 35)));
        }
        hotSpotDetailPageContext.h.i.observe(fragmentActivity, new AObjectS78S0200000_22(this, hotSpotVideoNumIndicatorView, 11));
        hotSpotDetailPageContext.h.h.observe(fragmentActivity, new AObjectS165S0100000_28(hotSpotDetailPageContext, 66));
        hotSpotDetailPageContext.h.z.observe(hotSpotDetailPageContext.a.getViewLifecycleOwner(), new C509570Jrs(new ALambdaS897S0100000_13(hotSpotDetailPageContext, 185)));
        hotSpotDetailPageContext.h.p.observe(hotSpotDetailPageContext.b, new AObjectS160S0100000_22(this, 237));
        hotSpotDetailPageContext.i.f.observe(fragmentActivity, new AObjectS160S0100000_22(this, 238));
        hotSpotDetailPageContext.i.e.observe(fragmentActivity, new AObjectS126S0300000_22(hotSpotDetailPageContext, this, hotSpotVideoNumIndicatorView, 2));
        hotSpotDetailPageContext.h.c.observe(fragmentActivity, new C509570Jrs(new ALambdaS912S0100000_28(hotSpotDetailPageContext, 168)));
        ICleanModeExecutor iCleanModeExecutorLJJIIJ = CleanModeServiceImpl.LJJIIJ();
        HotSpotDetailPageFragment hotSpotDetailPageFragment = hotSpotDetailPageContext.a;
        String eventType = hotSpotDetailPageContext.c.getEventType();
        if (eventType == null) {
            eventType = "";
        }
        iCleanModeExecutorLJJIIJ.observeHolderClean(hotSpotDetailPageFragment, eventType, new AObjectS165S0100000_28(this, 67));
    }
}
