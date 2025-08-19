package com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment;

import X.C0LRY;
import X.C0ME7;
import X.C1229680hzn;
import X.C1229730hzs;
import X.C1230080i0R;
import X.C1686660tsr;
import X.C1690660tzJ;
import X.C1B2O;
import X.C1B83;
import X.C1B8J;
import X.C1BCP;
import X.C1BJI;
import X.C1BKF;
import X.C1BUA;
import X.C2204091B8a;
import X.C2204101B8b;
import X.C2204111B8c;
import X.C2205981BFh;
import X.C2205991BFi;
import X.C2206941BIz;
import X.InterfaceC1231840i3H;
import X.InterfaceC202384140t;
import X.InterfaceC202449143g;
import X.InterfaceC565180LzN;
import X.InterfaceC829820Wa9;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment.C2FeedHomeTabFragment;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.flow.MutableStateFlow;

/* loaded from: classes42.dex */
public final class C2FeedHomeTabFragment extends C1B2O implements C1BUA, InterfaceC202384140t, LazyFragmentPagerAdapter.Laziable, C1BKF {
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f8816m;
    public boolean n;
    public int o;
    public C2ComposerImpl p;
    public final C2204101B8b q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f8817t;
    public final Lazy u;

    @Override // X.C1BUA
    public final void XC() {
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/c2page/impl/newarchitecture/fragment/C2FeedHomeTabFragment";
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "C2FeedHomeTabFragment";
    }

    @Override // X.C1B2O
    public final void zV() {
    }

    public final List<InterfaceC1231840i3H> CV() {
        return (List) this.s.getValue();
    }

    @Override // X.C1B2O
    public final void AV() {
        if (!getUserVisibleHint()) {
            return;
        }
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.M70(C1686660tsr.LIZ, IDispatcher.EventType.NONE);
    }

