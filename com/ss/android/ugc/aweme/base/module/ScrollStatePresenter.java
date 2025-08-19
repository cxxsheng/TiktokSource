package com.ss.android.ugc.aweme.base.module;

import X.C0YAN;
import X.C1181120gjT;
import X.C389501Wo;
import X.C861490Xk8;
import X.C862350XlW;
import X.InterfaceC862100Xl7;
import android.graphics.Rect;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import com.ss.android.ugc.aweme.base.experiment.SearchQuickFixPlay;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes15.dex */
public final class ScrollStatePresenter extends SearchBasePresenter {
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 21));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 20));
    public final C0YAN k;
    public final C862350XlW l;

    public final C861490Xk8 c0() {
        return (C861490Xk8) this.i.getValue();
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void a0() {
        InterfaceC862100Xl7 interfaceC862100Xl7;
        a0 scrollStateManager;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null && (scrollStateManager = interfaceC862100Xl7.getScrollStateManager()) != null) {
            scrollStateManager.LJIJJ(this.k);
        }
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0YAN] */
    public ScrollStatePresenter() {
        final ALambdaS852S0100000_21 aLambdaS852S0100000_21 = new ALambdaS852S0100000_21(this, 18);
        final ALambdaS852S0100000_21 aLambdaS852S0100000_212 = new ALambdaS852S0100000_21(this, 19);
        this.k = new ScrollStateObserver(aLambdaS852S0100000_21, aLambdaS852S0100000_212) { // from class: X.0YAN
            public final Function0<ScrollStateObserver> j;
            public final Function0<Integer> k;
            public final Rect l;

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJIJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJI() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJIJI();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJ() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJIJJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJ() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJJ();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJIII() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJJIII();
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final boolean LJIIJ() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    return scrollStateObserverInvoke.LJIIJ();
                }
                return true;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final int LJIIJJI() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    return scrollStateObserverInvoke.LJIIJJI();
                }
                return -1;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final View LJIILIIL() {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    return scrollStateObserverInvoke.LJIILIIL();
                }
                return null;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                Rect location;
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke == null || (location = scrollStateObserverInvoke.getLocation()) == null) {
                    return this.l;
                }
                return location;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                String strLJIIL;
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke == null || (strLJIIL = scrollStateObserverInvoke.LJIIL()) == null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("checkAutoPlayScrollStateObserver");
                    sb.append(hashCode());
                    return StringBuilderCache.release(sb);
                }
                return strLJIIL;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i) {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJIJJLI(i);
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJI(int i) {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJJI(i);
                }
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJIIJ(int i) {
                ScrollStateObserver scrollStateObserverInvoke = this.j.invoke();
                if (scrollStateObserverInvoke != null) {
                    scrollStateObserverInvoke.LJJIIJ(i);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS852S0100000_21, "realObserver");
                Intrinsics.checkNotNullParameter(aLambdaS852S0100000_212, "getPlayRegionTopLine");
                this.j = aLambdaS852S0100000_21;
                this.k = aLambdaS852S0100000_212;
                this.l = new Rect();
            }
        };
        this.l = new C862350XlW(this);
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Z() {
        InterfaceC862100Xl7 interfaceC862100Xl7;
        a0 scrollStateManager;
        SearchCardParams searchCardParams = this.h;
        if (searchCardParams != null && (interfaceC862100Xl7 = searchCardParams.a) != null && (scrollStateManager = interfaceC862100Xl7.getScrollStateManager()) != null) {
            scrollStateManager.LJIJI(this.k);
        }
        if (SearchQuickFixPlay.LIZIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("[onCardViewAttach] [dispatchSurfaceAvailableEvent] ");
            sb.append(LJIIL());
            C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0Xl1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC862100Xl7 interfaceC862100Xl72;
                    a0 scrollStateManager2;
                    SearchCardParams searchCardParams2 = this.a.h;
                    if (searchCardParams2 != null && (interfaceC862100Xl72 = searchCardParams2.a) != null && (scrollStateManager2 = interfaceC862100Xl72.getScrollStateManager()) != null) {
                        scrollStateManager2.LJII();
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        SearchCardParams searchCardParams;
        InterfaceC862100Xl7 interfaceC862100Xl7;
        a0 scrollStateManager;
        super.onUnBind();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[onUnBind] ");
        sb.append(LJIIL());
        C1181120gjT.LIZ("ScrollStatePresenter", StringBuilderCache.release(sb));
        if (SearchQuickFixPlay.LIZIZ && (searchCardParams = this.h) != null && (interfaceC862100Xl7 = searchCardParams.a) != null && (scrollStateManager = interfaceC862100Xl7.getScrollStateManager()) != null) {
            scrollStateManager.LJIJJ(this.k);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        Intrinsics.checkNotNullParameter(model, "model");
        if (!C389501Wo.LIZ) {
            model.I = this.k;
            C861490Xk8 c861490Xk8C0 = c0();
            if (c861490Xk8C0 != null) {
                c861490Xk8C0.a = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
    public final void LLLFZ(View view, SearchCardParams searchCardParams) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (hasBind() && searchCardParams != null) {
            searchCardParams.I = this.k;
            C861490Xk8 c861490Xk8C0 = c0();
            if (c861490Xk8C0 != null) {
                c861490Xk8C0.a = true;
            }
        }
    }
}
