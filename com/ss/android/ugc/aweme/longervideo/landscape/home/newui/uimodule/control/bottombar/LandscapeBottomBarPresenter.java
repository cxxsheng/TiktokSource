package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C1501905na;
import X.C20224513y4;
import X.C2297508sc;
import X.C2299408sv;
import X.C2337208z1;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.PathInterpolator;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longervideo.model.LandscapeEnterParams;
import com.ss.android.ugc.aweme.ml.video.chapter.ChapterService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes45.dex */
public class LandscapeBottomBarPresenter extends LandscapeFragmentBasePresenter {
    public View A;
    public View B;
    public View C;
    public View D;
    public final float E;
    public final Lazy F;
    public final List<View> u;
    public final List<View> v;
    public View w;
    public View x;
    public View y;
    public View z;

    public final ValueAnimator LLLIL() {
        Object value = this.F.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ValueAnimator) value;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        super.onUnBind();
        LLLIL().cancel();
        EventBusWrapper.unregister(this);
    }

    public final TimeInterpolator LLLIILIL() {
        if (LandscapeLayoutUIOpt.LIZIZ()) {
            return new PathInterpolator(0.58f, 0.0f, 0.16f, 1.0f);
        }
        return new AccelerateDecelerateInterpolator();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeBottomBarPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = new ArrayList();
        this.v = new ArrayList();
        this.E = C1501905na.LIZ(76.0f);
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 388));
    }

    @Subscribe
    public final void onChapterRepeatEvent(C2299408sv event) {
        NextLiveData<List<Integer>> nextLiveData;
        NextLiveData<List<Integer>> nextLiveData2;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ) {
            C2337208z1 c2337208z1 = (C2337208z1) getQContext().vmOfManager(C2337208z1.class);
            if (c2337208z1 != null && (nextLiveData2 = c2337208z1.j) != null) {
                nextLiveData2.setValue(CollectionsKt__CollectionsKt.mutableListOf(51, Integer.valueOf(NitaOptAB.OPEN_ALL)));
                return;
            }
            return;
        }
        C2337208z1 c2337208z12 = (C2337208z1) getQContext().vmOfManager(C2337208z1.class);
        if (c2337208z12 == null || (nextLiveData = c2337208z12.j) == null) {
            return;
        }
        nextLiveData.setValue(CollectionsKt__CollectionsKt.emptyList());
    }

    public final void LLLILZJ(boolean z) {
        long j;
        if (Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(0.0f);
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                viewPropertyAnimatorAlpha.translationY(C1501905na.LIZ(120.0f));
            }
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                j = 400;
            } else {
                j = 300;
            }
            viewPropertyAnimatorAlpha.setDuration(j);
            viewPropertyAnimatorAlpha.withEndAction(new Runnable() { // from class: X.08sd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.getView());
                }
            }).setInterpolator(LLLIILIL()).start();
            return;
        }
        getView().animate().cancel();
        getView().setAlpha(0.0f);
        if (LandscapeLayoutUIOpt.LIZIZ()) {
            getView().setTranslationY(C1501905na.LIZ(120.0f));
        }
        ViewExtensionsKt.makeGone(getView());
    }

    public final void LLLIZZ(boolean z) {
        long j;
        LandscapeEnterParams enterParams;
        FragmentActivity activity;
        ViewExtensionsKt.LJIIIIZZ(getView());
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            if (Build.VERSION.SDK_INT >= 24 && (activity = getFragment().getActivity()) != null && activity.isInMultiWindowMode()) {
                getQContext().getUiManager().setVisibility(BottomLeftFunctionModule2.class, 8);
                getQContext().getUiManager().setVisibility(DanmakuEntranceModule2.class, 8);
            } else {
                getQContext().getUiManager().setVisibility(BottomLeftFunctionModule2.class, 0);
                LandscapeFeedItem landscapeFeedItem = this.l;
                if (landscapeFeedItem == null || (enterParams = landscapeFeedItem.getEnterParams()) == null || !enterParams.e) {
                    getQContext().getUiManager().setVisibility(DanmakuEntranceModule2.class, 0);
                }
            }
        }
        if (z) {
            ViewPropertyAnimator viewPropertyAnimatorAlpha = getView().animate().alpha(1.0f);
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                viewPropertyAnimatorAlpha.translationY(0.0f);
            }
            if (LandscapeLayoutUIOpt.LIZIZ()) {
                j = 400;
            } else {
                j = 300;
            }
            viewPropertyAnimatorAlpha.setDuration(j);
            viewPropertyAnimatorAlpha.setInterpolator(LLLIILIL()).start();
            return;
        }
        getView().animate().cancel();
        getView().setAlpha(1.0f);
        if (!LandscapeLayoutUIOpt.LIZIZ()) {
            return;
        }
        getView().setTranslationY(0.0f);
    }

    public final void LLLJ(float f, List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setAlpha(f);
        }
    }

    public final void LLLILZ(boolean z, boolean z2) {
        if (z2) {
            if (LLLIL().isRunning()) {
                LLLIL().cancel();
            }
            if (z) {
                LLLIL().start();
                return;
            } else {
                LLLIL().reverse();
                return;
            }
        }
        if (z) {
            LLLJ(0.0f, this.u);
            View view = this.w;
            if (view == null) {
                return;
            }
            view.setTranslationY(this.E);
            return;
        }
        LLLJ(1.0f, this.u);
        View view2 = this.w;
        if (view2 == null) {
            return;
        }
        view2.setTranslationY(0.0f);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public void LLLFZ(View view, QModel qModel) {
        NextLiveData<List<Integer>> nextLiveData;
        NextLiveData<Float> nextLiveData2;
        ConstraintLayout constraintLayout;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(view, "view");
        this.w = getQuery().find(R.id.p6_).viewNullable();
        this.y = getQuery().find(R.id.p6i).viewNullable();
        this.z = getQuery().find(R.id.p6g).viewNullable();
        this.A = getQuery().find(R.id.p6l).viewNullable();
        this.B = getQuery().find(R.id.p77).viewNullable();
        this.C = getQuery().find(R.id.p6m).viewNullable();
        this.D = getQuery().find(R.id.p6j).viewNullable();
        this.x = getQuery().find(R.id.p6q).viewNullable();
        List<View> list = this.u;
        C20224513y4.LIZIZ(list, this.C);
        C20224513y4.LIZIZ(list, this.y);
        C20224513y4.LIZIZ(list, this.z);
        C20224513y4.LIZIZ(list, this.A);
        List<View> list2 = this.v;
        C20224513y4.LIZIZ(list2, this.x);
        C20224513y4.LIZIZ(list2, this.y);
        C20224513y4.LIZIZ(list2, this.z);
        C20224513y4.LIZIZ(list2, this.A);
        C20224513y4.LIZIZ(list2, this.B);
        if (LandscapeLayoutUIOpt.LJ()) {
            View view2 = this.y;
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.width = 0;
                View view3 = this.y;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                }
            }
            View view4 = this.w;
            if ((view4 instanceof ConstraintLayout) && (constraintLayout = (ConstraintLayout) view4) != null) {
                ConstraintSet constraintSet = new ConstraintSet();
                constraintSet.clone(constraintLayout);
                constraintSet.connect(R.id.p6i, 2, R.id.p6l, 1);
                constraintSet.applyTo(constraintLayout);
            }
        }
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new C2297508sc(new ALambdaS888S0100000_4(this, 410)));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new C2297508sc(new ALambdaS888S0100000_4(this, 409)));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new C2297508sc(new ALambdaS888S0100000_4(this, 411)));
        C2337208z1 c2337208z1 = (C2337208z1) getQContext().vmOfManager(C2337208z1.class);
        if (c2337208z1 != null && (nextLiveData2 = c2337208z1.k) != null) {
            nextLiveData2.observe(getQContext().lifecycleOwner(), new C2297508sc(AFLambdaS356S0000000_4.get$arr$(410)));
        }
        if (ChapterService.Companion.get().LIZ() != null && c2337208z1 != null && (nextLiveData = c2337208z1.j) != null) {
            nextLiveData.setValue(CollectionsKt__CollectionsKt.mutableListOf(51, Integer.valueOf(NitaOptAB.OPEN_ALL)));
        }
        EventBusWrapper.register(this);
    }
}
