package com.ss.android.ugc.aweme.im.sdk.relations.select;

import X.AbstractC1846960y3P;
import X.AbstractC1866010yY8;
import X.AbstractC397190Fb0;
import X.C0BMO;
import X.C1104904Ds;
import X.C1105004Dt;
import X.C1309804xh;
import X.C1363380lTR;
import X.C1373505Ja;
import X.C1740710vI2;
import X.C1842700xwX;
import X.C1846880y3H;
import X.C1846890y3I;
import X.C396430FZm;
import X.C396570Fa0;
import X.C398270Fck;
import X.InterfaceC1847080y3b;
import X.InterfaceC398140FcX;
import X.InterfaceC398250Fci;
import X.InterfaceC398260Fcj;
import X.RunnableC398200Fcd;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS148S0100000_8;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.ButtonStyle;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.creama.FriendRadioSelectFragment;
import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import com.ss.android.ugc.aweme.im.sdk.group.CallingInviteFiendBottomSheetFragmentV2;
import com.ss.android.ugc.aweme.im.sdk.group.GroupCreateFragment;
import com.ss.android.ugc.aweme.im.sdk.group.GroupSilentSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.group.monitor.ImMemberListMonitor;
import com.ss.android.ugc.aweme.im.sdk.relations.IndexView;
import com.ss.android.ugc.aweme.im.sdk.relations.SearchHeadListView;
import com.ss.android.ugc.aweme.im.sdk.relations.adapter.BaseSelectListAdapter;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.ImUserActiveServiceImpl;
import com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment;
import com.ss.android.ugc.aweme.im.sdk.widget.AutoRTLImageView;
import com.ss.android.ugc.aweme.im.sdk.widget.ImTextTitleBar;
import com.ss.android.ugc.aweme.im.service.model.EnterRelationParams;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS839S0100000_8;
import kotlin.jvm.internal.ALambdaS892S0100000_8;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes54.dex */
public abstract class BaseSelectFragment<VM extends AbstractC397190Fb0<?>> extends AbstractC1866010yY8 implements InterfaceC398250Fci {
    public View f;
    public View g;
    public IUserActiveViewModel j;
    public EnterRelationParams k;
    public C398270Fck o;
    public int p;
    public Map<Integer, View> e = new LinkedHashMap();
    public final C396570Fa0 h = new C396570Fa0();
    public final Lazy l = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((BaseSelectFragment) this, 294));

    /* renamed from: m, reason: collision with root package name */
    public final C0BMO f10833m = new C0BMO();
    public final Lazy n = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((BaseSelectFragment) this, 296));
    public final Lazy q = LazyKt__LazyJVMKt.lazy(new ALambdaS839S0100000_8((BaseSelectFragment) this, 295));
    public final RunnableC398200Fcd r = new Runnable(this) { // from class: X.0Fcd
        public CallbackRunnable _d_p;
        public final /* synthetic */ BaseSelectFragment<VM> a;

        {
            this.a = this;
        }

        @Override // java.lang.Runnable
        public final void run() {
            RecyclerView.LayoutManager layoutManager;
            LinearLayoutManager linearLayoutManager;
            Integer numValueOf;
            this.a.getClass();
            if (!this.a.isDestroyed()) {
                RecyclerView memberListView = this.a.getMemberListView();
                if (memberListView != null) {
                    layoutManager = memberListView.getLayoutManager();
                } else {
                    layoutManager = null;
                }
                if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null && (numValueOf = Integer.valueOf(linearLayoutManager.findFirstVisibleItemPosition())) != null) {
                    if (numValueOf.intValue() >= this.a.getMAdapter().LLLLZIL()) {
                        if (this.a.RV() != null) {
                            numValueOf.intValue();
                            this.a.getMAdapter().LLLLZIL();
                            throw null;
                        }
                        return;
                    }
                    C1104904Ds c1104904DsRV = this.a.RV();
                    if (c1104904DsRV != null) {
                        c1104904DsRV.setCurrentIndex(-1);
                    }
                }
            }
        }
    };

    public abstract AbstractC397190Fb0 IV(FragmentActivity fragmentActivity);

    public boolean JV() {
        return !(this instanceof FriendRadioSelectFragment);
    }

    public boolean KV() {
        return !(this instanceof FriendRadioSelectFragment);
    }

    public boolean MV() {
        return !(this instanceof GroupCreateFragment);
    }

    public String NV() {
        return null;
    }

    public int SV(boolean z) {
        return z ? R.drawable.im_ic_titlebar_close : R.drawable.__res_0x7f0873d2;
    }

    public boolean VV() {
        return !(this instanceof CallingInviteFiendBottomSheetFragmentV2);
    }

    public boolean aW() {
        return false;
    }

    public boolean fW() {
        return true;
    }

    public ViewGroup getDecorView() {
        return null;
    }

    public int getLayoutResId() {
        return R.layout.__res_0x7f0d1833;
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/im/sdk/relations/select/BaseSelectFragment";
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.ui.CommonPageFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "BaseSelectFragment";
    }

    public abstract String getTitle();

    public boolean handleOnResume() {
        return this instanceof FriendRadioSelectFragment;
    }

    public void latestSelectContactCallback(IMContact iMContact, int i, boolean z, boolean z2) {
    }

    public void onSearchViewClickGetFocus() {
    }

    public void dW() {
        gW();
    }

    @Override // X.InterfaceC398250Fci
    public final C0BMO getFactory() {
        return this.f10833m;
    }

    public void _$_clearFindViewByIdCache() {
        this.e.clear();
    }

    public TextView OV() {
        return (TextView) _$_findCachedViewById(R.id.lqa);
    }

    public IndexView PV() {
        return (IndexView) _$_findCachedViewById(R.id.lqd);
    }

    public C1104904Ds RV() {
        return (C1104904Ds) _$_findCachedViewById(R.id.lqe);
    }

    public final C1105004Dt TV() {
        return (C1105004Dt) this.q.getValue();
    }

    public final VM UV() {
        return (VM) this.n.getValue();
    }

    public SearchHeadListView WV() {
        return (SearchHeadListView) _$_findCachedViewById(R.id.w98);
    }

    public final DuxTextView XV() {
        return (DuxTextView) _$_findCachedViewById(R.id._48n_res_0x7f0aca22);
    }

    public void YV() {
        initParams();
        initViews();
        initViewModel();
    }

    public void finish() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            activity.finish();
        }
    }

    public BaseSelectListAdapter<IMContact> getMAdapter() {
        return (BaseSelectListAdapter) this.l.getValue();
    }

    public RecyclerView getMemberListView() {
        return (RecyclerView) _$_findCachedViewById(R.id.qpe);
    }

    public DmtStatusView getStatusView() {
        return (DmtStatusView) _$_findCachedViewById(R.id.uje);
    }

    public ImTextTitleBar getTitleBar() {
        return (ImTextTitleBar) _$_findCachedViewById(R.id.title_bar);
    }

    public final void hideRequestLoading() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.reset();
            statusView.setVisibility(8);
        }
    }

    public final void gW() {
        if (!UV().rl1() && KV()) {
            UV().vl1(3);
        }
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        C1373505Ja.LIZ.clear();
        UV().onCleared();
        IUserActiveViewModel iUserActiveViewModel = this.j;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.Dz0();
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        RecyclerView memberListView = getMemberListView();
        if (memberListView != null) {
            TimonTransmit.android_view_View_removeCallbacks(memberListView, this.r);
        }
        _$_clearFindViewByIdCache();
    }

    @Override // X.AbstractC1866010yY8, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (handleOnResume()) {
            return;
        }
        UV().refresh();
    }

    public final void showRequestLoading() {
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(statusView.getContext());
            builderCreateDefaultBuilder.useDefaultLoadingView();
            statusView.setBuilder(builderCreateDefaultBuilder);
            statusView.reset();
            statusView.showLoading();
            statusView.setVisibility(0);
        }
    }

    public void cW() {
        if (UV().rl1() && MV()) {
            UV().f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
            UV().vl1(2);
        } else {
            SearchHeadListView searchHeadListViewWV = WV();
            if (searchHeadListViewWV != null) {
                searchHeadListViewWV.LIZJ();
            }
            finish();
        }
    }

    public boolean handleBackPressed() {
        if (UV().rl1() && MV()) {
            UV().f1555m.postValue(CollectionsKt__CollectionsKt.emptyList());
            UV().vl1(2);
            return true;
        }
        SearchHeadListView searchHeadListViewWV = WV();
        if (searchHeadListViewWV != null) {
            searchHeadListViewWV.LIZJ();
            return false;
        }
        return false;
    }

    public void initParams() {
        EnterRelationParams enterRelationParams;
        if (getArguments() != null) {
            Bundle arguments = getArguments();
            EnterRelationParams enterRelationParams2 = null;
            if (arguments != null) {
                enterRelationParams = (EnterRelationParams) arguments.getParcelable("key_enter_relation_select_params");
            } else {
                enterRelationParams = null;
            }
            if (enterRelationParams instanceof EnterRelationParams) {
                enterRelationParams2 = enterRelationParams;
            }
            this.k = enterRelationParams2;
        } else {
            finish();
        }
        EnterRelationParams enterRelationParams3 = this.k;
        if (enterRelationParams3 != null) {
            Intrinsics.checkNotNull(enterRelationParams3);
            this.p = enterRelationParams3.d;
        }
    }

    public View createEmptyView() {
        DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
        if (this instanceof GroupSilentSelectFragment) {
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.title(R.string.__res_0x7f114547);
            dmtDefaultView.setStatus(builder.build());
            return dmtDefaultView;
        }
        DmtDefaultStatus.Builder builder2 = new DmtDefaultStatus.Builder(getContext());
        builder2.title(R.string.__res_0x7f113fee);
        builder2.desc(R.string.__res_0x7f113fed);
        builder2.button(ButtonStyle.SOLID, R.string.__res_0x7f113fd7, new ACListenerS40S0100000_2(this, 2888));
        dmtDefaultView.setStatus(builder2.build());
        return dmtDefaultView;
    }

    public void initViewModel() {
        if (this.j == null) {
            Lazy<ImUserActiveServiceImpl> lazy = ImUserActiveServiceImpl.LIZ;
            ImUserActiveServiceImpl imUserActiveServiceImplLIZ = C396430FZm.LIZ();
            FragmentActivity activity = getActivity();
            UserActiveFetchScene userActiveFetchScene = UserActiveFetchScene.SHARE_PULL;
            imUserActiveServiceImplLIZ.getClass();
            this.j = ImUserActiveServiceImpl.LJIILIIL(activity, userActiveFetchScene, true, true);
        }
        UV().h.observe(this, new C1309804xh(new ALambdaS892S0100000_8((BaseSelectFragment) this, 286)));
        UV().s.observe(this, new C1309804xh(new ALambdaS892S0100000_8((BaseSelectFragment) this, 287)));
        UV().q.observe(this, new C1309804xh(new ALambdaS892S0100000_8((BaseSelectFragment) this, 288)));
        UV().g.observe(this, new AObjectS148S0100000_8(this, 12));
        UV().f1555m.observe(this, new AObjectS148S0100000_8(this, 13));
        UV().i.observe(this, new AObjectS148S0100000_8(this, 14));
        if (UV().f != 21) {
            UV().j.observe(this, new AObjectS148S0100000_8(this, 15));
        }
        UV().l.observe(this, new AObjectS148S0100000_8(this, 16));
        UV().k.observe(this, new AObjectS148S0100000_8(this, 17));
        UV().vl1(2);
        UV().ul1(0);
    }

    public void initViews() {
        View view_$_findCachedViewById;
        ViewGroup.LayoutParams layoutParams;
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setOnTitleBarClickListener(new InterfaceC1847080y3b(this) { // from class: X.0Fcf
                public final /* synthetic */ BaseSelectFragment<VM> LIZ;

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void R3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void S3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void T3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void U3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void V3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void W3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void X3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final /* synthetic */ void Y3() {
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZ() {
                    ViewGroup rightView;
                    ImTextTitleBar titleBar2 = this.LIZ.getTitleBar();
                    if (titleBar2 != null) {
                        rightView = titleBar2.getRightView();
                    } else {
                        rightView = null;
                    }
                    if (!C1373505Ja.LIZIZ(rightView, 1000L)) {
                        this.LIZ.dW();
                    }
                }

                @Override // X.InterfaceC1847080y3b
                public final void LIZIZ() {
                    View leftView;
                    ImTextTitleBar titleBar2 = this.LIZ.getTitleBar();
                    if (titleBar2 != null) {
                        leftView = titleBar2.getLeftView();
                    } else {
                        leftView = null;
                    }
                    if (!C1373505Ja.LIZIZ(leftView, 500L)) {
                        this.LIZ.cW();
                    }
                }

                {
                    this.LIZ = this;
                }
            });
        }
        SearchHeadListView searchHeadListViewWV = WV();
        if (searchHeadListViewWV != null) {
            searchHeadListViewWV.setVisibility(0);
        }
        SearchHeadListView searchHeadListViewWV2 = WV();
        if (searchHeadListViewWV2 != null) {
            searchHeadListViewWV2.setListViewModel(UV());
        }
        RecyclerView memberListView = getMemberListView();
        if (memberListView != null) {
            memberListView.setLayoutManager(new LinearLayoutManager(memberListView.getContext()));
            memberListView.setAdapter(getMAdapter());
            final Context context = memberListView.getContext();
            memberListView.addOnScrollListener(new C1363380lTR(this, context) { // from class: X.0Fcc
                public final /* synthetic */ BaseSelectFragment<VM> b;

                {
                    this.b = this;
                }

                @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                    SearchHeadListView searchHeadListViewWV3;
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, i);
                    RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                    Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                    int iFindFirstVisibleItemPosition = ((LinearLayoutManager) layoutManager).findFirstVisibleItemPosition();
                    if (iFindFirstVisibleItemPosition >= this.b.getMAdapter().LLLLZIL()) {
                        IndexView indexViewPV = this.b.PV();
                        if (indexViewPV != null) {
                            indexViewPV.setRecycleViewPos(iFindFirstVisibleItemPosition - this.b.getMAdapter().LLLLZIL());
                        }
                    } else {
                        IndexView indexViewPV2 = this.b.PV();
                        if (indexViewPV2 != null) {
                            indexViewPV2.setCurrentIndex(-1);
                        }
                    }
                    if (i == 1 && (searchHeadListViewWV3 = this.b.WV()) != null) {
                        searchHeadListViewWV3.LIZJ();
                    }
                }

                @Override // X.C1363380lTR, androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, i, i2);
                }
            });
            memberListView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener(this) { // from class: X.0Fce
                public final /* synthetic */ BaseSelectFragment<VM> a;

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                }

                {
                    this.a = this;
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView recyclerView, MotionEvent motionEvent) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    Intrinsics.checkNotNullParameter(motionEvent, "motionEvent");
                    C398270Fck c398270Fck = this.a.o;
                    if (c398270Fck == null || !c398270Fck.f1560t) {
                        return false;
                    }
                    if (motionEvent.getY() < UIUtils.dip2Px(recyclerView.getContext(), 32.0f)) {
                        return true;
                    }
                    return false;
                }
            });
        }
        IndexView indexViewPV = PV();
        if (indexViewPV != null) {
            indexViewPV.setOnLetterTouchListener(new InterfaceC398140FcX(this) { // from class: X.0FcW
                public final /* synthetic */ BaseSelectFragment<VM> LIZ;

                {
                    this.LIZ = this;
                }

                @Override // X.InterfaceC398140FcX
                public final void LIZ(int i, String str) {
                    int iLLLLZIL;
                    RecyclerView.LayoutManager layoutManager;
                    int iIntValue;
                    if (!Intrinsics.areEqual(str, "search")) {
                        IndexView indexViewPV2 = this.LIZ.PV();
                        if (indexViewPV2 != null) {
                            iIntValue = 0;
                            for (int i2 = 0; i2 < ((ArrayList) indexViewPV2.d).size() && i2 < i; i2++) {
                                iIntValue += ((Integer) ((ArrayList) indexViewPV2.d).get(i2)).intValue();
                            }
                        } else {
                            iIntValue = 0;
                        }
                        iLLLLZIL = iIntValue + this.LIZ.getMAdapter().LLLLZIL();
                    } else {
                        iLLLLZIL = 0;
                    }
                    RecyclerView memberListView2 = this.LIZ.getMemberListView();
                    RecyclerView.LayoutManager layoutManager2 = null;
                    if (memberListView2 != null) {
                        layoutManager = memberListView2.getLayoutManager();
                    } else {
                        layoutManager = null;
                    }
                    if (layoutManager instanceof LinearLayoutManager) {
                        RecyclerView memberListView3 = this.LIZ.getMemberListView();
                        if (memberListView3 != null) {
                            layoutManager2 = memberListView3.getLayoutManager();
                        }
                        Intrinsics.checkNotNull(layoutManager2, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
                        ((LinearLayoutManager) layoutManager2).scrollToPositionWithOffset(iLLLLZIL, 0);
                    }
                }
            });
        }
        IndexView indexViewPV2 = PV();
        if (indexViewPV2 != null) {
            indexViewPV2.setIndexLetterTv(OV());
        }
        EnterRelationParams enterRelationParams = this.k;
        String str = null;
        if (enterRelationParams != null) {
            str = enterRelationParams.L;
        }
        if (StringUtilKt.isNotNullOrEmpty(str)) {
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 != null) {
                titleBar2.setVisibility(8);
            }
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.oyx);
            if (view_$_findCachedViewById2 != null) {
                view_$_findCachedViewById2.setVisibility(8);
            }
            View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.ox6);
            if (view_$_findCachedViewById3 != null) {
                view_$_findCachedViewById3.setVisibility(8);
            }
            SearchHeadListView searchHeadListViewWV3 = WV();
            if (searchHeadListViewWV3 != null) {
                searchHeadListViewWV3.setVisibility(8);
            }
        }
        if (ImSafeGroupBigFontSetting.LIZ() && (view_$_findCachedViewById = _$_findCachedViewById(R.id.oyx)) != null && (layoutParams = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
    }

    public void showEmptyView() {
        if (UV().sl1()) {
            DmtDefaultView dmtDefaultView = new DmtDefaultView(getContext(), null);
            DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
            builder.title(R.string.__res_0x7f114903);
            builder.desc(R.string.__res_0x7f1148fc);
            float f = 80;
            builder.LJ(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            builder.LIZLLL(R.drawable.__res_0x7f08347c);
            dmtDefaultView.setStatus(builder.build());
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                DmtStatusView.Builder builder2 = new DmtStatusView.Builder(getContext());
                builder2.setEmptyView(dmtDefaultView);
                statusView.setBuilder(builder2);
            }
        } else {
            DmtStatusView statusView2 = getStatusView();
            if (statusView2 != null) {
                DmtStatusView.Builder builder3 = new DmtStatusView.Builder(getContext());
                builder3.setEmptyView(createEmptyView());
                statusView2.setBuilder(builder3);
            }
        }
        DmtStatusView statusView3 = getStatusView();
        if (statusView3 != null) {
            statusView3.reset();
        }
        DmtStatusView statusView4 = getStatusView();
        if (statusView4 != null) {
            statusView4.showEmpty();
        }
        DmtStatusView statusView5 = getStatusView();
        if (statusView5 != null) {
            statusView5.setVisibility(0);
        }
    }

    public void updateTitleBar() {
        Context contextLIZJ;
        DmtTextView rightTexView;
        ViewGroup rightView;
        Context contextLIZJ2;
        Context context;
        ViewGroup rightView2;
        InterfaceC398260Fcj interfaceC398260Fcj;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup.LayoutParams layoutParams;
        AutoRTLImageView leftIconView;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup rightView3;
        ViewGroup rightView4;
        Context contextLIZJ3;
        DmtTextView rightTexView2;
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setTitle(getTitle());
        }
        boolean zRl1 = UV().rl1();
        int i = R.string.__res_0x7f114924;
        if (!zRl1) {
            ImTextTitleBar titleBar2 = getTitleBar();
            if (titleBar2 != null) {
                titleBar2.setLeftIcon(SV(false));
            }
            if (KV()) {
                if (!(this instanceof GroupSilentSelectFragment)) {
                    i = R.string.__res_0x7f114928;
                }
                ImTextTitleBar titleBar3 = getTitleBar();
                if (titleBar3 != null) {
                    titleBar3.setRightText(i);
                }
                ImTextTitleBar titleBar4 = getTitleBar();
                if (titleBar4 != null) {
                    ImTextTitleBar titleBar5 = getTitleBar();
                    if (titleBar5 == null || (rightTexView2 = titleBar5.getRightTexView()) == null || (contextLIZJ3 = rightTexView2.getContext()) == null) {
                        contextLIZJ3 = C1740710vI2.LIZJ();
                    }
                    titleBar4.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ3, R.color.TextPrimary));
                }
                ImTextTitleBar titleBar6 = getTitleBar();
                if (titleBar6 != null && (rightView4 = titleBar6.getRightView()) != null) {
                    rightView4.setEnabled(true);
                }
            } else {
                ImTextTitleBar titleBar7 = getTitleBar();
                if (titleBar7 != null && (rightView3 = titleBar7.getRightView()) != null) {
                    rightView3.setVisibility(8);
                }
            }
        } else {
            int iQl1 = UV().ql1();
            ImTextTitleBar titleBar8 = getTitleBar();
            if (titleBar8 != null) {
                titleBar8.setLeftIcon(SV(true));
            }
            if (!(this instanceof GroupSilentSelectFragment)) {
                i = R.string.__res_0x7f113fda;
            }
            if (iQl1 == 0) {
                ImTextTitleBar titleBar9 = getTitleBar();
                if (titleBar9 != null) {
                    titleBar9.setRightText(i);
                }
                ImTextTitleBar titleBar10 = getTitleBar();
                if (titleBar10 != null && (rightView2 = titleBar10.getRightView()) != null) {
                    rightView2.setEnabled(false);
                }
                ImTextTitleBar titleBar11 = getTitleBar();
                if (titleBar11 != null) {
                    ImTextTitleBar titleBar12 = getTitleBar();
                    if (titleBar12 == null || (context = titleBar12.getContext()) == null || (contextLIZJ2 = context.getApplicationContext()) == null) {
                        contextLIZJ2 = C1740710vI2.LIZJ();
                    }
                    titleBar11.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ2, R.color.__res_0x7f0601ce));
                }
            } else {
                ImTextTitleBar titleBar13 = getTitleBar();
                if (titleBar13 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1740710vI2.LIZJ().getResources().getString(i));
                    sb.append('(');
                    sb.append(iQl1);
                    sb.append(')');
                    titleBar13.setRightText(StringBuilderCache.release(sb));
                }
                ImTextTitleBar titleBar14 = getTitleBar();
                if (titleBar14 != null && (rightView = titleBar14.getRightView()) != null) {
                    rightView.setEnabled(true);
                }
                ImTextTitleBar titleBar15 = getTitleBar();
                if (titleBar15 != null) {
                    ImTextTitleBar titleBar16 = getTitleBar();
                    if (titleBar16 == null || (rightTexView = titleBar16.getRightTexView()) == null || (contextLIZJ = rightTexView.getContext()) == null) {
                        contextLIZJ = C1740710vI2.LIZJ();
                    }
                    titleBar15.setRightTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(contextLIZJ, R.color.__res_0x7f060156));
                }
            }
        }
        KeyEventDispatcher.Component activity = getActivity();
        if ((activity instanceof InterfaceC398260Fcj) && (interfaceC398260Fcj = (InterfaceC398260Fcj) activity) != null) {
            ImTextTitleBar titleBar17 = getTitleBar();
            if (titleBar17 != null && (leftIconView = titleBar17.getLeftIconView()) != null && (layoutParams2 = leftIconView.getLayoutParams()) != null) {
                layoutParams2.width = interfaceC398260Fcj.getDp(24);
                layoutParams2.height = interfaceC398260Fcj.getDp(20);
            }
            ImTextTitleBar titleBar18 = getTitleBar();
            if (titleBar18 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(titleBar18, R.id.led)) != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams.height = interfaceC398260Fcj.getDp(44);
            }
        }
    }

    public final void addHeaderView(View view) {
        if (view == null) {
            return;
        }
        this.g = view;
        getMAdapter().LLLLZLLIL(view);
    }

    @Override // X.AbstractC1866010yY8, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        IUserActiveViewModel iUserActiveViewModel = this.j;
        if (iUserActiveViewModel != null) {
            iUserActiveViewModel.LLILZIL(z);
        }
    }

    public static boolean ZV(String str) {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        platformAbility.getPromotion().LJ();
        if (!Intrinsics.areEqual(str, "inspire_share_publish_panel")) {
            platformAbility.getPromotion().LJI();
            if (!Intrinsics.areEqual(str, "flash_mob")) {
                platformAbility.getPromotion().LIZLLL();
                if (!Intrinsics.areEqual(str, "sf_publish_task_inspire_share_publish")) {
                    return false;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public View _$_findCachedViewById(int i) {
        if (this.e == null) {
            this.e = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.e.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.e.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public void onMemberSearched(List<? extends IMContact> list) {
        if (this.g != null) {
            getMAdapter().LLLZIIL();
        }
        if (list != null && !list.isEmpty()) {
            DmtStatusView statusView = getStatusView();
            if (statusView != null) {
                statusView.setVisibility(8);
            }
        } else {
            showEmptyView();
        }
        getMAdapter().LLLLZLL(list);
    }

    public void onMemberSelected(List<? extends IMContact> list) {
        SearchHeadListView searchHeadListViewWV;
        List<? extends IMContact> listReversed;
        if (VV() && (searchHeadListViewWV = WV()) != null) {
            if (list != null) {
                listReversed = CollectionsKt___CollectionsKt.reversed(list);
            } else {
                listReversed = null;
            }
            searchHeadListViewWV.LIZIZ(listReversed);
        }
        getMAdapter().notifyDataSetChanged();
        updateTitleBar();
    }

    public void onMemberLoaded(List<? extends IMContact> list) {
        boolean z;
        SearchHeadListView searchHeadListViewWV;
        String str;
        C1842700xwX c1842700xwX = ImMemberListMonitor.LIZ.get(Integer.valueOf(UV().f));
        if (c1842700xwX != null && c1842700xwX.LIZ > 0 && c1842700xwX.LIZIZ <= 0) {
            c1842700xwX.LIZIZ = System.currentTimeMillis();
        }
        View view = this.g;
        if (view != null) {
            getMAdapter().LLLLZLLIL(view);
        }
        ImTextTitleBar titleBar = getTitleBar();
        if (titleBar != null) {
            titleBar.setTitle(getTitle());
        }
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            showEmptyView();
            SearchHeadListView searchHeadListViewWV2 = WV();
            if (searchHeadListViewWV2 != null) {
                searchHeadListViewWV2.setVisibility(8);
                return;
            }
            return;
        }
        EnterRelationParams enterRelationParams = this.k;
        if ((enterRelationParams == null || (str = enterRelationParams.L) == null || str.length() == 0) && (searchHeadListViewWV = WV()) != null) {
            searchHeadListViewWV.setVisibility(0);
        }
        DmtStatusView statusView = getStatusView();
        if (statusView != null) {
            statusView.setVisibility(8);
        }
        getMAdapter().LLLLZLL(list);
        IUserActiveViewModel iUserActiveViewModel = this.j;
        if (iUserActiveViewModel == null) {
            return;
        }
        iUserActiveViewModel.l80(CollectionsKt___CollectionsKt.toMutableList((Collection) list), UserActiveFetchScene.SHARE_PULL, 0);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        YV();
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        AbstractC1846960y3P abstractC1846960y3P;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        FragmentActivity fragmentActivityRequireActivity = requireActivity();
        Intrinsics.checkNotNullExpressionValue(fragmentActivityRequireActivity, "requireActivity(...)");
        if (ImSafeGroupBigFontSetting.LIZ()) {
            abstractC1846960y3P = C1846890y3I.LIZ;
        } else {
            abstractC1846960y3P = C1846880y3H.LIZ;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater.cloneInContext(ZoomUtils.LJIILJJIL(fragmentActivityRequireActivity, abstractC1846960y3P)), getLayoutResId(), viewGroup, false);
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:151:0x0227  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x025d  */
    /* JADX WARN: Type inference failed for: r0v52, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r11v12, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r11v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r11v4, types: [java.lang.Object, java.util.List<java.lang.Long>] */
    /* JADX WARN: Type inference failed for: r14v1, types: [X.0xpP] */
    /* JADX WARN: Type inference failed for: r7v3, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v4, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void eW(com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment r19, android.view.View r20, java.lang.String r21, java.lang.String r22, java.lang.String r23, java.util.HashMap r24, java.lang.Boolean r25, kotlin.jvm.functions.Function2 r26, int r27) {
        /*
            Method dump skipped, instructions count: 925
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment.eW(com.ss.android.ugc.aweme.im.sdk.relations.select.BaseSelectFragment, android.view.View, java.lang.String, java.lang.String, java.lang.String, java.util.HashMap, java.lang.Boolean, kotlin.jvm.functions.Function2, int):void");
    }
}