    @Override // X.C1B2O, X.C1BKF
    public final String getEventType() {
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        return c2ComposerImpl.c.getValue();
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.onDestroyView();
        super.onDestroyView();
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        if (this.n) {
            this.n = false;
            BV();
            Iterator<T> it = CV().iterator();
            while (it.hasNext()) {
                ((InterfaceC1231840i3H) it.next()).LJIIIIZZ(1);
            }
            return;
        }
        this.o++;
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.n) {
            this.o = 0;
            return;
        }
        int i = this.o;
        if (i >= 1) {
            this.o = i - 1;
            return;
        }
        if (i != 0) {
            return;
        }
        this.n = true;
        BV();
        Iterator<T> it = CV().iterator();
        while (it.hasNext()) {
            ((InterfaceC1231840i3H) it.next()).LJIIJ(1);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v18, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.1B8b] */
    public C2FeedHomeTabFragment() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Boolean.FALSE;
        }
        this.f8816m = ((Boolean) callScope.getCallResult().value).booleanValue();
        this.q = new InterfaceC565180LzN() { // from class: X.1B8b
            @Override // X.InterfaceC565180LzN
            public final void onClose() {
                C2FeedHomeTabFragment c2FeedHomeTabFragment = this.a;
                c2FeedHomeTabFragment.l = false;
                c2FeedHomeTabFragment.BV();
            }

            @Override // X.InterfaceC565180LzN
            public final void onOpen() {
                C2FeedHomeTabFragment c2FeedHomeTabFragment = this.a;
                c2FeedHomeTabFragment.l = true;
                c2FeedHomeTabFragment.BV();
            }
        };
        this.r = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(142));
        this.s = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 35));
        this.f8817t = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(40));
        this.u = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 34));
    }

    public final void BV() {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPageVisibility isVisible ");
        sb.append(this.n);
        sb.append("  tabIsSelected ");
        sb.append(this.f8816m);
        sb.append("  slideIsOpen ");
        sb.append(this.l);
        C0ME7.LIZ(StringBuilderCache.release(sb));
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        C2StateContextImpl c2StateContextImpl = c2ComposerImpl.f8802m;
        Intrinsics.checkNotNull(c2StateContextImpl, "null cannot be cast to non-null type com.ss.android.ugc.aweme.c2page.impl.newarchitecture.context.C2StateContextImpl");
        MutableStateFlow<Boolean> mutableStateFlow = c2StateContextImpl.LIZLLL;
        if (this.n && this.f8816m && !this.l) {
            z = true;
        } else {
            z = false;
        }
        mutableStateFlow.setValue(Boolean.valueOf(z));
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.setUserVisibleHint(z);
    }

    @Override // X.C1BKF
    public final void sj(String currentPageName) {
        Intrinsics.checkNotNullParameter(currentPageName, "currentPageName");
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.M70(new C2204091B8a(currentPageName), IDispatcher.EventType.NONE);
    }

    @Override // X.C1BKF
    public final void bv(C1230080i0R param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onExit ");
        C2ComposerImpl c2ComposerImpl = this.p;
        C2ComposerImpl c2ComposerImpl2 = null;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        sb.append(c2ComposerImpl.c.getValue());
        C0ME7.LIZ(StringBuilderCache.release(sb));
        C2ComposerImpl c2ComposerImpl3 = this.p;
        if (c2ComposerImpl3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
        } else {
            c2ComposerImpl2 = c2ComposerImpl3;
        }
        c2ComposerImpl2.M70(new C1229680hzn(param), IDispatcher.EventType.NONE);
    }

    @Override // X.C1B2O
    public final void handlePageStop(boolean z) {
        super.handlePageStop(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageStop ");
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        sb.append(c2ComposerImpl.c.getValue());
        C0ME7.LIZ(StringBuilderCache.release(sb));
        Iterator<T> it = CV().iterator();
        while (it.hasNext()) {
            ((InterfaceC1231840i3H) it.next()).handlePageStop(z);
        }
    }

    @Override // X.C1B2O, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        C2ComposerImpl c2ComposerImpl = this.p;
        C2ComposerImpl c2ComposerImpl2 = null;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.LIZ(context);
        C2ComposerImpl c2ComposerImpl3 = this.p;
        if (c2ComposerImpl3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
        } else {
            c2ComposerImpl2 = c2ComposerImpl3;
        }
        C2FeedComponent c2FeedComponent = (C2FeedComponent) c2ComposerImpl2.N20(Reflection.getOrCreateKotlinClass(C2FeedComponent.class));
        C2205981BFh c2205981BFh = (C2205981BFh) this.r.getValue();
        Intrinsics.checkNotNullParameter(c2205981BFh, "<set-?>");
        c2FeedComponent.e = c2205981BFh;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.getClass();
        Iterator it = ((ArrayList) c2ComposerImpl.n).iterator();
        while (it.hasNext()) {
            ((C1B8J) it.next()).LJIILL(newConfig);
        }
    }

    @Override // X.InterfaceC202384140t
    public final void Pf(InterfaceC202449143g interfaceC202449143g) {
        CopyOnWriteArrayList<C2205991BFi> copyOnWriteArrayList = ((C2205981BFh) this.r.getValue()).LIZ;
        if (!(copyOnWriteArrayList instanceof Collection) || !copyOnWriteArrayList.isEmpty()) {
            Iterator<C2205991BFi> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                C2205991BFi next = it.next();
                if ((next instanceof C2204111B8c) && Intrinsics.areEqual(((C2204111B8c) next).LIZIZ, interfaceC202449143g)) {
                    return;
                }
            }
        }
        ((C2205981BFh) this.r.getValue()).LIZIZ(new C2204111B8c(interfaceC202449143g, true ^ ((C1B83) this.u.getValue()).getEnable()));
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    @Override // X.C1B2O
    public final void handlePageResume(boolean z) {
        super.handlePageResume(z);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePageResume ");
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        sb.append(c2ComposerImpl.c.getValue());
        C0ME7.LIZ(StringBuilderCache.release(sb));
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        Iterator<T> it = CV().iterator();
        while (it.hasNext()) {
            ((InterfaceC1231840i3H) it.next()).handlePageResume(z);
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handlePauseP(C1690660tzJ c1690660tzJ) {
        int i;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handlePauseP", "fragment"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handlePauseP ");
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        sb.append(c2ComposerImpl.c.getValue());
        C0ME7.LIZ(StringBuilderCache.release(sb));
        this.n = false;
        BV();
        this.f8816m = false;
        BV();
        for (InterfaceC1231840i3H interfaceC1231840i3H : CV()) {
            if (c1690660tzJ != null) {
                i = c1690660tzJ.LIZ;
            } else {
                i = -1;
            }
            interfaceC1231840i3H.LJIIIIZZ(Integer.valueOf(i));
        }
    }

    @Override // X.C1B2O, X.InterfaceC1025670cgk
    public final void handleResumeP(C1690660tzJ c1690660tzJ) {
        int i;
        SceneContextTracker.pop(SceneContextTracker.push(this, "handleResumeP", "fragment"));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleResumeP ");
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        sb.append(c2ComposerImpl.c.getValue());
        sb.append("  isVisible ");
        sb.append(this.n);
        C0ME7.LIZ(StringBuilderCache.release(sb));
        if (this.n) {
            return;
        }
        this.n = true;
        BV();
        for (InterfaceC1231840i3H interfaceC1231840i3H : CV()) {
            if (c1690660tzJ != null) {
                i = c1690660tzJ.LIZ;
            } else {
                i = -1;
            }
            interfaceC1231840i3H.LJIIJ(Integer.valueOf(i));
        }
    }

    @Override // X.C1BKF
    public final void li(C1BCP param) {
        Intrinsics.checkNotNullParameter(param, "param");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnter ");
        C2ComposerImpl c2ComposerImpl = this.p;
        C2ComposerImpl c2ComposerImpl2 = null;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        sb.append(c2ComposerImpl.c.getValue());
        C0ME7.LIZ(StringBuilderCache.release(sb));
        C2206941BIz c2206941BIz = C1BJI.LIZ;
        c2206941BIz.LJI = Long.valueOf(System.currentTimeMillis());
        C2ComposerImpl c2ComposerImpl3 = this.p;
        if (c2ComposerImpl3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl3 = null;
        }
        c2ComposerImpl3.M70(new C1229730hzs(param), IDispatcher.EventType.NONE);
        this.f8816m = true;
        BV();
        c2206941BIz.LJII = Long.valueOf(System.currentTimeMillis());
        C2ComposerImpl c2ComposerImpl4 = this.p;
        if (c2ComposerImpl4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
        } else {
            c2ComposerImpl2 = c2ComposerImpl4;
        }
        c2ComposerImpl2.M70(new C0LRY(0), IDispatcher.EventType.NONE);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0076  */
    @Override // X.C1B2O
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean nf(boolean r6) {
        /*
            r5 = this;
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.c2page.impl.experiment.C2RefreshCrashSlardarSettings.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r3 = 0
            java.lang.String r4 = "composer"
            if (r0 == 0) goto L1f
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl r0 = r5.p
            if (r0 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L19:
            boolean r0 = r0.p
            if (r0 != 0) goto L1f
            r0 = 0
            return r0
        L1f:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "tryRefresh isTriggeredByNav "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0ME7.LIZ(r0)
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl r0 = r5.p
            if (r0 != 0) goto L3a
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L3a:
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.C2FeedArguments r0 = r0.i
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig r0 = r0.LIZ
            X.1B8F r0 = r0.LIZIZ
            X.0MET r0 = r0.LIZ
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode r1 = r0.LIZ
            com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode r0 = com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.FirstFetchMode.ON_VIEW_CREATED
            if (r1 != r0) goto L76
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl r0 = r5.p
            if (r0 != 0) goto L50
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r0 = r3
        L50:
            X.1B4T r0 = r0.vl0()
            int r0 = r0.mV()
            if (r0 != 0) goto L76
            java.lang.String r2 = "enter_auto"
        L5c:
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.C2ComposerImpl r1 = r5.p
            if (r1 != 0) goto L64
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r4)
            r1 = r3
        L64:
            java.lang.Class<com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent> r0 = com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent.class
            kotlin.reflect.KClass r0 = kotlin.jvm.internal.Reflection.getOrCreateKotlinClass(r0)
            X.1B8J r1 = r1.N20(r0)
            com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent r1 = (com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.C2FeedComponent) r1
            r0 = 1
            boolean r0 = r1.LJJIJLIJ(r6, r0, r3, r2)
            return r0
        L76:
            if (r6 == 0) goto L7b
            java.lang.String r2 = "click_top_tab"
            goto L5c
        L7b:
            java.lang.String r2 = "feed_refresh"
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.impl.newarchitecture.fragment.C2FeedHomeTabFragment.nf(boolean):boolean");
    }

    @Override // X.C1B2O, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC829820Wa9 homeSideBarAbility = EzHomePage.INSTANCE.getHomeSideBarAbility();
        if (homeSideBarAbility != null) {
            homeSideBarAbility.LJIJJLI(this, this.q);
        }
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        c2ComposerImpl.onViewCreated(view, bundle);
    }

    @Override // X.C1B2O, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        C2ComposerImpl c2ComposerImpl = this.p;
        if (c2ComposerImpl == null) {
            Intrinsics.throwUninitializedPropertyAccessException("composer");
            c2ComposerImpl = null;
        }
        return c2ComposerImpl.onCreateView(inflater, viewGroup, bundle);
    }
}
