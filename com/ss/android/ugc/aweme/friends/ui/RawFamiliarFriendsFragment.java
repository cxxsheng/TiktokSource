package com.ss.android.ugc.aweme.friends.ui;

import X.AnonymousClass1133;
import X.AnonymousClass1164;
import X.C08CP;
import X.C09B3;
import X.C0FFI;
import X.C0FFS;
import X.C1065710djK;
import X.C10WC;
import X.C112Q;
import X.C112R;
import X.C112S;
import X.C112T;
import X.C112U;
import X.C112V;
import X.C112W;
import X.C112Y;
import X.C1220130hkO;
import X.C1298130jmC;
import X.C1298140jmD;
import X.C1309204xb;
import X.C1796706u2;
import X.C19333310dc;
import X.C19353610gt;
import X.C19425210sR;
import X.C194764111r;
import X.C194773112a;
import X.C194776112d;
import X.C194777112e;
import X.C194779112g;
import X.C194780112h;
import X.C194782112j;
import X.C194785112m;
import X.C194790112r;
import X.C194791112s;
import X.C194944118p;
import X.C2264311DdC;
import X.C549970Laq;
import X.C550520Lbj;
import X.C556160Lkp;
import X.C818920Vxf;
import X.InterfaceC1512505pI;
import X.InterfaceC19299710Vs;
import X.InterfaceC19333810dh;
import X.InterfaceC19394510nU;
import X.InterfaceC19405510pG;
import X.InterfaceC194781112i;
import X.InterfaceC194797112y;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS57S0100000_20;
import Y.AConsumerS115S0100000_28;
import Y.AObjectS175S0100000_38;
import Y.ASListenerS26S0100000_38;
import android.animation.ValueAnimator;
import android.content.Context;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.core.view.AccessibilityDelegateCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.accessibility.AccessibilityNodeInfoCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.experiment.ImLightInteractionButtonEnhanceExperiment;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarCachePreloadService;
import com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper;
import com.ss.android.ugc.aweme.friends.adapter.FriendList;
import com.ss.android.ugc.aweme.friends.adapter.FriendsSearchAdapter;
import com.ss.android.ugc.aweme.friends.adapter.RawFamiliarFriendsAdapter;
import com.ss.android.ugc.aweme.friends.friendlist.FriendsListUtils;
import com.ss.android.ugc.aweme.friends.friendlist.OldFriendListMode;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListPayload;
import com.ss.android.ugc.aweme.friends.friendlist.RawFriendListViewModel;
import com.ss.android.ugc.aweme.friends.friendlist.v2.FriendListFileCache;
import com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment;
import com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel;
import com.ss.android.ugc.aweme.friends.viewmodel.RawFamiliarFriendsViewModel;
import com.ss.android.ugc.aweme.friends.viewmodel.ShownDataType;
import com.ss.android.ugc.aweme.im.sdk.providedservices.ExternalIMServiceImpl;
import com.ss.android.ugc.aweme.im.service.IImUserActiveService;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.relations.IUserActiveViewModel;
import com.ss.android.ugc.aweme.im.service.relations.UserActiveFetchScene;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.mate.common.guide.MateListGuideVM;
import com.ss.android.ugc.aweme.mate.experiment.MateEnableExperiment;
import com.ss.android.ugc.aweme.mate.matelist.MateListUtils;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.setting.PrivacySettingManager;
import com.ss.android.ugc.aweme.userservice.api.IUserService;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ttm.player.MediaPlayer;
import com.vivo.push.BuildConfig;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function6;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;
import kotlin.jvm.internal.AFLambdaS377S0000000_19;
import kotlin.jvm.internal.AFLambdaS396S0000000_38;
import kotlin.jvm.internal.ALambdaS511S0200000_38;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.ALambdaS89S1000000_38;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.ranges.RangesKt___RangesKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes33.dex */
public final class RawFamiliarFriendsFragment extends AmeBaseFragment implements LazyFragmentPagerAdapter.Laziable, AnonymousClass1133, InterfaceC19333810dh, InterfaceC19405510pG, InterfaceC19394510nU {

    /* renamed from: Y, reason: collision with root package name */
    public static final C1298130jmC f10259Y = new Object() { // from class: X.0jmC
    };
    public boolean A;
    public final Set<InterfaceC19333810dh> B;
    public InterfaceC194781112i C;
    public int D;
    public boolean E;
    public final Lazy F;
    public boolean G;
    public AppCompatEditText H;
    public DuxTextView I;

    /* renamed from: J, reason: collision with root package name */
    public final Lazy f10260J;
    public final Lazy K;
    public final C112Y L;
    public final Lazy M;
    public DmtStatusView.Builder N;

    /* renamed from: O, reason: collision with root package name */
    public DmtStatusView.Builder f10261O;
    public final C112S P;
    public final C194779112g Q;
    public final C112Q R;
    public final C112R S;
    public final AObjectS175S0100000_38 T;
    public final ASListenerS26S0100000_38 U;
    public final C194782112j V;
    public final C112V W;

