package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1078980e4j;
import X.C202392141b;
import X.C514220JzN;
import X.C818070VwI;
import X.InterfaceC1659530tB6;
import Y.AObjectS162S0100000_24;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.OptimizeCaptionMargin;
import com.ss.android.ugc.aweme.experiment.ViewLeakFixV3;
import com.ss.android.ugc.aweme.feed.experiment.FeedItemBottomAboveGapExperiment;
import com.ss.android.ugc.aweme.feed.mensa.config.FeedBottomAboveTimingAdvance;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.bottombar.experiment.FeedLeftBottomViewStyleExp;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class FeedItemBottomAbovePresenter extends FeedKtAsyncPresenter {
    public static final /* synthetic */ int C = 0;
    public View A;
    public View B;
    public FeedItemFragmentVM q;
    public C202392141b r;
    public C1078980e4j s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f10036t;
    public Runnable u;
    public View v;
    public View w;
    public View x;
    public View y;
    public View z;

    public final boolean LJJJLIIL() {
        if (this.A == null) {
            this.A = LJJJJZ(R.id.b3i);
        }
        View view = this.A;
        if (view == null) {
            return false;
        }
        int height = view.getHeight();
        if (view == null || !view.isShown() || height <= MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
            return false;
        }
        return true;
    }

    public final boolean LJJJLL() {
        if (this.z == null) {
            this.z = LJJJJZ(R.id.y9_);
        }
        View view = this.z;
        if (view == null) {
            return false;
        }
        int height = view.getHeight();
        if (view == null || !view.isShown() || height <= 0) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        C1078980e4j c1078980e4j;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ == null) {
            return;
        }
        if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ() && C818070VwI.LIZ(LJJIZ())) {
            getQuery().LJJ(new ALambdaS855S0100000_24(this, 529));
        }
        if (((Boolean) FeedItemBottomAboveGapExperiment.LIZ.getValue()).booleanValue() && (c1078980e4j = this.s) != null) {
            if (Intrinsics.areEqual(c1078980e4j.LIZ, awemeLJJIJLIJ.getAid())) {
                c1078980e4j.LIZJ = false;
            }
            if (Intrinsics.areEqual(c1078980e4j.LIZIZ, awemeLJJIJLIJ.getAid())) {
                c1078980e4j.LIZJ = false;
            }
        }
    }

    public final View LJJJJZ(int i) {
        try {
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), i);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.q.pre.fee199", "gtarvwcat1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public final void LJJJJLL(String str) {
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" [");
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        sb.append(aid);
        sb.append(']');
        StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(QModel qModel) {
        Aweme currentItem;
        IFeedDataContext iFeedDataContextFeedDataContext;
        if (((Boolean) FeedItemBottomAboveGapExperiment.LIZ.getValue()).booleanValue()) {
            if (this.s == null) {
                this.s = new C1078980e4j();
            }
            C1078980e4j c1078980e4j = this.s;
            if (c1078980e4j != null && c1078980e4j.LIZ == null) {
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                InterfaceC1659530tB6 interfaceC1659530tB6 = LJJIZ().mFeedContext;
                String aid = null;
                if (interfaceC1659530tB6 != null && (iFeedDataContextFeedDataContext = interfaceC1659530tB6.feedDataContext()) != null) {
                    currentItem = iFeedDataContextFeedDataContext.getCurrentItem();
                } else {
                    currentItem = null;
                }
                if (Intrinsics.areEqual(awemeLJJIJLIJ, currentItem)) {
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    if (awemeLJJIJLIJ2 != null) {
                        aid = awemeLJJIJLIJ2.getAid();
                    }
                    c1078980e4j.LIZ = aid;
                }
            }
        }
    }

    public final boolean LJJJZ(Aweme aweme) {
        C1078980e4j c1078980e4j;
        if (((Boolean) FeedItemBottomAboveGapExperiment.LIZ.getValue()).booleanValue() && (c1078980e4j = this.s) != null) {
            if (!(getQContext().activity() instanceof IMainActivity)) {
                if (!Intrinsics.areEqual(c1078980e4j.LIZ, aweme.getAid()) || !c1078980e4j.LIZJ) {
                    return false;
                }
                return true;
            }
            if (LJJIZ().mFeedContext.feedDataContext().getAwemePosition(aweme.getAid()) == 0) {
                if (!Intrinsics.areEqual(c1078980e4j.LIZIZ, aweme.getAid())) {
                    c1078980e4j.LIZIZ = aweme.getAid();
                    c1078980e4j.LIZJ = true;
                    return true;
                }
                return c1078980e4j.LIZJ;
            }
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        MutableLiveData<Boolean> mutableLiveData;
        C202392141b c202392141b;
        MutableLiveData<Boolean> mutableLiveData2;
        C202392141b c202392141b2;
        QLiveData qLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.q = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        FragmentActivity fragmentActivityActivity = getQContext().activity();
        Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        this.r = (C202392141b) ViewModelProviders.of(fragmentActivityActivity).get(C202392141b.class);
        if (FeedLeftBottomViewStyleExp.LIZ() && OptimizeCaptionMargin.LIZ()) {
            AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 69);
            if (((Boolean) FeedBottomAboveTimingAdvance.LIZ.getValue()).booleanValue()) {
                FeedItemFragmentVM feedItemFragmentVM = this.q;
                if (feedItemFragmentVM != null && (qLiveData2 = (QLiveData) feedItemFragmentVM.l6.getValue()) != null) {
                    qLiveData2.observe(fragment, aObjectS162S0100000_24);
                }
            } else {
                FeedItemFragmentVM feedItemFragmentVM2 = this.q;
                if (feedItemFragmentVM2 != null && (qLiveData = feedItemFragmentVM2.m6) != null) {
                    qLiveData.observe(fragment, aObjectS162S0100000_24);
                }
            }
            String eventType = LJJIZ().getEventType();
            MutableLiveData<Boolean> mutableLiveData3 = null;
            if (Intrinsics.areEqual("homepage_fresh", eventType) && (c202392141b2 = this.r) != null) {
                mutableLiveData = c202392141b2.g;
            } else {
                mutableLiveData = null;
            }
            if (Intrinsics.areEqual("homepage_trending", eventType)) {
                C202392141b c202392141b3 = this.r;
                if (c202392141b3 != null) {
                    mutableLiveData = c202392141b3.h;
                } else {
                    mutableLiveData = null;
                }
            }
            if (Intrinsics.areEqual("homepage_learn", eventType)) {
                C202392141b c202392141b4 = this.r;
                if (c202392141b4 != null) {
                    mutableLiveData3 = c202392141b4.e;
                }
                mutableLiveData = mutableLiveData3;
            }
            LifecycleOwner lifecycleOwnerActivity = fragment;
            if (!ViewLeakFixV3.LIZ()) {
                lifecycleOwnerActivity = getQContext().activity();
            }
            if (mutableLiveData != null) {
                mutableLiveData.observe(lifecycleOwnerActivity, new C514220JzN(new ALambdaS908S0100000_24(this, 469)));
            }
            if (Intrinsics.areEqual("homepage_follow", eventType) && (c202392141b = this.r) != null && (mutableLiveData2 = c202392141b.f) != null) {
                mutableLiveData2.observe(lifecycleOwnerActivity, new C514220JzN(new ALambdaS908S0100000_24(this, 470)));
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:95:0x0249, code lost:
    
        if (r8 > 0) goto L96;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJLI(com.ss.android.ugc.aweme.feed.model.Aweme r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 787
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedItemBottomAbovePresenter.LJJJJLI(com.ss.android.ugc.aweme.feed.model.Aweme, boolean):void");
    }
}
