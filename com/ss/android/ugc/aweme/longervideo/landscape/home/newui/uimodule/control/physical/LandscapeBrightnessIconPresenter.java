package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.physical;

import X.AnonymousClass1454;
import X.AnonymousClass1457;
import X.C1011703qi;
import X.C1105704Ea;
import Y.AObserverS235S0100000_1;
import Y.AObserverS238S0100000_4;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeBrightnessIconPresenter extends LandscapeFragmentBasePresenter {
    public final Lazy u;
    public final Lazy v;
    public AnonymousClass1457 w;
    public AObserverS235S0100000_1 x;

    public final View LLLIILIL() {
        return (View) this.u.getValue();
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        Aweme aweme;
        AnonymousClass1457 anonymousClass1457;
        MutableLiveData<Boolean> mutableLiveData;
        super.onUnBind();
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        String str = LLJZ().y1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme, str)) {
            AObserverS235S0100000_1 aObserverS235S0100000_1 = this.x;
            if (aObserverS235S0100000_1 != null && (anonymousClass1457 = this.w) != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.removeObserver(aObserverS235S0100000_1);
            }
            this.x = null;
            this.w = null;
            LLLIILIL().setTranslationY(0.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LandscapeBrightnessIconPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 390));
        this.v = LazyKt__LazyJVMKt.lazy(new ALambdaS835S0100000_4(this, 391));
    }

    public final void LLLIL(boolean z) {
        if (Intrinsics.areEqual(LLJLLL().a.getValue(), Boolean.TRUE)) {
            return;
        }
        if (z) {
            LLLIILIL().animate().alpha(0.0f).withEndAction(new Runnable() { // from class: X.03qu
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.makeGone(this.a.LLLIILIL());
                }
            }).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).start();
            return;
        }
        LLLIILIL().animate().cancel();
        LLLIILIL().setAlpha(0.0f);
        ViewExtensionsKt.makeGone(LLLIILIL());
    }

    public final void LLLILZ(boolean z) {
        Boolean value = LLJZ().q4.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value, bool) || Intrinsics.areEqual(LLJLLL().B.getValue(), bool)) {
            return;
        }
        if (z) {
            LLLIILIL().animate().alpha(1.0f).withStartAction(new Runnable() { // from class: X.03qv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewExtensionsKt.LJIIIIZZ(this.a.LLLIILIL());
                }
            }).setInterpolator(new AccelerateDecelerateInterpolator()).setDuration(300L).start();
            return;
        }
        LLLIILIL().animate().cancel();
        LLLIILIL().setAlpha(1.0f);
        ViewExtensionsKt.LJIIIIZZ(LLLIILIL());
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        Aweme aweme;
        MutableLiveData<Boolean> mutableLiveData;
        Intrinsics.checkNotNullParameter(view, "view");
        C1105704Ea c1105704Ea = (C1105704Ea) getQuery().viewNullable();
        if (c1105704Ea != null) {
            c1105704Ea.setDownEventListener(new ALambdaS529S0200000_4(this, qModel, 75));
        }
        LLJLLL().B.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 56));
        LLJZIJLIL().v1.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 57));
        LLJZIJLIL().i.observe(getQContext().lifecycleOwner(), new AObserverS238S0100000_4(this, 58));
        LLJZIJLIL().v.observe(getQContext().lifecycleOwner(), new C1011703qi(new ALambdaS888S0100000_4(this, 428)));
        AnonymousClass1454 anonymousClass1454 = AnonymousClass1454.LIZIZ;
        String str = LLJZ().y1;
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        if (anonymousClass1454.LJIIJJI(aweme, str)) {
            AnonymousClass1457 anonymousClass1457 = (AnonymousClass1457) ViewModelProviders.of(getFragment()).get(AnonymousClass1457.class);
            this.w = anonymousClass1457;
            if (this.x == null) {
                this.x = new AObserverS235S0100000_1(this, 27);
            }
            AObserverS235S0100000_1 aObserverS235S0100000_1 = this.x;
            if (aObserverS235S0100000_1 != null && anonymousClass1457 != null && (mutableLiveData = anonymousClass1457.a) != null) {
                mutableLiveData.observe(getQContext().lifecycleOwner(), aObserverS235S0100000_1);
            }
        }
    }
}
