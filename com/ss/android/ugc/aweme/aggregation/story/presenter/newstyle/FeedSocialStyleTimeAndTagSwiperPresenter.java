package com.ss.android.ugc.aweme.aggregation.story.presenter.newstyle;

import X.C1075890dzk;
import X.C1655810t56;
import X.C507460JoT;
import X.C818380Vwn;
import Y.AObserverS263S0100000_33;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.dito.utils.DitoUIUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.aggregation.story.presenter.newstyle.FeedSocialStyleTimeAndTagSwiperPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedSocialStyleTimeAndTagSwiperPresenter extends C818380Vwn {

    /* renamed from: t, reason: collision with root package name */
    public static final Lazy<Long> f8534t = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(52));
    public static final Lazy<Long> u = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(51));

    /* renamed from: m, reason: collision with root package name */
    public final boolean f8535m;
    public final List<View> n;
    public int o;
    public final TransmitHandler p;
    public ViewGroup q;
    public final List<View> r;
    public long s;

    public final void W() {
        this.p.postDelayed(new Runnable() { // from class: X.0t5G
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                FeedSocialStyleTimeAndTagSwiperPresenter feedSocialStyleTimeAndTagSwiperPresenter = this.a;
                int i = feedSocialStyleTimeAndTagSwiperPresenter.o;
                feedSocialStyleTimeAndTagSwiperPresenter.o = (i + 1) % ((ArrayList) feedSocialStyleTimeAndTagSwiperPresenter.n).size();
                FeedSocialStyleTimeAndTagSwiperPresenter feedSocialStyleTimeAndTagSwiperPresenter2 = this.a;
                int i2 = feedSocialStyleTimeAndTagSwiperPresenter2.o;
                if (feedSocialStyleTimeAndTagSwiperPresenter2.q != null) {
                    final View view = (View) CollectionsKt___CollectionsKt.getOrNull(feedSocialStyleTimeAndTagSwiperPresenter2.n, i);
                    if (view != null) {
                        view.setAlpha(1.0f);
                        view.animate().translationY(-((r7.getHeight() / 2.0f) + (view.getHeight() / 2.0f))).alpha(0.0f).withEndAction(new Runnable() { // from class: X.0t5H
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewExtensionsKt.LJII(view);
                                view.setClickable(false);
                            }
                        }).setDuration(300L).start();
                    }
                    View view2 = (View) CollectionsKt___CollectionsKt.getOrNull(feedSocialStyleTimeAndTagSwiperPresenter2.n, i2);
                    if (view2 != null) {
                        ViewExtensionsKt.LJIIIIZZ(view2);
                        view2.setAlpha(0.0f);
                        view2.setClickable(true);
                        view2.setTranslationY((r7.getHeight() / 2.0f) + (view2.getHeight() / 2.0f));
                        view2.animate().translationY(0.0f).alpha(1.0f).setDuration(300L).start();
                    }
                }
                FeedSocialStyleTimeAndTagSwiperPresenter feedSocialStyleTimeAndTagSwiperPresenter3 = this.a;
                long j = feedSocialStyleTimeAndTagSwiperPresenter3.s + 1;
                feedSocialStyleTimeAndTagSwiperPresenter3.s = j;
                Lazy<Long> lazy = FeedSocialStyleTimeAndTagSwiperPresenter.f8534t;
                if (j == FeedSocialStyleTimeAndTagSwiperPresenter.u.getValue().longValue()) {
                    return;
                }
                this.a.W();
            }
        }, TimeUnit.SECONDS.toMillis(f8534t.getValue().longValue()));
    }

    public final void V() {
        this.s = 0L;
        this.o = 0;
        QmiHandler.removeCallbacksAndMessages2(this.p, null);
        Iterator it = ((ArrayList) this.n).iterator();
        while (it.hasNext()) {
            View view = (View) it.next();
            ViewExtensionsKt.LJII(view);
            view.setClickable(false);
            view.setTranslationY(0.0f);
            view.setAlpha(0.0f);
        }
        View view2 = (View) CollectionsKt___CollectionsKt.firstOrNull((List) this.n);
        if (view2 != null) {
            ViewExtensionsKt.LJIIIIZZ(view2);
            view2.setClickable(true);
            view2.setAlpha(1.0f);
        }
    }

    @Override // X.C818380Vwn
    public final void initView(View rootView) {
        List<View> listEmptyList;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ikl);
        ((ArrayList) this.n).clear();
        List<View> list = this.n;
        ViewGroup viewGroup = this.q;
        if (viewGroup == null || (listEmptyList = DitoUIUtils.INSTANCE.getChildren(viewGroup)) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ((ArrayList) list).addAll(listEmptyList);
    }

    @Override // X.C818380Vwn, X.C818150VwQ
    public final void observeVM(Fragment fragment) {
        QArchLiveData<C1075890dzk> qArchLiveData;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        FeedItemFragmentVM feedItemFragmentVM = this.e;
        if (feedItemFragmentVM != null && (qLiveData = feedItemFragmentVM.b) != null) {
            qLiveData.observe(fragment, new AObserverS263S0100000_33(this, 67));
        }
        C1655810t56 c1655810t56 = this.f;
        if (c1655810t56 != null && (qArchLiveData = c1655810t56.s) != null) {
            qArchLiveData.observe(fragment, new C507460JoT(new ALambdaS917S0100000_33(this, 148)));
        }
    }

    @Override // X.C818380Vwn
    public final void bind(VideoItemParams videoItemParams) {
        ((ArrayList) this.r).clear();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ikj);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            ((ArrayList) this.r).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ikh);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            ((ArrayList) this.r).add(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        if (this.f8535m) {
            Iterator it = ((ArrayList) this.r).iterator();
            while (it.hasNext()) {
                ViewExtensionsKt.makeGone((View) it.next());
            }
            ViewGroup viewGroup = this.q;
            if (viewGroup != null) {
                ViewExtensionsKt.LJIIIIZZ(viewGroup);
            }
        } else {
            Iterator it2 = ((ArrayList) this.r).iterator();
            while (it2.hasNext()) {
                ViewExtensionsKt.LJIIIIZZ((View) it2.next());
            }
            ViewGroup viewGroup2 = this.q;
            if (viewGroup2 != null) {
                ViewExtensionsKt.makeGone(viewGroup2);
            }
        }
        V();
    }

    public FeedSocialStyleTimeAndTagSwiperPresenter(View rootView, boolean z) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.f8535m = z;
        this.n = new ArrayList();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "FeedSocialStyleTimeAndTagSwiperPresenter_<init>_looperHandler");
        this.p = transmitHandler;
        this.r = new ArrayList();
    }
}
