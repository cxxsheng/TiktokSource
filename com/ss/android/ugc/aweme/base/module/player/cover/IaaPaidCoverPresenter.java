package com.ss.android.ugc.aweme.base.module.player.cover;

import X.C1181130gjU;
import X.C860990XjK;
import X.C863490XnM;
import X.C865370XqO;
import X.C865460XqX;
import X.C867980Xub;
import X.C868170Xuu;
import X.C887310Ykg;
import Y.AObjectS159S0100000_21;
import android.view.View;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.discover.absettings.GeneralSearchVideoPlayerNative;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS319S0000000_21;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class IaaPaidCoverPresenter extends SearchBasePresenter {
    public C867980Xub j;
    public final String i = "IaaPaidCoverPresenter";
    public final Lazy k = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 96));
    public final AObjectS159S0100000_21 l = new AObjectS159S0100000_21(this, 71);

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS159S0100000_21 f8643m = new AObjectS159S0100000_21(this, 70);
    public final AObjectS159S0100000_21 n = new AObjectS159S0100000_21(this, 69);
    public final AObjectS159S0100000_21 o = new AObjectS159S0100000_21(this, 68);
    public final Function0<Long> p = new ALambdaS852S0100000_21(this, 95);

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCardViewDetach] ");
        sb.append(T(getAweme()));
        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
        C867980Xub c867980Xub = this.j;
        if (c867980Xub != null) {
            c867980Xub.LJJJJLL(false);
        }
        C887310Ykg c887310Ykg = (C887310Ykg) this.k.getValue();
        if (c887310Ykg != null) {
            c887310Ykg.Zk1(this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onCardViewAttach] ");
        sb.append(T(getAweme()));
        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
        C865460XqX c865460XqX = (C865460XqX) getQContext().vmOfManager(C865460XqX.class);
        if (c865460XqX != null) {
            c865460XqX.Yk1(-1L);
        }
        C887310Ykg c887310Ykg = (C887310Ykg) this.k.getValue();
        if (c887310Ykg != null) {
            c887310Ykg.Yk1(getQContext().activity(), this.n);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        MutableLiveData<Long> mutableLiveData;
        QLiveData<C868170Xuu> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUnBind] ");
        sb.append(T(getAweme()));
        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.d) != null) {
            qLiveData2.removeObserver(this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.f) != null) {
            qLiveData.removeObserver(this.f8643m);
        }
        C865460XqX c865460XqX = (C865460XqX) getQContext().vmOfManager(C865460XqX.class);
        if (c865460XqX != null && (mutableLiveData = c865460XqX.a) != null) {
            mutableLiveData.removeObserver(this.o);
        }
        getQuery().gone();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        View view;
        Integer numValueOf;
        QLiveData<C868170Xuu> qLiveData;
        QLiveData<C860990XjK> qLiveData2;
        MutableLiveData<Long> mutableLiveData;
        Intrinsics.checkNotNullParameter(model, "model");
        C863490XnM c863490XnM = model.K;
        if (c863490XnM == null || (view = c863490XnM.LIZ) == null) {
            view = getView();
        }
        C867980Xub c867980Xub = new C867980Xub(view, AFLambdaS319S0000000_21.get$arr$(32), this.p, false);
        this.j = c867980Xub;
        c867980Xub.LJII = GeneralSearchVideoPlayerNative.LIZIZ();
        C867980Xub c867980Xub2 = this.j;
        if (c867980Xub2 != null) {
            c867980Xub2.LJJJJZI(model.f8617m);
        }
        C865460XqX c865460XqX = (C865460XqX) getQContext().vmOfManager(C865460XqX.class);
        String str = this.i;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onBindSafe] iaaVm:");
        if (c865460XqX != null) {
            numValueOf = Integer.valueOf(c865460XqX.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(' ');
        sb.append(T(getAweme()));
        C1181130gjU.LIZ(str, StringBuilderCache.release(sb));
        if (c865460XqX != null && (mutableLiveData = c865460XqX.a) != null) {
            mutableLiveData.observe(getQContext().lifecycleOwner(), this.o);
        }
        C867980Xub c867980Xub3 = this.j;
        if (c867980Xub3 != null) {
            c867980Xub3.LJJJJLL(false);
        }
        C865370XqO c865370XqOU = U();
        if (c865370XqOU != null && (qLiveData2 = c865370XqOU.d) != null) {
            qLiveData2.observe(getQContext().lifecycleOwner(), this.l);
        }
        C865370XqO c865370XqOU2 = U();
        if (c865370XqOU2 != null && (qLiveData = c865370XqOU2.f) != null) {
            qLiveData.observe(getQContext().lifecycleOwner(), this.f8643m);
        }
    }
}
