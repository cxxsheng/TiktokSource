package com.ss.android.ugc.aweme.profile.tab.ui;

import X.AbstractC19287710Rc;
import X.AbstractC2244771Cmm;
import X.C098S;
import X.C0MCA;
import X.C0XZV;
import X.C1005390cA2;
import X.C1050920dLT;
import X.C10HR;
import X.C10JW;
import X.C10O2;
import X.C10O8;
import X.C10OO;
import X.C10OP;
import X.C10OQ;
import X.C10OS;
import X.C10OU;
import X.C10P5;
import X.C10QY;
import X.C10RV;
import X.C10UV;
import X.C1214150hak;
import X.C14HE;
import X.C19269310Ka;
import X.C19269810Kf;
import X.C19274310Ly;
import X.C19279710Oa;
import X.C19279810Ob;
import X.C19280210Of;
import X.C19281310Oq;
import X.C19282610Pd;
import X.C19286210Qn;
import X.C19287610Rb;
import X.C19288310Ri;
import X.C19290610Sf;
import X.C19290810Sh;
import X.C19294910Tw;
import X.C19295510Uc;
import X.C2244751Cmk;
import X.C2401111IsM;
import X.C783810Ui8;
import X.C920003bv;
import X.C984150bbm;
import X.InterfaceC19280110Oe;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.activity.result.ActivityResultCaller;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.commerce.base.view.OneShotPreDrawListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.google.android.material.tabs.TabLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.collection.CollectCategoryViewModel;
import com.ss.android.ugc.aweme.collection.ProfileIndividualCollectionActivity;
import com.ss.android.ugc.aweme.experiment.ProfileDarkBgExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.nearby.ImpressionData;
import com.ss.android.ugc.aweme.profile.api.CollectionType;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotBusiness;
import com.ss.android.ugc.aweme.profile.dot.ProfileDotManager;
import com.ss.android.ugc.aweme.profile.experiment.ProfileEmptyStatusUIOptExp;
import com.ss.android.ugc.aweme.profile.experiment.ProfileNetworkErrorUIOptExp;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.titlebar.moles.MoleQuickTop;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.subtab.CollectSubTabScrollView;
import com.ss.android.ugc.aweme.profile.subtab.FlexibleSpacingTabLayout;
import com.ss.android.ugc.aweme.profile.subtab.ProfileSubTabLayout;
import com.ss.android.ugc.aweme.profile.subtab.SubTabItemDataWrapper;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab.lynx.AnnieXTabView;
import com.ss.android.ugc.aweme.profile.tab.lynx.HunterTabView;
import com.ss.android.ugc.aweme.profile.tab.lynx.LynxTabBulletView;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.CollectDotDataCenter;
import com.ss.android.ugc.aweme.profile.tab2.collect_tab.component.CollectParentTabComponent;
import com.ss.android.ugc.aweme.profile.ui.core.UserPandaFragment;
import com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener;
import com.ss.android.ugc.aweme.setting.CommonThemeServiceImpl;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS451S0000000_38;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.ALambdaS975S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes33.dex */
public class CollectTabParentFragment extends AbstractC19287710Rc implements IProfileTabVisibleListener, TabLayout.OnTabSelectedListener, C10OU {
    public View A;
    public ProfileSubTabLayout B;
    public CollectSubTabScrollView C;
    public C10OO D;
    public boolean E;
    public String F;
    public List<C19269810Kf> G;
    public DmtStatusView H;
    public String I;

    /* renamed from: J, reason: collision with root package name */
    public String f11855J;
    public boolean K;
    public C10UV M;
    public Boolean N;
    public final Map<CollectionType, Boolean> P;
    public final Map<CollectionType, Boolean> Q;
    public final Lazy R;
    public final C19279810Ob S;
    public final C19279710Oa T;

    /* renamed from: m, reason: collision with root package name */
    public boolean f11857m;
    public C10P5 o;
    public boolean q;

