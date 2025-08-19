package com.ss.android.ugc.aweme.helper.immersive;

import X.AbstractC1177540gdh;
import X.C0YYN;
import X.C0Z8X;
import X.C0ZDS;
import X.C0ZG3;
import X.C1165780gKj;
import X.C1177870geE;
import X.C1178580gfN;
import X.C1214150hak;
import X.C898910Z8c;
import X.InterfaceC1177480gdb;
import X.InterfaceC1177560gdj;
import X.InterfaceC872300Y3t;
import X.InterfaceC873680Y9b;
import Y.AObjectS164S0100000_26;
import android.util.ArrayMap;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettings;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientOptimizeSettingsModal;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.model.PopWindowViewModel;
import com.ss.android.ugc.aweme.discover.model.globaldoodle.BackgroundInfo;
import com.ss.android.ugc.aweme.discover.model.immersive.SearchImmersiveConfig;
import com.ss.android.ugc.aweme.helper.ambient.PreLoadViewChangeStateAction;
import com.ss.android.ugc.aweme.helper.ambient.PreLoadViewState;
import com.ss.android.ugc.aweme.helper.ambient.PreLoadViewStateManager;
import com.ss.android.ugc.aweme.helper.ambient.SearchBackgroundScrollViewModel;
import com.ss.android.ugc.aweme.helper.ambient.SearchTabStatusViewModel;
import com.ss.android.ugc.aweme.helper.ambient.searchbox.SearchBoxHeaderAmbientHelper;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchIterationCodeSettings;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS551S0200000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchImmersiveHelper extends AbstractC1177540gdh<C0ZG3> {
    public static final /* synthetic */ int v = 0;
    public SearchImmersiveConfig l;

    /* renamed from: m, reason: collision with root package name */
    public C0YYN f10360m;
    public boolean o;
    public boolean r;
    public SearchBoxHeaderAmbientHelper s;
    public final ArrayMap<ImmersiveDisplay, Boolean> j = new ArrayMap<>();
    public Function0<? extends FrameLayout> k = AFLambdaS324S0000000_26.get$arr$(388);
    public Function0<? extends InterfaceC872300Y3t> n = AFLambdaS324S0000000_26.get$arr$(389);
    public final NextLiveData<Boolean> p = new NextLiveData<>();
    public final PreLoadViewStateManager q = new PreLoadViewStateManager();

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS164S0100000_26 f10361t = new AObjectS164S0100000_26(this, 91);
    public final AObjectS164S0100000_26 u = new AObjectS164S0100000_26(this, 90);

    @Override // X.C0ZDP
    public final boolean Gt() {
        return false;
    }

    @Override // X.C0ZDP
    public final boolean JR(C0ZDS c0zds) {
        return false;
    }

    @Override // X.AbstractC1177540gdh
    public final void al1(FragmentActivity context, C0ZDS c0zds, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AbstractC1177540gdh
    public final void il1() {
    }

    @Override // X.C0ZDP
    public final C0ZDS o01(BackgroundInfo backgroundInfo, View... components) {
        Intrinsics.checkNotNullParameter(components, "components");
        return null;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class ImmersiveDisplay {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ ImmersiveDisplay[] $VALUES;
        public static final ImmersiveDisplay BIND;
        public static final ImmersiveDisplay FILTER_POP_WINDOW;
        public static final ImmersiveDisplay LIST_SCROLL;
        public static final ImmersiveDisplay RESET;
        public final String by;

        public static EnumEntries<ImmersiveDisplay> getEntries() {
            return $ENTRIES;
        }

        public final String getBy() {
            return this.by;
        }

        public static ImmersiveDisplay[] values() {
            return (ImmersiveDisplay[]) $VALUES.clone();
        }

        static {
            ImmersiveDisplay immersiveDisplay = new ImmersiveDisplay("FILTER_POP_WINDOW", 0, "filter_pop_window");
            FILTER_POP_WINDOW = immersiveDisplay;
            ImmersiveDisplay immersiveDisplay2 = new ImmersiveDisplay("LIST_SCROLL", 1, "list_scroll");
            LIST_SCROLL = immersiveDisplay2;
            ImmersiveDisplay immersiveDisplay3 = new ImmersiveDisplay("BIND", 2, "bind");
            BIND = immersiveDisplay3;
            ImmersiveDisplay immersiveDisplay4 = new ImmersiveDisplay("RESET", 3, "reset");
            RESET = immersiveDisplay4;
            ImmersiveDisplay[] immersiveDisplayArr = {immersiveDisplay, immersiveDisplay2, immersiveDisplay3, immersiveDisplay4};
            $VALUES = immersiveDisplayArr;
            $ENTRIES = EnumEntriesKt.enumEntries(immersiveDisplayArr);
        }

        public static ImmersiveDisplay valueOf(String str) {
            return (ImmersiveDisplay) Enum.valueOf(ImmersiveDisplay.class, str);
        }

        public ImmersiveDisplay(String str, int i, String str2) {
            this.by = str2;
        }
    }

    public final FrameLayout kl1() {
        return this.k.invoke();
    }

    public final InterfaceC873680Y9b ll1() {
        InterfaceC1177560gdj interfaceC1177560gdjLIZ;
        C0YYN c0yyn = this.f10360m;
        if (c0yyn != null && (interfaceC1177560gdjLIZ = c0yyn.LIZ()) != null) {
            return interfaceC1177560gdjLIZ.LIZIZ();
        }
        return null;
    }

    public final boolean ol1() {
        int iLJJIJIIJIL;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = C1178580gfN.LIZ.LIZ();
        if (iSearchCommonMobParamProviderLIZ != null) {
            iLJJIJIIJIL = iSearchCommonMobParamProviderLIZ.LJJIJIIJIL();
        } else {
            iLJJIJIIJIL = 0;
        }
        if (!Intrinsics.areEqual(C1165780gKj.LJ(iLJJIJIIJIL), "general")) {
            return false;
        }
        return this.r;
    }

    @Override // X.C0ZDP
    public final boolean G10() {
        Integer headerContentType;
        SearchImmersiveConfig searchImmersiveConfig = this.l;
        FragmentActivity fragmentActivity = null;
        if (searchImmersiveConfig != null && (headerContentType = searchImmersiveConfig.getHeaderContentType()) != null) {
            if (headerContentType.intValue() == 1) {
                WeakReference<FragmentActivity> weakReference = this.g;
                if (weakReference != null) {
                    fragmentActivity = weakReference.get();
                }
                if (!C0Z8X.LIZ(fragmentActivity)) {
                    return true;
                }
                return false;
            }
            if (headerContentType.intValue() == 2) {
                WeakReference<FragmentActivity> weakReference2 = this.g;
                if (weakReference2 != null) {
                    fragmentActivity = weakReference2.get();
                }
                return C0Z8X.LIZ(fragmentActivity);
            }
            return false;
        }
        return false;
    }

    public final void reset() {
        SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper;
        InterfaceC1177480gdb interfaceC1177480gdb = this.i;
        if (interfaceC1177480gdb != null) {
            interfaceC1177480gdb.Ye(this);
        }
        ml1(ImmersiveDisplay.RESET);
        if ((!SearchIterationCodeSettings.LIZIZ("fix_ambient_immersive_reset_time")) && (searchBoxHeaderAmbientHelper = this.s) != null) {
            searchBoxHeaderAmbientHelper.LIZIZ(false);
        }
        FrameLayout frameLayoutKl1 = kl1();
        if (frameLayoutKl1 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(frameLayoutKl1);
        }
        jl1(PreLoadViewChangeStateAction.RESET);
        this.o = false;
        this.l = null;
    }

    @Override // X.AbstractC1177540gdh
    public final /* bridge */ /* synthetic */ void fl1(C0ZDS c0zds) {
    }

    public final void jl1(PreLoadViewChangeStateAction preLoadViewChangeStateAction) {
        SearchAmbientOptimizeSettingsModal searchAmbientOptimizeSettingsModal = SearchAmbientOptimizeSettings.LIZ;
        ALambdaS551S0200000_26 aLambdaS551S0200000_26 = new ALambdaS551S0200000_26(this, preLoadViewChangeStateAction, 35);
        if (SearchAmbientOptimizeSettings.LJI) {
            aLambdaS551S0200000_26.invoke();
        }
    }

    public final void ml1(ImmersiveDisplay immersiveDisplay) {
        InterfaceC1177560gdj interfaceC1177560gdjLIZ;
        this.p.setValue(Boolean.TRUE);
        C0YYN c0yyn = this.f10360m;
        if (c0yyn != null && (interfaceC1177560gdjLIZ = c0yyn.LIZ()) != null) {
            interfaceC1177560gdjLIZ.LIZ(immersiveDisplay);
        }
        FrameLayout frameLayoutKl1 = kl1();
        if (frameLayoutKl1 != null) {
            frameLayoutKl1.setVisibility(4);
        }
    }

    public final void ql1(boolean z) {
        float f;
        this.r = z;
        if (z) {
            ml1(ImmersiveDisplay.LIST_SCROLL);
            SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper = this.s;
            if (searchBoxHeaderAmbientHelper != null) {
                searchBoxHeaderAmbientHelper.LIZIZ(false);
            }
            SearchBackgroundScrollViewModel searchBackgroundScrollViewModel = this.d;
            if (searchBackgroundScrollViewModel != null) {
                if (G10()) {
                    f = 1.0f;
                } else {
                    f = 0.0f;
                }
                searchBackgroundScrollViewModel.Yk1(new C1177870geE(false, f, 4));
            }
            this.o = false;
            return;
        }
        sl1(ImmersiveDisplay.LIST_SCROLL, new ALambdaS857S0100000_26(this, 337));
        this.o = true;
    }

    public final boolean rl1(int i) {
        SearchImmersiveConfig searchImmersiveConfig = this.l;
        if (searchImmersiveConfig != null && !Intrinsics.areEqual(searchImmersiveConfig.getBusinessType(), "search")) {
            if (i == 0 || i == 2 || i == 8 || i == 3 || i == 4) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // X.AbstractC1177540gdh, X.InterfaceC901630ZIo
    public final void Mq(float f) {
        boolean z;
        SearchBackgroundScrollViewModel searchBackgroundScrollViewModel;
        SearchBackgroundScrollViewModel searchBackgroundScrollViewModel2;
        if (kl1() != null) {
            if (f < r0.getHeight() + C1214150hak.LIZLLL(kl1()) && !ol1()) {
                z = true;
            } else {
                z = false;
            }
            if (z == this.o) {
                return;
            }
            this.o = z;
            float f2 = 1.0f;
            if (z) {
                if (SearchAmbientOptimizeSettings.LJI && PreLoadViewState.BIND != this.q.LIZ) {
                    SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper = this.s;
                    if (searchBoxHeaderAmbientHelper != null) {
                        searchBoxHeaderAmbientHelper.LIZIZ(true);
                    }
                    if (!SearchAmbientRefactorAB.LIZ() && (searchBackgroundScrollViewModel2 = this.d) != null) {
                        if (!G10()) {
                            f2 = 0.0f;
                        }
                        searchBackgroundScrollViewModel2.Yk1(new C1177870geE(true, f2, 4));
                        return;
                    }
                    return;
                }
                sl1(ImmersiveDisplay.LIST_SCROLL, new ALambdaS857S0100000_26(this, 336));
                return;
            }
            ml1(ImmersiveDisplay.LIST_SCROLL);
            SearchBoxHeaderAmbientHelper searchBoxHeaderAmbientHelper2 = this.s;
            if (searchBoxHeaderAmbientHelper2 != null) {
                searchBoxHeaderAmbientHelper2.LIZIZ(false);
            }
            if (!SearchAmbientRefactorAB.LIZ() && (searchBackgroundScrollViewModel = this.d) != null) {
                if (!G10()) {
                    f2 = 0.0f;
                }
                searchBackgroundScrollViewModel.Yk1(new C1177870geE(false, f2, 4));
            }
        }
    }

    public final void pl1(FragmentActivity fragmentActivity, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (C898910Z8c.LIZ.LIZ() == 1 && fragmentActivity != null) {
            this.p.observe(fragmentActivity, observer);
        }
    }

    public final void sl1(ImmersiveDisplay by, Function0<Unit> function0) {
        InterfaceC1177560gdj interfaceC1177560gdjLIZ;
        Intrinsics.checkNotNullParameter(by, "by");
        if (ImmersiveDisplay.BIND == by) {
            jl1(PreLoadViewChangeStateAction.BIND);
        }
        if (!this.j.isEmpty()) {
            ArrayMap<ImmersiveDisplay, Boolean> arrayMap = this.j;
            if (!arrayMap.isEmpty()) {
                Iterator<Map.Entry<ImmersiveDisplay, Boolean>> it = arrayMap.entrySet().iterator();
                while (it.hasNext()) {
                    if (!(!it.next().getValue().booleanValue())) {
                        return;
                    }
                }
            }
        }
        if (this.l == null) {
            return;
        }
        this.p.setValue(Boolean.FALSE);
        C0YYN c0yyn = this.f10360m;
        if (c0yyn != null && (interfaceC1177560gdjLIZ = c0yyn.LIZ()) != null) {
            interfaceC1177560gdjLIZ.LJII(by);
        }
        FrameLayout frameLayoutKl1 = kl1();
        if (frameLayoutKl1 != null) {
            frameLayoutKl1.setVisibility(0);
        }
        if (function0 == null) {
            return;
        }
        function0.invoke();
    }

    public final void nl1(FragmentActivity activity, Function0<? extends FrameLayout> containerProvider, Function0<? extends InterfaceC872300Y3t> containerStatusProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(containerProvider, "containerProvider");
        Intrinsics.checkNotNullParameter(containerStatusProvider, "containerStatusProvider");
        this.k = containerProvider;
        this.f10360m = new C0YYN(activity);
        this.n = containerStatusProvider;
        ((PopWindowViewModel) ViewModelProviders.of(activity).get(PopWindowViewModel.class)).Yk1().observe(activity, this.u);
        ((SearchTabStatusViewModel) ViewModelProviders.of(activity).get(SearchTabStatusViewModel.class)).Zk1().observe(activity, this.f10361t);
    }
}
