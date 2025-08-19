package com.ss.android.ugc.aweme.feed.plato.business.search.longbar.topsearch;

import X.AnonymousClass1911;
import X.C03HC;
import X.C1225690htM;
import X.C1225700htN;
import X.C1225710htO;
import X.C20234413zf;
import X.C2209211BRs;
import X.C2209551BTa;
import X.C619370OAy;
import X.InterfaceC1659530tB6;
import X.InterfaceC202449143g;
import Y.AConsumerS113S0100000_26;
import Y.AObjectS164S0100000_26;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.commercialize.splash.SplashPublicLifecycleVM;
import com.ss.android.ugc.aweme.commercialize.model.TopSearchParam;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.topsearch.TopSearchLongBarComponent;
import com.ss.android.ugc.aweme.feed.plato.business.search.longbar.viewmodel.SearchLongBarViewModel;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.plato.core.IFeedDataContext;
import com.ss.android.ugc.aweme.serviceimpl.CommonFeedServiceImpl;
import com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import io.reactivex.disposables.Disposable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes20.dex */
public final class TopSearchLongBarComponent extends AbsFeedComponent {
    public final IFeedDataContext j;
    public AnonymousClass1911 k;
    public ViewGroup l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9993m;
    public boolean n;
    public final Lazy o;
    public C1225700htN p;
    public final AObjectS164S0100000_26 q;
    public final Disposable r;
    public final AObjectS164S0100000_26 s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS164S0100000_26 f9994t;
    public final C1225690htM u;
    public final C1225710htO v;
    public AObjectS164S0100000_26 w;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "TopSearchLongBarComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void LJIIIZ() {
        LJJZ(this, 1, false, false, 0L, 28);
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 197);
        Object value = this.o.getValue();
        if (value != null) {
            aLambdaS910S0100000_26.invoke(value);
        }
    }

    public final boolean LJL() {
        AwemeRawAd awemeRawAdLIZIZ;
        TopSearchParam searchBarParam;
        String text;
        Aweme currentAweme = getCurrentAweme();
        if (currentAweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(currentAweme)) != null && (searchBarParam = awemeRawAdLIZIZ.getSearchBarParam()) != null && (text = searchBarParam.getText()) != null && text.length() != 0) {
            return false;
        }
        return true;
    }

    public final void LJLIL() {
        if (!this.f9993m && this.l != null) {
            this.f9993m = true;
            C1225700htN c1225700htN = new C1225700htN(LJJLIIJ());
            this.p = c1225700htN;
            ViewGroup viewGroup = this.l;
            if (viewGroup != null) {
                viewGroup.addView(c1225700htN);
            }
            InterfaceC1659530tB6 feedContext = this.a;
            SearchLongBarViewModel searchLongBarViewModel = (SearchLongBarViewModel) this.o.getValue();
            Intrinsics.checkNotNullParameter(feedContext, "feedContext");
            c1225700htN.b = feedContext;
            c1225700htN.c = searchLongBarViewModel;
            c1225700htN.setVisibility(4);
            c1225700htN.LJIILLIIL();
            c1225700htN.LIZLLL();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        AObjectS164S0100000_26 aObjectS164S0100000_26 = this.w;
        if (aObjectS164S0100000_26 != null) {
            Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
            C03HC.LIZ().LIZIZ.removeObserver(aObjectS164S0100000_26);
        }
        this.w = null;
        EventBusWrapper.unregister(this);
        ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 199);
        Fragment fragment = getFragment();
        if (fragment != null && (fragment instanceof C20234413zf)) {
            aLambdaS910S0100000_26.invoke(fragment);
        }
        CommonFeedServiceImpl.LJJJ().LJIJJ().removeObserver(this.q);
        this.r.dispose();
        C2209211BRs.LIZ(LJJLIIJ()).c.LJ(null, this.s);
        C1225700htN c1225700htN = this.p;
        if (c1225700htN != null) {
            c1225700htN.LJFF();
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0htM] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0htO] */
    public TopSearchLongBarComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = feedContext.feedDataContext();
        this.o = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(this, 239));
        this.q = new AObjectS164S0100000_26(this, 72);
        this.r = AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS113S0100000_26(new ALambdaS910S0100000_26(this, 196), 19), new AConsumerS113S0100000_26(AFLambdaS383S0000000_25.get$arr$(339), 19));
        this.s = new AObjectS164S0100000_26(this, 73);
        this.f9994t = new AObjectS164S0100000_26(this, 71);
        this.u = new InterfaceC202449143g() { // from class: X.0htM
            @Override // X.InterfaceC202449143g
            public final /* synthetic */ void LIZ(boolean z) {
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshFinish() {
            }

            @Override // X.InterfaceC202449143g
            public final void onRefreshStartManually() {
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndRefresh() {
            }

            @Override // X.InterfaceC202449143g
            public final void onReleaseAndScrollBack() {
                C1225700htN c1225700htN = this.LIZ.p;
                if (c1225700htN != null) {
                    c1225700htN.LJII();
                }
            }

            @Override // X.InterfaceC202449143g
            public final void onOverScroll(float f, float f2) {
                C1225700htN c1225700htN = this.LIZ.p;
                if (c1225700htN != null) {
                    c1225700htN.LJI(f, f2);
                }
            }
        };
        this.v = new DialogShowingManager.OnGuideShowingListener() { // from class: X.0htO
            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideHide() {
                TopSearchLongBarComponent.LJJZ(this.a, 5, false, false, 0L, 28);
            }

            @Override // com.ss.android.ugc.aweme.share.viewmodel.DialogShowingManager.OnGuideShowingListener
            public final void onGuideShow() {
                TopSearchLongBarComponent.LJJZ(this.a, 5, true, false, 0L, 28);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        if (view != null) {
            if (this.w == null) {
                this.w = new AObjectS164S0100000_26(this, 75);
            }
            AObjectS164S0100000_26 aObjectS164S0100000_26 = this.w;
            if (aObjectS164S0100000_26 != null) {
                Lazy<SplashPublicLifecycleVM> lazy = SplashPublicLifecycleVM.LJFF;
                C03HC.LIZ().LIZIZ.observe(LJJLIIJ(), aObjectS164S0100000_26, false);
            }
            EventBusWrapper.register(this);
            ALambdaS910S0100000_26 aLambdaS910S0100000_26 = new ALambdaS910S0100000_26(this, 198);
            Fragment fragment = getFragment();
            if (fragment != null && (fragment instanceof C20234413zf)) {
                aLambdaS910S0100000_26.invoke(fragment);
            }
            CommonFeedServiceImpl.LJJJ().LJIJJ().observeForever(this.q);
            C2209211BRs.LIZ(LJJLIIJ()).c.LJ(null, this.s);
            C2209211BRs.LIZ(LJJLIIJ()).c.LIZIZ(getFragment(), this.s);
            DialogShowingManager.Companion.getInstance(LJJLIIJ()).addOnSwipeUpGuideShowingListener(this.v);
            if (view instanceof ViewGroup) {
                this.l = (ViewGroup) view;
            }
            if (!((Boolean) TopSearchOptSettings.LIZ.getValue()).booleanValue()) {
                LJLIL();
            }
            LJJZ(this, 1, true, false, 0L, 28);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJJZ(com.ss.android.ugc.aweme.feed.plato.business.search.longbar.topsearch.TopSearchLongBarComponent r9, int r10, boolean r11, boolean r12, long r13, int r15) {
        /*
            r6 = r13
            r0 = r15 & 4
            if (r0 == 0) goto L31
            r4 = 1
        L6:
            r0 = r15 & 8
            if (r0 == 0) goto Lb
            r12 = 0
        Lb:
            r0 = r15 & 16
            if (r0 == 0) goto L11
            r6 = 0
        L11:
            if (r12 == 0) goto L2c
            boolean r0 = r9.n
            if (r0 != 0) goto L2f
            r5 = 1
        L18:
            kotlin.jvm.internal.ALambdaS0S0031100_26 r1 = new kotlin.jvm.internal.ALambdaS0S0031100_26
            r8 = 1
            r3 = r11
            r2 = r10
            r1.<init>(r2, r3, r4, r5, r6, r8)
            kotlin.Lazy r0 = r9.o
            java.lang.Object r0 = r0.getValue()
            if (r0 == 0) goto L2b
            r1.invoke(r0)
        L2b:
            return
        L2c:
            r9.getClass()
        L2f:
            r5 = 0
            goto L18
        L31:
            r4 = 0
            goto L6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.plato.business.search.longbar.topsearch.TopSearchLongBarComponent.LJJZ(com.ss.android.ugc.aweme.feed.plato.business.search.longbar.topsearch.TopSearchLongBarComponent, int, boolean, boolean, long, int):void");
    }
}
