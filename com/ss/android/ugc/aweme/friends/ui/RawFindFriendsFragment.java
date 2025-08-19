package com.ss.android.ugc.aweme.friends.ui;

import X.AnonymousClass1164;
import X.C015U;
import X.C01B8;
import X.C0G0D;
import X.C104Q;
import X.C1072340du1;
import X.C1221790hn4;
import X.C1289380jY5;
import X.C1298140jmD;
import X.C19329710d2;
import X.C19329810d3;
import X.C19331110dG;
import X.C19331710dM;
import X.C19332110dQ;
import X.C19332510dU;
import X.C19453410wz;
import X.C784800Ujj;
import X.InterfaceC19329010cv;
import X.InterfaceC19331810dN;
import X.InterfaceC19332310dS;
import X.InterfaceC19394510nU;
import X.InterfaceC821140W2z;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.style.ForegroundColorSpan;
import android.util.SparseIntArray;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.core.widget.NestedScrollView;
import androidx.fragment.app.FragmentActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.android.material.appbar.AppBarLayout;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.familiar.service.FamiliarTabService;
import com.ss.android.ugc.aweme.friends.recommendlist.viewmodel.RawSearchUserListViewModel;
import com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment;
import com.ss.android.ugc.aweme.profile.ProfileServiceImpl;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.SocialLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS529S0200000_4;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONException;

/* loaded from: classes33.dex */
public final class RawFindFriendsFragment extends AmeBaseFragment implements InterfaceC19394510nU {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f10265J = 0;
    public final Lazy A;
    public final Lazy B;
    public boolean C;
    public final C19329710d2 D;
    public boolean E;
    public final String F;
    public boolean G;
    public final Lazy H;
    public View I;
    public Map<Integer, View> c = new LinkedHashMap();
    public String d = "";
    public final Lazy e;
    public final String f;
    public View g;
    public DmtStatusView.Builder h;
    public final Lazy j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public DmtStatusView.Builder f10266m;
    public ForegroundColorSpan n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f10267t;
    public final Lazy u;
    public boolean v;
    public final Lazy w;
    public final Lazy x;
    public final Lazy y;
    public final Lazy z;

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/friends/ui/RawFindFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "RawFindFriendsFragment";
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.aweme.base.api.IBindEventBus
    public final boolean isRegisterEventBus() {
        return true;
    }

    @Override // X.InterfaceC19394510nU
    public final boolean LJJJZ() {
        return this.E;
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        FV(true);
    }

    @Override // X.InterfaceC19394510nU
    public final void LJIILLIIL() {
        if (!isViewValid()) {
            return;
        }
        jC();
        this.E = false;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.c.clear();
    }

    public final C1298140jmD uV() {
        return (C1298140jmD) this.e.getValue();
    }

    public final InterfaceC821140W2z vV() {
        Object value = this.H.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (InterfaceC821140W2z) value;
    }

    public final C19453410wz wV() {
        return (C19453410wz) this.o.getValue();
    }

    public final RawSearchUserListViewModel xV() {
        return (RawSearchUserListViewModel) this.p.getValue();
    }

