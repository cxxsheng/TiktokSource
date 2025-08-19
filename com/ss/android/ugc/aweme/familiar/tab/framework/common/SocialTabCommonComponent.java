package com.ss.android.ugc.aweme.familiar.tab.framework.common;

import X.C1044620dBJ;
import X.C1D0T;
import X.C1D0V;
import X.C1D0Z;
import X.C1D10;
import X.C1D13;
import X.C1D17;
import X.C1D19;
import X.C1D1D;
import X.C1D1J;
import X.C1D1Z;
import X.C2253121D0p;
import X.C967970bBg;
import X.InterfaceC1334190kiM;
import X.InterfaceC1512505pI;
import X.InterfaceC2252991D0c;
import X.InterfaceC2253021D0f;
import Y.AObserverS274S0100000_48;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.DefaultItemAnimator;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.familiar.tab.framework.common.SocialTabDataViewModel;
import com.ss.android.ugc.aweme.familiar.tab.framework.factory.SocialTabStatusViewProxy;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.reflect.KClass;

/* loaded from: classes44.dex */
public final class SocialTabCommonComponent extends C1D0Z implements C1D0T {
    public final C2253121D0p a;
    public SocialTabDataViewModel b;
    public C1D13 c;
    public final Lazy d;
    public RecyclerView e;
    public C1D1J f;
    public C1D1J g;

