package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.impl;

import X.C0Z12;
import X.C0Z15;
import X.C0Z2I;
import X.C0ZHL;
import X.C1172030gUo;
import X.C1186290gro;
import X.C2259708mW;
import X.C877210YMq;
import X.C898510Z6o;
import X.InterfaceC891850Ys0;
import X.InterfaceC894620YwT;
import Y.ACListenerS42S0100000_4;
import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.api.business.ISearchBusinessService;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS852S0100000_21;
import kotlin.jvm.internal.ALambdaS958S0100000_21;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public class StatusViewModule extends BaseModule implements InterfaceC894620YwT {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f9523m = 0;
    public final StatusViewConfig d;
    public C2259708mW e;
    public C0Z12 f;
    public Boolean k;
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 673));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 671));
    public final Lazy i = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 672));
    public final Lazy j = LazyKt__LazyJVMKt.lazy(new ALambdaS852S0100000_21(this, 674));
    public final C0Z2I l = new C0Z2I(new ALambdaS958S0100000_21(this, 16));

    public void R0() {
        M0().showEmpty();
    }

    @Override // X.InterfaceC894620YwT
    public final View getStatusView() {
        return M0();
    }

    public void reset() {
        M0().reset();
    }

    public void showLoading() {
        M0().showLoading();
    }

    public final InterfaceC891850Ys0<FeedModel> L0() {
        return (InterfaceC891850Ys0) this.g.getValue();
    }

    public final C2259708mW M0() {
        C2259708mW c2259708mW = this.e;
        if (c2259708mW != null) {
            return c2259708mW;
        }
        Intrinsics.throwUninitializedPropertyAccessException("statusView");
        return null;
    }

    public void S0() {
        M0().showError(false);
    }

    public View J0() {
        Context context = null;
        if (B0() == null) {
            return null;
        }
        ISearchBusinessService.LIZ.getClass();
        ISearchBusinessService iSearchBusinessServiceLIZIZ = C877210YMq.LIZIZ();
        if (iSearchBusinessServiceLIZIZ != null) {
            C0ZHL c0zhlB0 = B0();
            Intrinsics.checkNotNull(c0zhlB0);
            C1186290gro c1186290groLJI = iSearchBusinessServiceLIZIZ.LJI(0, c0zhlB0.LIZ, false);
            if (c1186290groLJI != null) {
                return c1186290groLJI;
            }
        }
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null) {
            context = c0zhlB02.LIZ;
        }
        return new View(context);
    }

    public final DmtDefaultStatus K0() {
        Context context;
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            context = c0zhlB0.LIZ;
        } else {
            context = null;
        }
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(context);
        builder.title(R.string.__res_0x7f11b48d);
        builder.desc(R.string.__res_0x7f11b489);
        builder.button(ButtonStyle.BORDER, R.string.__res_0x7f11b495, new ACListenerS42S0100000_4(this, 238));
        builder.needLimitedRefreshWhenFestival();
        DmtDefaultStatus dmtDefaultStatusBuild = builder.build();
        Intrinsics.checkNotNullExpressionValue(dmtDefaultStatusBuild, "build(...)");
        return dmtDefaultStatusBuild;
    }

    @Override // X.InterfaceC894620YwT
    public final void setInterceptTouchEvent(boolean z) {
        M0().setInterceptTouchEvent(z);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public void LLLLLLLZIL(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        C0Z12 c0z12 = this.f;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 271));
        }
    }

    public void P0(C0Z15 dataFetchStatus) {
        Intrinsics.checkNotNullParameter(dataFetchStatus, "dataFetchStatus");
        S0();
        InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
        if (interfaceC891850Ys0L0 != null) {
            interfaceC891850Ys0L0.LLLLLLL();
        }
    }

    public C2259708mW I0(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2259708mW c2259708mW = new C2259708mW(context);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(context);
        builderCreateDefaultBuilder.setErrorViewStatus(K0());
        builderCreateDefaultBuilder.setEmptyView(J0());
        builderCreateDefaultBuilder.LJIIIZ(new DmtLoadingLayout(c2259708mW.getContext()));
        c2259708mW.setBuilder(builderCreateDefaultBuilder);
        return c2259708mW;
    }

    public void N0(C2259708mW statusView) {
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if (this.d != null) {
            statusView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, r0.getOffsetY(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            ViewGroup.LayoutParams layoutParams = statusView.getLayoutParams();
            if (layoutParams != null && (layoutParams instanceof ViewGroup.MarginLayoutParams)) {
                ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = 0;
            }
        }
    }

    public final void O0(DmtStatusView statusView) {
        C0Z12 c0z12;
        Intrinsics.checkNotNullParameter(statusView, "statusView");
        if ((statusView.isShowingError() || statusView.isShowingError2() || statusView.isShowingError3() || statusView.isShowingError4() || statusView.isShowingEmpty()) && (c0z12 = this.f) != null) {
            c0z12.c(new HashMap<>(), new C1172030gUo(SearchRequestTrigger.STATUS_VIEW_RETRY).LIZIZ());
        }
    }

    public StatusViewModule(StatusViewConfig statusViewConfig) {
        this.d = statusViewConfig;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C2259708mW c2259708mWI0 = I0(moduleContext.LIZ);
        Intrinsics.checkNotNullParameter(c2259708mWI0, "<set-?>");
        this.e = c2259708mWI0;
        N0(M0());
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z12)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z12) {
            obj = next;
        }
        this.f = (C0Z12) obj;
    }

    public void Q0(C898510Z6o c898510Z6o, Map map) {
        List<FeedStructModel> flatList;
        Boolean boolValueOf;
        reset();
        if (c898510Z6o == null || (flatList = c898510Z6o.getFlatList()) == null || (boolValueOf = Boolean.valueOf(flatList.isEmpty())) == null || Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            R0();
            InterfaceC891850Ys0<FeedModel> interfaceC891850Ys0L0 = L0();
            if (interfaceC891850Ys0L0 != null) {
                interfaceC891850Ys0L0.LLLLLLL();
            }
        }
    }
}