    /* renamed from: X, reason: collision with root package name */
    public final C194785112m f10262X;
    public RawFamiliarFriendsViewModel d;
    public RawFriendListViewModel e;
    public C1298140jmD f;
    public MateListGuideVM g;
    public Job h;
    public RawFamiliarFriendsViewModel j;
    public RecyclerView k;
    public View l;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final OldFriendListMode f10264t;
    public C10WC u;
    public FriendsSearchAdapter.GeneralSearchViewHolder v;
    public final BehaviorSubject<String> w;
    public View x;
    public final Lazy y;
    public final Lazy z;
    public Map<Integer, View> c = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final Set<String> f10263m = new LinkedHashSet();

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/ui/RawFamiliarFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RawFamiliarFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return false;
    }

    @Override // X.InterfaceC19394510nU
    public final boolean LJJJZ() {
        return this.E;
    }

    @Override // X.InterfaceC19405510pG
    public final String g() {
        return this.C.LIZIZ();
    }

    public final FriendsSearchAdapter BV() {
        return (FriendsSearchAdapter) this.M.getValue();
    }

    public final IUserActiveViewModel getMStatusViewModel() {
        return (IUserActiveViewModel) this.y.getValue();
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C1065710djK.LIZ.LJIIIZ("friends");
    }

    public final RawFamiliarFriendsAdapter wV() {
        return (RawFamiliarFriendsAdapter) this.f10260J.getValue();
    }

    public final FamiliarFriendSearchViewModel xV() {
        return (FamiliarFriendSearchViewModel) this.s.getValue();
    }

    public final C0FFS zV() {
        return (C0FFS) this.n.getValue();
    }

    @Override // X.InterfaceC19394510nU
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        refresh();
        MateListGuideVM mateListGuideVM = this.g;
        if (mateListGuideVM != null) {
            mateListGuideVM.cl1();
        }
        this.E = false;
    }

    public final void refresh() {
        zV().LIZJ(false);
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.d;
        if (rawFamiliarFriendsViewModel != null) {
            rawFamiliarFriendsViewModel.ll1(this.L);
        }
    }

    public final boolean HV() {
        C194773112a value;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel;
        C194773112a value2;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2 = this.d;
        if (rawFamiliarFriendsViewModel2 != null) {
            value = rawFamiliarFriendsViewModel2.k.getValue();
        } else {
            value = null;
        }
        if (value == null || ((rawFamiliarFriendsViewModel = this.d) != null && (value2 = rawFamiliarFriendsViewModel.k.getValue()) != null && value2.LIZ == 1)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        IUserActiveViewModel mStatusViewModel;
        super.onPause();
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.d;
        if (rawFamiliarFriendsViewModel != null) {
            rawFamiliarFriendsViewModel.al1();
        }
        if (isAdded() && (mStatusViewModel = getMStatusViewModel()) != null) {
            mStatusViewModel.LLILZIL(false);
        }
        C19353610gt.LIZIZ("friend_list");
        C1065710djK.LIZ.LJII("friends");
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        if (this.u != null) {
            C2264311DdC c2264311DdC = C2264311DdC.LIZIZ;
            Object objLIZ = c2264311DdC.LJIILL().LIZ();
            if ((objLIZ instanceof C194944118p) && objLIZ != null) {
                c2264311DdC.LJIILL().LIZJ(objLIZ, true);
            }
        }
        this.u = null;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJIILJJIL(this.P);
        iUserService.LJIILL(this.Q);
        iUserService.LJJJLL(this.R);
        iUserService.LIZIZ(this.S);
        iUserService.LJIILLIIL(this.T);
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).clearOnScrollListeners();
        AppCompatEditText appCompatEditText = this.H;
        if (appCompatEditText != null) {
            appCompatEditText.removeTextChangedListener(this.V);
        }
        AppCompatEditText appCompatEditText2 = this.H;
        if (appCompatEditText2 != null) {
            appCompatEditText2.setOnEditorActionListener(null);
        }
        AppCompatEditText appCompatEditText3 = this.H;
        if (appCompatEditText3 != null) {
            appCompatEditText3.setOnFocusChangeListener(null);
        }
        this.u = null;
        IUserActiveViewModel mStatusViewModel = getMStatusViewModel();
        if (mStatusViewModel != null) {
            mStatusViewModel.Dz0();
        }
        ((LinkedHashMap) this.c).clear();
        Job job = this.h;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
    }

    @Override // X.InterfaceC19333810dh
    public final void LLJL() {
        Animation animation;
        Iterator<InterfaceC19333810dh> it = this.B.iterator();
        while (it.hasNext()) {
            it.next().LLJL();
        }
        Animation animation2 = _$_findCachedViewById(R.id.h_8_res_0x7f0a391e).getAnimation();
        if (animation2 != null && animation2.hasStarted() && (animation = _$_findCachedViewById(R.id.h_8_res_0x7f0a391e).getAnimation()) != null && !animation.hasEnded()) {
            return;
        }
        JV(false);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bottom_space);
        if (view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 0) {
            return;
        }
        _$_findCachedViewById(R.id.h_8_res_0x7f0a391e).animate().setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$exitSearchModeWithAnim$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.h_8_res_0x7f0a391e);
                if (view_$_findCachedViewById2 != null) {
                    RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.a;
                    rawFamiliarFriendsFragment.uV(view_$_findCachedViewById2, new ALambdaS511S0200000_38(rawFamiliarFriendsFragment, it2, 72));
                }
            }
        }).setDuration(200L).withEndAction(new Runnable() { // from class: X.112o
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.bottom_space);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(0);
                }
            }
        }).start();
        ValueAnimator duration = ValueAnimator.ofInt((int) UIUtils.dip2Px(getContext(), 40.0f), 0).setDuration(200L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$exitSearchModeWithAnim$3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id._1uf_res_0x7f0ab4fa);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setAlpha(1.0f - it2.getAnimatedFraction());
                }
                View view_$_findCachedViewById3 = this.a._$_findCachedViewById(R.id._1uf_res_0x7f0ab4fa);
                if (view_$_findCachedViewById3 != null) {
                    this.a.uV(view_$_findCachedViewById3, new ALambdaS888S0100000_4(it2, 239));
                }
            }
        });
        duration.start();
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).hideTextAction();
    }

    @Override // X.InterfaceC19333810dh
    public final void w0() {
        Animation animation;
        Iterator<InterfaceC19333810dh> it = this.B.iterator();
        while (it.hasNext()) {
            it.next().w0();
        }
        Animation animation2 = _$_findCachedViewById(R.id.h_8_res_0x7f0a391e).getAnimation();
        if (animation2 != null && animation2.hasStarted() && (animation = _$_findCachedViewById(R.id.h_8_res_0x7f0a391e).getAnimation()) != null && !animation.hasEnded()) {
            return;
        }
        JV(true);
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.bottom_space);
        if (view_$_findCachedViewById != null && view_$_findCachedViewById.getVisibility() == 8) {
            return;
        }
        _$_findCachedViewById(R.id.h_8_res_0x7f0a391e).animate().setUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$enterSearchModeWithAnim$1
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.h_8_res_0x7f0a391e);
                if (view_$_findCachedViewById2 != null) {
                    RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.a;
                    rawFamiliarFriendsFragment.uV(view_$_findCachedViewById2, new ALambdaS511S0200000_38(rawFamiliarFriendsFragment, it2, 71));
                }
            }
        }).setDuration(200L).withStartAction(new Runnable() { // from class: X.112n
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id.bottom_space);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setVisibility(8);
                }
            }
        }).start();
        ValueAnimator duration = ValueAnimator.ofInt(0, (int) UIUtils.dip2Px(getContext(), 40.0f)).setDuration(200L);
        duration.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$enterSearchModeWithAnim$3
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                View view_$_findCachedViewById2 = this.a._$_findCachedViewById(R.id._1uf_res_0x7f0ab4fa);
                if (view_$_findCachedViewById2 != null) {
                    view_$_findCachedViewById2.setAlpha(it2.getAnimatedFraction());
                }
                View view_$_findCachedViewById3 = this.a._$_findCachedViewById(R.id._1uf_res_0x7f0ab4fa);
                if (view_$_findCachedViewById3 != null) {
                    this.a.uV(view_$_findCachedViewById3, new ALambdaS888S0100000_4(it2, 238));
                }
            }
        });
        duration.start();
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).D1();
    }

    /* JADX WARN: Type inference failed for: r0v37, types: [X.112S] */
    /* JADX WARN: Type inference failed for: r0v38, types: [X.112g] */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.112Q] */
    /* JADX WARN: Type inference failed for: r0v40, types: [X.112R] */
    /* JADX WARN: Type inference failed for: r0v43, types: [X.112j] */
    /* JADX WARN: Type inference failed for: r0v44, types: [X.112V] */
    /* JADX WARN: Type inference failed for: r0v45, types: [X.112m] */
    public RawFamiliarFriendsFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 367));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(336));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 369));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS336S0000000_38.get$arr$(337));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 366));
        this.s = LazyKt__LazyJVMKt.lazy(new Function0<FamiliarFriendSearchViewModel>() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$mSearchViewModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FamiliarFriendSearchViewModel invoke() {
                return (FamiliarFriendSearchViewModel) ViewModelProviders.of(this.this$0).get(FamiliarFriendSearchViewModel.class);
            }
        });
        this.f10264t = FriendsListUtils.LIZ();
        BehaviorSubject<String> behaviorSubjectCreateDefault = BehaviorSubject.createDefault("");
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(...)");
        this.w = behaviorSubjectCreateDefault;
        this.y = LazyKt__LazyJVMKt.lazy(new Function0<IUserActiveViewModel>() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$mStatusViewModel$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ IUserActiveViewModel invoke() {
                IImUserActiveService userActiveStatusService = ExternalIMServiceImpl.createIIMServicebyMonsterPlugin(false).getUserActiveStatusService();
                if (userActiveStatusService != null) {
                    return userActiveStatusService.getUserViewModel(this.this$0, UserActiveFetchScene.FOLLOWING_LIST_PULL);
                }
                return null;
            }
        });
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 365));
        this.A = true;
        this.B = new LinkedHashSet();
        this.C = C194790112r.LIZ;
        this.D = -1;
        this.F = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 366));
        this.G = true;
        this.f10260J = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<RawFamiliarFriendsAdapter>() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$adapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ RawFamiliarFriendsAdapter invoke() {
                RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.this$0;
                InterfaceC194781112i interfaceC194781112i = rawFamiliarFriendsFragment.C;
                C19425210sR c19425210sR = new C19425210sR(MateListUtils.LIZJ());
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                RawFamiliarFriendsAdapter rawFamiliarFriendsAdapter = new RawFamiliarFriendsAdapter(rawFamiliarFriendsFragment, interfaceC194781112i, c19425210sR, childFragmentManager);
                rawFamiliarFriendsAdapter.D = this.this$0.f10263m;
                String str = "仅展示与你互相关注的人";
                String stringValue = SettingsManager.getInstance().getStringValue("friend_list_end_text_settings", "仅展示与你互相关注的人");
                Intrinsics.checkNotNullExpressionValue(stringValue, "getStringValue(...)");
                if (stringValue.length() != 0) {
                    str = stringValue;
                }
                rawFamiliarFriendsAdapter.LLLLLIL(str);
                return rawFamiliarFriendsAdapter;
            }
        });
        this.K = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<RawFamiliarFriendsAdapter>() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$prepareSearchAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ RawFamiliarFriendsAdapter invoke() {
                RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.this$0;
                InterfaceC194781112i interfaceC194781112i = rawFamiliarFriendsFragment.C;
                C19425210sR c19425210sR = new C19425210sR(MateListUtils.LIZJ());
                FragmentManager childFragmentManager = this.this$0.getChildFragmentManager();
                Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
                RawFamiliarFriendsAdapter rawFamiliarFriendsAdapter = new RawFamiliarFriendsAdapter(rawFamiliarFriendsFragment, interfaceC194781112i, c19425210sR, childFragmentManager);
                rawFamiliarFriendsAdapter.D = this.this$0.f10263m;
                return rawFamiliarFriendsAdapter;
            }
        });
        this.L = new C112Y();
        this.M = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new Function0<FriendsSearchAdapter>() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$searchIMUserAdapter$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ FriendsSearchAdapter invoke() {
                RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.this$0;
                Bundle bundle = new Bundle(this.this$0.getArguments());
                RawFamiliarFriendsFragment rawFamiliarFriendsFragment2 = this.this$0;
                rawFamiliarFriendsFragment2.C.LIZLLL();
                bundle.putString("enter_from", "familiar_search_result");
                bundle.putString("previous_page", rawFamiliarFriendsFragment2.C.LJI());
                bundle.putBoolean("hide_item_right_action", MateListUtils.LIZJ());
                FriendsSearchAdapter friendsSearchAdapter = new FriendsSearchAdapter(rawFamiliarFriendsFragment, bundle);
                friendsSearchAdapter.C = this.this$0.f10263m;
                return friendsSearchAdapter;
            }
        });
        this.P = new Observer() { // from class: X.112S
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C10W7 c10w7 = (C10W7) obj;
                this.a.log("备注朋友监听");
                RawFriendListViewModel rawFriendListViewModel = this.a.e;
                if (rawFriendListViewModel != null) {
                    User user = new User();
                    user.setUid(c10w7.LIZ);
                    user.setRemarkName(c10w7.LIZJ);
                    rawFriendListViewModel.cl1(user);
                }
                List<T> list = this.a.BV().mItems;
                if (list != null) {
                    for (T t2 : list) {
                        if (t2 instanceof IMUser) {
                            IMUser iMUser = (IMUser) t2;
                            if (TextUtils.equals(iMUser.getUid(), c10w7.LIZ)) {
                                iMUser.setRemarkName(c10w7.LIZJ);
                            }
                        }
                    }
                }
                this.a.BV().notifyDataSetChanged();
            }
        };
        this.Q = new Observer() { // from class: X.112g
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.a.log("移除朋友监听");
                this.a.FV(((C1024740cfF) obj).LIZ, "RemoveFriend");
            }
        };
        this.R = new Observer() { // from class: X.112Q
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                C19312810aJ c19312810aJ = (C19312810aJ) obj;
                RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("粉丝监听FollowerStatus: ");
                sb.append(c19312810aJ);
                rawFamiliarFriendsFragment.log(StringBuilderCache.release(sb));
                RawFriendListViewModel rawFriendListViewModel = this.a.e;
                if (rawFriendListViewModel != null) {
                    User user = new User();
                    user.setUid(c19312810aJ.LIZ);
                    user.setFollowerStatus(c19312810aJ.LIZJ);
                    rawFriendListViewModel.Zk1(user);
                }
                List<T> list = this.a.BV().mItems;
                if (list != null) {
                    RawFamiliarFriendsFragment rawFamiliarFriendsFragment2 = this.a;
                    int i = 0;
                    for (T t2 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (t2 instanceof IMUser) {
                            IMUser iMUser = (IMUser) t2;
                            if (TextUtils.equals(iMUser.getUid(), c19312810aJ.LIZ)) {
                                if (c19312810aJ.LIZJ == 0 && iMUser.getFollowStatus() == 2) {
                                    iMUser.setFollowStatus(1);
                                }
                                rawFamiliarFriendsFragment2.BV().notifyItemChanged(i);
                            }
                        }
                        i = i2;
                    }
                }
                if (this.a.f10264t.isMutualData() && c19312810aJ.LIZJ == 0) {
                    this.a.FV(c19312810aJ.LIZ, "FollowerObserver");
                }
            }
        };
        this.S = new Observer() { // from class: X.112R
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                FollowStatus followStatus = (FollowStatus) obj;
                this.a.log("关注状态变化监听");
                RawFriendListViewModel rawFriendListViewModel = this.a.e;
                if (rawFriendListViewModel != null) {
                    User user = new User();
                    user.setUid(followStatus.getUserId());
                    user.setFollowStatus(followStatus.getFollowStatus());
                    rawFriendListViewModel.Yk1(user);
                }
                List<T> list = this.a.BV().mItems;
                if (list != null) {
                    RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.a;
                    int i = 0;
                    for (T t2 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt__CollectionsKt.throwIndexOverflow();
                        }
                        if (t2 instanceof IMUser) {
                            IMUser iMUser = (IMUser) t2;
                            if (TextUtils.equals(iMUser.getUid(), followStatus.getUserId())) {
                                iMUser.setFollowStatus(followStatus.getFollowStatus());
                                rawFamiliarFriendsFragment.BV().notifyItemChanged(i);
                            }
                        }
                        i = i2;
                    }
                }
                if (followStatus.getFollowStatus() == 0 && !TextUtils.isEmpty(followStatus.getUserId())) {
                    RawFamiliarFriendsFragment rawFamiliarFriendsFragment2 = this.a;
                    String userId = followStatus.getUserId();
                    Intrinsics.checkNotNullExpressionValue(userId, "getUserId(...)");
                    rawFamiliarFriendsFragment2.FV(userId, "FollowObserver");
                }
            }
        };
        this.T = new AObjectS175S0100000_38(this, 88);
        this.U = new ASListenerS26S0100000_38(this, 9);
        this.V = new TextWatcher() { // from class: X.112j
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
                this.a.w.onNext(s.toString());
            }
        };
        this.W = new View.OnFocusChangeListener() { // from class: X.112V
            @Override // android.view.View.OnFocusChangeListener
            public final void onFocusChange(View view, boolean z) {
                NextLiveData<Boolean> nextLiveData;
                AppCompatEditText appCompatEditText = this.a.H;
                if (appCompatEditText != null) {
                    appCompatEditText.setCursorVisible(z);
                }
                if (z) {
                    this.a.C.LIZJ();
                    C1298140jmD c1298140jmD = this.a.f;
                    if (c1298140jmD != null && (nextLiveData = c1298140jmD.c) != null) {
                        nextLiveData.setValue(Boolean.TRUE);
                    }
                    this.a.getClass();
                    RawFamiliarFriendsFragment.EV("");
                }
            }
        };
        this.f10262X = new TextView.OnEditorActionListener() { // from class: X.112m
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                if (i == 3) {
                    RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.a;
                    rawFamiliarFriendsFragment.vV(rawFamiliarFriendsFragment.H);
                    return true;
                }
                return false;
            }
        };
    }

    @Override // X.InterfaceC19394510nU
    public final void Mw(boolean z) {
        this.E = z;
    }

    @Override // X.AnonymousClass1133
    public final void jt(InterfaceC19333810dh presenter) {
        Intrinsics.checkNotNullParameter(presenter, "presenter");
        this.B.add(presenter);
    }

    public final void vV(AppCompatEditText appCompatEditText) {
        if (appCompatEditText == null) {
            return;
        }
        C1220130hkO.LIZJ(getActivity(), appCompatEditText);
        appCompatEditText.clearFocus();
    }

    public final String CV(String str) {
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "0")) {
            return FriendsListUtils.LIZIZ();
        }
        String string = getString(R.string.__res_0x7f1133c2);
        Intrinsics.checkNotNull(string);
        return string;
    }

    public final List<?> IV(List<? extends Object> list) {
        User user;
        FriendList friendList;
        if (list == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        for (Object obj : list) {
            if (!(obj instanceof FriendList) || (friendList = (FriendList) obj) == null || (user = friendList.getUser()) == null) {
                user = new User();
            }
            arrayList.add(user);
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
    }

    public final View _$_findCachedViewById(int i) {
        if (this.c == null) {
            this.c = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.c.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.c.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public final void log(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("this=");
        sb.append(hashCode());
        sb.append(", ");
        sb.append(str);
        RelationLog.i("RawFamiliarFriendsFragment", StringBuilderCache.release(sb));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.C.LJII()) {
            FeedCreateStatisticsHelper.LJ(this, "onAttach");
        }
        super.onAttach(context);
        if (this.C.LJII()) {
            FeedCreateStatisticsHelper.LIZLLL(this, "onAttach");
        }
    }

    public static void EV(String str) {
        String str2;
        if (MateListUtils.LJ()) {
            str2 = "mutual_list";
        } else {
            str2 = "friends_list";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", str2);
        eventMapBuilderNewBuilder.appendParam("search_keyword", str);
        PrivacySettingManager privacySettingManagerLJIIIIZZ = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ();
        if (privacySettingManagerLJIIIIZZ.canBeSearchedByPhoneNumberEnable()) {
            eventMapBuilderNewBuilder.appendParam("is_from_phone_num", privacySettingManagerLJIIIIZZ.checkPhoneNumber(str) ? 1 : 0);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_friend", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "mobSearchFriend", "(Ljava/lang/String;)V", "0");
    }

    public final void JV(boolean z) {
        RecyclerView.Adapter adapter;
        int i;
        if (_$_findCachedViewById(R.id.recycler_view) == null) {
            return;
        }
        if (z) {
            adapter = (RecyclerView.Adapter) this.K.getValue();
        } else {
            adapter = zV().adapter();
        }
        if (!Intrinsics.areEqual(((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).getAdapter(), adapter)) {
            ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).setAdapter(adapter);
        }
        if (!z && (i = this.D) != -1) {
            if (i != -1) {
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setStatus(this.D);
                _$_findCachedViewById(R.id.uje).setVisibility(0);
            }
            this.D = -1;
            return;
        }
        RecyclerView.Adapter adapter2 = ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).getAdapter();
        if (adapter2 == null || adapter2.getItemCount() != 0) {
            return;
        }
        if (!z && !HV()) {
            return;
        }
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r7) {
        /*
            r6 = this;
            X.112i r0 = r6.C
            boolean r0 = r0.LJII()
            java.lang.String r5 = "onCreate"
            if (r0 == 0) goto Ld
            com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper.LJ(r6, r5)
        Ld:
            super.onCreate(r7)
            android.os.Bundle r1 = r6.getArguments()
            if (r1 == 0) goto L65
            java.lang.String r0 = "familiar_friends_page_type"
            int r4 = r1.getInt(r0)
        L1c:
            android.os.Bundle r1 = r6.getArguments()
            java.lang.String r3 = ""
            if (r1 == 0) goto L2d
            java.lang.String r0 = "previous_page"
            java.lang.String r0 = r1.getString(r0, r3)
            if (r0 == 0) goto L2d
            r3 = r0
        L2d:
            r2 = 2
            if (r2 != r4) goto L60
            boolean r0 = r6.E
            if (r0 != 0) goto L3d
            java.lang.String r1 = "friend_list"
            int r0 = X.C985403mT.LIZ(r1)
            X.C19353610gt.LIZLLL(r0, r1)
        L3d:
            r0 = 1
            if (r4 == r0) goto L5b
            if (r4 == r2) goto L58
            r0 = 3
            if (r4 == r0) goto L53
            X.112r r0 = X.C194790112r.LIZ
        L47:
            r6.C = r0
            boolean r0 = r0.LJII()
            if (r0 == 0) goto L52
            com.ss.android.ugc.aweme.feed.helper.FeedCreateStatisticsHelper.LIZLLL(r6, r5)
        L52:
            return
        L53:
            X.0WYc r0 = X.C829230WYc.LIZ
            X.C829230WYc.LIZIZ = r3
            goto L47
        L58:
            X.112s r0 = X.C194791112s.LIZ
            goto L47
        L5b:
            X.112h r0 = X.C194780112h.LIZ
            X.C194780112h.LIZIZ = r3
            goto L47
        L60:
            if (r4 != 0) goto L3d
            X.112r r0 = X.C194790112r.LIZ
            goto L47
        L65:
            r4 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment.onCreate(android.os.Bundle):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [com.ss.android.ugc.aweme.friends.viewmodel.FamiliarFriendSearchViewModel] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public final void GV(String str) {
        ?? EmptyList;
        List<String> listEmptyList;
        NextLiveData<C112T> nextLiveData;
        C112T value;
        C194764111r<Object> c194764111rYk1;
        List<Object> list;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.d;
        if (rawFamiliarFriendsViewModel != null && (c194764111rYk1 = rawFamiliarFriendsViewModel.Yk1()) != null && (list = c194764111rYk1.LIZ) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof FriendList) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                Object next = it.next();
                if (!((FriendList) next).usedForRecent) {
                    arrayList2.add(next);
                }
            }
            ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it2 = arrayList2.iterator();
            while (it2.hasNext()) {
                FriendList friendList = (FriendList) it2.next();
                IMUser.Companion companion = IMUser.Companion;
                User user = friendList.getUser();
                Intrinsics.checkNotNull(user);
                arrayList3.add(companion.fromUser(user));
            }
            EmptyList = new ArrayList();
            Iterator it3 = arrayList3.iterator();
            while (it3.hasNext()) {
                Object next2 = it3.next();
                if (!TextUtils.equals(((IMUser) next2).getUid(), AccountProxyService.userService().getCurUserId())) {
                    EmptyList.add(next2);
                }
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        ?? XV = xV();
        C112Y c112y = this.L;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2 = this.d;
        if (rawFamiliarFriendsViewModel2 == null || (nextLiveData = rawFamiliarFriendsViewModel2.h) == null || (value = nextLiveData.getValue()) == null || (listEmptyList = value.LIZLLL) == null) {
            listEmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        XV.cl1(str, EmptyList, c112y, listEmptyList);
        EV(str);
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        InterfaceC194797112y interfaceC194797112y;
        InterfaceC194797112y interfaceC194797112y2;
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel;
        IUserActiveViewModel mStatusViewModel;
        super.setUserVisibleHint(z);
        if (isAdded() && (mStatusViewModel = getMStatusViewModel()) != null) {
            mStatusViewModel.LLILZIL(z);
        }
        if (!isViewValid()) {
            return;
        }
        if (z) {
            int i = 0;
            if (!this.E && (rawFamiliarFriendsViewModel = this.d) != null) {
                C112Y searchIMUserManager = this.L;
                Intrinsics.checkNotNullParameter(searchIMUserManager, "searchIMUserManager");
                if (System.currentTimeMillis() - rawFamiliarFriendsViewModel.w > 1800000 || rawFamiliarFriendsViewModel.x || rawFamiliarFriendsViewModel.y || rawFamiliarFriendsViewModel.z) {
                    rawFamiliarFriendsViewModel.ll1(searchIMUserManager);
                }
            }
            KeyEvent.Callback callback = this.l;
            if ((callback instanceof InterfaceC194797112y) && (interfaceC194797112y = (InterfaceC194797112y) callback) != null && interfaceC194797112y.getIsShowEmptyGuideView()) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                KeyEvent.Callback callback2 = this.l;
                if ((callback2 instanceof InterfaceC194797112y) && (interfaceC194797112y2 = (InterfaceC194797112y) callback2) != null && interfaceC194797112y2.getEmptyGuideViewType()) {
                    i = 1;
                }
                eventMapBuilderNewBuilder.appendParam("type", i);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friends_list_empty", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "mobEnterFriendsListEmpty", "()V", "0");
            }
            this.G = true;
            C1065710djK.LIZ.LJIIIZ("friends");
            return;
        }
        if (isAdded()) {
            C19353610gt.LIZIZ("friend_list");
        }
        C1065710djK.LIZ.LJII("friends");
        AppCompatEditText appCompatEditText = this.H;
        if (appCompatEditText == null) {
            return;
        }
        vV(appCompatEditText);
    }

    public final void uV(View view, Function1<? super ViewGroup.LayoutParams, Unit> function1) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams);
        function1.invoke(layoutParams);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public final String AV(ShownDataType shownDataType, String str) {
        String strCV;
        if (shownDataType != null) {
            int i = C112W.LIZ[shownDataType.ordinal()];
            if (i != 1 && i != 2) {
                if (i != 3 && i != 4) {
                    throw new NoWhenBranchMatchedException();
                }
                strCV = FriendsListUtils.LIZIZ();
            } else {
                strCV = CV(str);
            }
            if (strCV != null) {
                return strCV;
            }
        }
        return CV(str);
    }

    public final void FV(String uid, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAction: from:");
        sb.append(str);
        sb.append(", itemId:");
        sb.append(uid);
        RelationLog.i("FamiliarFriendsVM", StringBuilderCache.release(sb));
        RawFriendListViewModel rawFriendListViewModel = this.e;
        if (rawFriendListViewModel != null) {
            rawFriendListViewModel.dl1(uid);
        }
        if (!this.f10264t.isMutualData() && this.d != null) {
            Intrinsics.checkNotNullParameter(uid, "uid");
            FriendListFileCache.LJ(uid);
        }
        C194776112d.LJ(xV().c, new ALambdaS89S1000000_38(uid, 4));
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Throwable {
        View view2;
        Object parent;
        Object parent2;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int i;
        int i2;
        NextLiveData<C112U> nextLiveData;
        NextLiveData<C112T> nextLiveData2;
        NextLiveData<C112T> nextLiveData3;
        View view_$_findCachedViewById;
        View view3;
        View view4;
        NextLiveData<Boolean> nextLiveData4;
        AppCompatEditText appCompatEditText;
        Context context;
        AppCompatEditText appCompatEditText2;
        RecyclerView recyclerView;
        NextLiveData<C194773112a> nextLiveData5;
        IUserActiveViewModel mStatusViewModel;
        C09B3<Integer> c09b3Xu;
        Object obj;
        String str;
        AppCompatEditText appCompatEditText3;
        MutableLiveData mutableLiveData;
        NextLiveData<Boolean> nextLiveData6;
        Intrinsics.checkNotNullParameter(view, "view");
        if (this.C.LJII()) {
            FeedCreateStatisticsHelper.LJ(this, "onViewCreated");
        }
        super.onViewCreated(view, bundle);
        _$_findCachedViewById(R.id.x5v).setVisibility(8);
        int i3 = 0;
        _$_findCachedViewById(R.id.sv9).setVisibility(0);
        this.H = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getEditText();
        this.I = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getTvSearchAction();
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel = this.d;
        if (rawFamiliarFriendsViewModel != null && (nextLiveData6 = rawFamiliarFriendsViewModel.i) != null) {
            nextLiveData6.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, 508)));
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2 = this.d;
        if (rawFamiliarFriendsViewModel2 != null && (mutableLiveData = rawFamiliarFriendsViewModel2.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, 509)));
        }
        String string = null;
        if (Intrinsics.areEqual(this.C, C194790112r.LIZ)) {
            Bundle arguments = getArguments();
            if (arguments != null) {
                obj = arguments.get("search_hint");
            } else {
                obj = null;
            }
            if ((obj instanceof String) && (str = (String) obj) != null && (appCompatEditText3 = this.H) != null) {
                appCompatEditText3.setHint(str);
            }
        }
        if (ImLightInteractionButtonEnhanceExperiment.LIZ() && (mStatusViewModel = getMStatusViewModel()) != null && (c09b3Xu = mStatusViewModel.xu()) != null) {
            c09b3Xu.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel3 = this.d;
        if (rawFamiliarFriendsViewModel3 != null && (nextLiveData5 = rawFamiliarFriendsViewModel3.k) != null) {
            nextLiveData5.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME)));
        }
        RecyclerView recyclerView2 = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.recycler_view);
        this.k = recyclerView2;
        if (recyclerView2 != null) {
            final Context context2 = recyclerView2.getContext();
            recyclerView2.setLayoutManager(new LinearLayoutManager(context2) { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$onViewCreated$6$1
                @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
                public final void onLayoutCompleted(RecyclerView.State state) {
                    super.onLayoutCompleted(state);
                    if (this.a.A && findFirstVisibleItemPosition() != -1) {
                        this.a.A = false;
                    }
                }
            });
        }
        C19333310dc c19333310dc = new C19333310dc();
        c19333310dc.LIZ = this;
        String strLJI = this.C.LJI();
        Intrinsics.checkNotNullParameter(strLJI, "<set-?>");
        c19333310dc.LIZIZ = strLJI;
        c19333310dc.LIZJ = "mutual_list";
        int i4 = 1;
        c19333310dc.LIZLLL = true;
        if (this.C instanceof C194780112h) {
            c19333310dc.LJ = true;
        }
        c19333310dc.LJFF = false;
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        View viewFeedFamiliarEmptyGuideView = familiarTabService.feedFamiliarEmptyGuideView(contextRequireContext, c19333310dc);
        this.l = viewFeedFamiliarEmptyGuideView;
        if (viewFeedFamiliarEmptyGuideView != null && (recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewFeedFamiliarEmptyGuideView, R.id.rou)) != null) {
            recyclerView.addOnScrollListener(new ASListenerS26S0100000_38(this, 8));
        }
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        builderCreateDefaultBuilder.useDefaultLoadingView();
        builderCreateDefaultBuilder.setEmptyView(this.l);
        builderCreateDefaultBuilder.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2263));
        this.N = builderCreateDefaultBuilder;
        RawFriendListViewModel rawFriendListViewModel = this.e;
        if (rawFriendListViewModel != null) {
            rawFriendListViewModel.b.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, 512)));
            NextLiveData<RawFriendListPayload> nextLiveData7 = rawFriendListViewModel.a;
            if (nextLiveData7 != null) {
                nextLiveData7.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS511S0200000_38(this, rawFriendListViewModel, 73)));
            }
            rawFriendListViewModel.a.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS511S0200000_38(this, rawFriendListViewModel, 74)));
            rawFriendListViewModel.a.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS511S0200000_38(this, rawFriendListViewModel, 75)));
            rawFriendListViewModel.a.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS511S0200000_38(this, rawFriendListViewModel, 76)));
        }
        if (this.C.LJII() && (appCompatEditText = this.H) != null && (context = appCompatEditText.getContext()) != null && (appCompatEditText2 = this.H) != null) {
            appCompatEditText2.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        }
        AppCompatEditText appCompatEditText4 = this.H;
        if (appCompatEditText4 != null) {
            ViewCompat.setAccessibilityDelegate(appCompatEditText4, new AccessibilityDelegateCompat() { // from class: X.05MU
                @Override // androidx.core.view.AccessibilityDelegateCompat
                public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfoCompat info) {
                    Intrinsics.checkNotNullParameter(host, "host");
                    Intrinsics.checkNotNullParameter(info, "info");
                    super.onInitializeAccessibilityNodeInfo(host, info);
                    info.setText(this.a.getString(R.string.__res_0x7f1133f7));
                }
            });
        }
        AppCompatEditText appCompatEditText5 = this.H;
        if (appCompatEditText5 != null) {
            appCompatEditText5.setInputType(524289);
        }
        this.C.LIZLLL();
        C549970Laq c549970Laq = new C549970Laq("familiar_search_result", this.C.LJI());
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        View view5 = getView();
        Intrinsics.checkNotNull(view5, "null cannot be cast to non-null type android.view.ViewGroup");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, R.layout.__res_0x7f0d131e, (ViewGroup) view5, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.v = new FriendsSearchAdapter.GeneralSearchViewHolder(this, c549970Laq, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        DmtStatusView.Builder builderCreateDefaultBuilder2 = DmtStatusView.Builder.createDefaultBuilder(getContext());
        FriendsSearchAdapter.GeneralSearchViewHolder generalSearchViewHolder = this.v;
        if (generalSearchViewHolder != null) {
            view2 = generalSearchViewHolder.itemView;
        } else {
            view2 = null;
        }
        builderCreateDefaultBuilder2.setEmptyView(view2);
        this.f10261O = builderCreateDefaultBuilder2;
        builderCreateDefaultBuilder2.LIZLLL(R.string.__res_0x7f11b495, new ACListenerS40S0100000_2(this, 2264));
        C1298140jmD c1298140jmD = this.f;
        if (c1298140jmD != null && (nextLiveData4 = c1298140jmD.c) != null) {
            nextLiveData4.observe(getViewLifecycleOwner(), new AObjectS175S0100000_38(this, 96));
        }
        ((RecyclerView) _$_findCachedViewById(R.id.recycler_view)).addOnScrollListener(this.U);
        AppCompatEditText appCompatEditText6 = this.H;
        if (appCompatEditText6 != null) {
            appCompatEditText6.addTextChangedListener(this.V);
        }
        AppCompatEditText appCompatEditText7 = this.H;
        if (appCompatEditText7 != null) {
            appCompatEditText7.setOnEditorActionListener(this.f10262X);
        }
        AppCompatEditText appCompatEditText8 = this.H;
        if (appCompatEditText8 != null) {
            appCompatEditText8.setOnFocusChangeListener(this.W);
        }
        if (getContext() != null) {
            UIUtils.expandClickRegion(this.I, 0, -((int) UIUtils.dip2Px(getContext(), 5.0f)), (int) UIUtils.dip2Px(getContext(), 8.0f), 0);
        }
        this.C.LIZJ();
        _$_findCachedViewById(R.id._1uf_res_0x7f0ab4fa).setAlpha(0.0f);
        uV(_$_findCachedViewById(R.id._1uf_res_0x7f0ab4fa), AFLambdaS396S0000000_38.get$arr$(228));
        UIUtils.expandClickRegion(_$_findCachedViewById(R.id.et_search_kw), 0, 0, (int) UIUtils.dip2Px(getContext(), 40.0f), 0);
        ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).hideTextAction();
        AppCompatEditText appCompatEditText9 = this.H;
        if (appCompatEditText9 != null) {
            parent = appCompatEditText9.getParent();
        } else {
            parent = null;
        }
        if ((parent instanceof View) && (view4 = (View) parent) != null) {
            view4.setFocusable(true);
        }
        AppCompatEditText appCompatEditText10 = this.H;
        if (appCompatEditText10 != null) {
            parent2 = appCompatEditText10.getParent();
        } else {
            parent2 = null;
        }
        if ((parent2 instanceof View) && (view3 = (View) parent2) != null) {
            view3.setFocusableInTouchMode(true);
        }
        DuxTextView duxTextView = this.I;
        if (duxTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(duxTextView, new ACListenerS57S0100000_20(this, 115));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.btn_clear), new ACListenerS40S0100000_2(this, 2265));
        this.C.LIZJ();
        Bundle arguments2 = getArguments();
        if (arguments2 == null || arguments2.getBoolean("open_keyboard_auto", true)) {
            C1220130hkO.LJ(1, this.H);
        }
        Bundle arguments3 = getArguments();
        if (arguments3 != null && arguments3.containsKey("top_space")) {
            uV(_$_findCachedViewById(R.id._00y_res_0x7f0aafb6), new ALambdaS922S0100000_38(this, 502));
        }
        Bundle arguments4 = getArguments();
        if (arguments4 != null && arguments4.containsKey("familiar_page_top_bar_space")) {
            uV(_$_findCachedViewById(R.id.h_8_res_0x7f0a391e), new ALambdaS922S0100000_38(this, 495));
        }
        Bundle arguments5 = getArguments();
        if (arguments5 != null && arguments5.containsKey("bottom_space") && (view_$_findCachedViewById = _$_findCachedViewById(R.id.bottom_space)) != null) {
            uV(view_$_findCachedViewById, new ALambdaS922S0100000_38(this, 496));
        }
        FamiliarFriendSearchViewModel familiarFriendSearchViewModelXV = xV();
        InterfaceC194781112i scene = this.C;
        familiarFriendSearchViewModelXV.getClass();
        Intrinsics.checkNotNullParameter(scene, "scene");
        familiarFriendSearchViewModelXV.b = scene;
        NextLiveData<C194777112e> nextLiveData8 = xV().c;
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        C194776112d.LIZLLL(nextLiveData8, viewLifecycleOwner, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$12
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((C194777112e) obj2).LIZ;
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$13
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return ((C194777112e) obj2).LJIIJ;
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$14
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C194777112e) obj2).LJ);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$15
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C194777112e) obj2).LJFF);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$16
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C194777112e) obj2).LJI);
            }
        }, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$17
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C194777112e) obj2).LJII);
            }
        }, new Function6<String, List<? extends IMUser>, Boolean, Boolean, Boolean, Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$18
            {
                super(6);
            }

            @Override // kotlin.jvm.functions.Function6
            public /* bridge */ /* synthetic */ Unit invoke(String str2, List<? extends IMUser> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4) {
                Object objLastOrNull;
                boolean z;
                C194773112a value;
                List<IMUser> listPlus;
                NextLiveData<Boolean> nextLiveData9;
                RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel4;
                String keyWord = str2;
                List<? extends IMUser> searchResult = list;
                boolean zBooleanValue = bool.booleanValue();
                boolean zBooleanValue2 = bool2.booleanValue();
                boolean zBooleanValue3 = bool3.booleanValue();
                bool4.booleanValue();
                Intrinsics.checkNotNullParameter(keyWord, "keyWord");
                Intrinsics.checkNotNullParameter(searchResult, "searchResult");
                if (keyWord.length() == 0) {
                    this.this$0.C.LIZJ();
                    C1298140jmD c1298140jmD2 = this.this$0.f;
                    if (c1298140jmD2 != null && (nextLiveData9 = c1298140jmD2.c) != null && Intrinsics.areEqual(nextLiveData9.getValue(), Boolean.TRUE) && (rawFamiliarFriendsViewModel4 = this.this$0.d) != null) {
                        rawFamiliarFriendsViewModel4.yl1(ShownDataType.SHOWN_DATA_TYPE_PREPARE_TO_SEARCH);
                    }
                } else if (Intrinsics.areEqual(((RecyclerView) this.this$0._$_findCachedViewById(R.id.recycler_view)).getAdapter(), this.this$0.wV())) {
                    this.this$0.BV().resetLoadMoreState();
                } else {
                    if (!zBooleanValue) {
                        this.this$0.BV().D.clear();
                    }
                    FriendsSearchAdapter friendsSearchAdapterBV = this.this$0.BV();
                    friendsSearchAdapterBV.getClass();
                    friendsSearchAdapterBV.B = keyWord;
                    C194777112e value2 = this.this$0.xV().c.getValue();
                    if (value2 != null) {
                        RawFamiliarFriendsFragment rawFamiliarFriendsFragment = this.this$0;
                        FriendsSearchAdapter friendsSearchAdapterBV2 = rawFamiliarFriendsFragment.BV();
                        rawFamiliarFriendsFragment.xV().getClass();
                        if (value2.LJIIJ.isEmpty()) {
                            listPlus = value2.LJIIJ;
                        } else {
                            listPlus = CollectionsKt___CollectionsKt.plus((Collection) CollectionsKt__CollectionsJVMKt.listOf(new C550520Lbj(value2.LIZ)), (Iterable) value2.LJIIJ);
                        }
                        friendsSearchAdapterBV2.setData(listPlus);
                    }
                    List<T> list2 = this.this$0.BV().mItems;
                    C550520Lbj c550520Lbj = null;
                    if (list2 != 0) {
                        objLastOrNull = CollectionsKt___CollectionsKt.lastOrNull((List<? extends Object>) list2);
                    } else {
                        objLastOrNull = null;
                    }
                    if (objLastOrNull instanceof C550520Lbj) {
                        c550520Lbj = (C550520Lbj) objLastOrNull;
                    }
                    FriendsSearchAdapter friendsSearchAdapterBV3 = this.this$0.BV();
                    if (c550520Lbj != null && c550520Lbj.LIZJ) {
                        z = true;
                    } else {
                        z = false;
                    }
                    friendsSearchAdapterBV3.setShowFooter(!z);
                    if (!searchResult.isEmpty() || ((value = this.this$0.xV().d.getValue()) != null && value.LIZ == 1)) {
                        ((DmtStatusView) this.this$0._$_findCachedViewById(R.id.uje)).reset();
                    } else {
                        FriendsSearchAdapter.GeneralSearchViewHolder generalSearchViewHolder2 = this.this$0.v;
                        if (generalSearchViewHolder2 != null) {
                            generalSearchViewHolder2.h2(new C550520Lbj(keyWord));
                        }
                        ((DmtStatusView) this.this$0._$_findCachedViewById(R.id.uje)).showEmpty();
                    }
                    if (!zBooleanValue && !zBooleanValue2) {
                        RawFamiliarFriendsFragment rawFamiliarFriendsFragment2 = this.this$0;
                        int size = searchResult.size();
                        rawFamiliarFriendsFragment2.getClass();
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        rawFamiliarFriendsFragment2.C.LIZLLL();
                        eventMapBuilderNewBuilder.appendParam("enter_from", "familiar_search_result");
                        eventMapBuilderNewBuilder.appendParam("search_keyword", keyWord);
                        eventMapBuilderNewBuilder.appendParam("result_num", size);
                        eventMapBuilderNewBuilder.appendParam("is_local_search", !zBooleanValue3 ? 1 : 0);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("familiar_search_result_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "mobFriendSearchResult", "(Ljava/lang/String;IZ)V", "0");
                    }
                    RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel5 = this.this$0.d;
                    if (rawFamiliarFriendsViewModel5 != null) {
                        rawFamiliarFriendsViewModel5.yl1(ShownDataType.SHOWN_DATA_TYPE_SEARCHING);
                    }
                }
                return Unit.INSTANCE;
            }
        });
        NextLiveData<C194777112e> nextLiveData9 = xV().c;
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        C194776112d.LIZJ(nextLiveData9, viewLifecycleOwner2, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$19
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C194777112e) obj2).LIZJ);
            }
        }, new ALambdaS922S0100000_38(this, 497));
        xV().d.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, 498)));
        BV().o = new InterfaceC1512505pI() { // from class: X.112X
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                FamiliarFriendSearchViewModel familiarFriendSearchViewModelXV2 = this.a.xV();
                C112Y searchIMUserManager = this.a.L;
                familiarFriendSearchViewModelXV2.getClass();
                Intrinsics.checkNotNullParameter(searchIMUserManager, "searchIMUserManager");
                RelationLog.i("familiar_friends_search", "loadMore");
                C194777112e value = familiarFriendSearchViewModelXV2.c.getValue();
                if (value != null) {
                    if (value.LIZLLL) {
                        familiarFriendSearchViewModelXV2.el1(searchIMUserManager, value.LJIIJ, true);
                    } else {
                        FamiliarFriendSearchViewModel.dl1(familiarFriendSearchViewModelXV2, searchIMUserManager, value.LJIIJ, true, 4);
                    }
                }
            }
        };
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel4 = this.d;
        if (rawFamiliarFriendsViewModel4 != null && (nextLiveData3 = rawFamiliarFriendsViewModel4.h) != null) {
            LifecycleOwner viewLifecycleOwner3 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner3, "getViewLifecycleOwner(...)");
            C194776112d.LIZJ(nextLiveData3, viewLifecycleOwner3, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$23
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C112T) obj2).LIZLLL;
                }
            }, new ALambdaS922S0100000_38(this, 499));
        }
        NextLiveData<C194777112e> nextLiveData10 = xV().c;
        LifecycleOwner viewLifecycleOwner4 = getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner4, "getViewLifecycleOwner(...)");
        C194776112d.LIZJ(nextLiveData10, viewLifecycleOwner4, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment$initSearchList$25
            @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
            public Object get(Object obj2) {
                return Boolean.valueOf(((C194777112e) obj2).LJIIIIZZ);
            }
        }, new ALambdaS922S0100000_38(this, LivePhotoEditExperiments.DEFAULT));
        this.w.debounce(200L, TimeUnit.MILLISECONDS, AndroidSchedulers.mainThread()).distinctUntilChanged().subscribe(new AConsumerS115S0100000_28((Function1) new ALambdaS922S0100000_38(this, 501), 47));
        if (Intrinsics.areEqual(this.C.LIZIZ(), "homepage_friends_tab_friends_list") || Intrinsics.areEqual(this.C.LIZIZ(), "add_friends_friends_list")) {
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.sv9);
            if (view_$_findCachedViewById2 != null) {
                layoutParams = view_$_findCachedViewById2.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.topMargin = UnitUtils.dp2px(12.0d);
            }
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel5 = this.d;
        if (rawFamiliarFriendsViewModel5 != null && (nextLiveData2 = rawFamiliarFriendsViewModel5.h) != null) {
            LifecycleOwner viewLifecycleOwner5 = getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner5, "getViewLifecycleOwner(...)");
            C194776112d.LIZJ(nextLiveData2, viewLifecycleOwner5, new PropertyReference1Impl() { // from class: com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment.onViewCreated.10
                @Override // kotlin.jvm.internal.PropertyReference1Impl, kotlin.reflect.KProperty1
                public Object get(Object obj2) {
                    return ((C112T) obj2).LIZ;
                }
            }, new ALambdaS922S0100000_38(this, 503));
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel6 = this.d;
        if (rawFamiliarFriendsViewModel6 != null) {
            rawFamiliarFriendsViewModel6.tl1(AFLambdaS396S0000000_38.get$arr$(229));
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel7 = this.j;
        if (rawFamiliarFriendsViewModel7 != null) {
            C112U value = rawFamiliarFriendsViewModel7.f10270m.getValue();
            if (value == null) {
                value = new C112U(i3);
            }
            RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel8 = this.d;
            if (rawFamiliarFriendsViewModel8 != null) {
                rawFamiliarFriendsViewModel8.sl1(new ALambdaS922S0100000_38(value, BuildConfig.VERSION_CODE));
            }
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel9 = this.d;
        if (rawFamiliarFriendsViewModel9 != null && (nextLiveData = rawFamiliarFriendsViewModel9.f10270m) != null) {
            nextLiveData.observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, 506)));
        }
        if (!this.E) {
            C19353610gt.LIZJ("friend_list").LJIIZILJ();
            refresh();
            MateListGuideVM mateListGuideVM = this.g;
            if (mateListGuideVM != null) {
                mateListGuideVM.cl1();
            }
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel10 = this.d;
        if (rawFamiliarFriendsViewModel10 != null) {
            i = rawFamiliarFriendsViewModel10.o;
        } else {
            i = 0;
        }
        IUserService iUserService = C556160Lkp.LIZ;
        iUserService.LJJIIJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 216)), this.P);
        if (!this.f10264t.isMutualData()) {
            iUserService.LJII(C08CP.LIZ(new ALambdaS904S0100000_20(this, 217)), this.Q);
        }
        iUserService.LJIIZILJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 218)), this.R);
        iUserService.LJJJ(C08CP.LIZ(new ALambdaS904S0100000_20(this, 219)), this.S);
        if (!this.f10264t.isMutualData()) {
            iUserService.LJFF(C08CP.LIZ(new ALambdaS904S0100000_20(this, 220)), this.T);
        }
        ((InterfaceC19299710Vs) this.z.getValue()).fT0().observe(getViewLifecycleOwner(), new C1309204xb(new ALambdaS922S0100000_38(this, 507)));
        Bundle arguments6 = getArguments();
        if (arguments6 != null && arguments6.getInt("familiar_friends_page_type") == 0) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_familiar");
            if (i <= 0) {
                i4 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("bar_type", i4);
            Bundle arguments7 = getArguments();
            if (arguments7 != null) {
                i2 = arguments7.getInt("friends_count", 0);
            } else {
                i2 = 0;
            }
            eventMapBuilderNewBuilder.appendParam("friends_num", i2);
            eventMapBuilderNewBuilder.appendParam("new_friends_num", RangesKt___RangesKt.coerceAtLeast(i, 0));
            Bundle arguments8 = getArguments();
            if (arguments8 != null && arguments8.getString("enter_method") != null) {
                Bundle arguments9 = getArguments();
                if (arguments9 != null) {
                    string = arguments9.getString("enter_method");
                }
                eventMapBuilderNewBuilder.appendParam("enter_method", string);
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_friends_list", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFamiliarFriendsFragment", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "0");
        }
        if (this.C.LJII()) {
            FeedCreateStatisticsHelper.LIZLLL(this, "onViewCreated");
        }
        if (C19353610gt.LIZJ("friend_list").isValid()) {
            try {
                final ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(viewTreeObserver, new ViewTreeObserver.OnPreDrawListener() { // from class: X.112Z
                    @Override // android.view.ViewTreeObserver.OnPreDrawListener
                    public final boolean onPreDraw() {
                        if (viewTreeObserver.isAlive()) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnPreDrawListener(viewTreeObserver, this);
                        }
                        C19353610gt.LIZJ("friend_list").LIZLLL();
                        OnPreDrawLancet.cancelCount = 0;
                        return true;
                    }
                });
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fri.ui.raw9", "obsfirdra", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel;
        int i;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (this.C.LJII()) {
            FeedCreateStatisticsHelper.LJ(this, "onCreateView");
        }
        FamiliarTabService familiarTabService = FamiliarTabService.INSTANCE;
        IFamiliarCachePreloadService iFamiliarCachePreloadServiceCachePreloadService = familiarTabService.cachePreloadService();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        this.x = iFamiliarCachePreloadServiceCachePreloadService.LJIIIZ(R.layout.__res_0x7f0d1304, contextRequireContext);
        if (Intrinsics.areEqual(this.C, C194791112s.LIZ)) {
            View view = this.x;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                view = null;
            }
            view.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(requireContext(), R.color.BGPrimary));
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel2 = (RawFamiliarFriendsViewModel) ViewModelProviders.of(this).get(RawFamiliarFriendsViewModel.class);
        InterfaceC194781112i interfaceC194781112i = this.C;
        rawFamiliarFriendsViewModel2.getClass();
        Intrinsics.checkNotNullParameter(interfaceC194781112i, "<set-?>");
        rawFamiliarFriendsViewModel2.q = interfaceC194781112i;
        rawFamiliarFriendsViewModel2.D = true;
        OldFriendListMode oldFriendListMode = this.f10264t;
        Intrinsics.checkNotNullParameter(oldFriendListMode, "<set-?>");
        rawFamiliarFriendsViewModel2.f10269J = oldFriendListMode;
        Bundle arguments = getArguments();
        if (arguments != null) {
            rawFamiliarFriendsViewModel2.o = arguments.getInt("bundle_recommend_count", 0);
            RelationService.INSTANCE.recUserLegacyService().LIZ();
            String strLIZJ = C818920Vxf.LIZ.LIZJ();
            Intrinsics.checkNotNullParameter(strLIZJ, "<set-?>");
            rawFamiliarFriendsViewModel2.p = strLIZJ;
        }
        this.d = rawFamiliarFriendsViewModel2;
        C1796706u2.a.getClass();
        if (C1796706u2.b.containsKey(RawFamiliarFriendsViewModel.class.getCanonicalName())) {
            rawFamiliarFriendsViewModel = (RawFamiliarFriendsViewModel) C1796706u2.a.LIZ(RawFamiliarFriendsViewModel.class);
        } else {
            rawFamiliarFriendsViewModel = null;
        }
        this.j = rawFamiliarFriendsViewModel;
        RawFriendListViewModel rawFriendListViewModel = (RawFriendListViewModel) ViewModelProviders.of(this).get(RawFriendListViewModel.class);
        RelationService.INSTANCE.recUserLegacyService().LIZ();
        String strLIZJ2 = C818920Vxf.LIZ.LIZJ();
        rawFriendListViewModel.getClass();
        Intrinsics.checkNotNullParameter(strLIZJ2, "<set-?>");
        rawFriendListViewModel.bl1(AFLambdaS377S0000000_19.get$arr$(348));
        this.e = rawFriendListViewModel;
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.f = (C1298140jmD) ViewModelProviders.of(activity).get(C1298140jmD.class);
        }
        if (MateEnableExperiment.LIZ() && ABManager.getInstance().getBooleanValue(true, "mate_guide_for_familiar_friends_exp", 31744, false)) {
            MateListGuideVM mateListGuideVMLIZ = C0FFI.LIZ(this);
            if (mateListGuideVMLIZ != null) {
                mateListGuideVMLIZ.al1("list_mutual", "mutual_list");
            } else {
                mateListGuideVMLIZ = null;
            }
            this.g = mateListGuideVMLIZ;
            this.h = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new RawFamiliarFriendsFragment$initVM$5(this, null), 2, null);
        }
        RawFamiliarFriendsViewModel rawFamiliarFriendsViewModel3 = this.d;
        if (rawFamiliarFriendsViewModel3 != null && (i = rawFamiliarFriendsViewModel3.o) > 0) {
            familiarTabService.getRecommendDotHelper().LIZIZ(i, "");
        }
        if (this.C.LJII()) {
            FeedCreateStatisticsHelper.LIZLLL(this, "onCreateView");
        }
        View view2 = this.x;
        if (view2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rootView");
            return null;
        }
        return view2;
    }

    @Override // X.InterfaceC19405510pG
    public final void jc(User user, View itemView, View parentView, boolean z) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        this.u = null;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        C10WC c10wc = new C10WC(user, this, context, parentView, z);
        this.u = c10wc;
        c10wc.show();
    }
}
