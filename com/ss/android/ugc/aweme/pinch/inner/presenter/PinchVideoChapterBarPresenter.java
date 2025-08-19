package com.ss.android.ugc.aweme.pinch.inner.presenter;

import X.AbstractC1072510duI;
import X.C1072590duQ;
import X.C1214150hak;
import X.C1297210jki;
import X.C1401720mTH;
import X.C14HE;
import X.C1655760t51;
import X.C1658270t94;
import X.C1658410t9I;
import X.C1672480tVz;
import X.C19UD;
import X.InterfaceC1658360t9D;
import Y.AObjectS162S0100000_24;
import Y.AObjectS170S0100000_33;
import Y.AObserverS263S0100000_33;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.ChapterSeekBarColorOptExperiment;
import com.ss.android.ugc.aweme.feed.chapter.ChapterUtil;
import com.ss.android.ugc.aweme.feed.experiment.FollowUpPlaybackSequenceExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.ChapterOuterSeekBar;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.pinch.util.VideoPinchUtil;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.ugc.aweme.ChapterInfo;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PinchVideoChapterBarPresenter extends AbstractC1072510duI {
    public final ViewGroup k;
    public final ChapterOuterSeekBar l;

    /* renamed from: m, reason: collision with root package name */
    public FeedItemFragmentVM f11568m;
    public boolean n;
    public int o;
    public final Lazy p;

    @Override // X.AbstractC1072510duI
    public final void LJIILLIIL() {
        if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            LJIIZILJ(false);
        }
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIL() {
        Fragment fragment;
        C1658410t9I c1658410t9I;
        Fragment fragment2;
        Fragment fragment3;
        C1658410t9I c1658410t9I2 = this.f;
        Fragment fragment4 = null;
        if (c1658410t9I2 != null) {
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null) {
                fragment3 = c1658270t94.LIZIZ;
            } else {
                fragment3 = null;
            }
            c1658410t9I2.V30(fragment3, new AObjectS162S0100000_24(this, 101));
        }
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && (c1658410t9I = this.f) != null) {
            C1658270t94 c1658270t942 = this.b;
            if (c1658270t942 != null) {
                fragment2 = c1658270t942.LIZIZ;
            } else {
                fragment2 = null;
            }
            c1658410t9I.cE0(fragment2, new AObjectS162S0100000_24(this, 102));
        }
        C1658410t9I c1658410t9I3 = this.f;
        if (c1658410t9I3 != null) {
            C1658270t94 c1658270t943 = this.b;
            if (c1658270t943 != null) {
                fragment = c1658270t943.LIZIZ;
            } else {
                fragment = null;
            }
            c1658410t9I3.IS(fragment, new AObjectS162S0100000_24(this, 103));
        }
        InterfaceC1658360t9D interfaceC1658360t9D = this.g;
        if (interfaceC1658360t9D != null) {
            C1658270t94 c1658270t944 = this.b;
            if (c1658270t944 != null) {
                fragment4 = c1658270t944.LIZIZ;
            }
            interfaceC1658360t9D.j31(fragment4, new AObjectS170S0100000_33(this, 332));
        }
    }

    @Override // X.AbstractC1072510duI
    public final boolean LJIILIIL() {
        Aweme aweme;
        List<ChapterInfo> list;
        if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable()) {
            Disposable disposable = ChapterUtil.LIZ;
            if (ChapterUtil.LJFF(this.h)) {
                C19UD c19ud = C19UD.LIZ;
                Aweme aweme2 = this.h;
                c19ud.getClass();
                if (!C19UD.LJI(aweme2) && ((aweme = this.h) == null || aweme.chapterType != 1 || (list = aweme.chapterList) == null || list.isEmpty())) {
                    return false;
                }
            }
        }
        int i = C1672480tVz.LIZ;
        if (!C1672480tVz.LIZ(this.h, "always_show")) {
            return false;
        }
        return C1672480tVz.LIZIZ(this.h);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1072510duI
    public final void LJIILJJIL() {
        Fragment fragment;
        FragmentActivity fragmentActivity;
        String str;
        Fragment fragment2;
        if (this.l == null || this.e == null) {
            return;
        }
        C1297210jki c1297210jki = C1401720mTH.e;
        C1658270t94 c1658270t94 = this.b;
        FeedItemFragmentVM feedItemFragmentVM = null;
        if (c1658270t94 != null) {
            fragment = c1658270t94.LIZIZ;
        } else {
            fragment = null;
        }
        c1297210jki.getClass();
        C1297210jki.LIZ(fragment);
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 != null) {
            fragmentActivity = c1658270t942.LIZ;
            str = c1658270t942.LJ;
        } else {
            fragmentActivity = null;
            str = null;
        }
        C1072590duQ.LIZ(fragmentActivity, str);
        C1658270t94 c1658270t943 = this.b;
        if (c1658270t943 != null && (fragment2 = c1658270t943.LIZIZ) != 0 && (fragment2 instanceof QViewModelOwner)) {
            feedItemFragmentVM = (FeedItemFragmentVM) ViewModelProviders.of(fragment2, ((QViewModelOwner) fragment2).getFactory()).get(FeedItemFragmentVM.class);
        }
        this.f11568m = feedItemFragmentVM;
        this.l.setTranslationY(0.0f);
        if (this.l.getParent() == null) {
            this.k.addView(this.l);
        } else {
            this.l.setProgress(0.0f);
        }
    }

    public final void LJIIZILJ(boolean z) {
        Function0<? extends View> function0;
        View viewInvoke;
        ViewTreeObserver viewTreeObserver;
        Function0<? extends View> function02;
        View viewInvoke2;
        ViewTreeObserver viewTreeObserver2;
        if (z) {
            if (!this.n) {
                this.n = true;
                C1658270t94 c1658270t94 = this.b;
                if (c1658270t94 != null && (function02 = c1658270t94.LJIIIIZZ) != null && (viewInvoke2 = function02.invoke()) != null && (viewTreeObserver2 = viewInvoke2.getViewTreeObserver()) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(viewTreeObserver2, (ViewTreeObserver.OnGlobalLayoutListener) this.p.getValue());
                    return;
                }
                return;
            }
            return;
        }
        if (!this.n) {
            return;
        }
        this.n = false;
        C1658270t94 c1658270t942 = this.b;
        if (c1658270t942 == null || (function0 = c1658270t942.LJIIIIZZ) == null || (viewInvoke = function0.invoke()) == null || (viewTreeObserver = viewInvoke.getViewTreeObserver()) == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(viewTreeObserver, (ViewTreeObserver.OnGlobalLayoutListener) this.p.getValue());
    }

    public final void LJIJ(boolean z) {
        QLiveData<Boolean> qLiveData;
        C1658410t9I c1658410t9I;
        QLiveData<Boolean> qLiveData2;
        QLiveData<Boolean> qLiveData3;
        QLiveData<Boolean> qLiveData4;
        String aid;
        Aweme aweme;
        Aweme aweme2;
        if (FollowUpPlaybackSequenceExperiment.LIZIZ() && z) {
            C1658410t9I c1658410t9I2 = this.f;
            String aid2 = null;
            if (c1658410t9I2 != null && (aweme2 = c1658410t9I2.H) != null) {
                aid = aweme2.getAid();
            } else {
                aid = null;
            }
            C1658270t94 c1658270t94 = this.b;
            if (c1658270t94 != null && (aweme = c1658270t94.LJII) != null) {
                aid2 = aweme.getAid();
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                return;
            }
        }
        if (z && LJIILIIL() && (c1658410t9I = this.f) != null && c1658410t9I.Eg1()) {
            if (C1655760t51.LIZIZ.LIZIZ(this.h)) {
                C1658410t9I c1658410t9I3 = this.f;
                if (c1658410t9I3 != null && c1658410t9I3.Sf0()) {
                    ChapterOuterSeekBar chapterOuterSeekBar = this.l;
                    if (chapterOuterSeekBar != null) {
                        chapterOuterSeekBar.setVisibility(8);
                    }
                    this.k.setVisibility(8);
                    FeedItemFragmentVM feedItemFragmentVM = this.f11568m;
                    if (feedItemFragmentVM != null && (qLiveData4 = feedItemFragmentVM.s6) != null) {
                        qLiveData4.setValue(Boolean.FALSE);
                        return;
                    }
                    return;
                }
                ChapterOuterSeekBar chapterOuterSeekBar2 = this.l;
                if (chapterOuterSeekBar2 != null) {
                    chapterOuterSeekBar2.setVisibility(0);
                }
                this.k.setVisibility(0);
                FeedItemFragmentVM feedItemFragmentVM2 = this.f11568m;
                if (feedItemFragmentVM2 == null || (qLiveData3 = feedItemFragmentVM2.s6) == null) {
                    return;
                }
                qLiveData3.setValue(Boolean.TRUE);
                return;
            }
            ChapterOuterSeekBar chapterOuterSeekBar3 = this.l;
            if (chapterOuterSeekBar3 != null) {
                chapterOuterSeekBar3.setVisibility(0);
            }
            this.k.setVisibility(0);
            FeedItemFragmentVM feedItemFragmentVM3 = this.f11568m;
            if (feedItemFragmentVM3 == null || (qLiveData2 = feedItemFragmentVM3.s6) == null) {
                return;
            }
            qLiveData2.setValue(Boolean.TRUE);
            return;
        }
        ChapterOuterSeekBar chapterOuterSeekBar4 = this.l;
        if (chapterOuterSeekBar4 != null) {
            chapterOuterSeekBar4.setVisibility(8);
        }
        this.k.setVisibility(8);
        FeedItemFragmentVM feedItemFragmentVM4 = this.f11568m;
        if (feedItemFragmentVM4 == null || (qLiveData = feedItemFragmentVM4.s6) == null) {
            return;
        }
        qLiveData.setValue(Boolean.FALSE);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PinchVideoChapterBarPresenter(View rootView, ViewGroup parentView) {
        super(rootView);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.k = parentView;
        Context context = this.e;
        ChapterOuterSeekBar chapterOuterSeekBar = null;
        if (context != null) {
            ChapterOuterSeekBar chapterOuterSeekBar2 = new ChapterOuterSeekBar(context, null, 6);
            chapterOuterSeekBar2.setId(R.id.dd9);
            SceneContextHookUtil.setViewInvokePoint(chapterOuterSeekBar2, "com.ss.android.ugc.aweme.pinch.inner.presenter.PinchVideoChapterBarPresenter.<init>()");
            chapterOuterSeekBar2.setFromPortrait(true);
            chapterOuterSeekBar2.setProgressColor(ViewExtentionKt.getResToColor(R.color.__res_0x7f06068e));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(chapterOuterSeekBar2, new RelativeLayout.LayoutParams(-1, C1672480tVz.LIZ));
            chapterOuterSeekBar = chapterOuterSeekBar2;
        }
        this.l = chapterOuterSeekBar;
        this.p = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 872));
    }

    @Override // X.AbstractC1072510duI
    public final void LJIIJ(C1658270t94 c1658270t94, VideoPinchUtil videoPinchUtil) {
        C1658410t9I c1658410t9I;
        QLiveData<Boolean> qLiveData;
        View viewInvoke;
        FeedItemFragmentVM feedItemFragmentVM;
        QLiveData<Pair<Float, String>> qLiveData2;
        ChapterOuterSeekBar chapterOuterSeekBar;
        QLiveData<Boolean> qLiveData3;
        super.LJIIJ(c1658270t94, videoPinchUtil);
        if (LJIILIIL() && videoPinchUtil != null) {
            C1658410t9I c1658410t9I2 = this.f;
            if ((c1658410t9I2 != null && !c1658410t9I2.Eg1()) || ((c1658410t9I = this.f) != null && c1658410t9I.s30())) {
                FeedItemFragmentVM feedItemFragmentVM2 = this.f11568m;
                if (feedItemFragmentVM2 != null && (qLiveData3 = feedItemFragmentVM2.s6) != null) {
                    qLiveData3.setValue(Boolean.FALSE);
                }
                ChapterOuterSeekBar chapterOuterSeekBar2 = this.l;
                if (chapterOuterSeekBar2 != null) {
                    chapterOuterSeekBar2.setVisibility(8);
                }
            } else {
                FeedItemFragmentVM feedItemFragmentVM3 = this.f11568m;
                if (feedItemFragmentVM3 != null && (qLiveData = feedItemFragmentVM3.s6) != null) {
                    qLiveData.setValue(Boolean.TRUE);
                }
                ChapterOuterSeekBar chapterOuterSeekBar3 = this.l;
                if (chapterOuterSeekBar3 != null) {
                    chapterOuterSeekBar3.setVisibility(0);
                }
                this.k.setVisibility(0);
            }
            ChapterOuterSeekBar chapterOuterSeekBar4 = this.l;
            if (chapterOuterSeekBar4 != null) {
                chapterOuterSeekBar4.LJ(this.h);
            }
            if (ChapterSeekBarColorOptExperiment.INSTANCE.getEnable() && (chapterOuterSeekBar = this.l) != null) {
                chapterOuterSeekBar.LJFF(this.h);
            }
            Fragment fragment = c1658270t94.LIZIZ;
            if (fragment != null && (feedItemFragmentVM = this.f11568m) != null && (qLiveData2 = feedItemFragmentVM.v2) != null) {
                qLiveData2.observe(fragment, new AObserverS263S0100000_33(this, 152));
            }
            Function0<? extends View> function0 = c1658270t94.LJIIIIZZ;
            if (function0 != null && (viewInvoke = function0.invoke()) != null) {
                C1214150hak.LJIIIIZZ(this.k, (viewInvoke.getTop() + C14HE.LJIIJJI()) - C1672480tVz.LIZ);
            }
            if (FollowUpPlaybackSequenceExperiment.LIZIZ()) {
                LJIIZILJ(true);
                return;
            }
            return;
        }
        this.k.setVisibility(8);
        if (!FollowUpPlaybackSequenceExperiment.LIZIZ()) {
            return;
        }
        LJIIZILJ(false);
    }
}
