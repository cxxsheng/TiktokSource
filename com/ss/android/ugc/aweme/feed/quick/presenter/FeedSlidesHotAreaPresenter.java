package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1025120cfr;
import X.C1071130ds4;
import X.C1328480kZ9;
import X.C209100kY;
import X.InterfaceC1031800cqd;
import X.InterfaceC21581719Rk;
import X.InterfaceC861103Hy;
import Y.ACListenerS25S0300000_24;
import Y.ACListenerS37S0200000_24;
import Y.ACListenerS4S0300000_2;
import Y.AObserverS254S0100000_24;
import android.graphics.Rect;
import android.util.TypedValue;
import android.view.TouchDelegate;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.service.PhotosService;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.feed.experiment.FeedDescExpandRangeExperiment;
import com.ss.android.ugc.aweme.feed.experiment.FeedDescHotAreaExpandExperiment;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class FeedSlidesHotAreaPresenter extends IExtendBusinessFeedSyncPresenter<InterfaceC861103Hy, InterfaceC1031800cqd> {
    public boolean f;
    public boolean g;
    public Aweme h;
    public FeedItemFragmentVM i;
    public InterfaceC1031800cqd k;
    public FrameLayout l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f10047m;
    public FrameLayout n;
    public FrameLayout o;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 533));
    public int e = -1;
    public List<? extends InterfaceC1031800cqd> j = CollectionsKt__CollectionsKt.emptyList();
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 534));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 532));

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC861103Hy> U() {
        return InterfaceC861103Hy.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedSyncPresenter
    public final Class<InterfaceC1031800cqd> W() {
        return InterfaceC1031800cqd.class;
    }

    @Override // X.C818150VwQ
    public final void unBindSafe() {
        super.unBindSafe();
        this.g = false;
        this.f = false;
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        if (c1025120cfr != null && FeedDescHotAreaExpandExperiment.LIZIZ) {
            C1328480kZ9.LIZ(c1025120cfr).LIZLLL(InterfaceC21581719Rk.class, (C1071130ds4) this.q.getValue());
        }
    }

    public final void Z() {
        int iIntValue;
        int marginEnd;
        Integer numValueOf;
        boolean z = FeedDescHotAreaExpandExperiment.LIZIZ;
        if ((z && !this.g) || this.f) {
            return;
        }
        if (z) {
            View viewViewNullable = getQuery().find(R.id.fv__res_0x7f0a2a33).viewNullable();
            if (viewViewNullable != null) {
                ViewGroup.LayoutParams layoutParams = viewViewNullable.getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    marginEnd = MarginLayoutParamsCompat.getMarginEnd((ViewGroup.MarginLayoutParams) layoutParams);
                } else {
                    marginEnd = 0;
                }
                Integer numValueOf2 = Integer.valueOf(marginEnd);
                if (numValueOf2 != null && numValueOf2.intValue() > 0 && (numValueOf = Integer.valueOf((ScreenUtils.getScreenWidth(getQContext().context()) - numValueOf2.intValue()) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ((Number) FeedDescHotAreaExpandExperiment.LIZ.getValue()).intValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())))) != null) {
                    iIntValue = numValueOf.intValue();
                } else {
                    return;
                }
            } else {
                return;
            }
        } else {
            iIntValue = ((Number) this.d.getValue()).intValue();
        }
        this.e = iIntValue;
        this.f = true;
        InterfaceC1031800cqd interfaceC1031800cqd = this.k;
        if (interfaceC1031800cqd != null && interfaceC1031800cqd.LJFF(this.h)) {
            FrameLayout frameLayout = this.o;
            if (frameLayout != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS25S0300000_24(frameLayout, interfaceC1031800cqd, this, 16));
            }
            Y(this.o, this.n);
        }
        if (this.k == null && z) {
            FrameLayout frameLayout2 = this.o;
            if (frameLayout2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, new ACListenerS37S0200000_24(this, frameLayout2, 36));
            }
            Y(this.o, this.n);
        }
    }

    @Override // X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        C1025120cfr c1025120cfr;
        QLiveData<Boolean> qLiveData;
        super.observeVM(fragment);
        List<? extends InterfaceC1031800cqd> list = this.j;
        if (list != null && !list.isEmpty() && (c1025120cfr = this.videoItemParams.feedItemFragment) != null) {
            this.i = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
            View viewViewNullable = getQuery().find(R.id.ig__res_0x7f0a3aac).viewNullable();
            if (viewViewNullable != null) {
                viewViewNullable.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0ds2
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        QLiveData<Rect> qLiveData2;
                        FeedItemFragmentVM feedItemFragmentVM = this.a.i;
                        if (feedItemFragmentVM != null && (qLiveData2 = feedItemFragmentVM.C6) != null) {
                            qLiveData2.setValue(new Rect(i, i2, i3, i4));
                        }
                    }
                });
            }
            FeedItemFragmentVM feedItemFragmentVM = this.i;
            if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
                qLiveData.observe(c1025120cfr, new AObserverS254S0100000_24(this, 9));
            }
        }
    }

    @Override // X.C818150VwQ
    public final void onBindSafe(QModel qModel) {
        final FrameLayout frameLayout;
        Integer num;
        super.onBindSafe(qModel);
        this.h = this.videoItemParams.getAweme();
        List<InterfaceC1031800cqd> listX = X();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listX) {
            if (((InterfaceC1031800cqd) obj).LIZIZ()) {
                arrayList.add(obj);
            }
        }
        this.j = arrayList;
        if (arrayList.isEmpty()) {
            return;
        }
        this.l = (FrameLayout) getQuery().find(R.id.nv7).viewNullable();
        this.f10047m = (FrameLayout) getQuery().find(R.id._4hy_res_0x7f0ac5e9).viewNullable();
        this.n = (FrameLayout) getQuery().find(R.id._4lb_res_0x7f0ac672).viewNullable();
        this.o = (FrameLayout) getQuery().find(R.id.fwg).viewNullable();
        FrameLayout frameLayout2 = this.l;
        if (frameLayout2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout2, null);
        }
        FrameLayout frameLayout3 = this.f10047m;
        if (frameLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout3, null);
        }
        FrameLayout frameLayout4 = this.n;
        if (frameLayout4 != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(frameLayout4, null);
        }
        FrameLayout frameLayout5 = this.o;
        if (frameLayout5 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout5, null);
        }
        FrameLayout frameLayout6 = this.l;
        if (frameLayout6 != null) {
            frameLayout6.getLayoutParams().width = -2;
            Object tag = frameLayout6.getTag(R.id.u_o);
            if ((tag instanceof Integer) && (num = (Integer) tag) != null) {
                frameLayout6.setPadding(frameLayout6.getPaddingLeft(), frameLayout6.getPaddingTop(), num.intValue(), frameLayout6.getPaddingBottom());
            }
            frameLayout6.requestLayout();
        }
        Aweme aweme = this.h;
        if (aweme != null && aweme.isAd()) {
            return;
        }
        Aweme aweme2 = this.h;
        if (aweme2 != null && aweme2.isOriginText) {
            return;
        }
        if (PhotosService.LIZIZ.LJJJ().isSlides(this.h) && !C209100kY.LIZ) {
            return;
        }
        C1025120cfr c1025120cfr = this.videoItemParams.feedItemFragment;
        if (c1025120cfr != null) {
            this.i = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, c1025120cfr);
            if (FeedDescHotAreaExpandExperiment.LIZIZ) {
                C1328480kZ9.LIZ(c1025120cfr).LIZIZ(InterfaceC21581719Rk.class, (C1071130ds4) this.q.getValue());
            }
        }
        this.f = false;
        Iterator<? extends InterfaceC1031800cqd> it = this.j.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1031800cqd next = it.next();
            if (next.LJJI(this.h)) {
                this.k = next;
                break;
            }
        }
        InterfaceC1031800cqd interfaceC1031800cqd = this.k;
        if (interfaceC1031800cqd != null) {
            if (interfaceC1031800cqd.LJJIJLIJ(this.h)) {
                if (!FeedDescExpandRangeExperiment.LIZLLL && (frameLayout = this.l) != null) {
                    TimonTransmit.android_view_View_post(frameLayout, new Runnable() { // from class: X.044E
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            View view;
                            ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                            Object parent = frameLayout.getParent();
                            if ((parent instanceof ViewGroup) && (view = (View) parent) != null) {
                                int iLJJI = (((C1621630sBy.LJJI() - view.getPaddingStart()) - view.getPaddingEnd()) - layoutParams2.getMarginStart()) - layoutParams2.getMarginEnd();
                                int iIntValue = ((Number) this.d.getValue()).intValue() - layoutParams2.getMarginStart();
                                if (frameLayout.getTag(R.id.u_o) == null) {
                                    FrameLayout frameLayout7 = frameLayout;
                                    frameLayout7.setTag(R.id.u_o, Integer.valueOf(frameLayout7.getPaddingRight()));
                                }
                                int paddingLeft = (iIntValue - iLJJI) - frameLayout.getPaddingLeft();
                                if (paddingLeft >= 0) {
                                    FrameLayout frameLayout8 = frameLayout;
                                    frameLayout8.setPadding(frameLayout8.getPaddingLeft(), frameLayout.getPaddingTop(), paddingLeft, frameLayout.getPaddingBottom());
                                }
                                layoutParams2.width = iIntValue;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams2);
                            }
                        }
                    });
                }
                FrameLayout frameLayout7 = this.l;
                if (frameLayout7 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout7, new ACListenerS4S0300000_2(frameLayout7, interfaceC1031800cqd, this, 89));
                }
            }
            FrameLayout frameLayout8 = this.f10047m;
            if (frameLayout8 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout8, new ACListenerS4S0300000_2(frameLayout8, interfaceC1031800cqd, this, 90));
            }
        }
        Z();
    }

    public final void Y(final View view, final View view2) {
        if (view == null || view2 == null) {
            return;
        }
        final int i = this.e;
        TimonTransmit.android_view_View_post(view2, new Runnable() { // from class: X.04Gb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Rect rect = new Rect();
                view.setEnabled(true);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(view, rect);
                rect.right = i;
                view2.setTouchDelegate(new TouchDelegate(rect, view));
            }
        });
    }
}