    @Override // X.C1D0T
    public final RecyclerView LLJJIII() {
        return this.e;
    }

    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        super.onDestroyView();
        if (EventBusWrapper.isRegistered(this)) {
            EventBusWrapper.unregister(this);
        }
    }

    @Override // X.C1D0T
    public final SocialTabStatus LJJJI() {
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        if (socialTabDataViewModel != null) {
            SocialTabStatus value = socialTabDataViewModel.g.getValue();
            if (value == null) {
                SocialTabStatus socialTabStatus = SocialTabStatus.NONE;
                if (socialTabStatus != null) {
                    return socialTabStatus;
                }
            } else {
                return value;
            }
        }
        return SocialTabStatus.NONE;
    }

    @Override // X.C1D0T
    public final InterfaceC2252991D0c LLJI() {
        InterfaceC2252991D0c interfaceC2252991D0cYk1;
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        if (socialTabDataViewModel == null || (interfaceC2252991D0cYk1 = socialTabDataViewModel.Yk1()) == null) {
            return new SocialTabDataViewModel(this.a).Yk1();
        }
        return interfaceC2252991D0cYk1;
    }

    @Override // X.C1D0T
    public final List<Object> getAdapterData() {
        List<Object> value;
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        if (socialTabDataViewModel == null || (value = socialTabDataViewModel.f.getValue()) == null) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        return value;
    }

    @Override // X.C1D0T
    public final void LLILZLL() {
        SocialTabDataViewModel socialTabDataViewModel;
        if (!C1044620dBJ.LJJJJJ(getFragment())) {
            return;
        }
        C1D13 c1d13 = this.c;
        if ((c1d13 == null || c1d13.e0()) && (socialTabDataViewModel = this.b) != null) {
            socialTabDataViewModel.Yk1().refresh();
        }
    }

    @Override // X.C1D0T
    public final int LLJ() {
        List<Object> value;
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        int i = 0;
        if (socialTabDataViewModel != null && (value = socialTabDataViewModel.f.getValue()) != null && (!(value instanceof Collection) || !value.isEmpty())) {
            Iterator<T> it = value.iterator();
            while (it.hasNext()) {
                if ((it.next() instanceof C967970bBg) && (i = i + 1) < 0) {
                    CollectionsKt__CollectionsKt.throwCountOverflow();
                }
            }
        }
        return i;
    }

    @Override // X.C1D0T
    public final void LLJIJIL(C1D0V interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.c = interceptor;
    }

    @Override // X.C1D0T
    public final void LLJJ(SocialTabStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        if (socialTabDataViewModel != null) {
            socialTabDataViewModel.g.setValue(status);
        }
    }

    public SocialTabCommonComponent(C2253121D0p socialTabContext) {
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        this.a = socialTabContext;
        this.d = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0) new ALambdaS879S0100000_48(this, 115));
    }

    @Override // X.C1D0T
    public final void LLIZ(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        C2253121D0p c2253121D0p = this.a;
        C1D1D c1d1dLIZ = c2253121D0p.LJFF.LIZLLL.LIZ(c2253121D0p);
        RecyclerView recyclerView = this.e;
        if (recyclerView != null) {
            recyclerView.setLayoutManager(c1d1dLIZ.LJ());
        }
        RecyclerView recyclerView2 = this.e;
        if (recyclerView2 != null) {
            recyclerView2.requestLayout();
        }
    }

    @Override // X.C1D0T
    public final void LLJILJIL(Object data) {
        List<Object> value;
        RecyclerView.Adapter adapter;
        LinearLayoutManager linearLayoutManager;
        View viewFindViewByPosition;
        Intrinsics.checkNotNullParameter(data, "data");
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        if (socialTabDataViewModel != null && (value = socialTabDataViewModel.f.getValue()) != null) {
            Integer numValueOf = Integer.valueOf(value.indexOf(data));
            if (numValueOf.intValue() >= 0 && 1 != 0) {
                int iIntValue = numValueOf.intValue();
                RecyclerView recyclerView = this.e;
                if (recyclerView != null && iIntValue >= 0 && (adapter = recyclerView.getAdapter()) != null && iIntValue < adapter.getItemCount()) {
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    if (layoutManager != null && (viewFindViewByPosition = layoutManager.findViewByPosition(iIntValue)) != null) {
                        int[] iArr = new int[2];
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewFindViewByPosition, iArr);
                        Context context = recyclerView.getContext();
                        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                        int screenHeight = ScreenUtils.getScreenHeight(context) - iArr[1];
                        if (viewFindViewByPosition.getHeight() > 0 && (screenHeight * 1.0f) / viewFindViewByPosition.getHeight() > 0.4f) {
                            return;
                        }
                    }
                    Object objInvoke = this.a.LJI.invoke(C1D1Z.class);
                    if (!(objInvoke instanceof C1D1Z)) {
                        objInvoke = null;
                    }
                    C1D1Z c1d1z = (C1D1Z) objInvoke;
                    if (c1d1z != null) {
                        c1d1z.p7(this.a.LIZIZ);
                    }
                    RecyclerView.LayoutManager layoutManager2 = recyclerView.getLayoutManager();
                    if ((layoutManager2 instanceof GridLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager2) != null) {
                        linearLayoutManager.scrollToPositionWithOffset(iIntValue, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    }
                }
            }
        }
    }

    @Override // X.C1D0T
    public final void LLJILLL(Fragment owner, Observer observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        SocialTabDataViewModel socialTabDataViewModel = this.b;
        if (socialTabDataViewModel != null) {
            socialTabDataViewModel.g.observe(owner, observer);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        int iIntValue;
        InterfaceC2252991D0c interfaceC2252991D0cYk1;
        RecyclerView recyclerView;
        int iIntValue2;
        int iIntValue3;
        Integer numLIZJ;
        SocialTabDataViewModel socialTabDataViewModel;
        super.onViewCreated(view, bundle);
        final C2253121D0p socialTabContext = this.a;
        Fragment fragment = getFragment();
        Intrinsics.checkNotNullParameter(socialTabContext, "socialTabContext");
        SocialTabDataViewModel socialTabDataViewModel2 = null;
        if (fragment != null && fragment.isAdded() && !fragment.isDetached() && fragment.getActivity() != null) {
            try {
                SocialTabDataViewModel socialTabDataViewModel3 = (SocialTabDataViewModel) ViewModelProviders.of(fragment, new ViewModelProvider.Factory() { // from class: X.1D14
                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(Class cls, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, cls, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final /* synthetic */ ViewModel create(KClass kClass, CreationExtras creationExtras) {
                        return ViewModelProvider.Factory.CC.$default$create(this, kClass, creationExtras);
                    }

                    @Override // androidx.lifecycle.ViewModelProvider.Factory
                    public final <T extends ViewModel> T create(Class<T> modelClass) {
                        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
                        return new SocialTabDataViewModel(socialTabContext);
                    }
                }).get(SocialTabDataViewModel.class);
                Result.m1866constructorimpl(socialTabDataViewModel3);
                socialTabDataViewModel = socialTabDataViewModel3;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fa.tab.fra1.com.SocialTabDataViewModel$Companion", "c", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                socialTabDataViewModel = objCreateFailure;
            }
            if (!Result.m1872isFailureimpl(socialTabDataViewModel)) {
                socialTabDataViewModel2 = socialTabDataViewModel;
            }
            socialTabDataViewModel2 = socialTabDataViewModel2;
        }
        this.b = socialTabDataViewModel2;
        C1D10 c1d10 = this.a.LJFF.LJIIIIZZ;
        if (c1d10 != null && (numLIZJ = c1d10.LIZJ()) != null) {
            iIntValue = numLIZJ.intValue();
        } else {
            iIntValue = R.id.recycler_view;
        }
        if (view != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, iIntValue)) != null) {
            this.e = recyclerView;
            C2253121D0p c2253121D0p = this.a;
            C1D1D c1d1dLIZ = c2253121D0p.LJFF.LIZLLL.LIZ(c2253121D0p);
            RecyclerView.ItemAnimator itemAnimatorLIZ = c1d1dLIZ.LIZ();
            if (itemAnimatorLIZ == null) {
                itemAnimatorLIZ = new DefaultItemAnimator();
            }
            recyclerView.setItemAnimator(itemAnimatorLIZ);
            recyclerView.setLayoutManager(c1d1dLIZ.LJ());
            RecyclerView.ItemDecoration itemDecorationLIZJ = c1d1dLIZ.LIZJ();
            if (itemDecorationLIZJ != null) {
                recyclerView.addItemDecoration(itemDecorationLIZJ);
            }
            C2253121D0p c2253121D0p2 = this.a;
            C1D19 c1d19LIZIZ = c2253121D0p2.LJFF.LJFF.LIZIZ(c2253121D0p2);
            C1D1J c1d1j = new C1D1J(this.a);
            this.f = c1d1j;
            if (c1d19LIZIZ != null) {
                Integer numLIZLLL = c1d19LIZIZ.LIZLLL();
                if (numLIZLLL != null) {
                    iIntValue2 = numLIZLLL.intValue();
                } else {
                    iIntValue2 = c1d1j.y;
                }
                c1d1j.y = iIntValue2;
                Integer numLIZJ2 = c1d19LIZIZ.LIZJ();
                if (numLIZJ2 != null) {
                    iIntValue3 = numLIZJ2.intValue();
                } else {
                    iIntValue3 = c1d1j.z;
                }
                c1d1j.z = iIntValue3;
                final InterfaceC2253021D0f interfaceC2253021D0fLIZ = c1d19LIZIZ.LIZ();
                if (interfaceC2253021D0fLIZ != null) {
                    c1d1j.h = new InterfaceC1334190kiM() { // from class: X.1D0g
                        @Override // X.InterfaceC1334190kiM
                        public final Integer LIZJ() {
                            return null;
                        }

                        @Override // X.InterfaceC1334190kiM
                        public final View LIZ(ViewGroup parent) {
                            Intrinsics.checkNotNullParameter(parent, "parent");
                            return interfaceC2253021D0fLIZ.LIZ(parent);
                        }

                        @Override // X.InterfaceC1334190kiM
                        public final TextView LIZIZ(View emptyView) {
                            Intrinsics.checkNotNullParameter(emptyView, "emptyView");
                            interfaceC2253021D0fLIZ.LIZIZ(emptyView);
                            return null;
                        }
                    };
                }
                String str = (String) c1d19LIZIZ.LIZIZ().getValue();
                if (str == null) {
                    str = "没有更多了";
                }
                c1d1j.LLLLLILLIL(str);
            } else {
                c1d1j.setShowFooter(false);
            }
            C1D10 c1d102 = this.a.LJFF.LJIIIIZZ;
            if (c1d102 != null) {
                c1d102.LIZIZ(recyclerView);
            }
            C1D1J c1d1j2 = new C1D1J(this.a);
            this.g = c1d1j2;
            c1d1j2.setShowFooter(false);
            c1d1j2.setData(CollectionsKt__CollectionsJVMKt.listOf(new C1D17((SocialTabStatusViewProxy) this.d.getValue())));
        }
        if (IPadCommonServiceDelegate.INSTANCE.isPad() && view != null) {
            view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.1D1C
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                    C1D1J c1d1j3;
                    if ((i5 != i || i6 != i2 || i7 != i3 || i8 != i4) && (c1d1j3 = this.a.f) != null) {
                        c1d1j3.notifyDataSetChanged();
                    }
                }
            });
        }
        C1D1J c1d1j3 = this.f;
        if (c1d1j3 != null) {
            c1d1j3.o = new InterfaceC1512505pI() { // from class: X.1D12
                @Override // X.InterfaceC1512505pI
                public final void loadMore() {
                    SocialTabDataViewModel socialTabDataViewModel4;
                    C1D13 c1d13 = this.a.c;
                    if ((c1d13 == null || c1d13.d0()) && (socialTabDataViewModel4 = this.a.b) != null) {
                        socialTabDataViewModel4.Yk1().loadMore();
                    }
                }
            };
        }
        SocialTabDataViewModel socialTabDataViewModel4 = this.b;
        if (socialTabDataViewModel4 != null) {
            Fragment fragment2 = getFragment();
            Intrinsics.checkNotNullExpressionValue(fragment2, "getFragment(...)");
            socialTabDataViewModel4.f.observe(fragment2, new AObserverS274S0100000_48(this, 2));
        }
        SocialTabDataViewModel socialTabDataViewModel5 = this.b;
        if (socialTabDataViewModel5 != null) {
            Fragment fragment3 = getFragment();
            Intrinsics.checkNotNullExpressionValue(fragment3, "getFragment(...)");
            socialTabDataViewModel5.g.observe(fragment3, new AObserverS274S0100000_48(this, 3));
        }
        SocialTabDataViewModel socialTabDataViewModel6 = this.b;
        if (socialTabDataViewModel6 != null) {
            Fragment fragment4 = getFragment();
            Intrinsics.checkNotNullExpressionValue(fragment4, "getFragment(...)");
            socialTabDataViewModel6.h.observe(fragment4, new AObserverS274S0100000_48(this, 4));
        }
        EventBusWrapper.register(this);
        SocialTabDataViewModel socialTabDataViewModel7 = this.b;
        if (socialTabDataViewModel7 != null && (interfaceC2252991D0cYk1 = socialTabDataViewModel7.Yk1()) != null) {
            interfaceC2252991D0cYk1.ai(this.a);
        }
        if (this.a.LJFF.LJIIIZ.LIZIZ) {
            LLILZLL();
        }
    }
}
