package com.ss.android.ugc.aweme.following.ui;

import X.AnonymousClass1110;
import X.AnonymousClass1115;
import X.AnonymousClass1117;
import X.C08CP;
import X.C0BGZ;
import X.C0FFS;
import X.C0G0B;
import X.C0UUU;
import X.C0XKX;
import X.C0XLY;
import X.C1065250dia;
import X.C111Y;
import X.C111Z;
import X.C1220130hkO;
import X.C1352590lC2;
import X.C19326710cY;
import X.C19334810dr;
import X.C19353510gs;
import X.C19461310yG;
import X.C194747111a;
import X.C217300ls;
import X.C2191608bX;
import X.C429301ey;
import X.C556160Lkp;
import X.C808760VhH;
import X.C827260WQn;
import X.C827300WQr;
import X.C831150WcI;
import X.C831170WcK;
import X.InterfaceC194757111k;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import Y.AFunctionS470S0100000_38;
import Y.AObjectS175S0100000_38;
import Y.ASListenerS26S0100000_38;
import Y.ATListenerS644S0100000_38;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.Log;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.bullet.core.IBulletLifeCycle;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.ui.common.BulletContainerView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.following.event.HtsLoadMoreType;
import com.ss.android.ugc.aweme.following.experiment.ActiveFansPageConfigExp;
import com.ss.android.ugc.aweme.following.experiment.FollowerListReplaceRemoveWithMoreAB;
import com.ss.android.ugc.aweme.following.experiment.RelationListSupportRefreshSettings;
import com.ss.android.ugc.aweme.following.repository.SelfFollowerSkyLightApi;
import com.ss.android.ugc.aweme.following.ui.FollowingFollowerPageParam;
import com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowerSearchAdapter;
import com.ss.android.ugc.aweme.following.ui.adapter.SelfFollowerListAdapter;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationSearchState;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.LocalBasicUserService;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.framework.storage.entity.LocalBasicUser;
import com.ss.android.ugc.aweme.framework.storage.util.SceneType;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuser.config.RelationAdapterConfig;
import com.ss.android.ugc.aweme.recuser.config.RelationItemViewMobParams;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.ViewExKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS63S0100100_39;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class SelfFollowerRelationFragment extends FollowerRelationFragment implements C111Z, InterfaceC194757111k {
    public DmtStatusView.Builder A;
    public boolean C;
    public boolean D;
    public boolean E;
    public AnonymousClass1115 F;
    public final Lazy H0;
    public RecyclerView K;
    public View L;
    public final Lazy L0;
    public final Lazy M;
    public boolean N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10235O;
    public View P;
    public final Lazy P0;
    public AppCompatEditText Q;
    public DoubleBallSwipeRefreshLayout R;
    public AppBarLayout S;
    public boolean T;
    public AnonymousClass1117 U;
    public BulletContainerView V;
    public final Lazy V0;
    public boolean W;

    /* renamed from: X, reason: collision with root package name */
    public boolean f10236X;

    /* renamed from: Y, reason: collision with root package name */
    public final Lazy f10237Y;
    public final Lazy Z;
    public final Lazy b1;
    public FollowerSearchAdapter y;
    public DmtStatusView.Builder z;
    public Map<Integer, View> v = new LinkedHashMap();
    public String w = "";
    public final SceneType x = SceneType.FOLLOWER_LIST;
    public boolean B = true;
    public final String G = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
    public final AObjectS175S0100000_38 H = new AObjectS175S0100000_38(this, 52);
    public final AObjectS175S0100000_38 I = new AObjectS175S0100000_38(this, 55);

    /* renamed from: J, reason: collision with root package name */
    public final CompositeDisposable f10234J = new CompositeDisposable();

    @Override // X.InterfaceC194757111k
    public final void Ms() {
    }

    @Override // X.AbstractC19459410xx
    public final String getEnterFrom() {
        return "fans";
    }

    @Override // X.AbstractC19459410xx
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1207;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/SelfFollowerRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelfFollowerRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final String TV() {
        return this.G;
    }

    @Override // X.InterfaceC194757111k
    public final DmtStatusView Mp() {
        return getStatusView();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final RelationAdapterConfig getRecUserAdapterConfig() {
        return (RelationAdapterConfig) this.P0.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final RelationItemViewMobParams getRecUserMobParams() {
        return (RelationItemViewMobParams) this.L0.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final C19326710cY getRecUserReqParams() {
        return (C19326710cY) this.H0.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void initAdapter() {
        UV().setAdapter(sW().adapter());
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.v.clear();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    /* renamed from: pW, reason: merged with bridge method [inline-methods] */
    public final SelfFollowerListAdapter RV() {
        return (SelfFollowerListAdapter) this.b1.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    /* renamed from: rW, reason: merged with bridge method [inline-methods] */
    public final SelfFollowerRelationViewModel SV() {
        return (SelfFollowerRelationViewModel) this.V0.getValue();
    }

    public final C0FFS sW() {
        return (C0FFS) this.f10237Y.getValue();
    }

    public final void BW() {
        if (UV().getAdapter() instanceof FollowerSearchAdapter) {
            UV().setAdapter(sW().adapter());
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final boolean KV() {
        SelfFollowerRelationSearchState value = SV().p.getValue();
        boolean z = false;
        if (value != null && value.getSearchState() == 2) {
            z = true;
        }
        return !z;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final boolean YV() {
        if (super.YV() && !sW().LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC194757111k
    public final int rB() {
        Bundle arguments = getArguments();
        if (arguments != null) {
            return arguments.getInt("self_follower_relation_landing_tab", FansSubTabRegister.MINE_FANS_SUB_TAB.getTabType());
        }
        return FansSubTabRegister.MINE_FANS_SUB_TAB.getTabType();
    }

    public final void zW() {
        CharSequence text;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2 = this.Q;
        if (appCompatEditText2 != null && (text = appCompatEditText2.getText()) != null && text.length() > 0 && (appCompatEditText = this.Q) != null) {
            appCompatEditText.setText("");
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void nW() {
        oW();
        if (!this.s && !XV()) {
            RV().LLLLLIL("暂时没有更多了");
        } else {
            RV().LLLLLIL("");
        }
        RV().LLLLLLLLLL();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        SelfFollowerRelationViewModel selfFollowerRelationViewModelSV = SV();
        selfFollowerRelationViewModelSV.getClass();
        selfFollowerRelationViewModelSV.e.removeObservers(this);
        LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
        localBasicUserService.unregisterFetchBasicUserStatusChanged(this.x, this.H);
        C556160Lkp.LIZ.LJIILJJIL(this.I);
        localBasicUserService.cleanUserListCache(this.x);
        this.f10234J.dispose();
        AnonymousClass1115 anonymousClass1115 = this.F;
        if (anonymousClass1115 != null) {
            EventCenter.unregisterJsEventSubscriber("fanslist_quickarea_close", anonymousClass1115);
        }
        BulletContainerView bulletContainerView = this.V;
        if (bulletContainerView != null) {
            bulletContainerView.release();
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void onLoadMore() {
        int iIntValue;
        if (SV().fl1().LIZ) {
            C111Y.LIZ("onLoadMore: load more follower");
            Integer value = SV().f10247t.getValue();
            if (value != null && (iIntValue = value.intValue()) != 0) {
                SV().vl1(iIntValue);
                return;
            } else {
                SV().loadMore();
                return;
            }
        }
        C111Y.LIZ("onLoadMore: showLoadMoreEmpty");
        nW();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (getUserVisibleHint()) {
            C808760VhH c808760VhHLIZIZ = ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LIZIZ();
            if (c808760VhHLIZIZ.LIZ) {
                getActivity();
                new IHotsoonVcdService$Callback() { // from class: com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment$checkHotsoonVcdRelationAuth$1
                    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback
                    public void onFailed(Throwable error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                    }

                    @Override // com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback
                    public void onSuccess() {
                        this.this$0.FV(0);
                    }
                };
                c808760VhHLIZIZ.LIZ = false;
            }
        }
    }

    @Override // X.AbstractC19459410xx
    public final int vV() {
        Integer value = SV().f10247t.getValue();
        if (value != null && value.intValue() != 0) {
            return R.string.__res_0x7f113232;
        }
        Integer value2 = SV().u.getValue();
        if (value2 != null && value2.intValue() == 5) {
            return R.string.__res_0x7f113204;
        }
        return R.string.__res_0x7f11322e;
    }

    public final boolean vW() {
        Integer value = SV().f10247t.getValue();
        if ((value == null || value.intValue() != 0) && SV().f10247t.getValue() != null) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC19459410xx
    public final int wV() {
        int iIntValue;
        Integer value;
        Integer value2 = SV().f10247t.getValue();
        if (value2 != null) {
            iIntValue = value2.intValue();
        } else {
            iIntValue = 0;
        }
        if (iIntValue != 0 || ((value = SV().u.getValue()) != null && value.intValue() == 5)) {
            return R.string.__res_0x7f113231;
        }
        return R.string.__res_0x7f11322d;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006f  */
    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void dW() {
        /*
            r5 = this;
            r0 = 2131393649(0x7f0a7c71, float:1.840796E38)
            android.view.View r1 = r5._$_findCachedViewById(r0)
            r0 = 8
            r1.setVisibility(r0)
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel r0 = r5.SV()
            boolean r0 = r0.d
            r2 = 0
            if (r0 == 0) goto L23
            boolean r0 = r5.NV()
            if (r0 == 0) goto L23
            com.ss.android.ugc.vcd.IVcdApi r0 = X.C808510Vgs.LIZJ
            boolean r0 = r0.LIZIZ()
            if (r0 == 0) goto L6f
        L23:
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel r4 = r5.SV()
            r4.getClass()
            com.bytedance.ies.abmock.SettingsManager r3 = com.bytedance.ies.abmock.SettingsManager.getInstance()
            java.lang.String r1 = "self_follower_rec_user_switch"
            r0 = 1
            boolean r0 = r3.getBooleanValue(r1, r0)
            if (r0 == 0) goto L6f
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Integer> r0 = r4.f10247t
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 != 0) goto L4b
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Integer> r0 = r4.f10247t
            java.lang.Object r0 = r0.getValue()
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L76
        L4b:
            int r0 = r0.intValue()
            if (r0 == 0) goto L76
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isEnableRecUser: currentGroupType.value="
            r1.append(r0)
            com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData<java.lang.Integer> r0 = r4.f10247t
            java.lang.Object r0 = r0.getValue()
            r1.append(r0)
            java.lang.String r0 = ", return"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C111Y.LIZ(r0)
        L6f:
            r5.showEmpty()
        L72:
            r5.tW(r2)
            return
        L76:
            com.bytedance.ies.dmt.ui.widget.DmtStatusView r0 = r5.getStatusView()
            r0.reset()
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment.dW():void");
    }

    public final void uW() {
        Integer value = SV().f10247t.getValue();
        if (value != null && value.intValue() != 0 && SV().fl1().LJI == 0) {
            RV().LLLLLLLZIL(UV(), false);
            return;
        }
        RV().resetLoadMoreState();
        if (!SettingsManager.getInstance().getBooleanValue("self_follower_notify_footer_switch", true)) {
            return;
        }
        SelfFollowerListAdapter selfFollowerListAdapterRV = RV();
        if (!selfFollowerListAdapterRV.isShowFooter()) {
            return;
        }
        selfFollowerListAdapterRV.notifyItemChanged(selfFollowerListAdapterRV.getItemCount() - 1);
    }

    public SelfFollowerRelationFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 420));
        this.f10235O = true;
        this.f10237Y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 314));
        this.Z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 317));
        this.H0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 319));
        this.L0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 318));
        this.P0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 313));
        this.V0 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 311));
        this.b1 = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 310));
    }

    public final void AW() {
        SV().Bl1(2);
        EW(false);
        LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
        int fetchStatus = localBasicUserService.getFetchStatus(this.x);
        if (fetchStatus != 1) {
            if (fetchStatus != 3 && fetchStatus != 11) {
                List<LocalBasicUser> listSearchUserList = localBasicUserService.searchUserList(this.w, this.x);
                ArrayList arrayList = new ArrayList();
                for (Object obj : listSearchUserList) {
                    if (!TextUtils.equals(((LocalBasicUser) obj).getUid(), AccountProxyService.userService().getCurSecUserId())) {
                        arrayList.add(obj);
                    }
                }
                List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
                SelfFollowerRelationSearchState value = SV().p.getValue();
                if (value == null || value.getSearchState() != 2 || !(UV().getAdapter() instanceof FollowerSearchAdapter)) {
                    AppCompatEditText appCompatEditText = this.Q;
                    if (appCompatEditText != null) {
                        appCompatEditText.setCursorVisible(true);
                    }
                    UV().setAdapter(this.y);
                    getStatusView().setBuilder(this.z);
                    getStatusView().reset();
                }
                getStatusView().setBuilder(this.z);
                getStatusView().reset();
                if (CollectionUtils.isEmpty(mutableList)) {
                    getStatusView().showEmpty();
                }
                FollowerSearchAdapter followerSearchAdapter = this.y;
                if (followerSearchAdapter != null) {
                    followerSearchAdapter.setData(mutableList);
                }
                FollowerSearchAdapter followerSearchAdapter2 = this.y;
                if (followerSearchAdapter2 != null) {
                    String searchKeyWord = this.w;
                    Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
                    followerSearchAdapter2.A = searchKeyWord;
                    return;
                }
                return;
            }
            if (!getStatusView().isLoading()) {
                getStatusView().reset();
                UV().setAdapter(this.y);
                FollowerSearchAdapter followerSearchAdapter3 = this.y;
                if (followerSearchAdapter3 != null) {
                    followerSearchAdapter3.setData(CollectionsKt__CollectionsKt.emptyList());
                }
                FollowerSearchAdapter followerSearchAdapter4 = this.y;
                if (followerSearchAdapter4 != null) {
                    String searchKeyWord2 = this.w;
                    Intrinsics.checkNotNullParameter(searchKeyWord2, "searchKeyWord");
                    followerSearchAdapter4.A = searchKeyWord2;
                }
                getStatusView().showLoading();
                return;
            }
            return;
        }
        if (!getStatusView().isLoading()) {
            getStatusView().reset();
            UV().setAdapter(this.y);
            FollowerSearchAdapter followerSearchAdapter5 = this.y;
            if (followerSearchAdapter5 != null) {
                followerSearchAdapter5.setData(CollectionsKt__CollectionsKt.emptyList());
            }
            FollowerSearchAdapter followerSearchAdapter6 = this.y;
            if (followerSearchAdapter6 != null) {
                String searchKeyWord3 = this.w;
                Intrinsics.checkNotNullParameter(searchKeyWord3, "searchKeyWord");
                followerSearchAdapter6.A = searchKeyWord3;
            }
            getStatusView().showLoading();
            localBasicUserService.fetchAndUpdateDb(this.x, 4);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void fW(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        if (!this.f10235O) {
            tW(true);
        }
    }

    public final void EW(boolean z) {
        if (RelationListSupportRefreshSettings.LIZ()) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.R;
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.g = z;
                doubleBallSwipeRefreshLayout.setEnabled(z);
                return;
            }
            return;
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.R;
        if (doubleBallSwipeRefreshLayout2 == null) {
            return;
        }
        doubleBallSwipeRefreshLayout2.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void cW(C0XLY it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (SV().d) {
            sW().LJFF(new C19334810dr(false, 0, false, 0));
        } else {
            jW(it);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void mW(C0XLY it) throws Throwable {
        Intrinsics.checkNotNullParameter(it, "it");
        _$_findCachedViewById(R.id.sv9).setVisibility(8);
        super.mW(it);
        tW(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z && this.Q != null) {
            C1220130hkO.LIZJ(getActivity(), this.Q);
        }
    }

    @Override // X.AnonymousClass1111
    public final void Pj(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleHasMoreState: hasMore=");
        sb.append(z);
        C111Y.LIZ(StringBuilderCache.release(sb));
        if (z) {
            uW();
        } else {
            nW();
            sW().LJIIJJI();
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.v == null) {
            this.v = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.v.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.v.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void lW(User user) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(user, "user");
        super.lW(user);
        if (FollowerListReplaceRemoveWithMoreAB.LIZIZ) {
            Keva keva = C1352590lC2.LIZ;
            String uid = user.getUid();
            if (uid != null && (strLIZ = C1352590lC2.LIZ(uid)) != null) {
                Keva keva2 = C1352590lC2.LIZ;
                if (keva2.contains(strLIZ)) {
                    keva2.storeInt(strLIZ, user.userNotShow);
                }
            }
        }
    }

    public final void tW(boolean z) {
        if (z) {
            CW(1, _$_findCachedViewById(R.id.h_x_res_0x7f0a3985));
            CW(1, _$_findCachedViewById(R.id.h_k_res_0x7f0a3978));
            this.f10235O = true;
        } else {
            CW(0, _$_findCachedViewById(R.id.h_x_res_0x7f0a3985));
            CW(0, _$_findCachedViewById(R.id.h_k_res_0x7f0a3978));
            this.f10235O = false;
        }
    }

    public final void wW(boolean z) {
        String strVV;
        if (z) {
            getStatusView().reset();
            SelfFollowerRelationViewModel selfFollowerRelationViewModelSV = SV();
            boolean zCV = CV();
            if (NV()) {
                strVV = VV();
            } else {
                strVV = "";
            }
            selfFollowerRelationViewModelSV.Al1(CollectionsKt__CollectionsJVMKt.listOf(new C0XKX(8, zCV, strVV)));
            return;
        }
        RV().setData(CollectionsKt__CollectionsKt.emptyList());
        showEmpty();
    }

    public final void yW(int i) {
        this.w = "";
        FollowerSearchAdapter followerSearchAdapter = this.y;
        if (followerSearchAdapter != null) {
            followerSearchAdapter.setData(new ArrayList());
        }
        FollowerSearchAdapter followerSearchAdapter2 = this.y;
        if (followerSearchAdapter2 != null) {
            String searchKeyWord = this.w;
            Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
            followerSearchAdapter2.A = searchKeyWord;
        }
        SV().Bl1(i);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment, X.AbstractC19459410xx
    public final void FV(int i) {
        int iIntValue;
        C111Y.LIZ("onRefresh");
        this.s = false;
        SV().Zk1();
        SV().q = null;
        RV().clearData();
        Integer value = SV().f10247t.getValue();
        if (value != null && (iIntValue = value.intValue()) != 0) {
            SV().yl1(iIntValue);
        } else {
            SV().nl1(1);
        }
        this.T = false;
        sW().LIZJ(false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0041  */
    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void hW(X.C194747111a r4) {
        /*
            r3 = this;
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r0 = 2131393649(0x7f0a7c71, float:1.840796E38)
            android.view.View r2 = r3._$_findCachedViewById(r0)
            com.ss.android.ugc.aweme.framework.storage.util.SceneType r0 = r3.x
            boolean r0 = X.C19353510gs.LIZIZ(r0)
            if (r0 == 0) goto L41
            boolean r0 = r3.vW()
            r1 = 0
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowerRelationViewModel r0 = r3.SV()
            java.lang.Integer r0 = r0.s
            if (r0 == 0) goto L29
            int r0 = r0.intValue()
            if (r0 > 0) goto L35
        L29:
            boolean r0 = r3.vW()
            if (r0 != 0) goto L41
            boolean r0 = r3.XV()
            if (r0 != 0) goto L41
        L35:
            r2.setVisibility(r1)
            boolean r0 = r3.f10235O
            if (r0 != 0) goto L40
            r0 = 1
            r3.tW(r0)
        L40:
            return
        L41:
            r1 = 8
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment.hW(X.111a):void");
    }

    @Subscribe
    public final void onHtsFollowLoadMoreEvent(C827260WQn event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Keva keva = C429301ey.LIZ;
        C429301ey.LIZJ(Boolean.TRUE, "hotsoon_user_agree_loadmore", true);
        HtsLoadMoreType htsLoadMoreType = event.LIZ;
        if (htsLoadMoreType != null) {
            int i = C827300WQr.LIZ[htsLoadMoreType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    this.s = false;
                    SV().tl1();
                    sW().LIZLLL();
                    SV().loadMore();
                    return;
                }
            } else {
                FV(0);
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C111Z
    public void onSkyLightRemoveEvent(Js2NativeEvent jsEvent) {
        Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
        CrashlyticsWrapper.log("[SelfFollower]: onSkyLightRemoveEvent");
        try {
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.set1.fan4", "g", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (SettingsManager.getInstance().getBooleanValue("fanslist_quickarea_entry_show", true)) {
            if (this.E && !EV()) {
                if (!EV()) {
                    try {
                        ((BulletContainerView) _$_findCachedViewById(R.id.h_7_res_0x7f0a398f)).release();
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((LinearLayoutCompat) _$_findCachedViewById(R.id.h_x_res_0x7f0a3985));
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.fol.ui.sel9", "safremskylig", "java/lang/Exception", ProfileManager.VERSION);
                        CrashlyticsWrapper.logException(e2);
                    }
                }
                this.E = false;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void WV(Bundle bundle) {
        super.WV(bundle);
        SV().ml1(this, new ALambdaS869S0100000_38(this, 308));
        C19461310yG.LIZ(SV().n, this, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment$initViewModel$2
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj) {
                return ((AnonymousClass1110) obj).LJII();
            }
        }, true, AFLambdaS451S0000000_38.get$arr$(5), new ALambdaS922S0100000_38(this, 409));
        SV().p.observe(this, new AObjectS175S0100000_38(this, 53));
        SV().xl1(this, new ALambdaS869S0100000_38(this, 312));
        SV().wl1(this, new ALambdaS869S0100000_38(this, 309));
        SV().f10247t.observe(this, new AObjectS175S0100000_38(this, 54));
        if (!EV()) {
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.set1.fan4", "g", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (SettingsManager.getInstance().getBooleanValue("fanslist_quickarea_entry_show", true)) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                SelfFollowerSkyLightApi.LIZ.getClass();
                Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(SelfFollowerSkyLightApi.class);
                Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                String curUserId = AccountProxyService.userService().getCurUserId();
                Intrinsics.checkNotNullExpressionValue(curUserId, "getCurUserId(...)");
                Observable<R> map = ((SelfFollowerSkyLightApi) objCreate).getFollowerListBanner(curUserId).map(new AFunctionS470S0100000_38(new ALambdaS63S0100100_39(this, jCurrentTimeMillis, 1), 17));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                this.f10234J.add(C0G0B.LIZ(map).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(this, 408), 78), new AConsumerS125S0100000_38((Function1) AFLambdaS356S0000000_4.get$arr$(329), 78)));
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void gW(C194747111a state) {
        boolean z;
        String strRelease;
        String secUid;
        String str;
        Intrinsics.checkNotNullParameter(state, "state");
        aW();
        if (!this.C) {
            this.C = true;
            List<Integer> originGroupData = SV().fl1().LJIIZILJ;
            if (originGroupData != null && !originGroupData.isEmpty()) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                _$_findCachedViewById(R.id.h_k_res_0x7f0a3978).setVisibility(8);
                if (this.N) {
                    SelfFollowerListAdapter selfFollowerListAdapterRV = RV();
                    View view = this.P;
                    if (view == null) {
                        selfFollowerListAdapterRV.getClass();
                    } else {
                        selfFollowerListAdapterRV.C = view;
                        selfFollowerListAdapterRV.notifyItemInserted(0);
                    }
                }
            } else {
                _$_findCachedViewById(R.id.h_k_res_0x7f0a3978).setVisibility(0);
                C831150WcI.e = true;
                SelfFollowerRelationViewModel selfFollowerRelationViewModelSV = SV();
                selfFollowerRelationViewModelSV.getClass();
                Intrinsics.checkNotNullParameter(originGroupData, "originGroupData");
                ArrayList arrayList = new ArrayList();
                Integer num = selfFollowerRelationViewModelSV.s;
                if (num != null) {
                    int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(num.intValue(), 0);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(" (");
                    AhaUtil.Companion.getClass();
                    DecimalFormat decimalFormat = C831170WcK.LIZ.get();
                    if (decimalFormat != null) {
                        str = decimalFormat.format(Integer.valueOf(iCoerceAtLeast));
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    sb.append("人)");
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    strRelease = "";
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(selfFollowerRelationViewModelSV.o.get(0));
                sb2.append(strRelease);
                arrayList.add(new C0UUU(0, StringBuilderCache.release(sb2)));
                Iterator<T> it = originGroupData.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    arrayList.add(new C0UUU(iIntValue, selfFollowerRelationViewModelSV.o.get(Integer.valueOf(iIntValue))));
                }
                C831150WcI c831150WcI = (C831150WcI) this.M.getValue();
                c831150WcI.getClass();
                c831150WcI.b = arrayList;
                c831150WcI.notifyDataSetChanged();
                if (EV()) {
                    RecyclerView recyclerView = this.K;
                    if (recyclerView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("fansGroupRecyclerView");
                        recyclerView = null;
                    }
                    ViewExKt.LJ(0, recyclerView);
                    this.W = true;
                    View view2 = this.L;
                    if (view2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mFansGroupTabDivider");
                        view2 = null;
                    }
                    view2.setVisibility(8);
                    final LinearLayoutCompat linearLayoutCompat = (LinearLayoutCompat) _$_findCachedViewById(R.id.h_x_res_0x7f0a3985);
                    linearLayoutCompat.setVisibility(0);
                    BulletContainerView bulletContainerView = (BulletContainerView) _$_findCachedViewById(R.id.h_7_res_0x7f0a398f);
                    this.V = bulletContainerView;
                    if (!this.f10236X && bulletContainerView != null) {
                        ViewExKt.LIZJ(DimensUtilKt.getDp(16), bulletContainerView);
                    }
                    String strLIZIZ = ActiveFansPageConfigExp.LIZIZ();
                    User user = this.d;
                    if (user != null) {
                        secUid = user.getSecUid();
                    } else {
                        secUid = null;
                    }
                    Uri uriLIZ = ActiveFansPageConfigExp.LIZ(strLIZIZ, secUid, this.e);
                    BulletContainerView bulletContainerView2 = this.V;
                    if (bulletContainerView2 != null) {
                        bulletContainerView2.loadUri(uriLIZ, null, new IBulletLifeCycle.Base() { // from class: X.0hvK
                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                            public final void onLoadUriSuccess(Uri uri, IKitViewService iKitViewService) {
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                super.onLoadUriSuccess(uri, iKitViewService);
                                BulletContainerView bulletContainerView3 = this.a.V;
                                if (bulletContainerView3 != null) {
                                    bulletContainerView3.removeLifeCycleListener(this);
                                }
                            }

                            @Override // com.bytedance.ies.bullet.core.IBulletLifeCycle.Base, com.bytedance.ies.bullet.core.IBulletLoadLifeCycle
                            public final void onLoadFail(Uri uri, Throwable e) {
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                Intrinsics.checkNotNullParameter(e, "e");
                                super.onLoadFail(uri, e);
                                linearLayoutCompat.setVisibility(8);
                                BulletContainerView bulletContainerView3 = this.a.V;
                                if (bulletContainerView3 != null) {
                                    bulletContainerView3.removeLifeCycleListener(this);
                                }
                                StringBuilder sb3 = StringBuilderCache.get();
                                sb3.append("onLoadFail, e: ");
                                sb3.append(Log.getStackTraceString(e));
                                ALog.i("SelfFollowerRelationFragment", StringBuilderCache.release(sb3));
                            }
                        });
                    }
                }
            }
        }
        super.gW(state);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void initView(View view) {
        int i;
        boolean z;
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        DuxLineInputView duxInputView;
        User user;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        FollowingFollowerPageParam followingFollowerPageParam = new FollowingFollowerPageParam(this.c, true, FollowingFollowerPageParam.PageType.follower, EV(), this.e);
        Context context = getContext();
        RecyclerView recyclerViewUV = UV();
        if (C217300ls.LIZ) {
            i = R.layout.__res_0x7f0d2a8c;
        } else {
            i = R.layout.__res_0x7f0d2a8b;
        }
        AnonymousClass1117 anonymousClass1117 = new AnonymousClass1117(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), i, recyclerViewUV, false), followingFollowerPageParam);
        User user2 = followingFollowerPageParam.getUser();
        AppCompatEditText editText = null;
        anonymousClass1117.h2(user2, null, null);
        this.U = anonymousClass1117;
        if (anonymousClass1117.k && (user = anonymousClass1117.c) != null && !user.isBlock() && !anonymousClass1117.c.isBlocked()) {
            z = true;
        } else {
            z = false;
        }
        this.N = z;
        this.P = anonymousClass1117.itemView;
        if (view instanceof DoubleBallSwipeRefreshLayout) {
            doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) view;
        } else {
            doubleBallSwipeRefreshLayout = null;
        }
        this.R = doubleBallSwipeRefreshLayout;
        this.S = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.pu);
        if (RelationListSupportRefreshSettings.LIZ()) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.R;
            if (doubleBallSwipeRefreshLayout2 != null) {
                doubleBallSwipeRefreshLayout2.h = true;
                doubleBallSwipeRefreshLayout2.setDistanceToTriggerSync(DimensUtilKt.getDp(Double.valueOf(112.0d)));
            }
            AppBarLayout appBarLayout = this.S;
            if (appBarLayout != null) {
                appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.1116
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout2, int i2) {
                        boolean z2;
                        int searchState;
                        SelfFollowerRelationSearchState value = this.a.SV().p.getValue();
                        boolean z3 = true;
                        if (value != null && ((searchState = value.getSearchState()) == 1 || searchState == 2)) {
                            z2 = true;
                        } else {
                            z2 = false;
                        }
                        SelfFollowerRelationFragment selfFollowerRelationFragment = this.a;
                        if (i2 < 0 || z2) {
                            z3 = false;
                        }
                        selfFollowerRelationFragment.EW(z3);
                    }
                });
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.R;
            if (doubleBallSwipeRefreshLayout3 != null) {
                doubleBallSwipeRefreshLayout3.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.111S
                    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public final void onRefresh() {
                        this.a.FV(0);
                        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.a.R;
                        if (doubleBallSwipeRefreshLayout4 != null) {
                            doubleBallSwipeRefreshLayout4.setRefreshing(false);
                        }
                    }
                });
            }
        } else {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.R;
            if (doubleBallSwipeRefreshLayout4 != null) {
                doubleBallSwipeRefreshLayout4.setEnabled(false);
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_n_res_0x7f0a397b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.K = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.h_o_res_0x7f0a397c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.L = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        RecyclerView recyclerView = this.K;
        if (recyclerView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("fansGroupRecyclerView");
            recyclerView = null;
        }
        recyclerView.setAdapter((RecyclerView.Adapter) this.M.getValue());
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(recyclerView.getContext()));
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.views.WrapLinearLayoutManager");
        ((LinearLayoutManager) layoutManager).setOrientation(0);
        DuxSearchBar duxSearchBar = (DuxSearchBar) _$_findCachedViewById(R.id.sv9);
        if (duxSearchBar != null && (duxInputView = duxSearchBar.getDuxInputView()) != null) {
            editText = duxInputView.getEditText();
        }
        this.Q = editText;
        CW(1, _$_findCachedViewById(R.id.h_9_res_0x7f0a3991));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0075 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kW(X.C194747111a r14) {
        /*
            Method dump skipped, instructions count: 540
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment.kW(X.111a):void");
    }

    public static void CW(int i, View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        layoutParams2.setScrollFlags(i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowerRelationFragment
    public final void OV(View view, Bundle bundle) {
        Integer num;
        View viewLIZ;
        Intrinsics.checkNotNullParameter(view, "view");
        super.OV(view, bundle);
        UV().setAdapter(sW().adapter());
        if (C19353510gs.LIZIZ(this.x) && (num = SV().s) != null && num.intValue() > 0) {
            this.f10236X = true;
            _$_findCachedViewById(R.id.sv9).setVisibility(0);
            this.y = new FollowerSearchAdapter(this, new SelfFollowerRelationFragment$initSearchGroup$1(this), new ALambdaS869S0100000_38(this, 307));
            Context context = getContext();
            if (context != null && (viewLIZ = C2191608bX.LIZ(context)) != null) {
                DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder.setEmptyView(viewLIZ);
                this.z = builderCreateDefaultBuilder;
                DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getContext());
                builderCreateDefaultBuilder2.setEmptyView(viewLIZ);
                DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(getContext());
                builder.LIZLLL(R.drawable.__res_0x7f0840c0);
                builder.title(R.string.__res_0x7f113261);
                builder.desc(R.string.__res_0x7f113262);
                builderCreateDefaultBuilder2.setEmptyViewStatus(builder.build());
                this.A = builderCreateDefaultBuilder2;
            }
            UV().addOnScrollListener(new ASListenerS26S0100000_38(this, 5));
            DuxSearchBar duxSearchBar = (DuxSearchBar) _$_findCachedViewById(R.id.sv9);
            duxSearchBar.getTvSearchAction().setTextSpec(DuxTextView.TextSpec.H4S);
            duxSearchBar.setVisibility(0);
            DuxSearchBar.Config config = duxSearchBar.getConfig();
            config.setTextActionClickListener(new ACListenerS40S0100000_2(this, 2239));
            duxSearchBar.E1(config);
            DuxLineInputView duxInputView = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView();
            DuxLineInputView.Config config2 = duxInputView.getConfig();
            config2.LJJIFFI = new C0BGZ() { // from class: X.111U
                @Override // X.C0BGZ
                public final void LIZIZ() {
                }

                @Override // X.C0BGZ
                public final void LIZ() {
                    C1220130hkO.LJ(0, this.LIZ.Q);
                }
            };
            duxInputView.P1(config2);
            AppCompatEditText appCompatEditText = this.Q;
            if (appCompatEditText != null) {
                GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(appCompatEditText, new ATListenerS644S0100000_38(this, 5));
            }
            AppCompatEditText appCompatEditText2 = this.Q;
            if (appCompatEditText2 != null) {
                appCompatEditText2.addTextChangedListener(new TextWatcher() { // from class: X.1112
                    @Override // android.text.TextWatcher
                    public final void afterTextChanged(Editable s) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // android.text.TextWatcher
                    public final void beforeTextChanged(CharSequence s, int i, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(s, "s");
                    }

                    @Override // android.text.TextWatcher
                    public final void onTextChanged(CharSequence s, int i, int i2, int i3) {
                        Intrinsics.checkNotNullParameter(s, "s");
                        if (!TextUtils.isEmpty(s)) {
                            this.a.w = s.toString();
                            if (this.a.B) {
                                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                                eventMapBuilderNewBuilder.appendParam("enter_from", "fans");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("search_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment", "com.ss.android.ugc.aweme.following.ui.SelfFollowerRelationFragment$initSearchGroup$8", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "0");
                                this.a.B = false;
                            }
                            this.a.AW();
                            this.a._$_findCachedViewById(R.id.h_x_res_0x7f0a3985).setVisibility(8);
                            this.a._$_findCachedViewById(R.id.h_k_res_0x7f0a3978).setVisibility(8);
                            ViewExtensionsKt.makeGone(this.a._$_findCachedViewById(R.id.h_8_res_0x7f0a3990));
                            this.a.getClass();
                            ((CoordinatorLayout) this.a._$_findCachedViewById(R.id.do__res_0x7f0a1c38)).dispatchDependentViewsChanged(this.a._$_findCachedViewById(R.id.pu));
                            return;
                        }
                        if (C831150WcI.e) {
                            this.a._$_findCachedViewById(R.id.h_k_res_0x7f0a3978).setVisibility(0);
                        }
                        SelfFollowerRelationFragment selfFollowerRelationFragment = this.a;
                        if (selfFollowerRelationFragment.E || selfFollowerRelationFragment.W) {
                            selfFollowerRelationFragment._$_findCachedViewById(R.id.h_x_res_0x7f0a3985).setVisibility(0);
                        }
                        SelfFollowerRelationFragment selfFollowerRelationFragment2 = this.a;
                        if (selfFollowerRelationFragment2.D) {
                            selfFollowerRelationFragment2.D = false;
                        } else {
                            selfFollowerRelationFragment2.yW(1);
                        }
                    }
                });
            }
            AppCompatEditText appCompatEditText3 = this.Q;
            if (appCompatEditText3 != null) {
                appCompatEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.1113
                    @Override // android.widget.TextView.OnEditorActionListener
                    public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                        Integer numValueOf;
                        if (i == 3) {
                            if (this.a.w.length() > 0) {
                                this.a.AW();
                            }
                            SelfFollowerRelationSearchState value = this.a.SV().p.getValue();
                            if (value != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
                                AppCompatEditText appCompatEditText4 = this.a.Q;
                                if (appCompatEditText4 != null) {
                                    appCompatEditText4.setCursorVisible(false);
                                }
                                AppCompatEditText appCompatEditText5 = this.a.Q;
                                if (appCompatEditText5 != null) {
                                    appCompatEditText5.clearFocus();
                                }
                                C1220130hkO.LIZJ(this.a.getActivity(), this.a.Q);
                            }
                        }
                        return false;
                    }
                });
            }
            C1065250dia.LJ(this.Q);
            LocalBasicUserService localBasicUserService = LocalBasicUserService.INSTANCE;
            if (localBasicUserService.getFetchStatus(this.x) != 3) {
                localBasicUserService.initUserListCache(this.x);
            }
            localBasicUserService.registerFetchBasicUserStatusChanged(this.x, this.H);
            IUserService iUserService = C556160Lkp.LIZ;
            iUserService.LJIIIZ(this.I);
            iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 203)), new AObjectS175S0100000_38(this, 75));
            return;
        }
        this.f10236X = false;
        _$_findCachedViewById(R.id.sv9).setVisibility(8);
    }
}
