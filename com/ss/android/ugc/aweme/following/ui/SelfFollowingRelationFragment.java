package com.ss.android.ugc.aweme.following.ui;

import X.AbstractC19463610yd;
import X.AnonymousClass1100;
import X.AnonymousClass1101;
import X.AnonymousClass1106;
import X.AnonymousClass1107;
import X.C05XK;
import X.C08CP;
import X.C0BGZ;
import X.C0FFS;
import X.C0G0D;
import X.C0XLY;
import X.C0XOG;
import X.C1065250dia;
import X.C1111604Gh;
import X.C1115400f1T;
import X.C111Q;
import X.C111R;
import X.C112Y;
import X.C1220130hkO;
import X.C1366290lY8;
import X.C1366310lYA;
import X.C140Q;
import X.C140W;
import X.C1433605cZ;
import X.C19315810an;
import X.C19334810dr;
import X.C19340010eh;
import X.C19353610gt;
import X.C19454010x5;
import X.C19454110x6;
import X.C19459310xw;
import X.C19460210y5;
import X.C19463210yZ;
import X.C19465710yy;
import X.C194747111a;
import X.C194748111b;
import X.C194753111g;
import X.C194758111l;
import X.C194759111m;
import X.C194760111n;
import X.C194764111r;
import X.C19512111Fk;
import X.C2121408Cr;
import X.C2191608bX;
import X.C3192015n;
import X.C3193015o;
import X.C429301ey;
import X.C556160Lkp;
import X.C786510UmU;
import X.C808510Vgs;
import X.C808760VhH;
import X.C820460W0j;
import X.C827270WQo;
import X.C827290WQq;
import X.C8362038j;
import X.C845203Bv;
import X.C851280XKx;
import X.C938550aQE;
import X.C938560aQF;
import X.C985103mQ;
import X.InterfaceC1323930kRo;
import X.InterfaceC19334510do;
import X.InterfaceC194750111d;
import X.InterfaceC20123613hn;
import X.InterfaceC938570aQG;
import X.InterfaceC938610aQK;
import X.InterfaceC938760aQZ;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS125S0100000_38;
import Y.AOSubscribeS769S0100000_20;
import Y.AObjectS158S0100000_20;
import Y.AObjectS175S0100000_38;
import Y.ASListenerS26S0100000_38;
import Y.ATListenerS644S0100000_38;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.SimpleItemAnimator;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livesdkapi.depend.message.LiveStatusPushEvent;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.scrollablelayout.ScrollableLayout;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.experiment.CheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.experiment.PreciseCheckLiveStateEntranceOpt;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.following.event.HtsLoadMoreType;
import com.ss.android.ugc.aweme.following.experiment.FollowingListFiltersExperiment;
import com.ss.android.ugc.aweme.following.experiment.FollowingRelationCategoryLayoutOptExperiment;
import com.ss.android.ugc.aweme.following.experiment.FollowingRelationUnfollowManageOpt;
import com.ss.android.ugc.aweme.following.experiment.RelationListSupportRefreshSettings;
import com.ss.android.ugc.aweme.following.model.FollowingListFilterType;
import com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment;
import com.ss.android.ugc.aweme.following.ui.adapter.FollowingListUtils$LiveAnimatorManager;
import com.ss.android.ugc.aweme.following.ui.filter.FollowingListFiltersDelegate;
import com.ss.android.ugc.aweme.following.ui.view.CheckInterceptHorizontalScrollView;
import com.ss.android.ugc.aweme.following.ui.view.FollowingCategoryEntrance;
import com.ss.android.ugc.aweme.following.ui.view.FollowingCleanEntranceView;
import com.ss.android.ugc.aweme.following.ui.view.ScrollViewIndicator;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationSearchState;
import com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.hotsoon.core.api.vcd.IHotsoonVcdService$Callback;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.live.base.ICheckLiveStateService;
import com.ss.android.ugc.aweme.profile.PrivacyChangeType;
import com.ss.android.ugc.aweme.profile.model.UrgeStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recuserbiz.follow.SelfFollowingListRecUserDelegate;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS903S0100000_19;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class SelfFollowingRelationFragment extends FollowingRelationFragment {
    public static final /* synthetic */ int g1 = 0;
    public C0XOG A;
    public long B;
    public boolean C;
    public DuxPopover E;
    public AppCompatEditText F;
    public View G;
    public DoubleBallSwipeRefreshLayout H;
    public final AObjectS158S0100000_20 H0;
    public AppBarLayout I;

    /* renamed from: J, reason: collision with root package name */
    public FollowingListFiltersDelegate f10238J;
    public Disposable K;
    public final Lazy L;
    public final AObjectS175S0100000_38 L0;
    public Disposable M;
    public InterfaceC194750111d N;

    /* renamed from: O, reason: collision with root package name */
    public boolean f10239O;
    public List<? extends User> P;
    public final int P0;
    public final Lazy Q;
    public final C938560aQF R;
    public final C938550aQE S;
    public final Lazy T;
    public final Lazy U;
    public final AObjectS175S0100000_38 V;
    public final int V0;
    public final AObjectS175S0100000_38 W;

    /* renamed from: X, reason: collision with root package name */
    public final AObjectS175S0100000_38 f10240X;

    /* renamed from: Y, reason: collision with root package name */
    public final AObjectS175S0100000_38 f10241Y;
    public final C845203Bv Z;
    public ArrayList<Integer> b1;
    public DmtStatusView.Builder x;
    public boolean z;

    /* renamed from: t, reason: collision with root package name */
    public Map<Integer, View> f10242t = new LinkedHashMap();
    public final C112Y u = new C112Y();
    public final AnonymousClass1107 v = new AnonymousClass1107();
    public String w = "";
    public boolean y = true;
    public String D = "";

    @Override // X.AbstractC19459410xx
    public final String getEnterFrom() {
        return "following";
    }

    @Override // X.AbstractC19459410xx
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d1209;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/following/ui/SelfFollowingRelationFragment";
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "SelfFollowingRelationFragment";
    }

    @Override // X.AbstractC19459410xx
    public final int vV() {
        return this.V0;
    }

    @Override // X.AbstractC19459410xx
    public final int wV() {
        return this.P0;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final InterfaceC19334510do<Object> NV() {
        return new InterfaceC19334510do<Object>() { // from class: X.1118
            public final C104P LIZ;
            public final C19463210yZ LIZIZ;

            @Override // X.InterfaceC19334510do
            public final boolean LIZ() {
                return true;
            }

            @Override // X.InterfaceC19334510do
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC19334510do
            public final RecyclerView.Adapter<RecyclerView.ViewHolder> LJ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC19334510do
            public final C104P LJIILJJIL() {
                return this.LIZ;
            }

            @Override // X.InterfaceC19334510do
            public final int LJIIL() {
                return C19435410u5.LIZ(this);
            }

            @Override // X.InterfaceC19334510do
            public final List<Object> LIZJ() {
                return this.LIZJ.SV().mItems;
            }

            @Override // X.InterfaceC19334510do
            public final void LJI() throws Throwable {
                this.LIZJ.XV().reset();
                AbstractC851310XLa value = this.LIZJ.TV().c.getValue();
                if (value != null) {
                    SelfFollowingRelationFragment selfFollowingRelationFragment = this.LIZJ;
                    if (value instanceof C0XLY) {
                        selfFollowingRelationFragment.kW((C0XLY) value);
                    }
                }
            }

            @Override // X.InterfaceC19334510do
            public final void LJFF() {
                InterfaceC194750111d interfaceC194750111d;
                this.LIZJ.XV().reset();
                this.LIZJ.SV().setData(this.LIZJ.TV().cl1());
                this.LIZJ.getClass();
                C19459310xw.LIZIZ("fans_follow", C19459310xw.LIZ("following"));
                AbstractC851310XLa value = this.LIZJ.TV().c.getValue();
                if (value != null) {
                    SelfFollowingRelationFragment selfFollowingRelationFragment = this.LIZJ;
                    if ((value instanceof C194747111a) && selfFollowingRelationFragment.TV().b) {
                        if (!selfFollowingRelationFragment.TV().Yk1(selfFollowingRelationFragment.TV().dl1().LJIIZILJ, selfFollowingRelationFragment.TV().dl1().LJIJ, selfFollowingRelationFragment.TV().dl1().LJIIL)) {
                            selfFollowingRelationFragment.qa((C194747111a) value);
                        }
                        if (!selfFollowingRelationFragment.KV() && (interfaceC194750111d = selfFollowingRelationFragment.N) != null) {
                            interfaceC194750111d.LIZ(true);
                        }
                        selfFollowingRelationFragment.Pj(((C194747111a) value).LIZ.LIZ());
                        selfFollowingRelationFragment.rW();
                    }
                }
            }

            @Override // X.InterfaceC19334510do
            public final boolean LJIIIIZZ(Object item) {
                Intrinsics.checkNotNullParameter(item, "item");
                return item instanceof AnonymousClass1106;
            }

            @Override // X.InterfaceC19334510do
            public final void LJII(boolean z) {
                InterfaceC194750111d interfaceC194750111d;
                if (!z && (interfaceC194750111d = this.LIZJ.N) != null) {
                    interfaceC194750111d.LIZ(true);
                }
            }

            {
                this.LIZ = (C104P) this.LIZJ.o.getValue();
                this.LIZIZ = this.LIZJ.SV();
            }

            @Override // X.InterfaceC19334510do
            public final void LIZIZ(boolean z) {
                String strYV;
                this.LIZJ.XV().reset();
                if (z) {
                    if (!this.LIZJ.MV()) {
                        strYV = "";
                    } else {
                        strYV = this.LIZJ.YV();
                    }
                    C19463210yZ c19463210yZSV = this.LIZJ.SV();
                    SelfFollowingRelationFragment selfFollowingRelationFragment = this.LIZJ;
                    c19463210yZSV.clearData();
                    c19463210yZSV.LLLLLIL("");
                    selfFollowingRelationFragment.SV().setShowFooter(false);
                    SelfFollowingRelationViewModel selfFollowingRelationViewModelTV = this.LIZJ.TV();
                    selfFollowingRelationViewModelTV.Zk1();
                    selfFollowingRelationViewModelTV.kl1(strYV);
                    this.LIZJ.HW(false);
                } else {
                    boolean zMV = this.LIZJ.MV();
                    String str = this.LIZJ.TV().dl1().LJIIJJI;
                    this.LIZJ.TV().Zk1();
                    this.LIZJ.TV().Al1(str, zMV);
                    this.LIZJ.SV().clearData();
                    this.LIZJ.showEmpty();
                }
                this.LIZJ.eW();
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void showEmpty() {
        super.showEmpty();
        HW(true);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final RecyclerView.Adapter<?> RV() {
        return VV().adapter();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final C19463210yZ SV() {
        return (C19463210yZ) this.U.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void eW() {
        TV().getClass();
        InterfaceC194750111d interfaceC194750111d = this.N;
        if (interfaceC194750111d != null) {
            interfaceC194750111d.LIZ(false);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f10242t.clear();
    }

    public final InterfaceC938760aQZ sW() {
        return (InterfaceC938760aQZ) this.Q.getValue();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    /* renamed from: tW, reason: merged with bridge method [inline-methods] */
    public final SelfFollowingRelationViewModel TV() {
        return (SelfFollowingRelationViewModel) this.T.getValue();
    }

    public final void FW() {
        CharSequence text;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2 = this.F;
        if (appCompatEditText2 != null && (text = appCompatEditText2.getText()) != null && text.length() > 0 && (appCompatEditText = this.F) != null) {
            appCompatEditText.setText("");
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void mW() {
        super.mW();
        InterfaceC194750111d interfaceC194750111d = this.N;
        if (interfaceC194750111d != null) {
            interfaceC194750111d.refresh();
        }
        VV().LIZJ(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void onLoadMore() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadMore isUsingCache=");
        sb.append(C111Q.LJIIIIZZ);
        CrashlyticsWrapper.log("FollowingListCache", StringBuilderCache.release(sb));
        if (C111Q.LJIIIIZZ) {
            return;
        }
        super.onLoadMore();
    }

    public final void BW() {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            C19454110x6 c19454110x6 = ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).g;
            c19454110x6.LIZIZ(c19454110x6.LIZIZ).LIZLLL = TV().r;
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        AW(null, "onDestroy");
        sW().unRegisterCallback("personal_homepage");
        sW().LJJII("personal_homepage");
        SelfFollowingRelationViewModel selfFollowingRelationViewModelTV = TV();
        selfFollowingRelationViewModelTV.getClass();
        selfFollowingRelationViewModelTV.f10248m.removeObservers(this);
        TV().v = false;
        Disposable disposable = this.K;
        if (disposable != null) {
            disposable.dispose();
        }
        Disposable disposable2 = this.M;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        C111Q.LJIIIIZZ = false;
        C111Q.LJIIIZ = null;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (!C3192015n.LIZ) {
            TV().tl1();
        }
        if (getUserVisibleHint()) {
            C808760VhH c808760VhHLIZIZ = ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LIZIZ();
            if (c808760VhHLIZIZ.LIZ) {
                getActivity();
                new IHotsoonVcdService$Callback() { // from class: com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment$checkHotsoonVcdRelationAuth$1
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

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final boolean KV() {
        Integer numValueOf;
        List<Object> listCl1 = TV().cl1();
        if (listCl1 != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : listCl1) {
                if (obj instanceof AnonymousClass1106) {
                    arrayList.add(obj);
                }
            }
            numValueOf = Integer.valueOf(arrayList.size());
        } else {
            numValueOf = null;
        }
        int iLJI = C0G0D.LJI(numValueOf);
        Integer value = TV().B.getValue();
        int id = FollowingListFilterType.Default.getId();
        if (value != null && value.intValue() == id && iLJI <= ABManager.getInstance().getIntValue(true, "rec_list_follow_max_count", 31744, -1)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final int UV() {
        int i;
        int i2 = TV().k;
        if (TV().cl1() == null) {
            i = -1;
        } else {
            List<Object> listCl1 = TV().cl1();
            Intrinsics.checkNotNull(listCl1);
            i = 0;
            for (Object obj : listCl1) {
                if (!(obj instanceof AnonymousClass1106)) {
                    break;
                }
                AnonymousClass1106 anonymousClass1106 = (AnonymousClass1106) obj;
                if (!anonymousClass1106.LIZIZ.getIsTop() && anonymousClass1106.LIZIZ.specialFollowStatus != 1) {
                    break;
                }
                i++;
            }
        }
        return i2 - i;
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void lW() {
        if (C19465710yy.LIZ() && C111Q.LIZIZ() != null) {
            if (TV().f10249t || TV().u) {
                XV().showLoading();
                WV().setVisibility(8);
                TV().f10249t = false;
                TV().u = false;
            }
            C19459310xw.LIZLLL(1, "fans_follow", true);
            C19353610gt.LIZJ("following").LJIIZILJ();
            return;
        }
        super.lW();
    }

    public final void rW() {
        LinearLayoutManager linearLayoutManager;
        if (!this.z && !ZV() && MV()) {
            this.z = true;
            ALambdaS903S0100000_19 aLambdaS903S0100000_19 = new ALambdaS903S0100000_19(this, 473);
            C808510Vgs c808510Vgs = C808510Vgs.LIZ;
            C808510Vgs.LIZJ.LJIIJ(3, aLambdaS903S0100000_19);
        }
        User user = TV().dl1().LJIIIZ;
        if (user != null) {
            C112Y c112y = this.u;
            IMUser user2 = IMUser.Companion.fromUser(user);
            c112y.getClass();
            Intrinsics.checkNotNullParameter(user2, "user");
            if (!IMProxy.get().getContactService().LJI()) {
                IMProxy.get().getContactService().LJJIJ(user2);
            }
        }
        if (C19465710yy.LIZ() && TV().b) {
            RecyclerView.LayoutManager layoutManager = WV().getLayoutManager();
            if ((layoutManager instanceof LinearLayoutManager) && (linearLayoutManager = (LinearLayoutManager) layoutManager) != null) {
                linearLayoutManager.scrollToPositionWithOffset(0, 0);
            }
        }
        HW(true);
    }

    public final void zW() {
        AbstractC19463610yd abstractC19463610yd;
        RecyclerView.LayoutManager layoutManager = WV().getLayoutManager();
        Intrinsics.checkNotNull(layoutManager, "null cannot be cast to non-null type androidx.recyclerview.widget.LinearLayoutManager");
        LinearLayoutManager linearLayoutManager = (LinearLayoutManager) layoutManager;
        int iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        ArrayList<Integer> arrayList = new ArrayList<>();
        for (int iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition(); iFindFirstVisibleItemPosition <= iFindLastVisibleItemPosition; iFindFirstVisibleItemPosition++) {
            View viewFindViewByPosition = linearLayoutManager.findViewByPosition(iFindFirstVisibleItemPosition);
            if (viewFindViewByPosition != null && yW(viewFindViewByPosition)) {
                arrayList.add(Integer.valueOf(iFindFirstVisibleItemPosition));
                if (!this.b1.contains(Integer.valueOf(iFindFirstVisibleItemPosition))) {
                    C19463210yZ c19463210yZSV = SV();
                    RecyclerView.ViewHolder childViewHolder = WV().getChildViewHolder(viewFindViewByPosition);
                    Intrinsics.checkNotNullExpressionValue(childViewHolder, "getChildViewHolder(...)");
                    c19463210yZSV.getClass();
                    if ((childViewHolder instanceof AbstractC19463610yd) && (abstractC19463610yd = (AbstractC19463610yd) childViewHolder) != null) {
                        abstractC19463610yd.i2();
                    }
                }
            }
        }
        this.b1 = arrayList;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0aQF] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0aQE] */
    public SelfFollowingRelationFragment() {
        int followingCount;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.L = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 325));
        User curUser = AccountProxyService.userService().getCurUser();
        if (curUser != null) {
            C19512111Fk c19512111Fk = C19512111Fk.LIZIZ;
            if (c19512111Fk.isFollowingCountNotAvailable(this.d)) {
                followingCount = c19512111Fk.getLastFollowingCount(curUser);
            } else {
                followingCount = curUser.getFollowingCount();
            }
            this.B = followingCount;
        }
        this.P = CollectionsKt__CollectionsKt.emptyList();
        this.Q = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(911));
        this.R = new InterfaceC938610aQK() { // from class: X.0aQF
            @Override // X.InterfaceC938610aQK
            public final void LIZ(LiveStatusPushEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                for (User user : this.LIZ.P) {
                    if (UserIdCompat.Companion.compareEqual(user.getUid(), event.LIZ())) {
                        long j = event.b;
                        if (j == ICheckLiveStateService.LiveState.FINISH.getValue()) {
                            this.LIZ.getClass();
                            user.roomId = 0L;
                            user.liveStatus = 0L;
                            user.setRoom(null);
                            SelfFollowingRelationFragment.AW(user, null);
                        } else if (j == ICheckLiveStateService.LiveState.START.getValue()) {
                            this.LIZ.pW(user);
                        }
                    }
                }
            }
        };
        this.S = new InterfaceC938570aQG() { // from class: X.0aQE
            @Override // X.InterfaceC938570aQG
            public final void LIZ(C0AG6 message) {
                Intrinsics.checkNotNullParameter(message, "message");
                for (User user : this.LIZ.P) {
                    if (UserIdCompat.Companion.compareEqual(user.getUid(), message.a)) {
                        Integer num = message.c;
                        int value = ICheckLiveStateService.DistributionStatus.LIVING_OFF.getValue();
                        if (num != null && num.intValue() == value) {
                            this.LIZ.getClass();
                            user.roomId = 0L;
                            user.liveStatus = 0L;
                            user.setRoom(null);
                            SelfFollowingRelationFragment.AW(user, null);
                        } else {
                            int value2 = ICheckLiveStateService.DistributionStatus.LIVING_ON.getValue();
                            if (num == null || num.intValue() != value2) {
                                int value3 = ICheckLiveStateService.DistributionStatus.LINK_MIC.getValue();
                                if (num == null || num.intValue() != value3) {
                                    int value4 = ICheckLiveStateService.DistributionStatus.UNION_LIVE.getValue();
                                    if (num == null || num.intValue() != value4) {
                                        int value5 = ICheckLiveStateService.DistributionStatus.TOGETHER_LIVE.getValue();
                                        if (num == null || num.intValue() != value5) {
                                        }
                                    }
                                }
                            }
                            this.LIZ.pW(user);
                        }
                    }
                }
            }
        };
        this.T = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 324));
        this.U = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 323));
        this.V = new AObjectS175S0100000_38(this, 62);
        this.W = new AObjectS175S0100000_38(this, 64);
        this.f10240X = new AObjectS175S0100000_38(this, 65);
        this.f10241Y = new AObjectS175S0100000_38(this, 66);
        this.Z = C845203Bv.a;
        this.H0 = new AObjectS158S0100000_20(this, 49);
        this.L0 = new AObjectS175S0100000_38(this, 63);
        this.P0 = R.string.__res_0x7f11322f;
        this.V0 = R.string.__res_0x7f113230;
        this.b1 = new ArrayList<>();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void initViewModel() {
        super.initViewModel();
        TV().f10248m.observe(this, new AObjectS175S0100000_38(this, 56));
        ((C19454010x5) this.k.getValue()).a.observe(this, new AObjectS175S0100000_38(this, 57), false);
        ((C19454010x5) this.k.getValue()).d.observe(this, new AObjectS175S0100000_38(this, 58));
        TV().x.observe(this, new AObjectS175S0100000_38(this, 59));
        if (!C3192015n.LIZ) {
            TV().y.observe(this, new AObjectS158S0100000_20(this, 48));
        }
        TV().vl1(this, new ALambdaS869S0100000_38(this, 322));
        TV().wl1(this, new ALambdaS922S0100000_38(this, 412));
        if (C3193015o.LIZ()) {
            TV().C.observe(this, new AObjectS175S0100000_38(this, 60));
        }
        TV().z.observe(this, new AObjectS175S0100000_38(this, 61));
        TV().A.observe(this, new C1433605cZ(new ALambdaS922S0100000_38(this, 410)));
        TV().B.observe(this, new C1433605cZ(new ALambdaS922S0100000_38(this, 411)));
    }

    @Override // X.C111X
    public final void Og(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        CW("load_more");
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx
    public final void FV(int i) {
        InterfaceC194750111d interfaceC194750111d;
        super.FV(i);
        if (i == 0 && (interfaceC194750111d = this.N) != null) {
            interfaceC194750111d.refresh();
        }
        VV().LIZJ(false);
    }

    public final void IW(boolean z) {
        if (RelationListSupportRefreshSettings.LIZ()) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = this.H;
            if (doubleBallSwipeRefreshLayout != null) {
                doubleBallSwipeRefreshLayout.g = z;
                doubleBallSwipeRefreshLayout.setEnabled(z);
                return;
            }
            return;
        }
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.H;
        if (doubleBallSwipeRefreshLayout2 == null) {
            return;
        }
        doubleBallSwipeRefreshLayout2.setEnabled(false);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void dW(C0XLY it) {
        Intrinsics.checkNotNullParameter(it, "it");
        if (TV().b) {
            VV().LJFF(new C19334810dr(false, 0, false, 0));
        } else {
            hW(it);
        }
    }

    @Subscribe
    public final void followIronFansStatus(C820460W0j event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == PrivacyChangeType.IronFans) {
            C111Q.LIZ(0);
            super.FV(0);
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (!z) {
            if (this.F != null) {
                C1220130hkO.LIZJ(getActivity(), this.F);
            }
            FollowingListUtils$LiveAnimatorManager.LIZIZ();
            return;
        }
        FollowingListUtils$LiveAnimatorManager.LIZ(null);
    }

    public final void EW(int i) {
        XV().reset();
        this.w = "";
        this.v.setData(new ArrayList());
        this.v.x = this.w;
        TV().Bl1(i);
        if (SV().getBasicItemCount() <= 0) {
            showEmpty();
        }
    }

    public final void GW(boolean z) {
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.sv9).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (z) {
            layoutParams2.setScrollFlags(1);
        } else {
            layoutParams2.setScrollFlags(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.sv9), layoutParams2);
        IW(z);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f10242t == null) {
            this.f10242t = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.f10242t.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f10242t.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Subscribe
    public final void onUrgeEvent(C194759111m event) {
        Intrinsics.checkNotNullParameter(event, "event");
        int iWW = wW(event.LIZ);
        if (iWW != -1) {
            Object obj = SV().mItems.get(iWW);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
            UrgeStruct urgeDetail = ((AnonymousClass1106) obj).LIZIZ.getUrgeDetail();
            if (urgeDetail != null) {
                urgeDetail.setUserUrged(1);
            }
            SV().notifyItemChanged(iWW);
        }
    }

    public final void pW(User user) {
        InterfaceC938760aQZ interfaceC938760aQZSW = sW();
        String uid = user.getUid();
        if (uid == null) {
            uid = "";
        }
        interfaceC938760aQZSW.LJJIIZI(uid, 208, "0", "0", "", (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment$dealwithStartVideoHead$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, new ALambdaS495S0200000_22(user, this, 105), new ALambdaS903S0100000_19(user, 471));
    }

    public final void vW(boolean z) {
        if (z) {
            _$_findCachedViewById(R.id.sv9).setVisibility(8);
        }
        View view = (View) this.A;
        if (view != null) {
            view.setVisibility(8);
        }
        InterfaceC194750111d interfaceC194750111d = this.N;
        if (interfaceC194750111d != null) {
            interfaceC194750111d.setVisibility(8);
        }
        _$_findCachedViewById(R.id.wde).setVisibility(8);
        _$_findCachedViewById(R.id.pik).setVisibility(8);
        FollowingListFiltersDelegate followingListFiltersDelegate = this.f10238J;
        if (followingListFiltersDelegate != null) {
            followingListFiltersDelegate.LIZ().setVisibility(8);
        }
    }

    public final int wW(String str) {
        if (str == null || TV().cl1() == null) {
            return -1;
        }
        List<Object> listCl1 = TV().cl1();
        Intrinsics.checkNotNull(listCl1);
        int i = 0;
        for (Object obj : listCl1) {
            if ((obj instanceof AnonymousClass1106) && Intrinsics.areEqual(((AnonymousClass1106) obj).LIZIZ.getUid(), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final boolean yW(View view) {
        if (view != null) {
            View rootView = _$_findCachedViewById(R.id.e76);
            Intrinsics.checkNotNullParameter(rootView, "rootView");
            int top = 0;
            while (!Intrinsics.areEqual(view, rootView) && view != null) {
                top = (top + view.getTop()) - GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(view);
                Object parent = view.getParent();
                if (parent instanceof View) {
                    view = (View) parent;
                } else {
                    view = null;
                }
            }
            int height = _$_findCachedViewById(R.id.e76).getHeight();
            if (1 <= top && top < height) {
                return true;
            }
        }
        return false;
    }

    public final void HW(boolean z) {
        boolean z2;
        if (this.B <= 0 && ZV()) {
            z2 = true;
        } else {
            z2 = false;
        }
        SelfFollowingRelationSearchState value = TV().f10248m.getValue();
        if (value != null && value.getSearchState() == 2) {
            vW(false);
            return;
        }
        if (z2) {
            if (z) {
                vW(true);
                super.showEmpty();
                return;
            } else {
                vW(true);
                return;
            }
        }
        _$_findCachedViewById(R.id.sv9).setVisibility(0);
        View view = (View) this.A;
        if (view != null) {
            view.setVisibility(0);
        }
        InterfaceC194750111d interfaceC194750111d = this.N;
        if (interfaceC194750111d != null) {
            interfaceC194750111d.setVisibility(0);
        }
        if (((FollowingCleanEntranceView) _$_findCachedViewById(R.id.wde)).b) {
            _$_findCachedViewById(R.id.wde).setVisibility(0);
        }
        _$_findCachedViewById(R.id.pik).setVisibility(0);
        FollowingListFiltersDelegate followingListFiltersDelegate = this.f10238J;
        if (followingListFiltersDelegate == null) {
            return;
        }
        followingListFiltersDelegate.LIZ().setVisibility(0);
    }

    @Subscribe
    public final void onHtsFollowLoadMoreEvent(C827270WQo event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Keva keva = C429301ey.LIZ;
        C429301ey.LIZJ(Boolean.TRUE, "hotsoon_user_agree_loadmore", true);
        HtsLoadMoreType htsLoadMoreType = event.LIZ;
        if (htsLoadMoreType != null) {
            int i = C827290WQq.LIZ[htsLoadMoreType.ordinal()];
            if (i != 1) {
                if (i == 2) {
                    if (TV() != null) {
                        this.q = false;
                        TV().rl1();
                        SV().setData(TV().cl1());
                        SV().notifyDataSetChanged();
                        TV().loadMore();
                        return;
                    }
                    return;
                }
            } else {
                FV(0);
                return;
            }
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // X.C111X
    public final void qa(C194747111a state) {
        Intrinsics.checkNotNullParameter(state, "state");
        CW("refresh");
        FragmentActivity activity = getActivity();
        Intrinsics.checkNotNull(activity);
        C111R.LIZ(activity, this);
        if (C19465710yy.LIZ() && !C111Q.LJIIIIZZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFollowingListRefreshResult triggerPopView callback isUsingCache=");
            sb.append(C111Q.LJIIIIZZ);
            CrashlyticsWrapper.log("FollowingListCache", StringBuilderCache.release(sb));
            WV().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.111M
                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewDetachedFromWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
                public final void onChildViewAttachedToWindow(View view) {
                    Intrinsics.checkNotNullParameter(view, "view");
                    this.a.TV().getClass();
                    this.a.WV().removeOnChildAttachStateChangeListener(this);
                }
            });
        }
    }

    @Override // X.AnonymousClass1111
    public final void Pj(boolean z) {
        int size;
        if (C111Q.LJIIIIZZ) {
            return;
        }
        if (z) {
            SV().resetLoadMoreState();
            return;
        }
        if (KV()) {
            nW();
            VV().LJIIJJI();
            return;
        }
        List<Object> listCl1 = TV().cl1();
        if (listCl1 != null) {
            size = listCl1.size();
        } else {
            size = 0;
        }
        boolean z2 = TV().dl1().LJIIL;
        if (CV() && size > 5 && size > ABManager.getInstance().getIntValue(true, "rec_list_follow_max_count", 31744, -1) && size > ABManager.getInstance().getIntValue(true, "rec_list_fans_max_count", 31744, -1) && !z2 && !VV().LIZ()) {
            if (!ZV() && !this.q && MV()) {
                TV().ll1(YV());
                this.q = true;
            } else {
                TV().jl1();
            }
            SV().resetLoadMoreState();
            return;
        }
        nW();
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void kW(X.C0XLY r6) throws java.lang.Throwable {
        /*
            r5 = this;
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel r0 = r5.TV()
            int r1 = r0.e
            boolean r0 = X.C19465710yy.LIZ()
            r4 = 1
            r3 = 0
            if (r0 == 0) goto L18
            if (r1 != 0) goto L18
            X.C111Q.LJIIIIZZ()
        L18:
            boolean r0 = X.C19465710yy.LIZ()
            if (r0 == 0) goto L35
            if (r1 != 0) goto L35
            java.lang.Throwable r1 = r6.LIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L52
            java.lang.String r0 = "null cannot be cast to non-null type com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1, r0)
            com.ss.android.ugc.aweme.base.api.exceptions.ApiException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.ApiException) r1
            int r1 = r1.getErrorCode()
            r0 = 10000(0x2710, float:1.4013E-41)
            if (r1 != r0) goto L52
        L35:
            super.kW(r6)
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel r0 = r5.TV()
            r0.getClass()
            com.ss.android.ugc.aweme.following.ui.viewmodel.SelfFollowingRelationViewModel r0 = r5.TV()
            int r0 = r0.e
            if (r0 != 0) goto L4a
            r5.vW(r4)
        L4a:
            X.111d r0 = r5.N
            if (r0 == 0) goto L51
            r0.LIZ(r3)
        L51:
            return
        L52:
            r2 = 0
            X.C111Q.LJ(r2, r3)
            boolean r0 = X.C111Q.LJIIIIZZ
            if (r0 == 0) goto L35
            java.lang.Throwable r1 = r6.LIZ
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException
            if (r0 == 0) goto L91
            com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException r1 = (com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException) r1
            if (r1 == 0) goto L92
            int r0 = r1.getErrorCode()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r2 = r1.getErrorMsg()
        L70:
            r5.aW(r0, r2)
            android.content.Context r2 = r5.getContext()
            if (r2 == 0) goto L90
            if (r1 == 0) goto L81
            java.lang.String r1 = r1.getErrorMsg()
            if (r1 != 0) goto L8d
        L81:
            r0 = 2131833345(0x7f113201, float:1.929977E38)
            java.lang.String r1 = r5.getString(r0)
            java.lang.String r0 = "getString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
        L8d:
            com.bytedance.dux.toast.DuxToast.showText(r2, r1)
        L90:
            return
        L91:
            r1 = r2
        L92:
            r0 = r2
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment.kW(X.0XLY):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void CW(java.lang.String r25) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment.CW(java.lang.String):void");
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void OV(View view) {
        View viewLIZ;
        String string;
        Intrinsics.checkNotNullParameter(view, "view");
        Bundle arguments = getArguments();
        String str = "";
        if (arguments != null && (string = arguments.getString("insert_unread_uids", "")) != null) {
            str = string;
        }
        this.D = str;
        Keva keva = C111Q.LIZ;
        FragmentActivity activity = getActivity();
        if (C19465710yy.LIZ()) {
            if (C111Q.LIZJ() != null) {
                C111Q.LJIIIIZZ = true;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initObservers isUsingCache = ");
                sb.append(C111Q.LJIIIIZZ);
                CrashlyticsWrapper.log("FollowingListCache", StringBuilderCache.release(sb));
            }
            C111Q.LJII = new WeakReference<>(activity);
        }
        super.OV(view);
        RecyclerView.ItemAnimator itemAnimator = WV().getItemAnimator();
        Intrinsics.checkNotNull(itemAnimator, "null cannot be cast to non-null type androidx.recyclerview.widget.SimpleItemAnimator");
        ((SimpleItemAnimator) itemAnimator).setSupportsChangeAnimations(false);
        WV().addOnScrollListener(new ASListenerS26S0100000_38(this, 6));
        Context context = getContext();
        if (context != null) {
            viewLIZ = C2191608bX.LIZ(context);
        } else {
            viewLIZ = null;
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.setEmptyView(viewLIZ);
        this.x = builderCreateDefaultBuilder;
        DuxSearchBar duxSearchBar = (DuxSearchBar) _$_findCachedViewById(R.id.sv9);
        duxSearchBar.getTvSearchAction().setTextSpec(DuxTextView.TextSpec.H4S);
        DuxSearchBar.Config config = duxSearchBar.getConfig();
        config.setTextActionClickListener(new ACListenerS40S0100000_2(this, 2242));
        duxSearchBar.E1(config);
        DuxLineInputView duxInputView = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView();
        DuxLineInputView.Config config2 = duxInputView.getConfig();
        config2.LJJIFFI = new C0BGZ() { // from class: X.111V
            @Override // X.C0BGZ
            public final void LIZIZ() {
            }

            @Override // X.C0BGZ
            public final void LIZ() {
                C1220130hkO.LJ(2, this.LIZ.F);
            }
        };
        duxInputView.P1(config2);
        AppCompatEditText appCompatEditText = this.F;
        if (appCompatEditText != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(appCompatEditText, new ATListenerS644S0100000_38(this, 6));
        }
        AppCompatEditText appCompatEditText2 = this.F;
        if (appCompatEditText2 != null) {
            appCompatEditText2.addTextChangedListener(new TextWatcher() { // from class: X.1119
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
                        if (this.a.y) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", "following");
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment", "com.ss.android.ugc.aweme.following.ui.SelfFollowingRelationFragment$initSearchList$6", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "0");
                            this.a.y = false;
                        }
                        Map<Integer, String> map = C19460310y6.LIZ;
                        C19460310y6.LJJI("click");
                        SelfFollowingRelationFragment selfFollowingRelationFragment = this.a;
                        selfFollowingRelationFragment.TV().Bl1(2);
                        selfFollowingRelationFragment.IW(false);
                        Disposable disposable = selfFollowingRelationFragment.M;
                        if (disposable != null) {
                            disposable.dispose();
                        }
                        selfFollowingRelationFragment.M = Observable.create(new AOSubscribeS769S0100000_20(selfFollowingRelationFragment, 5)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(selfFollowingRelationFragment, 413), 79), new AConsumerS125S0100000_38((Function1) AFLambdaS378S0000000_20.get$arr$(143), 79));
                        return;
                    }
                    SelfFollowingRelationFragment selfFollowingRelationFragment2 = this.a;
                    if (selfFollowingRelationFragment2.C) {
                        selfFollowingRelationFragment2.C = false;
                    } else {
                        selfFollowingRelationFragment2.EW(1);
                    }
                }
            });
        }
        AppCompatEditText appCompatEditText3 = this.F;
        if (appCompatEditText3 != null) {
            appCompatEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.111B
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    SelfFollowingRelationSearchState value;
                    Integer numValueOf;
                    if (i == 3 && (value = this.a.TV().f10248m.getValue()) != null && (numValueOf = Integer.valueOf(value.getSearchState())) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
                        AppCompatEditText appCompatEditText4 = this.a.F;
                        if (appCompatEditText4 != null) {
                            appCompatEditText4.setCursorVisible(false);
                        }
                        AppCompatEditText appCompatEditText5 = this.a.F;
                        if (appCompatEditText5 != null) {
                            appCompatEditText5.clearFocus();
                        }
                        C1220130hkO.LIZJ(this.a.getActivity(), this.a.F);
                    }
                    return false;
                }
            });
        }
        C1065250dia.LJ(this.F);
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 204)), this.V);
        iUserService.LJJL(C08CP.LIZ(new ALambdaS904S0100000_20(this, 205)), this.W);
        iUserService.LJFF(C08CP.LIZ(new ALambdaS904S0100000_20(this, 206)), this.L0);
        C985103mQ.LIZ.LJIIIIZZ(C851280XKx.LIZ(new ALambdaS904S0100000_20(this, 207)), this.H0);
        iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 208)), this.Z);
        iUserService.LJJJI(C08CP.LIZ(new ALambdaS904S0100000_20(this, 209)), this.f10240X);
        iUserService.LJIJI(C08CP.LIZ(new ALambdaS904S0100000_20(this, 210)), this.f10241Y);
        C140Q c140q = C140Q.b;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        c140q.LIZ(viewLifecycleOwner, new C140W<String>() { // from class: X.10zM
            @Override // X.C140W
            public final void LJJIII(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
            }

            @Override // X.C140W
            public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str2) {
                C566360M3b.LIZIZ(watchedScene, str2);
            }

            @Override // X.C140W
            public final void LJJIL(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                SelfFollowingRelationFragment selfFollowingRelationFragment = this.a;
                selfFollowingRelationFragment.getClass();
                ThreadUtils.LIZIZ(new RunnableC19467510zG(selfFollowingRelationFragment, uid));
            }

            @Override // X.C140W
            public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(item, "item");
                SelfFollowingRelationFragment selfFollowingRelationFragment = this.a;
                String str2 = item.LIZIZ;
                selfFollowingRelationFragment.getClass();
                ThreadUtils.LIZIZ(new RunnableC19467510zG(selfFollowingRelationFragment, str2));
            }

            @Override // X.C140W
            public final void LJJLIIIJLJLI(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                SelfFollowingRelationFragment selfFollowingRelationFragment = this.a;
                selfFollowingRelationFragment.getClass();
                ThreadUtils.LIZIZ(new RunnableC19467510zG(selfFollowingRelationFragment, uid));
            }
        });
        this.K = Observable.timer(3L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(Schedulers.io()).subscribe(new AConsumerS125S0100000_38((Function1) AFLambdaS378S0000000_20.get$arr$(142), 79));
        Lazy lazy = CheckLiveStateEntranceOpt.LIZIZ;
        if (((C194748111b) lazy.getValue()).LIZ() || PreciseCheckLiveStateEntranceOpt.INSTANCE.enableFollowList()) {
            if (((C194748111b) lazy.getValue()).LIZJ()) {
                sW().LIZJ(this.S);
            } else {
                sW().LIZIZ(this.R);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void jW(C194747111a state) {
        int size;
        int i;
        boolean z;
        int i2;
        String imprId;
        LogPbBean logPbBean;
        C194764111r<Object> c194764111r;
        List<Object> list;
        int i3;
        int iIntValue;
        Intrinsics.checkNotNullParameter(state, "state");
        boolean z2 = false;
        if (!C111Q.LJIIIIZZ) {
            cW();
            if (TV().b) {
                C194760111n value = TV().w.getValue();
                if (value != null) {
                    i3 = value.LJJIIJZLJL;
                } else {
                    i3 = 0;
                }
                SelfFollowingRelationViewModel selfFollowingRelationViewModelTV = TV();
                Integer value2 = selfFollowingRelationViewModelTV.C.getValue();
                if (value2 != null) {
                    iIntValue = value2.intValue();
                } else {
                    iIntValue = 0;
                }
                if (iIntValue != i3) {
                    selfFollowingRelationViewModelTV.C.setValue(Integer.valueOf(i3));
                }
                if (i3 >= 0) {
                    User curUser = AccountProxyService.userService().getCurUser();
                    C19512111Fk.LIZIZ.tryReportCountMismatch("following_count", "enter_second_page", curUser.getFollowingCount(), i3, true);
                    curUser.setFollowingCount(i3);
                    AccountProxyService.userService().updateCurUser(curUser, "self_following_relation");
                    FragmentActivity activity = getActivity();
                    if (activity != null) {
                        try {
                            ((C19454010x5) ViewModelProviders.of(activity).get(C19454010x5.class)).c.setValue(Integer.valueOf(i3));
                        } catch (IllegalStateException e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fol.ui.sel25", "olosu", "java/lang/IllegalStateException", ProfileManager.VERSION);
                            CrashlyticsWrapper.logException(e);
                        }
                    }
                }
            }
        }
        C194760111n value3 = TV().w.getValue();
        if (value3 != null && !value3.LJIIL && !C111Q.LJIIIIZZ) {
            C194760111n value4 = TV().w.getValue();
            if (value4 != null && (c194764111r = value4.LJIJJ) != null && (list = c194764111r.LIZ) != null) {
                if ((list instanceof Collection) && list.isEmpty()) {
                    i = 0;
                } else {
                    i = 0;
                    for (Object obj : list) {
                        if ((obj instanceof AnonymousClass1106) && C19315810an.LIZIZ(((AnonymousClass1106) obj).LIZIZ) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                }
            } else {
                i = 0;
            }
            C194760111n value5 = TV().w.getValue();
            if (value5 != null) {
                z = value5.LJIIIIZZ;
            } else {
                z = false;
            }
            int i4 = (int) this.B;
            C194760111n value6 = TV().w.getValue();
            if (value6 != null) {
                i2 = value6.LJJIIJZLJL;
            } else {
                i2 = 0;
            }
            C194760111n value7 = TV().w.getValue();
            if (value7 == null || (logPbBean = value7.LJIJI) == null || (imprId = logPbBean.getImprId()) == null) {
                imprId = "";
            }
            AnonymousClass1100.LIZ(new AnonymousClass1101(i, i4, "following_list", i2, "follow_list_count", imprId, z));
        }
        List<Object> listCl1 = TV().cl1();
        WV().setVisibility(0);
        PV(listCl1);
        if (!CollectionUtils.isEmpty(listCl1)) {
            InterfaceC20123613hn interfaceC20123613hnLIZJ = C19353610gt.LIZJ("following");
            Intrinsics.checkNotNull(listCl1);
            interfaceC20123613hnLIZJ.LJII(listCl1.size());
        }
        if (TV().b) {
            C0FFS c0ffsVV = VV();
            if (listCl1 != null) {
                size = listCl1.size();
            } else {
                size = 0;
            }
            C194760111n value8 = TV().w.getValue();
            if (value8 != null) {
                z2 = value8.LJIIL;
            }
            c0ffsVV.LJFF(new C19334810dr(true, size, z2, size));
            return;
        }
        SV().setData(listCl1);
        fW(state);
        Pj(state.LIZ.LIZ());
        rW();
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment
    public final void initView(View view) throws NumberFormatException {
        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout;
        ViewGroup.LayoutParams layoutParams;
        SelfFollowingListRecUserDelegate selfFollowingListRecUserDelegateLJIIL;
        boolean z;
        boolean z2;
        boolean z3;
        C1111604Gh c1111604Gh;
        CoordinatorLayout.LayoutParams layoutParams2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.initView(view);
        if (view instanceof DoubleBallSwipeRefreshLayout) {
            doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) view;
        } else {
            doubleBallSwipeRefreshLayout = null;
        }
        this.H = doubleBallSwipeRefreshLayout;
        this.I = (AppBarLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a06);
        ViewGroup viewGroupWV = WV();
        while (true) {
            if (viewGroupWV != null) {
                if (viewGroupWV instanceof ScrollableLayout) {
                    ScrollableLayout scrollableLayout = (ScrollableLayout) viewGroupWV;
                    if (scrollableLayout != null) {
                        InterfaceC1323930kRo interfaceC1323930kRo = new InterfaceC1323930kRo() { // from class: X.111W
                            @Override // X.InterfaceC1323930kRo
                            public final void onScroll(int i, int i2) {
                            }

                            @Override // X.InterfaceC1323930kRo
                            public final boolean onScrollEnd() {
                                return false;
                            }

                            @Override // X.InterfaceC1323930kRo
                            public final void onScrolled(float f, float f2) {
                                this.a.zW();
                            }
                        };
                        if (!((ArrayList) scrollableLayout.H).contains(interfaceC1323930kRo)) {
                            ((ArrayList) scrollableLayout.H).add(interfaceC1323930kRo);
                        }
                    }
                } else {
                    ViewParent parent = viewGroupWV.getParent();
                    if (!(parent instanceof ViewGroup)) {
                        break;
                    } else {
                        viewGroupWV = (ViewGroup) parent;
                    }
                }
            } else {
                break;
            }
        }
        WV().addOnScrollListener(new ASListenerS26S0100000_38(this, 7));
        WV().addOnChildAttachStateChangeListener(new RecyclerView.OnChildAttachStateChangeListener() { // from class: X.111G
            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewAttachedToWindow(final View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                final SelfFollowingRelationFragment selfFollowingRelationFragment = this.a;
                view2.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.111E
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view3, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        AbstractC19463610yd abstractC19463610yd;
                        if (selfFollowingRelationFragment.yW(view2)) {
                            int childLayoutPosition = selfFollowingRelationFragment.WV().getChildLayoutPosition(view2);
                            if (!selfFollowingRelationFragment.b1.contains(Integer.valueOf(childLayoutPosition))) {
                                C19463210yZ c19463210yZSV = selfFollowingRelationFragment.SV();
                                RecyclerView.ViewHolder childViewHolder = selfFollowingRelationFragment.WV().getChildViewHolder(view2);
                                Intrinsics.checkNotNullExpressionValue(childViewHolder, "getChildViewHolder(...)");
                                c19463210yZSV.getClass();
                                if ((childViewHolder instanceof AbstractC19463610yd) && (abstractC19463610yd = (AbstractC19463610yd) childViewHolder) != null) {
                                    abstractC19463610yd.i2();
                                }
                                selfFollowingRelationFragment.b1.add(Integer.valueOf(childLayoutPosition));
                            }
                        }
                    }
                });
            }

            @Override // androidx.recyclerview.widget.RecyclerView.OnChildAttachStateChangeListener
            public final void onChildViewDetachedFromWindow(View view2) {
                Intrinsics.checkNotNullParameter(view2, "view");
                this.a.b1.remove(Integer.valueOf(this.a.WV().getChildLayoutPosition(view2)));
            }
        });
        if (RelationListSupportRefreshSettings.LIZ()) {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = this.H;
            if (doubleBallSwipeRefreshLayout2 != null) {
                doubleBallSwipeRefreshLayout2.h = true;
                doubleBallSwipeRefreshLayout2.setDistanceToTriggerSync(DimensUtilKt.getDp(Double.valueOf(112.0d)));
            }
            AppBarLayout appBarLayout = this.I;
            if (appBarLayout != null) {
                appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.111I
                    @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                    public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                        boolean z4;
                        int searchState;
                        SelfFollowingRelationSearchState value = this.a.TV().f10248m.getValue();
                        boolean z5 = true;
                        if (value != null && ((searchState = value.getSearchState()) == 2 || searchState == 1)) {
                            z4 = true;
                        } else {
                            z4 = false;
                        }
                        SelfFollowingRelationFragment selfFollowingRelationFragment = this.a;
                        if (i < 0 || z4) {
                            z5 = false;
                        }
                        selfFollowingRelationFragment.IW(z5);
                    }
                });
            }
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout3 = this.H;
            if (doubleBallSwipeRefreshLayout3 != null) {
                doubleBallSwipeRefreshLayout3.setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.111T
                    @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
                    public final void onRefresh() {
                        this.a.FV(0);
                        DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.a.H;
                        if (doubleBallSwipeRefreshLayout4 != null) {
                            doubleBallSwipeRefreshLayout4.setRefreshing(false);
                        }
                    }
                });
            }
        } else {
            DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout4 = this.H;
            if (doubleBallSwipeRefreshLayout4 != null) {
                doubleBallSwipeRefreshLayout4.setEnabled(false);
            }
        }
        DmtStatusView dmtStatusViewXV = XV();
        if (dmtStatusViewXV != null) {
            layoutParams = dmtStatusViewXV.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof CoordinatorLayout.LayoutParams) && (layoutParams2 = (CoordinatorLayout.LayoutParams) layoutParams) != null) {
            layoutParams2.setBehavior(new CustomAppbarBehavior());
        }
        boolean z4 = C3192015n.LIZ;
        if (!z4) {
            if (((Boolean) FollowingRelationCategoryLayoutOptExperiment.LIZ.getValue()).booleanValue()) {
                View viewInflate = ((ViewStub) _$_findCachedViewById(R.id.c76)).inflate();
                C0XOG c0xog = (C0XOG) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c72);
                this.A = c0xog;
                if (c0xog != null) {
                    c0xog.LIZIZ(TV().sl1());
                }
                CheckInterceptHorizontalScrollView checkInterceptHorizontalScrollView = (CheckInterceptHorizontalScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.jdk);
                if (FollowingRelationUnfollowManageOpt.LIZ()) {
                    checkInterceptHorizontalScrollView.setIndicator((ScrollViewIndicator) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.wy4));
                    Object obj = this.A;
                    if ((obj instanceof C1111604Gh) && (c1111604Gh = (C1111604Gh) obj) != null) {
                        c1111604Gh.setScrollUIOpt(true);
                    }
                }
            } else {
                View viewInflate2 = ((ViewStub) _$_findCachedViewById(R.id.c75)).inflate();
                Intrinsics.checkNotNull(viewInflate2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.ui.view.FollowingCategoryEntrance");
                FollowingCategoryEntrance followingCategoryEntrance = (FollowingCategoryEntrance) viewInflate2;
                this.A = followingCategoryEntrance;
                if (followingCategoryEntrance != null) {
                    followingCategoryEntrance.LIZIZ(TV().sl1());
                }
            }
        }
        if (((Number) FollowingListFiltersExperiment.LIZ.getValue()).intValue() > 0) {
            this.f10238J = new FollowingListFiltersDelegate(_$_findCachedViewById(R.id.ioy));
        }
        this.F = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getEditText();
        FragmentActivity activity = getActivity();
        if ((activity instanceof Activity) && activity != null) {
            TextView textView = (TextView) _$_findCachedViewById(R.id._2tz_res_0x7f0abb30);
            getContext();
            textView.setText(C194753111g.LIZ(TV().r));
            if (!z4) {
                C194758111l c194758111l = new Object() { // from class: X.111l
                };
                View anchorView = _$_findCachedViewById(R.id._2t0_res_0x7f0abb31);
                int i = TV().r;
                final ALambdaS511S0200000_38 aLambdaS511S0200000_38 = new ALambdaS511S0200000_38(this, activity, 46);
                c194758111l.getClass();
                Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                builder.setUseDefaultView(false);
                builder.LJJJ = true;
                builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.__res_0x7f06012a));
                builder.setOutSideTouchable(false);
                builder.LIZIZ = true;
                builder.LJJIIJZLJL = true;
                builder.setAutoDismissDelayMillis(Long.MIN_VALUE);
                C1366310lYA c1366310lYA = new C1366310lYA(activity);
                String strLIZ = C194753111g.LIZ(4);
                Function1<Integer, Unit> function1 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.FollowingOrderBubbleView$ensurePopViewInit$popover$1$1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        num.intValue();
                        Function1<Integer, Unit> function12 = aLambdaS511S0200000_38;
                        if (function12 != null) {
                            function12.invoke(4);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (i == 4) {
                    z = true;
                } else {
                    z = false;
                }
                C1366310lYA.LIZ(c1366310lYA, strLIZ, function1, z, 8);
                String strLIZ2 = C194753111g.LIZ(1);
                Function1<Integer, Unit> function12 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.FollowingOrderBubbleView$ensurePopViewInit$popover$1$2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        num.intValue();
                        Function1<Integer, Unit> function13 = aLambdaS511S0200000_38;
                        if (function13 != null) {
                            function13.invoke(1);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (i == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                C1366310lYA.LIZ(c1366310lYA, strLIZ2, function12, z2, 8);
                String strLIZ3 = C194753111g.LIZ(3);
                Function1<Integer, Unit> function13 = new Function1<Integer, Unit>() { // from class: com.ss.android.ugc.aweme.following.ui.FollowingOrderBubbleView$ensurePopViewInit$popover$1$3
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                        num.intValue();
                        Function1<Integer, Unit> function14 = aLambdaS511S0200000_38;
                        if (function14 != null) {
                            function14.invoke(3);
                        }
                        return Unit.INSTANCE;
                    }
                };
                if (i == 3) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                C1366310lYA.LIZ(c1366310lYA, strLIZ3, function13, z3, 8);
                C1366290lY8 c1366290lY8LIZIZ = c1366310lYA.LIZIZ();
                c1366290lY8LIZIZ.setElevation(100.0f);
                builder.setView(c1366290lY8LIZIZ);
                builder.LIZ(80);
                this.E = builder.build();
                C05XK.LIZ(_$_findCachedViewById(R.id._2t0_res_0x7f0abb31), UnitUtils.dp2px(11.0d), UnitUtils.dp2px(11.0d), 0, 0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id._2t0_res_0x7f0abb31), new ACListenerS57S0100000_20(this, 114));
            }
            BW();
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.wde), new ACListenerS40S0100000_2(this, 2235));
        FragmentActivity activity2 = getActivity();
        Intrinsics.checkNotNull(activity2);
        C111R.LIZ(activity2, this);
        if (this.B <= 80 && ComplianceServiceProvider.businessService().isPersonalRecommendOn()) {
            Keva keva = C8362038j.LIZ;
            long jCurrentTimeMillis = System.currentTimeMillis();
            Keva keva2 = C8362038j.LIZ;
            long j = keva2.getLong(C8362038j.LIZ("horizontal_exit"), -1L);
            if (j != -1 && jCurrentTimeMillis < j) {
                return;
            }
            String[] stringArray = keva2.getStringArray(C8362038j.LIZ("horizontal_show"), new String[0]);
            Intrinsics.checkNotNullExpressionValue(stringArray, "getStringArray(...)");
            List mutableList = ArraysKt___ArraysKt.toMutableList(stringArray);
            if (mutableList.size() >= 5) {
                if (mutableList.size() > 1) {
                    CollectionsKt__MutableCollectionsJVMKt.sortWith(mutableList, new Comparator() { // from class: X.02Ba
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t2, T t3) {
                            String str = (String) t2;
                            Intrinsics.checkNotNull(str);
                            Long lValueOf = Long.valueOf(Long.parseLong(str));
                            String str2 = (String) t3;
                            Intrinsics.checkNotNull(str2);
                            return ComparisonsKt__ComparisonsKt.compareValues(lValueOf, Long.valueOf(Long.parseLong(str2)));
                        }
                    });
                }
                Object obj2 = mutableList.get(0);
                Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
                long j2 = Long.parseLong((String) obj2);
                if (j2 >= keva2.getLong(C8362038j.LIZ("horizontal_follow"), -1L) && j2 >= jCurrentTimeMillis - 604800000) {
                    keva2.storeStringArray(C8362038j.LIZ("horizontal_show"), new String[0]);
                    keva2.storeLong(C8362038j.LIZ("horizontal_follow"), -1L);
                    keva2.storeLong(C8362038j.LIZ("horizontal_exit"), jCurrentTimeMillis + 604800000);
                    return;
                }
            }
            if (ABManager.getInstance().getIntValue(true, "rec_list_follow_max_count", 31744, -1) > -1) {
                return;
            }
            Context context = getContext();
            if (context != null) {
                selfFollowingListRecUserDelegateLJIIL = RelationService.INSTANCE.recUserService().LJIIL(new C2121408Cr(context, (ViewGroup) _$_findCachedViewById(R.id.i5o), ((C19460210y5) this.L.getValue()).LIZIZ, new ALambdaS869S0100000_38(this, 321)));
            } else {
                selfFollowingListRecUserDelegateLJIIL = null;
            }
            this.N = selfFollowingListRecUserDelegateLJIIL;
        }
    }

    public static void AW(User user, String str) {
        long jLongValue;
        String uid;
        Long longOrNull;
        C786510UmU c786510UmU = new C786510UmU();
        long j = 0;
        if (user != null && (uid = user.getUid()) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(uid)) != null) {
            jLongValue = longOrNull.longValue();
        } else {
            jLongValue = 0;
        }
        c786510UmU.LIZIZ = jLongValue;
        if (user != null) {
            j = user.roomId;
        }
        c786510UmU.LIZ = j;
        c786510UmU.LIZJ = str;
        EventBusWrapper.post(c786510UmU);
    }

    public final void uW(C19340010eh c19340010eh, boolean z) {
        int iWW;
        List<Object> listCl1;
        Object next;
        int iWW2;
        Object obj = null;
        boolean z2 = false;
        if (c19340010eh.LIZIZ) {
            iWW = wW(c19340010eh.LIZ);
            if (iWW == -1) {
                TV().ol1(1, 0);
                WV().scrollToPosition(0);
                return;
            }
            iWW2 = 0;
        } else {
            iWW = wW(c19340010eh.LIZ);
            if (iWW != -1 && (listCl1 = TV().cl1()) != null) {
                Iterator<T> it = listCl1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (next instanceof AnonymousClass1106) {
                            AnonymousClass1106 anonymousClass1106 = (AnonymousClass1106) next;
                            if (!TV().dl1().LJJIIJ.containsKey(anonymousClass1106.LIZIZ.getUid()) && !anonymousClass1106.LIZIZ.getIsTop() && anonymousClass1106.LIZIZ.specialFollowStatus != 1) {
                                break;
                            }
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                AnonymousClass1106 anonymousClass11062 = (AnonymousClass1106) next;
                if (anonymousClass11062 == null) {
                    if ((listCl1 instanceof Collection) && listCl1.isEmpty()) {
                        return;
                    }
                    Iterator<T> it2 = listCl1.iterator();
                    int i = 0;
                    while (it2.hasNext()) {
                        if ((it2.next() instanceof AnonymousClass1106) && (i = i + 1) < 0) {
                            CollectionsKt__CollectionsKt.throwCountOverflow();
                        }
                    }
                    iWW2 = i - 1;
                } else {
                    iWW2 = wW(anonymousClass11062.LIZIZ.getUid()) - 1;
                }
                if (iWW2 == -1) {
                    return;
                }
            } else {
                return;
            }
        }
        List<Object> listCl12 = TV().cl1();
        if (listCl12 != null) {
            obj = listCl12.get(iWW);
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.following.model.RelationUser");
        User user = ((AnonymousClass1106) obj).LIZIZ;
        if (C1115400f1T.LIZIZ()) {
            user.getIsTop();
        }
        if (z) {
            if (user.getSpecialFollowStatus() == 1) {
                z2 = true;
            }
            boolean z3 = c19340010eh.LIZIZ;
            if (z2 == z3) {
                return;
            } else {
                user.specialFollowStatus = z3 ? 1 : 0;
            }
        } else {
            boolean isTop = user.getIsTop();
            boolean z4 = c19340010eh.LIZIZ;
            if (isTop == z4) {
                return;
            } else {
                user.setIsTop(z4);
            }
        }
        SV().notifyItemChanged(iWW);
        TV().Dl1(iWW, iWW2);
    }

    @Override // com.ss.android.ugc.aweme.following.ui.FollowingRelationFragment, X.AbstractC19459410xx, com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, viewGroup, bundle);
        this.G = viewOnCreateView;
        return viewOnCreateView;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        if (10086 == i && isViewValid()) {
            TV().zl1();
        }
        SceneContextTracker.pop(zPush);
    }
}
