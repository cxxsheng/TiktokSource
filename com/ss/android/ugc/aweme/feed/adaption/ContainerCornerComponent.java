package com.ss.android.ugc.aweme.feed.adaption;

import X.C03HC;
import X.C1397600mMd;
import X.C14HE;
import X.C1670960tTX;
import X.C1670970tTY;
import X.C1690660tzJ;
import X.C1IJD;
import X.C21337418Vl;
import X.InterfaceC1656330t5w;
import X.InterfaceC1659530tB6;
import X.InterfaceC2205941BFd;
import X.InterfaceC861103Hy;
import Y.AObjectS187S0100000_52;
import Y.AObserverS278S0100000_52;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.ComponentCreateType;
import com.ss.android.ugc.aweme.feed.utils.ThreadUtilsKt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS526S0200000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS883S0100000_52;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes49.dex */
public final class ContainerCornerComponent extends IExtendBusinessFeedComponent<InterfaceC1656330t5w, InterfaceC2205941BFd> {

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9786m;
    public final Lazy n;
    public final Lazy o;
    public C1IJD p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f9787t;
    public final Lazy u;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "ContainerCornerComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC1656330t5w> LJL() {
        return InterfaceC1656330t5w.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final Class<InterfaceC2205941BFd> LJLIL() {
        return InterfaceC2205941BFd.class;
    }

    @Override // com.ss.android.ugc.aweme.feed.extend.IExtendBusinessFeedComponent
    public final InterfaceC861103Hy LJJZ() {
        return new InterfaceC1656330t5w() { // from class: X.1IJE
            @Override // X.InterfaceC1656330t5w
            public final void LLILIL() {
                this.a.LJLLI();
            }

            @Override // X.InterfaceC1656330t5w
            public final void LLJZIJLIL() {
                this.a.LJLLLL();
            }
        };
    }

    public final int LJLL() {
        return ((Number) this.o.getValue()).intValue();
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        if (getCreateType() != ComponentCreateType.BOOT_FINISH) {
            this.a.feedPlayerContext().removeObserverForever((C1397600mMd) this.q.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedComponent
    public final void VL() {
        C1IJD c1ijd;
        Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
        C21337418Vl value = C03HC.LIZ().LIZIZ.getValue();
        if (value != null && value.LIZ) {
            return;
        }
        this.p = new C1IJD(this);
        if (getCreateType() == ComponentCreateType.BOOT_FINISH && (c1ijd = this.p) != null) {
            c1ijd.run();
        }
    }

    public final void LJLLI() {
        if (C14HE.LJIIJJI() > 0) {
            LJLJL(8, (View) this.r.getValue());
            LJLJL(8, (View) this.s.getValue());
        }
        if (C14HE.LJIJ > 0 && ((Number) ContainerCornerExperiment.LIZ.getValue()).intValue() == 2) {
            LJLJL(8, (View) this.f9787t.getValue());
            LJLJL(8, (View) this.u.getValue());
        }
    }

    public final void LJLLJ() {
        QLiveData<Boolean> qLiveData;
        if (getCreateType() != ComponentCreateType.BOOT_FINISH) {
            this.a.feedPlayerContext().removeObserverForever((C1397600mMd) this.q.getValue());
        }
        Fragment fragment = getFragment();
        if (fragment == null) {
            return;
        }
        if (Intrinsics.areEqual(getEventType(), "homepage_hot")) {
            C1670970tTY c1670970tTY = C1670960tTX.b;
            FragmentActivity fragmentActivityLJJLIIJ = LJJLIIJ();
            c1670970tTY.getClass();
            C1670960tTX c1670960tTXLIZ = C1670970tTY.LIZ(fragmentActivityLJJLIIJ);
            if (c1670960tTXLIZ != null && (qLiveData = c1670960tTXLIZ.a) != null) {
                LifecycleOwner viewLifecycleOwner = fragment.getViewLifecycleOwner();
                Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
                qLiveData.observe(viewLifecycleOwner, new AObserverS278S0100000_52(this, 8));
                return;
            }
            return;
        }
        FamiliarFeedService.INSTANCE.getFamiliarStoryService().LJIIL(fragment, fragment, getEventType()).AD0(fragment, new AObjectS187S0100000_52(this, 10));
    }

    public final void LJLLLL() {
        if (C14HE.LJIIJJI() > 0) {
            LJLJL(0, (View) this.r.getValue());
            LJLJL(0, (View) this.s.getValue());
        }
        if (C14HE.LJIJ > 0 && ((Number) ContainerCornerExperiment.LIZ.getValue()).intValue() == 2) {
            LJLJL(0, (View) this.f9787t.getValue());
            LJLJL(0, (View) this.u.getValue());
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handlePauseP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        EventBusWrapper.unregister(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ContainerCornerComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.f9786m = FeedDescExternalKt.LIZLLL(new ALambdaS855S0100000_24(feedContext, 460));
        this.n = FeedDescExternalKt.LIZLLL(new ALambdaS859S0100000_28(feedContext, 227));
        this.o = FeedDescExternalKt.LIZLLL(AFLambdaS297S0000000_1.get$arr$(274));
        this.q = FeedDescExternalKt.LIZLLL(new ALambdaS883S0100000_52(this, 140));
        this.r = FeedDescExternalKt.LIZLLL(new ALambdaS883S0100000_52(this, 137));
        this.s = FeedDescExternalKt.LIZLLL(new ALambdaS883S0100000_52(this, 138));
        this.f9787t = FeedDescExternalKt.LIZLLL(new ALambdaS883S0100000_52(this, 135));
        this.u = FeedDescExternalKt.LIZLLL(new ALambdaS883S0100000_52(this, 136));
    }

    public static void LJLJL(int i, View view) {
        if (view != null && view.getVisibility() != i) {
            view.setVisibility(i);
        }
    }

    public static View LJLJJLL(View view, ViewGroup viewGroup) {
        if (view == null) {
            return null;
        }
        if (viewGroup != null && viewGroup.indexOfChild(view) == -1) {
            ThreadUtilsKt.runOnMainThread(new ALambdaS526S0200000_1(viewGroup, view, 26));
        }
        return view;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (getCreateType() == ComponentCreateType.BOOT_FINISH) {
            LJLLJ();
        } else {
            this.a.feedPlayerContext().observerForever((C1397600mMd) this.q.getValue());
        }
    }
}
