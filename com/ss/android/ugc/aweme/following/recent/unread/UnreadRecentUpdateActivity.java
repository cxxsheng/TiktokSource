package com.ss.android.ugc.aweme.following.recent.unread;

import X.AnonymousClass0188;
import X.C0BGZ;
import X.C0XE4;
import X.C0XMG;
import X.C0XMQ;
import X.C0XMT;
import X.C1065250dia;
import X.C112Y;
import X.C1226860hvF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1309004xZ;
import X.C140Q;
import X.C140W;
import X.C1758230vkI;
import X.C19454310x8;
import X.C19457610xf;
import X.C19470610zl;
import X.C2254508lg;
import X.C851320XLb;
import X.C851370XLg;
import X.InterfaceC1512505pI;
import X.InterfaceC2187461AcX;
import Y.ACListenerS40S0100000_2;
import Y.AConsumerS125S0100000_38;
import Y.AOSubscribeS769S0100000_20;
import Y.AObjectS175S0100000_38;
import Y.ASListenerS26S0100000_38;
import Y.ATListenerS644S0100000_38;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatEditText;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.forms.DuxLineInputView;
import com.bytedance.dux.searchbar.DuxSearchBar;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtDefaultStatus;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.google.android.material.appbar.AppBarLayout;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.adapter.BaseAdapter;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity;
import com.ss.android.ugc.aweme.following.special.SpecialFollowSkylightAdapter;
import com.ss.android.ugc.aweme.following.ui.CustomAppbarBehavior;
import com.ss.android.ugc.aweme.following.ui.adapter.CommonFollowingSearchAdapter;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class UnreadRecentUpdateActivity extends C0XE4 implements IDetailFeedListener {
    public C19457610xf d;
    public C0XMG e;
    public C2254508lg f;
    public long i;
    public boolean j;
    public DmtStatusView.Builder k;
    public DmtStatusView.Builder o;
    public AppCompatEditText q;
    public boolean r;
    public boolean s;
    public String[] u;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26(this, 293));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 277));
    public String g = "following";
    public String h = "";
    public final C112Y l = new C112Y();

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f10224m = LazyKt__LazyJVMKt.lazy(new ALambdaS869S0100000_38(this, 278));
    public String n = "";
    public boolean p = true;

    /* renamed from: t, reason: collision with root package name */
    public final C19454310x8 f10225t = new C19454310x8();
    public String v = "";

    @Override // X.C0XE4
    public final int getDayBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d11e5;
    }

    @Override // X.C0XE4
    public final int getNightBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final int getStatusBarColor() {
        return R.color.BGPrimary;
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void onExit() {
        IDetailFeedListener.DefaultImpls.onExit(this);
    }

    public final UnreadRecentUpdateVM X3() {
        return (UnreadRecentUpdateVM) this.b.getValue();
    }

    public final SearchFollowingViewModel Y3() {
        return (SearchFollowingViewModel) this.c.getValue();
    }

    public final void c4() {
        CharSequence text;
        AppCompatEditText appCompatEditText;
        AppCompatEditText appCompatEditText2 = this.q;
        if (appCompatEditText2 != null && (text = appCompatEditText2.getText()) != null && text.length() > 0 && (appCompatEditText = this.q) != null) {
            appCompatEditText.setText("");
        }
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        X3().Yk1();
        ImmersionBar.with(this).destroy();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onBackPressed() {
        C1758230vkI value = Y3().a.getValue();
        if (value != null && value.LIZ == 0) {
            super.onBackPressed();
            return;
        }
        this.r = true;
        c4();
        a4(0);
    }

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
        if (Intrinsics.areEqual(this.g, "homepage_follow")) {
            C19454310x8 c19454310x8 = this.f10225t;
            c19454310x8.getClass();
            c19454310x8.LIZIZ = System.currentTimeMillis();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (Intrinsics.areEqual(this.g, "homepage_follow")) {
            this.f10225t.LIZ();
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.rec19.unr1.UnreadRecentUpdateActivity", "com_ss_android_ugc_aweme_following_recent_unread_UnreadRecentUpdateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fol.rec19.unr1.UnreadRecentUpdateActivity", "com_ss_android_ugc_aweme_following_recent_unread_UnreadRecentUpdateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void LJLIIL(Aweme aweme) {
        IDetailFeedListener.DefaultImpls.onFeedScroll(this, aweme);
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void O1(DetailDataEvent detailDataEvent) {
        IDetailFeedListener.DefaultImpls.onDataChange(this, detailDataEvent);
    }

    public final int Z3(String str) {
        boolean z;
        List<? extends User> list = X3().f.LIZJ;
        int i = 0;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return -1;
        }
        Iterator<? extends User> it = X3().f.LIZJ.iterator();
        while (it.hasNext()) {
            if (Intrinsics.areEqual(it.next().getUid(), str)) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.a == null) {
            this.a = new LinkedHashMap();
        }
        View viewFindViewById = this.a.get(Integer.valueOf(i));
        if (viewFindViewById == null) {
            viewFindViewById = findViewById(i);
            if (viewFindViewById != null) {
                this.a.put(Integer.valueOf(i), viewFindViewById);
            } else {
                return null;
            }
        }
        return viewFindViewById;
    }

    public final void d4(boolean z) {
        ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.sv9).getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.google.android.material.appbar.AppBarLayout.LayoutParams");
        AppBarLayout.LayoutParams layoutParams2 = (AppBarLayout.LayoutParams) layoutParams;
        if (z) {
            layoutParams2.setScrollFlags(1);
        } else {
            layoutParams2.setScrollFlags(0);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(_$_findCachedViewById(R.id.sv9), layoutParams2);
    }

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void LJIIJ(Aweme aweme) {
        int size;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int size2 = X3().f.LIZJ.size();
        C19457610xf c19457610xf = this.d;
        C19457610xf c19457610xf2 = null;
        if (c19457610xf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf = null;
        }
        List<T> list = c19457610xf.mItems;
        if (list != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size2 > size) {
            C19457610xf c19457610xf3 = this.d;
            if (c19457610xf3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c19457610xf3 = null;
            }
            c19457610xf3.setData(X3().f.LIZJ);
            if (X3().f.LIZIZ) {
                C19457610xf c19457610xf4 = this.d;
                if (c19457610xf4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c19457610xf2 = c19457610xf4;
                }
                c19457610xf2.resetLoadMoreState();
            } else {
                C19457610xf c19457610xf5 = this.d;
                if (c19457610xf5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c19457610xf2 = c19457610xf5;
                }
                c19457610xf2.LLLLLLLLLL();
            }
        }
        String authorUid = aweme.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        ((RecyclerView) _$_findCachedViewById(R.id.spn)).scrollToPosition(Z3(authorUid));
    }

    public final void a4(int i) {
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).reset();
        this.n = "";
        ((BaseAdapter) this.f10224m.getValue()).setData(new ArrayList());
        CommonFollowingSearchAdapter commonFollowingSearchAdapter = (CommonFollowingSearchAdapter) this.f10224m.getValue();
        String searchKeyWord = this.n;
        commonFollowingSearchAdapter.getClass();
        Intrinsics.checkNotNullParameter(searchKeyWord, "searchKeyWord");
        commonFollowingSearchAdapter.B = searchKeyWord;
        Y3().Yk1(i);
        C19457610xf c19457610xf = this.d;
        if (c19457610xf == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf = null;
        }
        Collection collection = c19457610xf.mItems;
        if (collection == null || collection.isEmpty()) {
            ((DmtStatusView) _$_findCachedViewById(R.id.uje)).showEmpty();
        }
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        C19457610xf c19457610xf;
        CoordinatorLayout.LayoutParams layoutParams;
        C2254508lg c2254508lg;
        ViewGroup.LayoutParams layoutParams2;
        String name = UnreadRecentUpdateActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("enter_from");
        if (stringExtra == null) {
            stringExtra = "following";
        }
        this.g = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.h = stringExtra2;
        this.i = getIntent().getLongExtra("unread_count", 0L);
        getIntent().getStringExtra("insert_unread_uids");
        this.s = getIntent().getBooleanExtra("is_special_follow", false);
        this.u = getIntent().getStringArrayExtra("special_follow_ids");
        String stringExtra3 = getIntent().getStringExtra("second_page");
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        this.v = stringExtra3;
        if (this.s) {
            c19457610xf = new SpecialFollowSkylightAdapter(this, X3(), this.g, this.v);
        } else {
            c19457610xf = new C19457610xf(this, X3(), this.g, "");
        }
        this.d = c19457610xf;
        c19457610xf.o = new InterfaceC1512505pI() { // from class: X.10zY
            @Override // X.InterfaceC1512505pI
            public final void loadMore() {
                if (this.a.X3().f.LIZIZ) {
                    this.a.X3().loadMore();
                }
            }
        };
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.status_bar);
        if (view_$_findCachedViewById != null && (layoutParams2 = view_$_findCachedViewById.getLayoutParams()) != null) {
            layoutParams2.height = StatusBarUtils.getStatusBarHeight(this);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lf8), new ACListenerS40S0100000_2(this, 2223));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        C19457610xf c19457610xf2 = this.d;
        ViewGroup.LayoutParams layoutParams3 = null;
        if (c19457610xf2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf2 = null;
        }
        recyclerView.setAdapter(c19457610xf2);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(this));
        ((RecyclerView) _$_findCachedViewById(R.id.spn)).setItemAnimator(null);
        C0XMT c0xmt = new C0XMT();
        C19457610xf c19457610xf3 = this.d;
        if (c19457610xf3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf3 = null;
        }
        C851320XLb c851320XLb = new C851320XLb();
        C851370XLg c851370XLg = new C851370XLg(c0xmt);
        C19457610xf c19457610xf4 = this.d;
        if (c19457610xf4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf4 = null;
        }
        this.e = new C0XMG(c19457610xf3, c0xmt, c851320XLb, c851370XLg, new C0XMQ(c19457610xf4, c0xmt));
        RecyclerView recyclerView2 = (RecyclerView) _$_findCachedViewById(R.id.spn);
        C0XMG c0xmg = this.e;
        Intrinsics.checkNotNull(c0xmg);
        recyclerView2.addItemDecoration(c0xmg);
        C19457610xf c19457610xf5 = this.d;
        if (c19457610xf5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf5 = null;
        }
        this.f = new C2254508lg(this, 1, c19457610xf5);
        Drawable drawable = ContextCompat.getDrawable(this, R.drawable.__res_0x7f082027);
        if (drawable != null && (c2254508lg = this.f) != null) {
            c2254508lg.setDrawable(drawable);
        }
        RecyclerView recyclerView3 = (RecyclerView) _$_findCachedViewById(R.id.spn);
        C2254508lg c2254508lg2 = this.f;
        Intrinsics.checkNotNull(c2254508lg2);
        recyclerView3.addItemDecoration(c2254508lg2);
        C19457610xf c19457610xf6 = this.d;
        if (c19457610xf6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457610xf6 = null;
        }
        c19457610xf6.registerAdapterDataObserver(new RecyclerView.AdapterDataObserver() { // from class: X.0XMF
            @Override // androidx.recyclerview.widget.RecyclerView.AdapterDataObserver
            public final void onChanged() {
                C0XMG c0xmg2 = this.LIZ.e;
                if (c0xmg2 != null) {
                    c0xmg2.e.invalidate();
                    c0xmg2.g.clear();
                }
            }
        });
        C1226860hvF c1226860hvF = C1226860hvF.LIZ;
        UnreadRecentUpdateVM unreadRecentUpdateVMX3 = X3();
        c1226860hvF.getClass();
        this.k = C1226860hvF.LIZ(this, unreadRecentUpdateVMX3);
        ((DmtStatusView) _$_findCachedViewById(R.id.uje)).setBuilder(this.k);
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.uje);
        if (view_$_findCachedViewById2 != null) {
            layoutParams3 = view_$_findCachedViewById2.getLayoutParams();
        }
        if ((layoutParams3 instanceof CoordinatorLayout.LayoutParams) && (layoutParams = (CoordinatorLayout.LayoutParams) layoutParams3) != null) {
            layoutParams.setBehavior(new CustomAppbarBehavior());
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.h)) {
            long j = this.i;
            if (j > 0 && AnonymousClass0188.LIZ) {
                ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(C19470610zl.LIZ(j));
            } else {
                ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(this.h);
            }
        }
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.gbb)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10zZ
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.a.X3().refresh();
            }
        });
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.gbb)).h = true;
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.gbb)).setDistanceToTriggerSync(UnitUtils.dp2px(112.0d));
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.gbb)).setOnChildScrollUpCallback(new InterfaceC2187461AcX() { // from class: X.10zj
            @Override // X.InterfaceC2187461AcX
            public final boolean LIZ(View view) {
                return this.LIZ._$_findCachedViewById(R.id.spn).canScrollVertically(-1);
            }
        });
        AppBarLayout appBarLayout = (AppBarLayout) _$_findCachedViewById(R.id.a06);
        if (appBarLayout != null) {
            appBarLayout.addOnOffsetChangedListener(new AppBarLayout.OnOffsetChangedListener() { // from class: X.10zg
                @Override // com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener, com.google.android.material.appbar.AppBarLayout.BaseOnOffsetChangedListener
                public final void onOffsetChanged(AppBarLayout appBarLayout2, int i) {
                    boolean z;
                    int i2;
                    C1758230vkI value = this.a.Y3().a.getValue();
                    boolean z2 = true;
                    if (value != null && ((i2 = value.LIZ) == 2 || i2 == 1)) {
                        z = true;
                    } else {
                        z = false;
                    }
                    UnreadRecentUpdateActivity unreadRecentUpdateActivity = this.a;
                    if (i < 0 || z) {
                        z2 = false;
                    }
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout = (DoubleBallSwipeRefreshLayout) unreadRecentUpdateActivity._$_findCachedViewById(R.id.gbb);
                    if (doubleBallSwipeRefreshLayout != null) {
                        doubleBallSwipeRefreshLayout.g = z2;
                    }
                    DoubleBallSwipeRefreshLayout doubleBallSwipeRefreshLayout2 = (DoubleBallSwipeRefreshLayout) unreadRecentUpdateActivity._$_findCachedViewById(R.id.gbb);
                    if (doubleBallSwipeRefreshLayout2 != null) {
                        doubleBallSwipeRefreshLayout2.setEnabled(z2);
                    }
                }
            });
        }
        this.q = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView().getEditText();
        ((RecyclerView) _$_findCachedViewById(R.id.spn)).addOnScrollListener(new ASListenerS26S0100000_38(this, 4));
        DmtStatusView.Builder builderCreateDefaultBuilder = DmtStatusView.Builder.createDefaultBuilder(this);
        DmtDefaultStatus.Builder builder = new DmtDefaultStatus.Builder(this);
        builder.LIZLLL(R.drawable.__res_0x7f0840c0);
        builder.title(R.string.__res_0x7f11325f);
        builder.desc(R.string.__res_0x7f113260);
        builderCreateDefaultBuilder.setEmptyViewStatus(builder.build());
        this.o = builderCreateDefaultBuilder;
        DuxSearchBar duxSearchBar = (DuxSearchBar) _$_findCachedViewById(R.id.sv9);
        duxSearchBar.getTvSearchAction().setTextSpec(DuxTextView.TextSpec.H4S);
        duxSearchBar.setVisibility(0);
        DuxSearchBar.Config config = duxSearchBar.getConfig();
        config.setTextActionClickListener(new ACListenerS40S0100000_2(this, 2222));
        duxSearchBar.E1(config);
        DuxLineInputView duxInputView = ((DuxSearchBar) _$_findCachedViewById(R.id.sv9)).getDuxInputView();
        DuxLineInputView.Config config2 = duxInputView.getConfig();
        config2.LJJIFFI = new C0BGZ() { // from class: X.10zi
            @Override // X.C0BGZ
            public final void LIZIZ() {
            }

            @Override // X.C0BGZ
            public final void LIZ() {
                C1220130hkO.LJ(2, this.LIZ.q);
            }
        };
        duxInputView.P1(config2);
        AppCompatEditText appCompatEditText = this.q;
        if (appCompatEditText != null) {
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(appCompatEditText, new ATListenerS644S0100000_38(this, 4));
        }
        AppCompatEditText appCompatEditText2 = this.q;
        if (appCompatEditText2 != null) {
            appCompatEditText2.addTextChangedListener(new TextWatcher() { // from class: X.10zd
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
                        this.a.n = s.toString();
                        if (this.a.p) {
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", this.a.g);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("skylight_cell_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity", "com.ss.android.ugc.aweme.following.recent.unread.UnreadRecentUpdateActivity$initSearchList$5", "onTextChanged", "(Ljava/lang/CharSequence;III)V", "0");
                            this.a.p = false;
                        }
                        UnreadRecentUpdateActivity unreadRecentUpdateActivity = this.a;
                        unreadRecentUpdateActivity.Y3().Yk1(2);
                        Observable.create(new AOSubscribeS769S0100000_20(unreadRecentUpdateActivity, 4)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS125S0100000_38((Function1) new ALambdaS922S0100000_38(unreadRecentUpdateActivity, 366), 72), new AConsumerS125S0100000_38((Function1) AFLambdaS378S0000000_20.get$arr$(141), 72));
                        return;
                    }
                    UnreadRecentUpdateActivity unreadRecentUpdateActivity2 = this.a;
                    if (unreadRecentUpdateActivity2.r) {
                        unreadRecentUpdateActivity2.r = false;
                    } else {
                        unreadRecentUpdateActivity2.a4(1);
                    }
                }
            });
        }
        AppCompatEditText appCompatEditText3 = this.q;
        if (appCompatEditText3 != null) {
            appCompatEditText3.setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: X.10ze
                @Override // android.widget.TextView.OnEditorActionListener
                public final boolean onEditorAction(TextView textView, int i, KeyEvent keyEvent) {
                    C1758230vkI value;
                    Integer numValueOf;
                    if (i == 3 && (value = this.a.Y3().a.getValue()) != null && (numValueOf = Integer.valueOf(value.LIZ)) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2)) {
                        AppCompatEditText appCompatEditText4 = this.a.q;
                        if (appCompatEditText4 != null) {
                            appCompatEditText4.setCursorVisible(false);
                        }
                        AppCompatEditText appCompatEditText5 = this.a.q;
                        if (appCompatEditText5 != null) {
                            appCompatEditText5.clearFocus();
                        }
                        UnreadRecentUpdateActivity unreadRecentUpdateActivity = this.a;
                        C1220130hkO.LIZJ(unreadRecentUpdateActivity, unreadRecentUpdateActivity.q);
                    }
                    return false;
                }
            });
        }
        C1065250dia.LJ(this.q);
        X3().g.observe(this, new AObjectS175S0100000_38(this, 40));
        Y3().a.observe(this, new C1309004xZ(new ALambdaS922S0100000_38(this, 365)));
        X3().refresh();
        C140Q.b.LIZ(this, new C140W<String>() { // from class: X.10zf
            @Override // X.C140W
            public final void LJJIII(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
            }

            @Override // X.C140W
            public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str) {
                C566360M3b.LIZIZ(watchedScene, str);
            }

            @Override // X.C140W
            public final void LJJIL(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                UnreadRecentUpdateActivity unreadRecentUpdateActivity = this.a;
                unreadRecentUpdateActivity.getClass();
                ThreadUtils.LIZIZ(new RunnableC19470210zh(unreadRecentUpdateActivity, uid));
            }

            @Override // X.C140W
            public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(item, "item");
                UnreadRecentUpdateActivity unreadRecentUpdateActivity = this.a;
                String str = item.LIZIZ;
                unreadRecentUpdateActivity.getClass();
                ThreadUtils.LIZIZ(new RunnableC19470210zh(unreadRecentUpdateActivity, str));
            }

            @Override // X.C140W
            public final void LJJLIIIJLJLI(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                UnreadRecentUpdateActivity unreadRecentUpdateActivity = this.a;
                unreadRecentUpdateActivity.getClass();
                ThreadUtils.LIZIZ(new RunnableC19470210zh(unreadRecentUpdateActivity, uid));
            }
        });
        if (Intrinsics.areEqual(this.g, "homepage_follow")) {
            this.f10225t.LIZIZ(this.g, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("second_page", "special_follow_manage")));
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), UnreadRecentUpdateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
