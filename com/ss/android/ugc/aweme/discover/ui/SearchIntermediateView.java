package com.ss.android.ugc.aweme.discover.ui;

import X.C0XNL;
import X.C1164360gIR;
import X.C1165660gKX;
import X.C1168060gOP;
import X.C1168140gOX;
import X.C1IUN;
import X.C880470YZe;
import X.InterfaceC1163400gGt;
import X.InterfaceC1164380gIT;
import Y.AObjectS164S0100000_26;
import Y.AObjectS82S0200000_26;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.discover.adapter.SearchSquareAdapter;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchHistoryLastDelegate;
import com.ss.android.ugc.aweme.discover.model.ISearchHistoryManager;
import com.ss.android.ugc.aweme.discover.model.SearchIntermediateViewModel;
import com.ss.android.ugc.aweme.gold.newgold.SearchNewGoldTaskViewModel;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBackViewModel;
import defpackage.v2;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchIntermediateView extends FrameLayout {
    public SearchIntermediateViewModel a;
    public SearchSwipeBackViewModel b;
    public InterfaceC1164380gIT c;
    public FragmentManager d;
    public Fragment e;
    public final C1164360gIR f;
    public int g;
    public C880470YZe h;
    public boolean i;
    public boolean j;
    public SearchNewGoldTaskViewModel k;
    public Companion.GoldPageType l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f9493m;
    public final AObjectS82S0200000_26 n;
    public final AObjectS164S0100000_26 o;
    public int p;
    public InterfaceC1163400gGt q;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public SearchIntermediateView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final boolean getHasSugShowed() {
        return this.i;
    }

    public final int getOpenSugFromState() {
        return this.p;
    }

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class GoldPageType {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ GoldPageType[] $VALUES;
            public static final GoldPageType DEFAULT;
            public static final GoldPageType MIX;
            public static final GoldPageType OTHERS;
            public static final GoldPageType POI;

            public static EnumEntries<GoldPageType> getEntries() {
                return $ENTRIES;
            }

            public static GoldPageType[] values() {
                return (GoldPageType[]) $VALUES.clone();
            }

            static {
                GoldPageType goldPageType = new GoldPageType("DEFAULT", 0);
                DEFAULT = goldPageType;
                GoldPageType goldPageType2 = new GoldPageType("MIX", 1);
                MIX = goldPageType2;
                GoldPageType goldPageType3 = new GoldPageType("POI", 2);
                POI = goldPageType3;
                GoldPageType goldPageType4 = new GoldPageType("OTHERS", 3);
                OTHERS = goldPageType4;
                GoldPageType[] goldPageTypeArr = {goldPageType, goldPageType2, goldPageType3, goldPageType4};
                $VALUES = goldPageTypeArr;
                $ENTRIES = EnumEntriesKt.enumEntries(goldPageTypeArr);
            }

            public static GoldPageType valueOf(String str) {
                return (GoldPageType) Enum.valueOf(GoldPageType.class, str);
            }

            public GoldPageType(String str, int i) {
            }
        }
    }

    public final boolean LIZIZ() {
        SearchIntermediateViewModel searchIntermediateViewModel = this.a;
        if (searchIntermediateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intermediateViewModel");
            searchIntermediateViewModel = null;
        }
        Integer value = searchIntermediateViewModel.yl1().getValue();
        if (value != null && value.intValue() == 1) {
            return true;
        }
        return false;
    }

    public final SearchEnterParam getEnterParam() {
        FragmentActivity fragmentActivity;
        Context context = getContext();
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        return C1168140gOX.LJIJJLI(fragmentActivity);
    }

    public final boolean LIZJ() {
        SearchIntermediateViewModel searchIntermediateViewModel = this.a;
        if (searchIntermediateViewModel == null) {
            Intrinsics.throwUninitializedPropertyAccessException("intermediateViewModel");
            searchIntermediateViewModel = null;
        }
        Integer value = searchIntermediateViewModel.yl1().getValue();
        if (value != null && value.intValue() == 2) {
            return true;
        }
        return false;
    }

    public final void setHasSugShowed(boolean z) {
        this.i = z;
    }

    public final void setOpenSugFromState(int i) {
        this.p = i;
    }

    public final void setOnDispatchTouchEventListener(InterfaceC1163400gGt listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.q = listener;
    }

    public final void LIZLLL(boolean z) {
        if (z) {
            C1164360gIR c1164360gIR = this.f;
            c1164360gIR.LIZJ = 0;
            c1164360gIR.LJFF = UnitUtils.dp2px(0.0d);
            c1164360gIR.LIZIZ();
            return;
        }
        this.f.LIZIZ();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        boolean zDispatchTouchEvent;
        Intrinsics.checkNotNullParameter(ev, "ev");
        try {
            zDispatchTouchEvent = super.dispatchTouchEvent(ev);
        } catch (IllegalArgumentException e) {
            e = e;
            zDispatchTouchEvent = false;
        }
        try {
            InterfaceC1163400gGt interfaceC1163400gGt = this.q;
            if (interfaceC1163400gGt != null) {
                interfaceC1163400gGt.onDispatchTouchEvent(ev);
                return zDispatchTouchEvent;
            }
        } catch (IllegalArgumentException e2) {
            e = e2;
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea448", "dis2toe", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return zDispatchTouchEvent;
        }
        return zDispatchTouchEvent;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.sea448", "com_ss_android_ugc_aweme_discover_ui_SearchIntermediateView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(boolean z) {
        Fragment fragmentLJIJ;
        FragmentManager fragmentManager = this.d;
        FragmentManager fragmentManager2 = null;
        if (fragmentManager == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
            fragmentManager = null;
        }
        Fragment fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("tag_intermediate");
        this.e = fragmentFindFragmentByTag;
        if (fragmentFindFragmentByTag == null) {
            if (z) {
                fragmentLJIJ = new C1165660gKX() { // from class: X.0gKL
                    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/ss/android/ugc/aweme/discover/ui/DouyinNearbySingleIntermediateFragment";
                    }

                    @Override // X.C1165660gKX, com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "DouyinNearbySingleIntermediateFragment";
                    }

                    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
                    public final ISearchHistoryManager PV() {
                        return super.PV();
                    }

                    @Override // com.ss.android.ugc.aweme.discover.ui.SearchIntermediateFragment
                    public final SearchSquareAdapter<Object> RV() {
                        return new SearchSquareAdapter<>(this, new SearchHistoryLastDelegate(true));
                    }
                };
            } else {
                fragmentLJIJ = C1168060gOP.LIZ(getContext()).LJIJ();
            }
            this.e = fragmentLJIJ;
            FragmentManager fragmentManager3 = this.d;
            if (fragmentManager3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("fragmentManager");
            } else {
                fragmentManager2 = fragmentManager3;
            }
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager2.beginTransaction();
            Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
            Fragment fragment = this.e;
            Intrinsics.checkNotNull(fragment);
            fragmentTransactionBeginTransaction.replace(R.id.w_2_res_0x7f0a97f6, fragment, "tag_intermediate");
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SearchIntermediateView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.j = true;
        this.l = Companion.GoldPageType.DEFAULT;
        this.f9493m = true;
        setVisibility(8);
        this.g = 0;
        this.f = new C1164360gIR(this);
        C1IUN.LIZJ.LLLLZI().getSearchTaskModel();
        this.n = new AObjectS82S0200000_26(context, this, 2);
        this.o = new AObjectS164S0100000_26(this, 27);
        this.p = 1;
    }
}