    public final void jC() {
        this.C = false;
        this.v = false;
        ((InterfaceC19329010cv) this.q.getValue()).LJIIIIZZ(this.D, false, false);
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws JSONException {
        super.onPause();
        SparseIntArray sparseIntArray = C19329810d3.LIZ;
        C1289380jY5.LJFF(1, "fans", "find", null);
        C1221790hn4.LIZ(xV().f);
    }

    public final void BV() {
        C1298140jmD c1298140jmDUV;
        NextLiveData<Boolean> nextLiveData;
        NextLiveData<Boolean> nextLiveData2;
        xV().dl1(false);
        C1298140jmD c1298140jmDUV2 = uV();
        if ((c1298140jmDUV2 == null || (nextLiveData2 = c1298140jmDUV2.b) == null || !Intrinsics.areEqual(nextLiveData2.getValue(), Boolean.TRUE)) && (c1298140jmDUV = uV()) != null && (nextLiveData = c1298140jmDUV.b) != null) {
            nextLiveData.setValue(Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroy() {
        SparseIntArray sparseIntArray;
        int iIndexOfKey;
        super.onDestroy();
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LIZJ(this.f);
        SparseIntArray sparseIntArray2 = C19329810d3.LIZ;
        int iLIZIZ = C19329810d3.LIZIZ("find");
        if (-1 != iLIZIZ && (iIndexOfKey = (sparseIntArray = C19329810d3.LIZ).indexOfKey(iLIZIZ)) >= 0) {
            sparseIntArray.removeAt(iIndexOfKey);
        }
        C1298140jmD c1298140jmDUV = uV();
        if (c1298140jmDUV != null) {
            c1298140jmDUV.a.removeObservers(this);
            c1298140jmDUV.c.removeObservers(this);
            c1298140jmDUV.d.removeObservers(this);
            c1298140jmDUV.e.removeObservers(this);
        }
        RawSearchUserListViewModel rawSearchUserListViewModelXV = xV();
        rawSearchUserListViewModelXV.getClass();
        rawSearchUserListViewModelXV.a.release();
        Disposable disposable = rawSearchUserListViewModelXV.g;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    public final boolean zV() {
        String stringExtra;
        Activity activity;
        Intent intent;
        Activity activity2;
        Intent intent2;
        if (!C19331110dG.LIZ()) {
            return false;
        }
        Context context = getContext();
        String stringExtra2 = null;
        if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (intent2 = activity2.getIntent()) != null) {
            stringExtra = intent2.getStringExtra("enter_method");
        } else {
            stringExtra = null;
        }
        Context context2 = getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (intent = activity.getIntent()) != null) {
            stringExtra2 = intent.getStringExtra("enter_from");
        }
        if (!Intrinsics.areEqual(stringExtra2, "follow_card_outer_push")) {
            if (!Intrinsics.areEqual(stringExtra2, "homepage_familiar")) {
                return false;
            }
            if (!Intrinsics.areEqual(stringExtra, "click_add_friend_icon") && !Intrinsics.areEqual(stringExtra, "click_bubble")) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v34, types: [X.10d2] */
    public RawFindFriendsFragment() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 424));
        this.f = RelationService.INSTANCE.getRelationListPerformanceMonitor().getUniqueKey();
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 371));
        this.k = "";
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 381));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 427));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 377));
        this.r = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 382));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 376));
        this.f10267t = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS850S0100000_19(this, 487));
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 373));
        this.w = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 370));
        this.x = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 429));
        this.y = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 425));
        this.z = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS850S0100000_19(this, 488));
        this.A = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS851S0100000_20(this, 428));
        this.B = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 380));
        this.D = new C104Q() { // from class: X.10d2
            @Override // X.C104Q
            public final void LIZIZ() {
                ((DmtStatusView) this.LIZ._$_findCachedViewById(R.id.uje)).showLoading();
            }

            @Override // X.C104Q
            public final void LIZ(Throwable throwable) {
                Context applicationContext;
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                RawFindFriendsFragment rawFindFriendsFragment = this.LIZ;
                rawFindFriendsFragment.v = true;
                Context context = rawFindFriendsFragment.getContext();
                if (context != null) {
                    applicationContext = context.getApplicationContext();
                } else {
                    applicationContext = null;
                }
                int iLIZ = C2178201A6l.LIZ(applicationContext, throwable);
                SparseIntArray sparseIntArray = C19329810d3.LIZ;
                C1289380jY5.LIZIZ(iLIZ, "fans", "find", null);
                this.LIZ.GV(true, true);
                C19329810d3.LIZ(1, "find");
                RelationService.INSTANCE.getRelationListPerformanceMonitor().LJFF(this.LIZ.f);
            }

            @Override // X.C104Q
            public final void LIZJ(boolean z) {
                this.LIZ.GV(z, false);
                RawFindFriendsFragment rawFindFriendsFragment = this.LIZ;
                if (!rawFindFriendsFragment.C) {
                    rawFindFriendsFragment.C = true;
                    RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIJ(new C784820Ujl(this.LIZ.f));
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "find_friends");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("reach_nothing_find_friends", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment", "com.ss.android.ugc.aweme.friends.ui.RawFindFriendsFragment$recUserRefreshCallback$1", "onRecUserRefreshSuccess", "(Z)V", "0");
                }
            }
        };
        this.F = "bpea-contact_find_friends_dialog_request_permission";
        this.H = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(633));
    }

    public final boolean AV() {
        String stringExtra;
        Activity activity;
        Intent intent;
        Activity activity2;
        Intent intent2;
        if (!C01B8.LIZ()) {
            return false;
        }
        Context context = getContext();
        String stringExtra2 = null;
        if ((context instanceof Activity) && (activity2 = (Activity) context) != null && (intent2 = activity2.getIntent()) != null) {
            stringExtra = intent2.getStringExtra("enter_method");
        } else {
            stringExtra = null;
        }
        Context context2 = getContext();
        if ((context2 instanceof Activity) && (activity = (Activity) context2) != null && (intent = activity.getIntent()) != null) {
            stringExtra2 = intent.getStringExtra("enter_from");
        }
        if (!Intrinsics.areEqual(stringExtra2, "personal_homepage") && !Intrinsics.areEqual(stringExtra2, "message_fans") && !Intrinsics.areEqual(stringExtra2, "friend_application_list") && !Intrinsics.areEqual(stringExtra2, "mutual_list") && !Intrinsics.areEqual(stringExtra2, "message_homepage")) {
            if (!Intrinsics.areEqual(stringExtra2, "homepage_familiar")) {
                return false;
            }
            if (!Intrinsics.areEqual(stringExtra, "click_find_more") && !Intrinsics.areEqual(stringExtra, "click_familiar_add_friend_icon") && !Intrinsics.areEqual(stringExtra, "click_bubble")) {
                return false;
            }
        }
        return true;
    }

    public final View createEmptyView() {
        float f;
        View view;
        Context context = getContext();
        if (C015U.LIZ() && context != null) {
            NestedScrollView nestedScrollView = new NestedScrollView(context);
            nestedScrollView.setVerticalScrollBarEnabled(false);
            nestedScrollView.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, 0);
            RecyclerView recyclerView = new RecyclerView(context);
            FindFriendsEmptyView findFriendsEmptyView = new FindFriendsEmptyView(context, null, 6);
            if (zV() && (view = findFriendsEmptyView.a) != null) {
                view.setVisibility(8);
            }
            nestedScrollView.addView(findFriendsEmptyView, new ViewGroup.LayoutParams(-1, -2));
            findFriendsEmptyView.addView(recyclerView, new ViewGroup.LayoutParams(-1, -2));
            if (EV(this.d)) {
                f = 16.0f;
            } else {
                f = 28.0f;
            }
            C1072340du1.LJ(recyclerView, (int) UIUtils.dip2Px(context, f));
            recyclerView.setLayoutManager(new LinearLayoutManager(context));
            recyclerView.setAdapter(((InterfaceC19329010cv) this.q.getValue()).adapter());
            FrameLayout frameLayout = new FrameLayout(context);
            frameLayout.addView(nestedScrollView, new ViewGroup.LayoutParams(-1, -2));
            return frameLayout;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d12d5, (ViewGroup) _$_findCachedViewById(R.id.uje), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    @Override // X.InterfaceC19394510nU
    public final void Mw(boolean z) {
        this.E = z;
    }

    public final boolean EV(String str) {
        if (!zV() && !AV()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIIIZ(new C784800Ujj(this.f, "find_friends"));
    }

    public final void CV(boolean z) {
        AppBarLayout.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2 = _$_findCachedViewById(R.id.pif).getLayoutParams();
        if ((layoutParams2 instanceof AppBarLayout.LayoutParams) && (layoutParams = (AppBarLayout.LayoutParams) layoutParams2) != null) {
            if (z) {
                layoutParams.setScrollFlags(1);
            } else {
                layoutParams.setScrollFlags(0);
                ((AppBarLayout) _$_findCachedViewById(R.id.a06)).setExpanded(true);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.pif), layoutParams);
        }
    }

    public final void FV(boolean z) {
        if (C015U.LIZ()) {
            View view = this.I;
            if (view != null) {
                view.setVisibility(8);
                return;
            }
            return;
        }
        InterfaceC19331810dN userProfileTaskManager = ProfileServiceImpl.LIZ().getUserProfileTaskManager();
        if (userProfileTaskManager != null && userProfileTaskManager.LIZ() && userProfileTaskManager.LJ() && userProfileTaskManager.LIZLLL() != 0 && z) {
            View view2 = this.I;
            if (view2 != null) {
                view2.setVisibility(0);
                return;
            }
            return;
        }
        View view3 = this.I;
        if (view3 != null) {
            view3.setVisibility(8);
        }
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

    public final void HV(boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        boolean z2;
        View view = this.g;
        int i = 0;
        if (view != null) {
            if (!C015U.LIZ() && !z) {
                z2 = true;
            } else {
                z2 = false;
            }
            ViewExtentionKt.LIZIZ(view, z2);
        }
        if (!C015U.LIZ()) {
            View view_$_findCachedViewById = _$_findCachedViewById(R.id.uje);
            ViewGroup.LayoutParams layoutParams = null;
            if (view_$_findCachedViewById != null) {
                layoutParams = view_$_findCachedViewById.getLayoutParams();
            }
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                if (!z) {
                    i = 130;
                }
                marginLayoutParams.bottomMargin = UnitUtils.dp2px(i);
                View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.uje);
                if (view_$_findCachedViewById2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view_$_findCachedViewById2, marginLayoutParams);
                }
            }
        }
        FV(!z);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        ALambdaS869S0100000_38 aLambdaS869S0100000_38 = new ALambdaS869S0100000_38(this, 374);
        if (C19331710dM.LIZ.LIZ()) {
            boolean zBooleanValue = ((Boolean) aLambdaS869S0100000_38.invoke()).booleanValue();
            SocialLog socialLog = SocialLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryMarkEnteredByOuterPush localIsFromPush=");
            sb.append(zBooleanValue);
            socialLog.LIZLLL("EnteredByPushFlagManager", StringBuilderCache.release(sb));
            if (zBooleanValue) {
                C19332110dQ.LIZIZ = true;
                if (!C19332110dQ.LIZ) {
                    C19332110dQ.LIZ = true;
                    IAccountUserService iAccountUserServiceUserService = AccountProxyService.userService();
                    if (iAccountUserServiceUserService != null) {
                        iAccountUserServiceUserService.addUserChangeListener(C19332110dQ.LIZJ);
                    }
                }
                EventBusWrapper.post(new C19332510dU());
                FamiliarTabService.INSTANCE.getNewFriendDotHelper().LJ();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        FragmentActivity activity;
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        this.n = new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f060187));
        String strSearchFindFriendsHint = AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().searchFindFriendsHint();
        if (!StringExtKt.isNotNullOrEmpty(strSearchFindFriendsHint) && ((activity = getActivity()) == null || (strSearchFindFriendsHint = activity.getString(R.string.__res_0x7f11794a)) == null)) {
            strSearchFindFriendsHint = "";
        }
        this.k = strSearchFindFriendsHint;
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String stringExtra;
        Intent intent;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        FragmentActivity activity = getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (stringExtra = intent.getStringExtra("enter_from")) == null) {
            stringExtra = "";
        }
        this.d = stringExtra;
        RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIIL(this.f, "onViewCreated", new ALambdaS869S0100000_38(this, 375));
    }

    public final void GV(boolean z, boolean z2) {
        boolean z3;
        ViewGroup viewGroup;
        NextLiveData<Boolean> nextLiveData;
        C1298140jmD c1298140jmDUV = uV();
        Boolean value = null;
        if (c1298140jmDUV != null && (nextLiveData = c1298140jmDUV.b) != null) {
            value = nextLiveData.getValue();
        }
        if (C0G0D.LIZLLL(value)) {
            return;
        }
        if (EV(this.d)) {
            if (!z && !z2) {
                z3 = false;
            } else {
                z3 = true;
            }
            if (z3) {
                _$_findCachedViewById(R.id.ihw).setVisibility(8);
                _$_findCachedViewById(R.id.uje).setVisibility(0);
                ViewGroup viewGroup2 = (ViewGroup) _$_findCachedViewById(R.id.bza);
                viewGroup2.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(viewGroup2);
                NestedScrollView nestedScrollView = new NestedScrollView(requireContext());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(nestedScrollView, new FrameLayout.LayoutParams(-1, -1));
                LinearLayout linearLayout = new LinearLayout(requireContext());
                linearLayout.setOrientation(1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, new FrameLayout.LayoutParams(-1, -2));
                linearLayout.addView(createEmptyView(), new LinearLayout.LayoutParams(-1, -2));
                View viewLIZ = ((InterfaceC19332310dS) this.j.getValue()).LIZ();
                ViewParent parent = viewLIZ.getParent();
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, viewLIZ);
                }
                LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -2);
                layoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                linearLayout.addView(viewLIZ, layoutParams);
                nestedScrollView.addView(linearLayout);
                viewGroup2.addView(nestedScrollView);
                _$_findCachedViewById(R.id.uje).setVisibility(8);
                return;
            }
            _$_findCachedViewById(R.id.bza).setVisibility(8);
        }
        if (z2) {
            _$_findCachedViewById(R.id.ihw).setVisibility(8);
            if (C015U.LIZ()) {
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
                return;
            } else {
                ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showError();
                return;
            }
        }
        if (z) {
            _$_findCachedViewById(R.id.ihw).setVisibility(8);
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
        } else {
            _$_findCachedViewById(R.id.ihw).setVisibility(8);
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
        }
    }

    @Override // com.ss.android.ugc.common.component.fragment.ComponentFragment, androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return (View) RelationService.INSTANCE.getRelationListPerformanceMonitor().LJIIL(this.f, "onCreateView", new ALambdaS529S0200000_4(inflater, viewGroup, 64));
    }
}
