package com.ss.android.ugc.aweme.ml.video.channel.card.playable.seekbar;

import X.C1685160tqR;
import X.InterfaceC1687220ttl;
import Y.AObjectS170S0100000_33;
import Y.ATListenerS639S0100000_33;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PlayableCardExpendSeekBarPresenter implements InterfaceC1687220ttl {
    public final View a;
    public final QUIManager b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public float f;
    public float g;
    public final ScrollState h;
    public final ScrollState i;
    public final Lazy j;
    public final Lazy k;
    public final int l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS170S0100000_33 f11336m;

    @Override // X.InterfaceC1687220ttl
    public final void unBind() {
    }

    public final C1685160tqR LIZJ() {
        return (C1685160tqR) this.e.getValue();
    }

    @Override // X.InterfaceC1687220ttl
    public final void LIZ(C2Model c2Model) {
        QArchLiveData<MotionEvent> qArchLiveData;
        C1685160tqR c1685160tqR = (C1685160tqR) this.j.getValue();
        if (c1685160tqR != null && (qArchLiveData = c1685160tqR.c) != null) {
            LifecycleOwner fragment = this.b.getFragment();
            if (fragment == null) {
                Object context = this.a.getContext();
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.lifecycle.LifecycleOwner");
                fragment = (LifecycleOwner) context;
            }
            qArchLiveData.observe(fragment, this.f11336m);
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new ATListenerS639S0100000_33(this, 10));
    }

    public PlayableCardExpendSeekBarPresenter(View view, QUIManager uiManager) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(uiManager, "uiManager");
        this.a = view;
        this.b = uiManager;
        this.c = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 638));
        this.d = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 634));
        this.e = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 636));
        this.h = new ScrollState();
        this.i = new ScrollState();
        this.j = FeedDescExternalKt.LIZLLL(new ALambdaS864S0100000_33(this, 637));
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 635));
        this.l = ViewConfiguration.get(view.getContext()).getScaledTouchSlop();
        this.f11336m = new AObjectS170S0100000_33(this, 306);
    }

    public final void LIZIZ(MotionEvent motionEvent, ScrollState scrollState) {
        QArchLiveData<Boolean> qArchLiveData;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked != 0) {
            if (actionMasked == 2) {
                C1685160tqR c1685160tqRLIZJ = LIZJ();
                if (c1685160tqRLIZJ != null && (qArchLiveData = c1685160tqRLIZJ.b) != null && Intrinsics.areEqual(qArchLiveData.getValue(), Boolean.TRUE)) {
                    return;
                }
                if ((Math.abs(motionEvent.getX() - this.f) > this.l || scrollState.LIZ == 1) && scrollState.LIZ != 2) {
                    this.a.getParent().requestDisallowInterceptTouchEvent(true);
                    scrollState.LIZ = 1;
                }
                if ((Math.abs(motionEvent.getY() - this.g) > this.l || scrollState.LIZ == 2) && scrollState.LIZ != 1) {
                    this.a.getParent().requestDisallowInterceptTouchEvent(false);
                    scrollState.LIZ = 2;
                    return;
                }
                return;
            }
            return;
        }
        this.f = motionEvent.getX();
        this.g = motionEvent.getY();
        scrollState.LIZ = 0;
        this.a.getParent().requestDisallowInterceptTouchEvent(true);
    }
}
