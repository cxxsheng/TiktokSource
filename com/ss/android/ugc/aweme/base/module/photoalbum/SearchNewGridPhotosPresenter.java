package com.ss.android.ugc.aweme.base.module.photoalbum;

import X.C21629419e5;
import X.C861040XjP;
import X.C861490Xk8;
import X.C861580XkH;
import X.C862140XlB;
import X.C862500Xll;
import X.C870870XzG;
import X.C938603ev;
import X.InterfaceC871420Y0j;
import Y.ACListenerS3S0400000_4;
import Y.AObjectS159S0100000_21;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.module.photoalbum.SearchNewGridPhotosPresenter;
import com.ss.android.ugc.aweme.discover.absettings.SearchAlbumStyleV2MobBugfix;
import com.ss.android.ugc.aweme.discover.mixfeed.helper.SearchPhotoAlbumOptHelper;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.discover.widget.SearchNewFlexLayout;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.TabInfo;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS340S0300000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS905S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes15.dex */
public final class SearchNewGridPhotosPresenter extends SearchBasePresenter implements WeakHandler.IHandler {
    public SearchNewFlexLayout i;
    public C862500Xll k;

    /* renamed from: m, reason: collision with root package name */
    public SearchIntermediateViewModel f8625m;
    public SearchTabStatusViewModel n;
    public boolean o;
    public final SearchPhotoAlbumOptHelper j = new SearchPhotoAlbumOptHelper();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 38));
    public final AObjectS159S0100000_21 p = new AObjectS159S0100000_21(this, 23);
    public final AObjectS159S0100000_21 q = new AObjectS159S0100000_21(this, 24);
    public final AObjectS159S0100000_21 r = new AObjectS159S0100000_21(this, 25);
    public final AObjectS159S0100000_21 s = new AObjectS159S0100000_21(this, 26);

    /* renamed from: t, reason: collision with root package name */
    public final C862140XlB f8626t = new ByteXGenericLifecycleObserver() { // from class: X.0XlB
        @Override // androidx.lifecycle.LifecycleEventObserver
        public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
            if (event == Lifecycle.Event.ON_RESUME) {
                onResume();
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        public final void onResume() {
            Integer numValueOf;
            InterfaceC862100Xl7 interfaceC862100Xl7;
            if (this.a.o && SearchAlbumStyleV2MobBugfix.LIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResume: in： rank=");
                SearchCardParams searchCardParams = this.a.h;
                if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null) {
                    numValueOf = Integer.valueOf(interfaceC862100Xl7.getDisplayPosition());
                } else {
                    numValueOf = null;
                }
                sb.append(numValueOf);
                StringBuilderCache.release(sb);
                C862500Xll c862500Xll = this.a.k;
                if (c862500Xll != null) {
                    c862500Xll.LIZJ();
                }
            }
        }
    };

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void X() {
        super.X();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        NextLiveData<TabInfo> nextLiveDataZk1;
        NextLiveData<Integer> nextLiveDataYl1;
        C870870XzG.LIZIZ(QPresenterKt.getActivity(this), this);
        if (SearchAlbumStyleV2MobBugfix.LIZ()) {
            SearchIntermediateViewModel searchIntermediateViewModel = this.f8625m;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
                nextLiveDataYl1.removeObserver(this.p);
            }
            SearchTabStatusViewModel searchTabStatusViewModel = this.n;
            if (searchTabStatusViewModel != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null) {
                nextLiveDataZk1.removeObserver(this.q);
            }
            getQContext().lifecycleOwner().getLifecycle().removeObserver(this.f8626t);
            C861490Xk8 c861490Xk8 = (C861490Xk8) getQContext().vmOfManager(C861490Xk8.class);
            if (c861490Xk8 != null) {
                QLiveData<Integer> qLiveData = c861490Xk8.d;
                if (qLiveData != null) {
                    qLiveData.removeObserver(this.r);
                }
                QLiveData<Unit> qLiveData2 = c861490Xk8.h;
                if (qLiveData2 != null) {
                    qLiveData2.removeObserver(this.s);
                }
            }
        }
        C862500Xll c862500Xll = this.k;
        if (c862500Xll != null) {
            c862500Xll.LIZIZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        NextLiveData<TabInfo> nextLiveDataZk1;
        NextLiveData<Integer> nextLiveDataYl1;
        C870870XzG.LIZ(QPresenterKt.getActivity(this), this);
        if (SearchAlbumStyleV2MobBugfix.LIZ()) {
            FragmentActivity activity = QPresenterKt.getActivity(this);
            if (this.f8625m == null) {
                SearchIntermediateViewModel.Companion.getClass();
                this.f8625m = SearchIntermediateViewModel.Companion.LIZIZ(activity);
            }
            if (this.n == null) {
                this.n = (SearchTabStatusViewModel) ViewModelProviders.of(activity).get(SearchTabStatusViewModel.class);
            }
            SearchIntermediateViewModel searchIntermediateViewModel = this.f8625m;
            if (searchIntermediateViewModel != null && (nextLiveDataYl1 = searchIntermediateViewModel.yl1()) != null) {
                nextLiveDataYl1.observe(activity, this.p);
            }
            SearchTabStatusViewModel searchTabStatusViewModel = this.n;
            if (searchTabStatusViewModel != null && (nextLiveDataZk1 = searchTabStatusViewModel.Zk1()) != null) {
                nextLiveDataZk1.observe(activity, this.q);
            }
            getQContext().lifecycleOwner().getLifecycle().addObserver(this.f8626t);
            C861490Xk8 c861490Xk8 = (C861490Xk8) getQContext().vmOfManager(C861490Xk8.class);
            if (c861490Xk8 != null) {
                QLiveData<Integer> qLiveData = c861490Xk8.d;
                if (qLiveData != null) {
                    qLiveData.observe(QPresenterKt.getActivity(this), this.r);
                }
                QLiveData<Unit> qLiveData2 = c861490Xk8.h;
                if (qLiveData2 != null) {
                    qLiveData2.observe(QPresenterKt.getActivity(this), this.s);
                    return;
                }
                return;
            }
            return;
        }
        C862500Xll c862500Xll = this.k;
        if (c862500Xll == null) {
            return;
        }
        c862500Xll.LIZJ();
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onPhotosChangeEvent(C861580XkH event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861040XjP.LIZ(getAweme())) {
            this.j.onPhotosChangeEvent(getView(), event, null, getAweme(), (InterfaceC871420Y0j) this.l.getValue());
        }
    }

    @Subscribe
    public final void onVideoEvent(C21629419e5 event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (C861040XjP.LIZ(getAweme())) {
            this.j.onGridVideoEvent(getView(), event, this.i, getAweme(), (InterfaceC871420Y0j) this.l.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        SearchNewFlexLayout searchNewFlexLayout;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(model, "model");
        Aweme aweme = model.f8617m;
        if (aweme != null && (searchNewFlexLayout = (SearchNewFlexLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.j8v)) != null) {
            this.i = searchNewFlexLayout;
            View view = getView();
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                int iLIZ = marginLayoutParams.leftMargin;
                if (iLIZ == 0) {
                    iLIZ = (int) C938603ev.LIZ(16);
                }
                int paddingTop = view.getPaddingTop();
                int iLIZ2 = marginLayoutParams.rightMargin;
                if (iLIZ2 == 0) {
                    iLIZ2 = (int) C938603ev.LIZ(16);
                }
                view.setPadding(iLIZ, paddingTop, iLIZ2, view.getPaddingBottom());
                marginLayoutParams.leftMargin = 0;
                marginLayoutParams.rightMargin = 0;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(getView(), marginLayoutParams);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS3S0400000_4(this, aweme, view, model, 0));
            }
            if (C861040XjP.LIZ(aweme)) {
                this.j.LIZ(this.i, aweme, QPresenterKt.getContext(this), new ALambdaS340S0300000_21(this, aweme, model, 0));
            }
            List<Runnable> list = model.h;
            if (list != null) {
                list.add(new Runnable() { // from class: X.0XlC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchNewGridPhotosPresenter searchNewGridPhotosPresenter = this.a;
                        SearchNewFlexLayout searchNewFlexLayout2 = searchNewGridPhotosPresenter.i;
                        if (searchNewFlexLayout2 != null) {
                            searchNewFlexLayout2.measure(View.MeasureSpec.makeMeasureSpec(UIUtils.getScreenWidth(searchNewGridPhotosPresenter.getView().getContext()), 1073741824), 0);
                        }
                    }
                });
            }
            this.k = new C862500Xll(getView(), new ALambdaS905S0100000_21(model, 1));
        }
    }
}
