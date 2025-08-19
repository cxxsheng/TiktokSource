package com.ss.android.ugc.aweme.teen.profile.awemelist;

import X.AbstractC1304410jwK;
import X.C0OC4;
import X.C1017930cUG;
import X.C1295300jhd;
import X.C1316704yo;
import X.C19281310Oq;
import X.C874390YBu;
import X.InterfaceC1017920cUF;
import X.InterfaceC1303900jvV;
import X.InterfaceC1305170jxY;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS165S0100000_28;
import Y.AObjectS83S0200000_28;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtLoadingLayout;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.MtEmptyView;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.homepage.api.viewmodel.ScrollSwitchViewModel;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.views.WrapGridLayoutManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.AFLambdaS386S0000000_28;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.ALambdaS965S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class TeenAwemeListFragment extends TeenAmeBaseFragment implements InterfaceC1305170jxY, InterfaceC1017920cUF {
    public final int g;
    public Map<Integer, View> h;
    public InterfaceC1303900jvV j;
    public String k;
    public C874390YBu l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f12985m;
    public DmtStatusView.Builder n;
    public AbstractC1304410jwK o;
    public String p;
    public final int q;
    public int r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final AObjectS165S0100000_28 f12986t;
    public final C0OC4 u;

    public String BV() {
        return null;
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/profile/awemelist/TeenAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenAwemeListFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    public int AV() {
        return this.q;
    }

    @Override // X.InterfaceC1017920cUF
    public final boolean hasMore() {
        return this.f12985m;
    }

    public TeenAwemeListFragment() {
        this(0);
    }

    public void _$_clearFindViewByIdCache() {
        this.h.clear();
    }

    @Override // X.InterfaceC1305170jxY
    public final View LJJI() {
        if (!isViewValid()) {
            return null;
        }
        return getRecyclerView();
    }

    public final RecyclerView getRecyclerView() {
        return (RecyclerView) _$_findCachedViewById(R.id.z25);
    }

    public final DmtStatusView getStatusView() {
        return (DmtStatusView) _$_findCachedViewById(R.id.z26);
    }

    public Integer CV() {
        View viewLJJI = LJJI();
        if (viewLJJI != null) {
            return Integer.valueOf(viewLJJI.getHeight());
        }
        return null;
    }

    public void FV() {
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 848), AFLambdaS326S0000000_28.get$arr$(611));
    }

    public void JV() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.showLoading();
        }
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null) {
            abstractC1304410jwK.al1();
        }
    }

    public void initAdapter() {
        C874390YBu c874390YBu = new C874390YBu(new ALambdaS965S0100000_28(this, 49));
        this.l = c874390YBu;
        c874390YBu.p = new GridLayoutManager.SpanSizeLookup() { // from class: X.0jxF
            @Override // androidx.recyclerview.widget.GridLayoutManager.SpanSizeLookup
            public final int getSpanSize(int i) {
                return 1;
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        MutableLiveData<Boolean> mutableLiveData;
        super.onDestroyView();
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData = abstractC1304410jwK.i) != null) {
            mutableLiveData.removeObserver(this.f12986t);
        }
        _$_clearFindViewByIdCache();
    }

    @Override // X.InterfaceC1017920cUF
    public final void preload() {
        if (this.f12985m) {
            C874390YBu c874390YBu = this.l;
            if (c874390YBu != null) {
                c874390YBu.showLoadMoreLoading();
            }
            C874390YBu c874390YBu2 = this.l;
            if (c874390YBu2 != null) {
                c874390YBu2.setShowFooter(true);
            }
            AbstractC1304410jwK abstractC1304410jwK = this.o;
            if (abstractC1304410jwK != null) {
                abstractC1304410jwK.Zk1();
            }
        }
    }

    public final void tryRefreshList() {
        if (!isViewValid()) {
            return;
        }
        if (!NetworkUtils.isNetworkAvailable(getActivity())) {
            DmtToast.makeNeutralToast(getActivity(), getString(R.string.__res_0x7f11891f)).show();
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.showError();
                return;
            }
            return;
        }
        JV();
    }

    public void EV() {
        int i;
        SimpleItemAnimator simpleItemAnimator;
        LiveData<Integer> screenOrientation;
        Integer value;
        if (C1295300jhd.LIZ()) {
            ScrollSwitchViewModel scrollSwitchViewModel = (ScrollSwitchViewModel) this.s.getValue();
            if (scrollSwitchViewModel != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null && (value = screenOrientation.getValue()) != null && value.intValue() == 1) {
                i = 4;
            } else {
                i = 5;
            }
        } else {
            i = 3;
        }
        this.r = i;
        RecyclerView recyclerView = getRecyclerView();
        if (recyclerView != null) {
            recyclerView.setOverScrollMode(2);
            recyclerView.setLayoutManager(new WrapGridLayoutManager(getActivity(), this.r, 0));
            RecyclerView.ItemAnimator itemAnimator = recyclerView.getItemAnimator();
            if ((itemAnimator instanceof SimpleItemAnimator) && (simpleItemAnimator = (SimpleItemAnimator) itemAnimator) != null) {
                simpleItemAnimator.setSupportsChangeAnimations(false);
            }
            recyclerView.setAdapter(this.l);
            recyclerView.addItemDecoration(this.u);
            recyclerView.setOnFlingListener(new C1017930cUG(getRecyclerView(), this));
        }
    }

    public void GV() {
        Context context = getContext();
        if (context == null) {
            return;
        }
        this.n = new DmtStatusView.Builder(context);
        DmtLoadingLayout dmtLoadingLayout = new DmtLoadingLayout(context);
        UiExtKt.LIZLLL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(dmtLoadingLayout, R.id.u2b), AFLambdaS386S0000000_28.get$arr$(184));
        MtEmptyView mtEmptyViewLIZ = MtEmptyView.LIZ(getActivity());
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
        CharSequence text = zV(R.string.__res_0x7f11896c).getText();
        DmtDefaultStatus dmtDefaultStatus = builder.LIZ;
        dmtDefaultStatus.LJ = text;
        dmtDefaultStatus.LJIILJJIL = true;
        builder.LIZIZ(zV(R.string.__res_0x7f11896d).getText());
        mtEmptyViewLIZ.setStatus(builder.build());
        MtEmptyView mtEmptyViewLIZ2 = MtEmptyView.LIZ(getActivity());
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.LIZIZ(zV(R.string.__res_0x7f115413).getText());
        mtEmptyViewLIZ2.setStatus(builder2.build());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mtEmptyViewLIZ2, new ACListenerS40S0100000_2(this, 4163));
        DmtStatusView.Builder builder3 = this.n;
        if (builder3 != null) {
            builder3.setEmptyView(mtEmptyViewLIZ);
        }
        DmtStatusView.Builder builder4 = this.n;
        if (builder4 != null) {
            builder4.setErrorView(mtEmptyViewLIZ2);
        }
        DmtStatusView.Builder builder5 = this.n;
        if (builder5 != null) {
            builder5.LJIIIZ(dmtLoadingLayout);
        }
    }

    public void IV(Integer num) {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.showLoading();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putBoolean("fragment_recreate", true);
    }

    @Override // X.InterfaceC1017920cUF
    public final void handleHasMore(boolean z) {
        this.f12985m = z;
        if (!z) {
            C874390YBu c874390YBu = this.l;
            if (c874390YBu != null) {
                c874390YBu.o = null;
                c874390YBu.setShowFooter(true);
            }
            C874390YBu c874390YBu2 = this.l;
            if (c874390YBu2 != null) {
                c874390YBu2.LLLLLLLLLL();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0OC4] */
    public TeenAwemeListFragment(int i) {
        this.g = i;
        this.h = new LinkedHashMap();
        this.k = "";
        this.q = 1;
        this.r = 3;
        this.s = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS859S0100000_28(this, 849));
        this.f12986t = new AObjectS165S0100000_28(this, 197);
        this.u = new RecyclerView.ItemDecoration() { // from class: X.0OC4
            @Override // androidx.recyclerview.widget.RecyclerView.ItemDecoration
            public final void getItemOffsets(Rect outRect, View view, RecyclerView parent, RecyclerView.State state) {
                GridLayoutManager gridLayoutManager;
                GridLayoutManager.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(outRect, "outRect");
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(parent, "parent");
                Intrinsics.checkNotNullParameter(state, "state");
                int iDp2px = UnitUtils.dp2px(1);
                RecyclerView.LayoutManager layoutManager = parent.getLayoutManager();
                if ((layoutManager instanceof GridLayoutManager) && (gridLayoutManager = (GridLayoutManager) layoutManager) != null) {
                    ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
                    if ((layoutParams2 instanceof GridLayoutManager.LayoutParams) && (layoutParams = (GridLayoutManager.LayoutParams) layoutParams2) != null) {
                        int spanCount = gridLayoutManager.getSpanCount();
                        if (1 == layoutParams.getSpanSize()) {
                            int spanIndex = layoutParams.getSpanIndex();
                            outRect.left = (spanIndex * iDp2px) / spanCount;
                            outRect.right = iDp2px - (((spanIndex + 1) * iDp2px) / spanCount);
                            outRect.top = iDp2px;
                        }
                    }
                }
            }
        };
    }

    public final void KV(boolean z) {
        RecyclerView recyclerView;
        if (isViewValid() && (recyclerView = getRecyclerView()) != null && recyclerView.getChildCount() > 0) {
            if (z) {
                RecyclerView recyclerView2 = getRecyclerView();
                if (recyclerView2 != null) {
                    recyclerView2.smoothScrollToPosition(0);
                    return;
                }
                return;
            }
            RecyclerView recyclerView3 = getRecyclerView();
            if (recyclerView3 == null) {
                return;
            }
            recyclerView3.scrollToPosition(0);
        }
    }

    public final void MV(String str) {
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null) {
            if (abstractC1304410jwK.u.getValue() != null && !Intrinsics.areEqual(str, abstractC1304410jwK.u.getValue())) {
                abstractC1304410jwK.x = 0L;
            }
            abstractC1304410jwK.u.setValue(str);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this.h == null) {
            this.h = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.h.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.h.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final DmtTextView zV(int i) {
        DmtTextView dmtTextView = new DmtTextView(new ContextThemeWrapper(getContext(), R.style.__res_0x7f120720));
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(dmtTextView.getContext(), R.color.TextSecondary));
        dmtTextView.setText(i);
        return dmtTextView;
    }

    public void HV(Bundle bundle) {
        ScrollSwitchViewModel scrollSwitchViewModel;
        LiveData<Integer> screenOrientation;
        MutableLiveData<Integer> mutableLiveData;
        MutableLiveData<Boolean> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        MutableLiveData<Integer> mutableLiveData4;
        MutableLiveData<Boolean> mutableLiveData5;
        MutableLiveData<String> mutableLiveData6;
        MutableLiveData<String> mutableLiveData7;
        AbstractC1304410jwK abstractC1304410jwK = this.o;
        if (abstractC1304410jwK != null && (mutableLiveData7 = abstractC1304410jwK.v) != null) {
            mutableLiveData7.observe(this, new AObjectS165S0100000_28(this, 193));
        }
        AbstractC1304410jwK abstractC1304410jwK2 = this.o;
        if (abstractC1304410jwK2 != null && (mutableLiveData6 = abstractC1304410jwK2.u) != null) {
            mutableLiveData6.observe(this, new AObjectS165S0100000_28(this, 194));
        }
        AbstractC1304410jwK abstractC1304410jwK3 = this.o;
        if (abstractC1304410jwK3 != null && (mutableLiveData5 = abstractC1304410jwK3.h) != null) {
            mutableLiveData5.observe(this, new AObjectS165S0100000_28(this, 195));
        }
        AbstractC1304410jwK abstractC1304410jwK4 = this.o;
        if (abstractC1304410jwK4 != null && (mutableLiveData4 = abstractC1304410jwK4.d) != null) {
            mutableLiveData4.observe(this, new AObjectS165S0100000_28(this, 196));
        }
        AbstractC1304410jwK abstractC1304410jwK5 = this.o;
        if (abstractC1304410jwK5 != null && (mutableLiveData3 = abstractC1304410jwK5.e) != null) {
            mutableLiveData3.observe(this, new C1316704yo(new ALambdaS912S0100000_28(this, 507)));
        }
        AbstractC1304410jwK abstractC1304410jwK6 = this.o;
        if (abstractC1304410jwK6 != null && (mutableLiveData2 = abstractC1304410jwK6.i) != null) {
            mutableLiveData2.observeForever(this.f12986t);
        }
        AbstractC1304410jwK abstractC1304410jwK7 = this.o;
        if (abstractC1304410jwK7 != null && (mutableLiveData = abstractC1304410jwK7.l) != null) {
            mutableLiveData.observe(this, new AObjectS83S0200000_28(bundle, this, 26));
        }
        if (C1295300jhd.LIZ() && (scrollSwitchViewModel = (ScrollSwitchViewModel) this.s.getValue()) != null && (screenOrientation = scrollSwitchViewModel.getScreenOrientation()) != null) {
            screenOrientation.observe(this, new C1316704yo(new ALambdaS912S0100000_28(this, 508)));
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        Bundle arguments = getArguments();
        if (arguments != null && (string = arguments.getString("enter_from")) != null) {
            this.k = string;
        }
        FV();
        initAdapter();
        HV(bundle);
        JV();
        EV();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d36ac, inflater, viewGroup);
    }
}
