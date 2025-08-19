package com.ss.android.ugc.aweme.base.module.player;

import X.C098S;
import X.C860660Xin;
import X.C861490Xk8;
import X.C861580XkH;
import X.C863720Xnj;
import X.C864690XpI;
import Y.AObjectS159S0100000_21;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.experiment.SearchExperienceOptForAlbumCardExperiment;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.search.abtest.experiment.NewHubbleHomePageSearchPlan;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchPhotoAlbumDisableAutoPlayAB;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.AutoPlayConfig;
import com.ss.android.ugc.aweme.search.adapter.mutilcolumn.experiment.MixSearchReRankExperiment;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes15.dex */
public final class SearchPhotoAlbumStatusPresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 74));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 73));
    public final AObjectS159S0100000_21 k = new AObjectS159S0100000_21(this, 49);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        QLiveData<Unit> qLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        C860660Xin c860660Xin = (C860660Xin) this.j.getValue();
        if (c860660Xin != null) {
            SearchPhotoAlbumDisableAutoPlayAB searchPhotoAlbumDisableAutoPlayAB = SearchPhotoAlbumDisableAutoPlayAB.LIZ;
            Aweme aweme = getAweme();
            searchPhotoAlbumDisableAutoPlayAB.getClass();
            c860660Xin.a.setValue(new C864690XpI(true, !SearchPhotoAlbumDisableAutoPlayAB.LIZ(aweme), 0));
        }
        EventBusWrapper.register(this);
        C861490Xk8 c861490Xk8 = (C861490Xk8) this.i.getValue();
        if (c861490Xk8 != null && (qLiveData = c861490Xk8.h) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.k);
        }
        if (!SearchIterationCodeSettings.LIZIZ("fix_album_status_presenter_leak")) {
            getQContext().lifecycleOwner().getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Xka
                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    EventBusWrapper.unregister(this.a);
                }
            });
        }
    }

    @Subscribe(sticky = true, threadMode = ThreadMode.MAIN)
    public final void onVideoEvent(C861580XkH event) {
        String aid;
        boolean z;
        boolean z2;
        Function0<Boolean> function0;
        C863720Xnj c863720Xnj;
        AutoPlayConfig autoPlayConfigLIZ;
        QLiveData<Integer> qLiveData;
        Integer value;
        Intrinsics.checkNotNullParameter(event, "event");
        Lazy lazy = SearchExperienceOptForAlbumCardExperiment.LIZ;
        if (SearchExperienceOptForAlbumCardExperiment.LIZJ(getAweme())) {
            String str = event.LIZIZ;
            Aweme aweme = getAweme();
            Boolean boolInvoke = null;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(str, aid)) {
                Aweme aweme2 = getAweme();
                boolean z3 = false;
                if (aweme2 != null && event.LIZLLL == aweme2.getSearchPosition()) {
                    C861490Xk8 c861490Xk8 = (C861490Xk8) this.i.getValue();
                    if ((c861490Xk8 != null && (qLiveData = c861490Xk8.b) != null && (value = qLiveData.getValue()) != null && value.intValue() == 16) || !MixSearchReRankExperiment.LIZ()) {
                        SearchCardParams searchCardParams = this.h;
                        if (searchCardParams != null && (c863720Xnj = searchCardParams.V) != null && (autoPlayConfigLIZ = c863720Xnj.LIZ()) != null && autoPlayConfigLIZ.needPartPlay()) {
                            return;
                        }
                        C860660Xin c860660Xin = (C860660Xin) this.j.getValue();
                        if (c860660Xin != null && (function0 = c860660Xin.j) != null) {
                            boolInvoke = function0.invoke();
                        }
                        Boolean bool = event.LJ;
                        Boolean bool2 = Boolean.TRUE;
                        if (Intrinsics.areEqual(bool, bool2) || Intrinsics.areEqual(event.LJFF, Boolean.FALSE) || (event.LJFF == null && Intrinsics.areEqual(boolInvoke, bool2))) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C860660Xin c860660Xin2 = (C860660Xin) this.j.getValue();
                        if (c860660Xin2 == null) {
                            return;
                        }
                        if ((NewHubbleHomePageSearchPlan.LIZ() && (ViewUtils.getActivity(getView()) instanceof IMainActivity)) || !C098S.LIZ(event.LJ)) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if ((!NewHubbleHomePageSearchPlan.LIZ() || !(ViewUtils.getActivity(getView()) instanceof IMainActivity)) && !z) {
                            z3 = true;
                        }
                        c860660Xin2.a.setValue(new C864690XpI(z2, z3, event.LIZJ));
                    }
                }
            }
        }
    }
}