    /* renamed from: t, reason: collision with root package name */
    public boolean f11858t;
    public boolean w;
    public TabLayout.Tab x;
    public View y;
    public ViewGroup z;
    public final C2244751Cmk l = new C2244751Cmk(new AbstractC2244771Cmm() { // from class: X.1Cmn
        @Override // X.AbstractC2244771Cmm
        public final void LIZ(Fragment fragment) {
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            CollectParentTabComponent collectParentTabComponent = new CollectParentTabComponent();
            AbstractC2244771Cmm.LIZIZ(InterfaceC2244791Cmo.class, collectParentTabComponent, fragment);
            LIZJ(collectParentTabComponent);
        }
    });
    public boolean n = true;
    public final Lazy p = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 602));
    public boolean r = true;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 600));
    public final CompositeDisposable u = new CompositeDisposable();
    public final Bundle v = new Bundle();
    public boolean L = true;

    /* renamed from: O, reason: collision with root package name */
    public final HashSet<Integer> f11856O = new HashSet<>();

    @Override // X.InterfaceC19282210Oz
    public final void LJIILLIIL() {
    }

    @Override // X.InterfaceC19282210Oz
    public final boolean LJJJZ() {
        return false;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLLLZLL() {
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/profile/tab/ui/CollectTabParentFragment";
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CollectTabParentFragment";
    }

    @Override // X.AbstractC19287710Rc
    public final boolean isEmpty() {
        return false;
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabReselected(TabLayout.Tab tab) {
    }

    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    public final void onTabUnselected(TabLayout.Tab tab) {
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void xv(C19286210Qn c19286210Qn) {
    }

    @Override // X.InterfaceC1324000kRv
    public final View LJJI() {
        return this.C;
    }

    @Override // X.C10OU
    public final void C9() {
        JV().LJII();
    }

    public final C10OQ JV() {
        return (C10OQ) this.p.getValue();
    }

    public final C19290610Sf KV() {
        if (this.f11857m) {
            return C19287610Rb.LIZJ(this);
        }
        return C19288310Ri.LIZ(this);
    }

    public final C783810Ui8 HV() {
        if (C19295510Uc.LIZIZ(this)) {
            return (C783810Ui8) new ViewModelProvider(this).get(C783810Ui8.class);
        }
        return null;
    }

    public final boolean OV() {
        if ((getActivity() instanceof ProfileIndividualCollectionActivity) && C19274310Ly.LIZ()) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void cN() {
        MutableLiveData<Integer> mutableLiveData;
        C783810Ui8 c783810Ui8HV = HV();
        if (c783810Ui8HV != null && (mutableLiveData = c783810Ui8HV.a) != null) {
            mutableLiveData.setValue(1);
        }
    }

    public final void resetView() {
        CollectSubTabScrollView collectSubTabScrollView = this.C;
        if (collectSubTabScrollView != null) {
            collectSubTabScrollView.scrollTo(0, 0);
        }
        ViewGroup viewGroup = this.z;
        if (viewGroup != null) {
            viewGroup.setVisibility(0);
        }
        ProfileSubTabLayout profileSubTabLayout = this.B;
        if (profileSubTabLayout != null) {
            profileSubTabLayout.setVisibility(0);
        }
        DmtStatusView dmtStatusView = this.H;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
    }

    public final boolean IV() {
        C19290810Sh c19290810ShLIZIZ = C19287610Rb.LIZIZ(this);
        if (c19290810ShLIZIZ != null && C098S.LIZIZ(Boolean.valueOf(c19290810ShLIZIZ.a.LJJI())) && (getActivity() instanceof IMainActivity)) {
            return true;
        }
        return false;
    }

    public final void RV() {
        CollectCategoryViewModel collectCategoryViewModel = (CollectCategoryViewModel) this.s.getValue();
        String str = this.I;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = this.f11855J;
        if (str3 != null) {
            str2 = str3;
        }
        C10O8 c10o8 = new C10O8();
        c10o8.LIZ = new ALambdaS922S0100000_38(this, 725);
        c10o8.LIZIZ = new ALambdaS922S0100000_38(this, 726);
        collectCategoryViewModel.Yk1(this, str, str2, c10o8);
    }

    @Override // X.AbstractC19287710Rc, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        this.u.clear();
        EventBus.getDefault().unregister(this);
        CollectSubTabScrollView collectSubTabScrollView = this.C;
        if (collectSubTabScrollView != null) {
            collectSubTabScrollView.setScrollCallback(null);
        }
        JV().LJII = null;
        C2244751Cmk c2244751Cmk = this.l;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_DESTROY, null, null);
        }
        ProfileDotManager profileDotManager = ProfileDotManager.a;
        profileDotManager.LJJII("collect_follow_folder", ProfileDotBusiness.COLLECT_TAB, this.S);
        profileDotManager.LJJII("collect_compilation", ProfileDotBusiness.COMPILATION_TAB, this.T);
        super.onDestroy();
    }

    public final void TV() {
        C10OP<?> c10op;
        MutableLiveData<List<SubTabItemDataWrapper>> mutableLiveData;
        List<SubTabItemDataWrapper> value;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        TabLayout.Tab tabAt;
        View customView;
        ProfileSubTabLayout profileSubTabLayout = this.B;
        if (profileSubTabLayout != null) {
            AFLambdaS451S0000000_38 action = AFLambdaS451S0000000_38.get$arr$(9);
            Intrinsics.checkNotNullParameter(action, "action");
            if (profileSubTabLayout.e && (c10op = profileSubTabLayout.a) != null && (mutableLiveData = c10op.LIZJ) != null && (value = mutableLiveData.getValue()) != null) {
                int i = 0;
                for (Object obj : value) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    FlexibleSpacingTabLayout flexibleSpacingTabLayout = profileSubTabLayout.o;
                    if (flexibleSpacingTabLayout != null && (tabAt = flexibleSpacingTabLayout.getTabAt(i)) != null && (customView = tabAt.getCustomView()) != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.nmu);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    action.invoke(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, obj);
                    i = i2;
                }
            }
        }
    }

    public final void showEmpty() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showEmpty isMyself=");
        sb.append(this.f11857m);
        sb.append(" uid=");
        sb.append(this.I);
        sb.append(" secUid=");
        sb.append(this.f11855J);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.z;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ProfileSubTabLayout profileSubTabLayout = this.B;
        if (profileSubTabLayout != null) {
            profileSubTabLayout.setVisibility(8);
        }
        DmtStatusView dmtStatusView = this.H;
        if (dmtStatusView != null) {
            dmtStatusView.showEmpty();
        }
    }

    public final void showLoading() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showLoading isMyself=");
        sb.append(this.f11857m);
        sb.append(" uid=");
        sb.append(this.I);
        sb.append(" secUid=");
        sb.append(this.f11855J);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        ViewGroup viewGroup = this.z;
        if (viewGroup != null) {
            viewGroup.setVisibility(8);
        }
        ProfileSubTabLayout profileSubTabLayout = this.B;
        if (profileSubTabLayout != null) {
            profileSubTabLayout.setVisibility(8);
        }
        DmtStatusView dmtStatusView = this.H;
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
    }

    public CollectTabParentFragment() {
        CollectionType collectionType = CollectionType.FavoriteFollowedCollectionType;
        Boolean bool = Boolean.FALSE;
        CollectionType collectionType2 = CollectionType.MixCollectionType;
        this.P = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(collectionType, bool), TuplesKt.to(collectionType2, bool));
        this.Q = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(collectionType, bool), TuplesKt.to(collectionType2, bool));
        this.R = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 603));
        this.S = new C19279810Ob(this);
        this.T = new C19279710Oa(this);
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe, X.C10OS
    public final void clearData() {
        boolean z;
        FragmentTransaction fragmentTransactionBeginTransaction;
        C10OQ c10oqJV = JV();
        FragmentManager fragmentManager = c10oqJV.LJII;
        if (fragmentManager != null && fragmentManager.isDestroyed()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            FragmentManager fragmentManager2 = c10oqJV.LJII;
            if (fragmentManager2 != null) {
                fragmentManager2.executePendingTransactions();
            }
            FragmentManager fragmentManager3 = c10oqJV.LJII;
            if (fragmentManager3 != null) {
                fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
            } else {
                fragmentTransactionBeginTransaction = null;
            }
            List<SubTabItemDataWrapper> value = c10oqJV.LIZJ.getValue();
            if (value != null) {
                Iterator<T> it = value.iterator();
                while (it.hasNext()) {
                    Object obj = ((SubTabItemDataWrapper) it.next()).LIZIZ;
                    if ((obj instanceof Fragment) && fragmentTransactionBeginTransaction != null) {
                        fragmentTransactionBeginTransaction.remove((Fragment) obj);
                    }
                }
            }
            if (fragmentTransactionBeginTransaction != null) {
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
            }
        }
        C10OQ c10oqJV2 = JV();
        FragmentManager fragmentManager4 = c10oqJV2.LJII;
        if (fragmentManager4 != null) {
            Intrinsics.checkNotNull(fragmentManager4);
            for (ActivityResultCaller activityResultCaller : fragmentManager4.getFragments()) {
                if (activityResultCaller instanceof C10OS) {
                    ((C10OS) activityResultCaller).clearData();
                }
            }
            c10oqJV2.LIZJ();
            c10oqJV2.LJ = null;
            c10oqJV2.LIZJ.setValue(null);
            c10oqJV2.LJIIIIZZ.clear();
        }
        this.q = true;
        this.L = true;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clearData isMyself=");
        sb.append(this.f11857m);
        sb.append(" uid=");
        sb.append(this.I);
        sb.append(" secUid=");
        sb.append(this.f11855J);
        C10JW.LIZIZ(StringBuilderCache.release(sb));
        resetView();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void h9(C1050920dLT c1050920dLT) {
        clearData();
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void i1(boolean z) {
        MutableLiveData<Integer> mutableLiveData;
        C783810Ui8 c783810Ui8HV = HV();
        if (c783810Ui8HV != null && (mutableLiveData = c783810Ui8HV.a) != null) {
            mutableLiveData.setValue(1);
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ProfileSubTabLayout profileSubTabLayout = this.B;
        if (profileSubTabLayout != null) {
            OneShotPreDrawListener.Companion.add(profileSubTabLayout, new ALambdaS563S0200000_38(profileSubTabLayout, this, 85));
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        C2244751Cmk c2244751Cmk = this.l;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZJ(this, this, null);
        }
        C2244751Cmk c2244751Cmk2 = this.l;
        if (c2244751Cmk2 != null) {
            c2244751Cmk2.LIZ(TabPageState.ON_CREATE, bundle, null);
        }
    }

    @Subscribe
    public void onNeedScrollToTop(C10QY event) {
        CollectSubTabScrollView collectSubTabScrollView;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ && (collectSubTabScrollView = this.C) != null) {
            collectSubTabScrollView.scrollTo(0, collectSubTabScrollView.f);
        }
    }

    public final void NV(CollectionType collectionType) {
        int iIntValue;
        ProfileSubTabLayout profileSubTabLayout;
        TabLayout.Tab tabLIZIZ;
        View customView;
        DuxBadgeView duxBadgeView;
        Integer numLJI = JV().LJI(collectionType);
        if (numLJI != null) {
            iIntValue = numLJI.intValue();
        } else {
            iIntValue = -1;
        }
        ProfileSubTabLayout profileSubTabLayout2 = this.B;
        if (profileSubTabLayout2 != null && iIntValue >= 0 && iIntValue < profileSubTabLayout2.getTabCount() && (profileSubTabLayout = this.B) != null && (tabLIZIZ = profileSubTabLayout.LIZIZ(iIntValue)) != null && (customView = tabLIZIZ.getCustomView()) != null && (duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1g)) != null) {
            duxBadgeView.hide();
        }
    }

    @Subscribe
    public void changeTabEvent(C0MCA event) {
        C10OS c10os;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.f11857m) {
            int clientType = event.LIZ.getClientType();
            JV().LJ(clientType);
            SubTabItemDataWrapper subTabItemDataWrapperLIZ = JV().LIZ(clientType);
            if (subTabItemDataWrapperLIZ != null && (c10os = subTabItemDataWrapperLIZ.LIZIZ) != null) {
                c10os.yf();
            }
            ProfileSubTabLayout profileSubTabLayout = this.B;
            if (profileSubTabLayout != null) {
                profileSubTabLayout.setTabSelected(clientType);
            }
        }
    }

    public final boolean PV(CollectionType collectionType) {
        Integer numLJI;
        int iIntValue;
        ProfileSubTabLayout profileSubTabLayout;
        ProfileSubTabLayout profileSubTabLayout2;
        TabLayout.Tab tabLIZIZ;
        View customView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        boolean z = true;
        Boolean boolValueOf = null;
        if (collectionType != CollectionType.UnSupport && this.B != null && (numLJI = JV().LJI(collectionType)) != null && (iIntValue = numLJI.intValue()) >= 0 && (profileSubTabLayout = this.B) != null && iIntValue < profileSubTabLayout.getTabCount() && (profileSubTabLayout2 = this.B) != null && (tabLIZIZ = profileSubTabLayout2.LIZIZ(iIntValue)) != null && (customView = tabLIZIZ.getCustomView()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(customView, R.id.f1g)) != null) {
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() != 0) {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        return C098S.LIZIZ(boolValueOf);
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void W(User user) {
        String uid;
        String secUid;
        String uid2;
        InterfaceC19280110Oe interfaceC19280110Oe;
        Bundle bundle = this.v;
        String secUid2 = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        bundle.putString("uid", uid);
        Bundle bundle2 = this.v;
        if (user != null) {
            secUid = user.getSecUid();
        } else {
            secUid = null;
        }
        bundle2.putString("sec_user_id", secUid);
        if (user != null) {
            uid2 = user.getUid();
        } else {
            uid2 = null;
        }
        this.I = uid2;
        Bundle bundle3 = this.v;
        String str = "";
        if (uid2 == null) {
            uid2 = "";
        }
        bundle3.putString("uid", uid2);
        if (user != null) {
            secUid2 = user.getSecUid();
        }
        this.f11855J = secUid2;
        Bundle bundle4 = this.v;
        if (secUid2 != null) {
            str = secUid2;
        }
        bundle4.putString("sec_user_id", str);
        C10P5 c10p5 = this.o;
        if (c10p5 != null) {
            c10p5.LIZIZ = user;
        }
        Iterator it = CollectionsKt___CollectionsKt.filterNotNull(((LinkedHashMap) JV().LIZLLL).values()).iterator();
        while (it.hasNext()) {
            C10OS c10os = ((SubTabItemDataWrapper) it.next()).LIZIZ;
            if ((c10os instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10os) != null) {
                interfaceC19280110Oe.W(user);
            }
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void setAweme(Aweme aweme) {
        String aid;
        String aid2;
        InterfaceC19280110Oe interfaceC19280110Oe;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectFragmentV2 set Aweme, aid = ");
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        sb.append(aid);
        StringBuilderCache.release(sb);
        C10OQ c10oqJV = JV();
        Iterator it = CollectionsKt___CollectionsKt.filterNotNull(((LinkedHashMap) c10oqJV.LIZLLL).values()).iterator();
        while (it.hasNext()) {
            C10OS c10os = ((SubTabItemDataWrapper) it.next()).LIZIZ;
            if ((c10os instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10os) != null) {
                interfaceC19280110Oe.setAweme(aweme);
            }
        }
        for (SubTabItemDataWrapper subTabItemDataWrapper : ((LinkedHashMap) c10oqJV.LIZLLL).values()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("SubTabManager Set Aweme, tabName = ");
            sb2.append(subTabItemDataWrapper.LIZ().LIZIZ);
            sb2.append(", aid = ");
            if (aweme == null || (aid2 = aweme.getAid()) == null) {
                aid2 = "";
            }
            sb2.append(aid2);
            StringBuilderCache.release(sb2);
            C10OS c10os2 = subTabItemDataWrapper.LIZIZ;
            if (c10os2 != null) {
                c10os2.LJIJJ(aweme);
            }
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void zV(Boolean bool) {
        List<Fragment> fragments;
        C10OS c10os;
        View viewLJJLIIIJJIZ;
        Fragment fragment;
        bool.booleanValue();
        C10OQ c10oqJV = JV();
        FragmentManager fragmentManager = c10oqJV.LJII;
        if (fragmentManager != null && (fragments = fragmentManager.getFragments()) != null && !fragments.isEmpty()) {
            int size = fragments.size();
            for (int i = 0; i < size; i++) {
                if (!Intrinsics.areEqual(fragments.get(i), c10oqJV.LJ) || ((fragment = c10oqJV.LJ) != null && fragment.isHidden())) {
                    ActivityResultCaller activityResultCaller = fragments.get(i);
                    if ((activityResultCaller instanceof C10OS) && (c10os = (C10OS) activityResultCaller) != null && (viewLJJLIIIJJIZ = c10os.LJJLIIIJJIZ()) != null) {
                        try {
                            if (viewLJJLIIIJJIZ instanceof RecyclerView) {
                                ((RecyclerView) viewLJJLIIIJJIZ).scrollToPosition(0);
                            } else if (viewLJJLIIIJJIZ instanceof ListView) {
                                ((ListView) viewLJJLIIIJJIZ).smoothScrollToPosition(0);
                            } else if (viewLJJLIIIJJIZ instanceof LynxTabBulletView) {
                                ((LynxTabBulletView) viewLJJLIIIJJIZ).onEvent(new C19280210Of());
                            } else if (viewLJJLIIIJJIZ instanceof HunterTabView) {
                                ((HunterTabView) viewLJJLIIIJJIZ).LJIIZILJ("profileTabScrollToTop", new JSONObject());
                            } else if (viewLJJLIIIJJIZ instanceof AnnieXTabView) {
                                AnnieXLynxView annieXLynxView = ((AnnieXTabView) viewLJJLIIIJJIZ).a;
                                if (annieXLynxView != null) {
                                    annieXLynxView.sendEvent("profileTabScrollToTop", null, true);
                                }
                            } else {
                                viewLJJLIIIJJIZ.scrollTo(0, 0);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.sub2.pro189", "doscr1ttop", "java/lang/Exception", ProfileManager.VERSION);
                            CrashlyticsWrapper.catchException(e);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:85:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void SV(com.ss.android.ugc.aweme.profile.api.CollectionType r7) {
        /*
            Method dump skipped, instructions count: 429
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment.SV(com.ss.android.ugc.aweme.profile.api.CollectionType):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0122  */
    @Override // com.google.android.material.tabs.TabLayout.BaseOnTabSelectedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onTabSelected(com.google.android.material.tabs.TabLayout.Tab r24) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 904
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment.onTabSelected(com.google.android.material.tabs.TabLayout$Tab):void");
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void vz(FollowStatus status, User user) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (!this.g && isViewValid() && status.getFollowStatus() != 0 && user != null && user.isBlock()) {
            clearData();
        }
    }

    @Override // X.AbstractC19287710Rc
    public final void qF0(String str, String str2) {
        String str3;
        String uid;
        this.v.putString("uid", str);
        this.v.putString("sec_user_id", str2);
        this.I = str;
        Bundle bundle = this.v;
        if (str == null) {
            str3 = "";
        } else {
            str3 = str;
        }
        bundle.putString("uid", str3);
        this.f11855J = str2;
        Bundle bundle2 = this.v;
        if (str2 == null) {
            str2 = "";
        }
        bundle2.putString("sec_user_id", str2);
        if (C19295510Uc.LIZIZ(this)) {
            Object value = this.s.getValue();
            if (str != null) {
                User user = C10HR.LIZ;
                if (user != null) {
                    uid = user.getUid();
                } else {
                    uid = null;
                }
                TextUtils.equals(str, uid);
            }
            value.getClass();
        }
    }

    @Override // X.AbstractC19287710Rc, X.InterfaceC19280110Oe
    public final void updateAweme(Aweme aweme, boolean z) {
        String secAuthorUid;
        InterfaceC19280110Oe interfaceC19280110Oe;
        super.updateAweme(aweme, z);
        String authorUid = null;
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
            secAuthorUid = aweme.getSecAuthorUid();
        } else {
            secAuthorUid = null;
        }
        qF0(authorUid, secAuthorUid);
        Iterator it = CollectionsKt___CollectionsKt.filterNotNull(((LinkedHashMap) JV().LIZLLL).values()).iterator();
        while (it.hasNext()) {
            C10OS c10os = ((SubTabItemDataWrapper) it.next()).LIZIZ;
            if ((c10os instanceof InterfaceC19280110Oe) && (interfaceC19280110Oe = (InterfaceC19280110Oe) c10os) != null) {
                interfaceC19280110Oe.updateAweme(aweme, z);
            }
        }
    }

    public final void MV(SubTabItemDataWrapper subTabItemDataWrapper, int i) throws JSONException {
        Object objOpt;
        C19282610Pd c19282610Pd;
        C10OS c10os;
        C19269310Ka c19269310KaLIZ;
        Bundle bundle;
        JSONObject jSONObject = (JSONObject) CollectDotDataCenter.LIZ(i);
        if (jSONObject != null) {
            objOpt = jSONObject.opt("bubble");
        } else {
            objOpt = null;
        }
        if ((objOpt instanceof C19282610Pd) && (c19282610Pd = (C19282610Pd) objOpt) != null) {
            if (subTabItemDataWrapper != null && (c19269310KaLIZ = subTabItemDataWrapper.LIZ()) != null && (bundle = c19269310KaLIZ.LIZLLL) != null) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("force_insert_list", c19282610Pd.LJIIIIZZ());
                bundle.putString("ditom_extra_biz_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            }
            C2401111IsM.LIZIZ.LLLLII(C984150bbm.LIZ(new ImpressionData(ImpressionData.Type.CLICK, "nearby#bubble#profile#collect#first", "", c19282610Pd.LJIIJJI()), 7));
            Lazy lazy = CollectDotDataCenter.LIZ;
            ((Map) lazy.getValue()).clear();
            ((Map) lazy.getValue()).put(Integer.valueOf(i), null);
            C1005390cA2.LIZ();
            JV().LJ(i);
            SubTabItemDataWrapper subTabItemDataWrapperLIZ = JV().LIZ(i);
            if (subTabItemDataWrapperLIZ != null && (c10os = subTabItemDataWrapperLIZ.LIZIZ) != null) {
                c10os.yf();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:194:0x030c  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x0315  */
    /* JADX WARN: Removed duplicated region for block: B:208:0x0340  */
    @Override // com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void V0(final boolean r12, final com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener.VisibleChangeType r13) {
        /*
            Method dump skipped, instructions count: 911
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment.V0(boolean, com.ss.android.ugc.aweme.profile.ui.tab.IProfileTabVisibleListener$VisibleChangeType):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v119, types: [T, java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r3v6, types: [X.10OO, androidx.viewpager.widget.PagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter] */
    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) throws Resources.NotFoundException {
        View viewLJII;
        boolean z;
        FragmentTransaction fragmentTransactionBeginTransaction;
        Fragment fragment;
        List<C19269810Kf> list;
        ProfileSubTabLayout profileSubTabLayout;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        C10OO c10oo;
        C10OO c10oo2;
        ProfileSubTabLayout profileSubTabLayout2;
        boolean z2;
        int i;
        int iLJ;
        String strLIZJ;
        User user;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.H = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.uje);
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(getContext());
        Intrinsics.checkNotNullExpressionValue(builderCreateDefaultBuilder, "createDefaultBuilder(...)");
        View viewLJII2 = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a37, this.f11857m);
        View viewLJII3 = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a39, this.f11857m);
        View viewLJII4 = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a38, this.f11857m);
        boolean z3 = C10O2.LIZIZ;
        if (z3) {
            viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d446d, this.f11857m);
        } else {
            viewLJII = PandaViewUtils.LJII(getActivity(), R.layout.__res_0x7f0d2a3a, this.f11857m);
        }
        builderCreateDefaultBuilder.LJFF(viewLJII2);
        builderCreateDefaultBuilder.LJII(viewLJII3);
        if (ProfileNetworkErrorUIOptExp.LIZ()) {
            Context context = getContext();
            if (context != null) {
                int i2 = C0XZV.LIZ;
                builderCreateDefaultBuilder.setErrorView(C0XZV.LIZLLL(context, new ACListenerS50S0100000_13(this, 229)));
                builderCreateDefaultBuilder.LJII(C0XZV.LIZLLL(context, new ACListenerS50S0100000_13(this, 230)));
            }
        } else {
            builderCreateDefaultBuilder.setErrorView(viewLJII4);
            builderCreateDefaultBuilder.LJII(viewLJII3);
        }
        if (ProfileEmptyStatusUIOptExp.LIZ()) {
            Context context2 = getContext();
            if (context2 != null) {
                if (!this.f11857m) {
                    C10P5 c10p5 = this.o;
                    if (c10p5 != null) {
                        user = c10p5.LIZIZ;
                    } else {
                        user = null;
                    }
                    strLIZJ = C19294910Tw.LIZJ(user, false, false);
                } else {
                    strLIZJ = "";
                }
                int i3 = C0XZV.LIZ;
                String string = context2.getString(R.string.__res_0x7f116dc0);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLIZJ);
                sb.append(context2.getString(R.string.__res_0x7f116dbd));
                builderCreateDefaultBuilder.LIZJ(C0XZV.LIZ(context2, string, StringBuilderCache.release(sb), 0, false), new ViewGroup.LayoutParams(-1, -2));
            }
        } else {
            builderCreateDefaultBuilder.setEmptyView(viewLJII);
        }
        DmtStatusView dmtStatusView = this.H;
        if (dmtStatusView != null) {
            dmtStatusView.reset();
        }
        DmtStatusView dmtStatusView2 = this.H;
        if (dmtStatusView2 != null) {
            dmtStatusView2.setBuilder(builderCreateDefaultBuilder);
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            z = arguments.getBoolean("use_pager_style");
        } else {
            z = false;
        }
        this.E = z;
        CollectSubTabScrollView collectSubTabScrollView = (CollectSubTabScrollView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.sr_);
        if (collectSubTabScrollView != null) {
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                if (IV()) {
                    int i4 = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    FragmentActivity activity = getActivity();
                    c14he.getClass();
                    iLJ = C14HE.LJ(activity);
                } else {
                    iLJ = 0;
                }
                callResult.value = Integer.valueOf(iLJ);
            }
            collectSubTabScrollView.setBottomHeight(((Number) callScope.getCallResult().value).intValue());
            collectSubTabScrollView.setScrollCallback(this);
            collectSubTabScrollView.setSubTabManager(JV());
            collectSubTabScrollView.setSubTabScrollViewProvider(new C10RV() { // from class: X.10OV
                @Override // X.C10RV
                public final View LIZ() {
                    C10OS c10os;
                    ActivityResultCaller activityResultCaller = this.LIZ.JV().LJ;
                    if (!(activityResultCaller instanceof C10OS) || (c10os = (C10OS) activityResultCaller) == null) {
                        return null;
                    }
                    return c10os.LJJLIIIJJIZ();
                }
            });
            C10OQ c10oqJV = JV();
            c10oqJV.getClass();
            c10oqJV.LJIILIIL = collectSubTabScrollView;
        } else {
            collectSubTabScrollView = null;
        }
        this.C = collectSubTabScrollView;
        JV().LJIIJJI = this.E;
        this.A = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4m7_res_0x7f0ac6ba);
        ProfileSubTabLayout profileSubTabLayout3 = (ProfileSubTabLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zcz);
        if (profileSubTabLayout3 != null) {
            profileSubTabLayout3.setPageFrom(16);
            profileSubTabLayout3.setNeedShowLock(this.f11857m);
            profileSubTabLayout3.setMyProfile(this.f11857m);
            profileSubTabLayout3.setNeedShowCount(false);
            profileSubTabLayout3.setUpWithSubTabManager(JV());
            FlexibleSpacingTabLayout flexibleSpacingTabLayout = profileSubTabLayout3.o;
            if (flexibleSpacingTabLayout != null) {
                flexibleSpacingTabLayout.addOnTabSelectedListener(this);
            }
            profileSubTabLayout3.setOnItemVisibleChange(new ALambdaS975S0100000_38(this, 18));
            profileSubTabLayout3.setUsingInCollectionTab(true);
            if (z3) {
                profileSubTabLayout3.setShowIndicator(false);
                if (profileSubTabLayout3.getNeedShowLock() && this.n) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                profileSubTabLayout3.setNeedShowLock(z2);
                if (this.r) {
                    i = 0;
                } else {
                    i = 8;
                }
                profileSubTabLayout3.setVisibility(i);
            } else {
                profileSubTabLayout3.setShowIndicator(this.E);
            }
        } else {
            profileSubTabLayout3 = null;
        }
        this.B = profileSubTabLayout3;
        if (this.f11857m && ((IV() || OV()) && (profileSubTabLayout2 = this.B) != null)) {
            profileSubTabLayout2.setOnTabCreatedListener(new ALambdaS975S0100000_38(this, 17));
        }
        if (this.E) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i7z);
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
            ViewPager viewPager = new ViewPager(requireActivity());
            final FragmentManager childFragmentManager = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
            final C10OQ c10oqJV2 = JV();
            ?? r3 = new LazyFragmentPagerAdapter(childFragmentManager, c10oqJV2) { // from class: X.10OO
                public final C10OQ a;

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getCount() {
                    List<SubTabItemDataWrapper> value = this.a.LIZJ.getValue();
                    if (value != null) {
                        return value.size();
                    }
                    return 0;
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter
                public final long getItemId(int i5) {
                    List<SubTabItemDataWrapper> value;
                    SubTabItemDataWrapper subTabItemDataWrapper;
                    C19269310Ka c19269310KaLIZ;
                    C10OQ c10oq = this.a;
                    if (i5 >= 0) {
                        List<SubTabItemDataWrapper> value2 = c10oq.LIZJ.getValue();
                        if (value2 != null && i5 < value2.size() && (value = c10oq.LIZJ.getValue()) != null && (subTabItemDataWrapper = value.get(i5)) != null && (c19269310KaLIZ = subTabItemDataWrapper.LIZ()) != null) {
                            return c19269310KaLIZ.LIZ;
                        }
                        return -1L;
                    }
                    c10oq.getClass();
                    return -1L;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final int getItemPosition(Object object) {
                    Intrinsics.checkNotNullParameter(object, "object");
                    C10OQ c10oq = this.a;
                    c10oq.getClass();
                    List<SubTabItemDataWrapper> value = c10oq.LIZJ.getValue();
                    if (value != null) {
                        Iterator<SubTabItemDataWrapper> it = value.iterator();
                        int i5 = 0;
                        while (true) {
                            if (!it.hasNext()) {
                                break;
                            }
                            if (Intrinsics.areEqual(it.next().LIZIZ, object)) {
                                if (i5 < 0) {
                                    break;
                                }
                                return i5;
                            }
                            i5++;
                        }
                    }
                    return -2;
                }

                @Override // androidx.viewpager.widget.PagerAdapter
                public final CharSequence getPageTitle(int i5) {
                    List<SubTabItemDataWrapper> value;
                    SubTabItemDataWrapper subTabItemDataWrapper;
                    C19269310Ka c19269310KaLIZ;
                    String str;
                    C10OQ c10oq = this.a;
                    if (i5 >= 0) {
                        List<SubTabItemDataWrapper> value2 = c10oq.LIZJ.getValue();
                        if (value2 != null && i5 < value2.size() && (value = c10oq.LIZJ.getValue()) != null && (subTabItemDataWrapper = value.get(i5)) != null && (c19269310KaLIZ = subTabItemDataWrapper.LIZ()) != null && (str = c19269310KaLIZ.LIZIZ) != null) {
                            return str;
                        }
                    } else {
                        c10oq.getClass();
                    }
                    return "";
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(childFragmentManager);
                    Intrinsics.checkNotNullParameter(childFragmentManager, "fm");
                    Intrinsics.checkNotNullParameter(c10oqJV2, "profileSubTabManager");
                    this.a = c10oqJV2;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r1v3, types: [X.10OS] */
                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter
                public final Fragment getItem(ViewGroup viewGroup, int i5) {
                    SubTabItemDataWrapper subTabItemDataWrapper;
                    C10OQ c10oq = this.a;
                    if (i5 >= 0) {
                        List<SubTabItemDataWrapper> value = c10oq.LIZJ.getValue();
                        if (value != null && i5 < value.size()) {
                            Fragment fragment2 = null;
                            fragment2 = null;
                            if (1 != 0) {
                                List<SubTabItemDataWrapper> value2 = c10oq.LIZJ.getValue();
                                if (value2 != null && (subTabItemDataWrapper = value2.get(i5)) != null) {
                                    fragment2 = subTabItemDataWrapper.LIZIZ;
                                }
                                if ((fragment2 instanceof Fragment) && fragment2 != null) {
                                    return fragment2;
                                }
                            }
                        }
                    } else {
                        c10oq.getClass();
                    }
                    return new Fragment();
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final Object instantiateItem(ViewGroup container, int i5) {
                    Fragment fragment2;
                    C10P5 c10p52;
                    Intrinsics.checkNotNullParameter(container, "container");
                    Object objInstantiateItem = super.instantiateItem(container, i5);
                    Intrinsics.checkNotNullExpressionValue(objInstantiateItem, "instantiateItem(...)");
                    int itemId = (int) getItemId(i5);
                    if ((objInstantiateItem instanceof AbstractC19287710Rc) && (c10p52 = this.a.LJIIJ) != null) {
                        ((AbstractC19287710Rc) objInstantiateItem).vV(c10p52, true, itemId);
                    }
                    if (objInstantiateItem instanceof Fragment) {
                        fragment2 = (Fragment) objInstantiateItem;
                    } else {
                        fragment2 = null;
                    }
                    LJJ(itemId, fragment2);
                    return objInstantiateItem;
                }

                public final void LJJ(int i5, Fragment fragment2) {
                    Bundle bundle2;
                    C19269310Ka c19269310KaLIZ;
                    Bundle bundle3;
                    if (fragment2 == null) {
                        return;
                    }
                    if (this.a.LJFF != null) {
                        bundle2 = new Bundle(this.a.LJFF);
                    } else {
                        bundle2 = new Bundle();
                    }
                    bundle2.putBoolean("is_use_pager_style", true);
                    SubTabItemDataWrapper subTabItemDataWrapperLIZ = this.a.LIZ(i5);
                    if (subTabItemDataWrapperLIZ != null && (c19269310KaLIZ = subTabItemDataWrapperLIZ.LIZ()) != null && (bundle3 = c19269310KaLIZ.LIZLLL) != null) {
                        bundle2.putAll(bundle3);
                    }
                    if (fragment2.getArguments() == null) {
                        fragment2.setArguments(bundle2);
                        return;
                    }
                    Bundle arguments2 = fragment2.getArguments();
                    if (arguments2 == null) {
                        return;
                    }
                    arguments2.putAll(bundle2);
                }

                @Override // com.ss.android.ugc.aweme.lego.lazy.LazyFragmentPagerAdapter, com.ss.android.ugc.aweme.lego.lazy.LazyPagerAdapter, androidx.viewpager.widget.PagerAdapter
                public final void setPrimaryItem(ViewGroup container, int i5, Object object) {
                    Fragment fragment2;
                    Context context3;
                    C10OS c10os;
                    Drawable backgroundDrawable;
                    Intrinsics.checkNotNullParameter(container, "container");
                    Intrinsics.checkNotNullParameter(object, "object");
                    boolean z4 = object instanceof Fragment;
                    ActivityResultCaller activityResultCaller = null;
                    if (z4) {
                        fragment2 = (Fragment) object;
                    } else {
                        fragment2 = null;
                    }
                    LJJ((int) getItemId(i5), fragment2);
                    C10OQ c10oq = this.a;
                    if (z4) {
                        activityResultCaller = (Fragment) object;
                    }
                    View view2 = c10oq.LJI;
                    if (view2 != null && (context3 = view2.getContext()) != null && (activityResultCaller instanceof C10OS) && (c10os = (C10OS) activityResultCaller) != null && (backgroundDrawable = c10os.getBackgroundDrawable(context3)) != null) {
                        View view3 = c10oq.LJI;
                        if (view3 != null) {
                            view3.setBackground(backgroundDrawable);
                        }
                    } else {
                        View view4 = c10oq.LJI;
                        if (view4 != null) {
                            view4.setBackgroundColor(0);
                        }
                    }
                    super.setPrimaryItem(container, i5, object);
                }
            };
            r3.setShouldCheckAddBeforeDetachNoCallLifeCycle(true);
            this.D = r3;
            viewPager.setAdapter(r3);
            viewPager.setOffscreenPageLimit(3);
            viewPager.setId(R.id.uwc);
            SceneContextHookUtil.setViewInvokePoint(viewPager, "com.ss.android.ugc.aweme.profile.tab.ui.CollectTabParentFragment.initPagerView()");
            List<SubTabItemDataWrapper> value = JV().LIZJ.getValue();
            if (value != null && value.size() > 0 && (c10oo2 = this.D) != null) {
                c10oo2.notifyDataSetChanged();
            }
            ProfileSubTabLayout profileSubTabLayout4 = this.B;
            if (profileSubTabLayout4 != null) {
                profileSubTabLayout4.setupWithViewPager(viewPager);
            }
            ProfileSubTabLayout profileSubTabLayout5 = this.B;
            if (profileSubTabLayout5 != null) {
                TabLayout.ViewPagerOnTabSelectedListener viewPagerOnTabSelectedListener = new TabLayout.ViewPagerOnTabSelectedListener(viewPager);
                FlexibleSpacingTabLayout flexibleSpacingTabLayout2 = profileSubTabLayout5.o;
                if (flexibleSpacingTabLayout2 != null) {
                    flexibleSpacingTabLayout2.addOnTabSelectedListener(viewPagerOnTabSelectedListener);
                }
            }
            List<SubTabItemDataWrapper> value2 = JV().LIZJ.getValue();
            if (value2 != null && value2.size() > 0 && (c10oo = this.D) != null) {
                c10oo.notifyDataSetChanged();
            }
            ViewGroup.LayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -2);
            CollectSubTabScrollView collectSubTabScrollView2 = this.C;
            if (collectSubTabScrollView2 != null) {
                collectSubTabScrollView2.addView(viewPager, marginLayoutParams);
            }
            this.z = viewPager;
        } else {
            this.z = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i7z);
            C10OQ c10oqJV3 = JV();
            FragmentManager childFragmentManager2 = getChildFragmentManager();
            Intrinsics.checkNotNullExpressionValue(childFragmentManager2, "getChildFragmentManager(...)");
            c10oqJV3.getClass();
            FragmentManager fragmentManager = c10oqJV3.LJII;
            if (fragmentManager != null && !Intrinsics.areEqual(fragmentManager, childFragmentManager2)) {
                CrashlyticsWrapper.catchException(new RuntimeException("一个subTabManager只允许设置一次FragmentManager"));
                FragmentManager fragmentManager2 = c10oqJV3.LJII;
                Intrinsics.checkNotNull(fragmentManager2);
                if (!fragmentManager2.isDestroyed()) {
                    FragmentManager fragmentManager3 = c10oqJV3.LJII;
                    if (fragmentManager3 != null) {
                        fragmentTransactionBeginTransaction = fragmentManager3.beginTransaction();
                    } else {
                        fragmentTransactionBeginTransaction = null;
                    }
                    Iterator it = ((LinkedHashMap) c10oqJV3.LIZLLL).values().iterator();
                    while (it.hasNext()) {
                        Object obj = ((SubTabItemDataWrapper) it.next()).LIZIZ;
                        if ((obj instanceof Fragment) && (fragment = (Fragment) obj) != null && fragmentTransactionBeginTransaction != null) {
                            fragmentTransactionBeginTransaction.remove(fragment);
                        }
                    }
                    if (fragmentTransactionBeginTransaction != null) {
                        fragmentTransactionBeginTransaction.commitNowAllowingStateLoss();
                    }
                }
                c10oqJV3.LJII = childFragmentManager2;
            } else {
                c10oqJV3.LJII = childFragmentManager2;
            }
        }
        JV().LJI = view;
        EventBus.getDefault().register(this);
        ProfileSubTabLayout profileSubTabLayout6 = this.B;
        if (profileSubTabLayout6 != null) {
            OneShotPreDrawListener.Companion.add(profileSubTabLayout6, new ALambdaS563S0200000_38(profileSubTabLayout6, this, 85));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mpq);
        this.y = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._4m6_res_0x7f0ac6b9);
        if (Intrinsics.areEqual(this.N, Boolean.TRUE)) {
            V0(true, IProfileTabVisibleListener.VisibleChangeType.TAB_SWITCH_CHANGE);
            this.N = Boolean.FALSE;
        }
        ProfileDarkBgExp.LIZ(view);
        ProfileSubTabLayout profileSubTabLayout7 = this.B;
        if (profileSubTabLayout7 != null && (layoutParams2 = profileSubTabLayout7.getLayoutParams()) != null) {
            layoutParams2.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 52, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup viewGroup = this.z;
        if (viewGroup != null) {
            C1214150hak.LJIIIIZZ(viewGroup, 0);
        }
        boolean z4 = C10O2.LIZIZ;
        if (z4 && (profileSubTabLayout = this.B) != null && (layoutParams = profileSubTabLayout.getLayoutParams()) != null) {
            layoutParams.height = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        C2244751Cmk c2244751Cmk = this.l;
        if (c2244751Cmk != null) {
            c2244751Cmk.LIZ(TabPageState.ON_VIEW_CREATED, null, null);
        }
        if (z4 && (((list = this.G) == null || list.isEmpty()) && this.f11857m)) {
            showEmpty();
        }
        getChildFragmentManager().registerFragmentLifecycleCallbacks(new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.10RT
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewDestroyed(FragmentManager fm, Fragment f) {
                C10TZ c10tz;
                MoleQuickTop moleQuickTopLJIIIZ;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                super.onFragmentViewDestroyed(fm, f);
                UserPandaFragment userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(f);
                if (userPandaFragmentLIZIZ != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIL(f);
                }
            }

            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle2) {
                C10TZ c10tz;
                MoleQuickTop moleQuickTopLJIIIZ;
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                super.onFragmentViewCreated(fm, f, v, bundle2);
                UserPandaFragment userPandaFragmentLIZIZ = C19288310Ri.LIZIZ(f);
                if (userPandaFragmentLIZIZ != null && (c10tz = userPandaFragmentLIZIZ.f) != null && (moleQuickTopLJIIIZ = c10tz.LJIIIZ()) != null) {
                    moleQuickTopLJIIIZ.LJIJJLI(f);
                }
            }
        }, false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        try {
            return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d2aa3, inflater, viewGroup);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.tab.ui.col17", "ocv", "java/lang/Exception", ProfileManager.VERSION);
            try {
                FragmentActivity activity = getActivity();
                if (activity != null) {
                    activity.setTheme(CommonThemeServiceImpl.createICommonThemeServicebyMonsterPlugin(false).getMainActivityTheme());
                }
                return C19281310Oq.LIZJ(getActivity(), R.layout.__res_0x7f0d2aa3, inflater, viewGroup);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pr.tab.ui.col17", "ocv", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v31, types: [T, kotlin.Unit] */
    @Override // X.AbstractC19287710Rc
    public final void vV(C10P5 data, boolean z, int i) {
        String uid;
        String secUid;
        String uid2;
        boolean z2;
        T t2;
        Intrinsics.checkNotNullParameter(data, "data");
        super.vV(data, z, i);
        this.o = data;
        this.F = data.LJJ;
        this.G = data.LJJI;
        Bundle bundle = this.v;
        this.f11857m = data.LIZ;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            if (this.f11857m) {
                t2 = "personal_homepage";
            } else {
                t2 = "others_homepage";
            }
            callResult.value = t2;
        }
        String str = (String) callScope.getCallResult().value;
        boolean z3 = true;
        bundle.putBoolean("is_profile_collect_sub_tab", true);
        bundle.putBoolean("is_my_profile", this.f11857m);
        bundle.putString("event_map_json", data.LJIIIIZZ);
        User user = data.LIZIZ;
        String str2 = "";
        if (user == null || (uid = user.getUid()) == null) {
            uid = "";
        }
        bundle.putString("uid", uid);
        User user2 = data.LIZIZ;
        if (user2 == null || (secUid = user2.getSecUid()) == null) {
            secUid = "";
        }
        bundle.putString("sec_user_id", secUid);
        bundle.putString("enter_from", str);
        bundle.putString("previous_page", data.LJIIJJI);
        CallScope callScope2 = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope2.getHasMatched()) {
            callScope2.getCallResult().value = Unit.INSTANCE;
        }
        callScope2.getCallResult();
        C10OQ c10oqJV = JV();
        c10oqJV.getClass();
        bundle.putBoolean("is_as_profile_sub_tab", true);
        c10oqJV.LJFF = bundle;
        JV().LJIIL = this.f11857m;
        this.q = true;
        User user3 = data.LIZIZ;
        String secUid2 = null;
        if (user3 != null) {
            uid2 = user3.getUid();
        } else {
            uid2 = null;
        }
        this.I = uid2;
        Bundle bundle2 = this.v;
        if (uid2 == null) {
            uid2 = "";
        }
        bundle2.putString("uid", uid2);
        User user4 = data.LIZIZ;
        if (user4 != null) {
            secUid2 = user4.getSecUid();
        }
        this.f11855J = secUid2;
        Bundle bundle3 = this.v;
        if (secUid2 != null) {
            str2 = secUid2;
        }
        bundle3.putString("sec_user_id", str2);
        Object obj = data.LJIJ;
        if (obj instanceof C10UV) {
            this.M = (C10UV) obj;
        }
        JV().LJIIJ = data;
        Bundle bundle4 = data.LJI;
        if (bundle4 != null) {
            z2 = bundle4.getBoolean("is_show_sub_tabs");
        } else {
            z2 = false;
        }
        this.r = z2;
        Bundle bundle5 = data.LJI;
        if (bundle5 != null) {
            z3 = bundle5.getBoolean("need_show_lock");
        }
        this.n = z3;
    }

    @Override // X.AbstractC19287710Rc
    public final void LLFF(int i, int i2, int i3, int i4) {
        AbstractC19287710Rc abstractC19287710Rc;
        Fragment fragment = JV().LJ;
        if ((fragment instanceof AbstractC19287710Rc) && (abstractC19287710Rc = (AbstractC19287710Rc) fragment) != null) {
            abstractC19287710Rc.LLFF(i, i2, i3, i4);
        }
    }
}
