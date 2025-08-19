package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component;

import X.C03HC;
import X.C03O0;
import X.C1225640htH;
import X.C1225650htI;
import X.C1BN0;
import X.C20234413zf;
import X.C2209551BTa;
import X.C619370OAy;
import X.InterfaceC1234520i7b;
import X.InterfaceC1659530tB6;
import X.InterfaceC202449143g;
import X.RunnableC1225630htG;
import Y.ACallableS101S0200000_1;
import Y.AConsumerS113S0100000_26;
import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import bolts.Task;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SuperellipseAlienationSearchBarView;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.search.caption.LinkMatch;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS384S0000000_26;
import kotlin.jvm.internal.ALambdaS0S0031100_26;
import kotlin.jvm.internal.ALambdaS499S0200000_26;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class SearchLongBarComponent extends AbsFeedComponent {
    public static final /* synthetic */ int A = 0;
    public final IFeedDataContext j;
    public final Lazy k;
    public SuperellipseAlienationSearchBarView l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS164S0100000_26 f9991m;
    public final AObjectS164S0100000_26 n;
    public long o;
    public final Disposable p;
    public final RunnableC1225630htG q;
    public final C1225650htI r;
    public final SearchLongBarComponent$onSwipeChangeListener$1 s;

    /* renamed from: t, reason: collision with root package name */
    public final C1225640htH f9992t;
    public final AObjectS164S0100000_26 u;
    public final AObjectS164S0100000_26 v;
    public int w;
    public int x;
    public int y;
    public AObjectS164S0100000_26 z;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "SearchLongBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        LJL(new ALambdaS910S0100000_26(this, BuildConfig.VERSION_CODE));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        AObjectS164S0100000_26 aObjectS164S0100000_26 = this.z;
        if (aObjectS164S0100000_26 != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(aObjectS164S0100000_26);
        }
        this.z = null;
        EventBusWrapper.unregister(this);
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 193);
        Fragment fragment = getFragment();
        if (fragment != null && (fragment instanceof C20234413zf)) {
            aLambdaS910S0100000_26.invoke(fragment);
        }
        LJL(new ALambdaS910S0100000_26(this, 194));
        CommonFeedServiceImpl.LJJJ().LJIJJ().removeObserver(this.n);
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = this.l;
        if (superellipseAlienationSearchBarView != null) {
            superellipseAlienationSearchBarView.LJFF();
        }
    }

    public final void LJL(Function1<? super SearchLongBarViewModel, Unit> function1) {
        Object value = this.k.getValue();
        if (value != 0) {
            function1.invoke(value);
        }
    }

    @Subscribe
    public final void onDismissTitleTabEvent(C2209551BTa event) {
        int i;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ != 0) {
            i = 8;
        } else {
            i = 9;
        }
        LJJZ(this, i, !event.LIZ, true, 0L, 20);
    }

    @Subscribe
    public final void onSearchTaskTipsShowEvent(C619370OAy event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJJZ(this, 11, event.LIZ, false, 0L, 28);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onRefreshResult(List<? extends Aweme> list) {
        LinkMatch linkMatch;
        LinkMatch linkMatch2;
        Intrinsics.checkNotNullParameter(list, "list");
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 0);
        Aweme aweme2 = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, 1);
        if (aweme != null && (linkMatch2 = aweme.getLinkMatch()) != null) {
            linkMatch2.consumed = true;
        }
        if (aweme2 != null && (linkMatch = aweme2.getLinkMatch()) != null) {
            linkMatch.consumed = true;
        }
        Task.callInBackground(new ACallableS101S0200000_1(this, list, 1));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0htI] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent$onSwipeChangeListener$1] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0htH] */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.0htG] */
    public SearchLongBarComponent(InterfaceC1659530tB6 feedContext) {
        Disposable disposableSubscribe;
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = feedContext.feedDataContext();
        this.k = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 238));
        this.f9991m = new AObjectS164S0100000_26(this, 66);
        this.n = new AObjectS164S0100000_26(this, 65);
        if (C03O0.LIZIZ == 2) {
            disposableSubscribe = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS499S0200000_26(this, feedContext, 34), 18), new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(338), 18));
        } else {
            disposableSubscribe = null;
        }
        this.p = disposableSubscribe;
        this.q = new Runnable() { // from class: X.0htG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SearchLongBarComponent.LJJZ(this.a, 7, true, false, 0L, 28);
            }
        };
        this.r = new InterfaceC1234520i7b() { // from class: X.0htI
            /* JADX WARN: Code restructure failed: missing block: B:26:0x0067, code lost:
            
                if (r0 == false) goto L10;
             */
            /* JADX WARN: Code restructure failed: missing block: B:27:0x0069, code lost:
            
                r0 = r7.a;
                r1 = r0.l;
             */
            /* JADX WARN: Code restructure failed: missing block: B:28:0x006d, code lost:
            
                if (r1 == null) goto L30;
             */
            /* JADX WARN: Code restructure failed: missing block: B:29:0x006f, code lost:
            
                t.TimonTransmit.android_view_View_removeCallbacks(r1, r0.q);
             */
            /* JADX WARN: Code restructure failed: missing block: B:30:0x0074, code lost:
            
                com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent.LJJZ(r7.a, 7, false, false, 0, 28);
             */
            /* JADX WARN: Code restructure failed: missing block: B:31:0x0080, code lost:
            
                return;
             */
            /* JADX WARN: Code restructure failed: missing block: B:9:0x002c, code lost:
            
                if (r8.equals("homepage_hot") != false) goto L27;
             */
            /* JADX WARN: Removed duplicated region for block: B:12:0x0034  */
            /* JADX WARN: Removed duplicated region for block: B:32:? A[RETURN, SYNTHETIC] */
            @Override // X.InterfaceC1234520i7b
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJLLLLLL(java.lang.String r8, X.C14ED r9) {
                /*
                    r7 = this;
                    java.lang.String r0 = "tabId"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                    java.lang.String r0 = "otherTabChangeInfo"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent r0 = r7.a
                    int r1 = r9.LIZ
                    r0.getClass()
                    int r4 = r8.hashCode()
                    r0 = -1188378498(0xffffffffb92ac87e, float:-1.6287153E-4)
                    r3 = 0
                    java.lang.String r2 = "homepage_hot"
                    if (r4 == r0) goto L51
                    r0 = 910467728(0x3644a290, float:2.93009E-6)
                    r1 = 1
                    if (r4 == r0) goto L3a
                    r0 = 1691937916(0x64d8ec7c, float:3.2012298E22)
                    if (r4 != r0) goto L2e
                    boolean r0 = r8.equals(r2)
                    if (r0 != 0) goto L69
                L2e:
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent r0 = r7.a
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SuperellipseAlienationSearchBarView r1 = r0.l
                    if (r1 == 0) goto L39
                    X.0htG r0 = r0.q
                    t.TimonTransmit.android_view_View_post(r1, r0)
                L39:
                    return
                L3a:
                    java.lang.String r0 = "homepage_home"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L2e
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L4c
                    java.lang.String r3 = r0.currentShowTab(r1)
                L4c:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                    goto L67
                L51:
                    java.lang.String r0 = "homepage_hot_container"
                    boolean r0 = r8.equals(r0)
                    if (r0 == 0) goto L2e
                    com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
                    if (r0 == 0) goto L63
                    java.lang.String r3 = r0.getTabId(r1)
                L63:
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
                L67:
                    if (r0 == 0) goto L2e
                L69:
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent r0 = r7.a
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.view.SuperellipseAlienationSearchBarView r1 = r0.l
                    if (r1 == 0) goto L74
                    X.0htG r0 = r0.q
                    t.TimonTransmit.android_view_View_removeCallbacks(r1, r0)
                L74:
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent r0 = r7.a
                    r1 = 7
                    r2 = 0
                    r4 = 0
                    r6 = 28
                    r3 = r2
                    com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent.LJJZ(r0, r1, r2, r3, r4, r6)
                    return
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1225650htI.LJLLLLLL(java.lang.String, X.14ED):void");
            }
        };
        this.s = new InterfaceC202449143g() { // from class: com.ss.android.ugc.aweme.feed.plato.business.search.longbar.component.SearchLongBarComponent$onSwipeChangeListener$1
            @Override // X.InterfaceC202449143g
            public final /* synthetic */ void LIZ(boolean z) {
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshFinish() {
                this.LIZ.LJL(AFLambdaS384S0000000_26.get$arr$(44));
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshStartManually() {
                SearchLongBarComponent.LJJZ(this.LIZ, 4, true, false, 0L, 28);
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndRefresh() {
                SearchLongBarComponent.LJJZ(this.LIZ, 4, true, false, 0L, 28);
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndScrollBack() {
                SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = this.LIZ.l;
                if (superellipseAlienationSearchBarView != null) {
                    superellipseAlienationSearchBarView.LJII();
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onOverScroll(float f, float f2) {
                SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = this.LIZ.l;
                if (superellipseAlienationSearchBarView != null) {
                    superellipseAlienationSearchBarView.LJI(f, f2);
                }
            }
        };
        this.f9992t = new DialogShowingManager.OnGuideShowingListener() { // from class: X.0htH
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                SearchLongBarComponent.LJJZ(this.a, 5, false, false, 0L, 28);
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                SearchLongBarComponent.LJJZ(this.a, 5, true, false, 0L, 28);
            }
        };
        this.u = new AObjectS164S0100000_26(this, 67);
        this.v = new AObjectS164S0100000_26(this, 68);
        this.y = -1;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (view != null) {
            if (this.z == null) {
                this.z = new AObjectS164S0100000_26(this, 70);
            }
            AObjectS164S0100000_26 aObjectS164S0100000_26 = this.z;
            if (aObjectS164S0100000_26 != null) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(LJJLIIJ(), aObjectS164S0100000_26, false);
            }
            EventBusWrapper.register(this);
            ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 191);
            Fragment fragment = getFragment();
            if (fragment != null && (fragment instanceof C20234413zf)) {
                aLambdaS910S0100000_26.invoke(fragment);
            }
            LJL(new ALambdaS910S0100000_26(this, 192));
            CommonFeedServiceImpl.LJJJ().LJIJJ().observeForever(this.n);
            C1BN0 mPFTabChangeAbility = EzHomePage.getMPFTabChangeAbility(null);
            if (mPFTabChangeAbility != null) {
                mPFTabChangeAbility.kf1(this.r);
            }
            DialogShowingManager.Companion.getInstance(LJJLIIJ()).addOnSwipeUpGuideShowingListener(this.f9992t);
            if (view instanceof ViewGroup) {
                SuperellipseAlienationSearchBarView superellipseAlienationSearchBarView = new SuperellipseAlienationSearchBarView(LJJLIIJ());
                this.l = superellipseAlienationSearchBarView;
                ((ViewGroup) view).addView(superellipseAlienationSearchBarView);
                InterfaceC1659530tB6 feedContext = this.a;
                SearchLongBarViewModel searchLongBarViewModel = (SearchLongBarViewModel) this.k.getValue();
                Intrinsics.checkNotNullParameter(feedContext, "feedContext");
                superellipseAlienationSearchBarView.b = feedContext;
                superellipseAlienationSearchBarView.c = searchLongBarViewModel;
                superellipseAlienationSearchBarView.setVisibility(4);
                superellipseAlienationSearchBarView.LIZLLL();
            }
            int i = C03O0.LIZIZ;
            if (i != 1 && i != 2) {
                LJJZ(this, 20, true, false, 0L, 28);
            } else {
                LJJZ(this, 1, false, false, 0L, 28);
            }
            final SearchLongBarViewModel searchLongBarViewModel2 = (SearchLongBarViewModel) this.k.getValue();
            if (searchLongBarViewModel2 != null) {
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0ht7
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        SearchLongBarViewModel searchLongBarViewModel3 = searchLongBarViewModel2;
                        searchLongBarViewModel3.el1(searchLongBarViewModel3.f);
                    }
                });
                searchLongBarViewModel2.b = true;
            }
        }
    }

    public static void LJJZ(SearchLongBarComponent searchLongBarComponent, int i, boolean z, boolean z2, long j, int i2) {
        boolean z3;
        long j2 = j;
        boolean z4 = z2;
        if ((i2 & 4) != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        if ((i2 & 8) != 0) {
            z4 = false;
        }
        if ((i2 & 16) != 0) {
            j2 = 0;
        }
        searchLongBarComponent.getClass();
        searchLongBarComponent.LJL(new ALambdaS0S0031100_26(i, z, z3, z4, j2, 0));
    }
}
