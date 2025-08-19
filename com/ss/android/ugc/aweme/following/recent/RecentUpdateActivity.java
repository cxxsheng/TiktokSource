package com.ss.android.ugc.aweme.following.recent;

import X.AnonymousClass0188;
import X.C0XE4;
import X.C1226860hvF;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C140Q;
import X.C140W;
import X.C19457510xe;
import X.C19470610zl;
import X.InterfaceC1512505pI;
import Y.ACListenerS40S0100000_2;
import Y.AObjectS175S0100000_38;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.detail.extensions.data.DetailDataEvent;
import com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.following.recent.RecentUpdateActivity;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.utils.IUnwatchStateMachine;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.aweme.views.DoubleBallSwipeRefreshLayout;
import com.ss.android.ugc.aweme.views.WrapLinearLayoutManager;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class RecentUpdateActivity extends C0XE4 implements IDetailFeedListener {
    public C19457510xe c;
    public long f;
    public int h;
    public Map<Integer, View> a = new LinkedHashMap();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS857S0100000_26(this, 292));
    public String d = "following";
    public String e = "";
    public String g = "";

    @Override // X.C0XE4
    public final int getDayBackgroundRes() {
        return R.color.BGPrimary;
    }

    @Override // X.C0XE4
    public final int getLayout() {
        return R.layout.__res_0x7f0d11e6;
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

    public final RecentlyUpdateViewModel X3() {
        return (RecentlyUpdateViewModel) this.b.getValue();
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

    @Override // com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        StatusBarUtils.setTransparent(this);
        ImmersionBar immersionBarWith = ImmersionBar.with(this);
        immersionBarWith.statusBarDarkFont(!TiktokSkinHelper.isNightMode());
        immersionBarWith.init();
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.rec19.RecentUpdateActivity", "com_ss_android_ugc_aweme_following_recent_RecentUpdateActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.fol.rec19.RecentUpdateActivity", "com_ss_android_ugc_aweme_following_recent_RecentUpdateActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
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

    public final int Y3(String str) {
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

    @Override // com.ss.android.ugc.aweme.detail.listener.IDetailFeedListener
    public final void LJIIJ(Aweme aweme) {
        int size;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        int size2 = X3().f.LIZJ.size();
        C19457510xe c19457510xe = this.c;
        C19457510xe c19457510xe2 = null;
        if (c19457510xe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457510xe = null;
        }
        List<T> list = c19457510xe.mItems;
        if (list != 0) {
            size = list.size();
        } else {
            size = 0;
        }
        if (size2 > size) {
            C19457510xe c19457510xe3 = this.c;
            if (c19457510xe3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                c19457510xe3 = null;
            }
            c19457510xe3.setData(X3().f.LIZJ);
            if (X3().f.LIZIZ) {
                C19457510xe c19457510xe4 = this.c;
                if (c19457510xe4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c19457510xe2 = c19457510xe4;
                }
                c19457510xe2.resetLoadMoreState();
            } else {
                C19457510xe c19457510xe5 = this.c;
                if (c19457510xe5 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
                } else {
                    c19457510xe2 = c19457510xe5;
                }
                c19457510xe2.LLLLLLLLLL();
            }
        }
        String authorUid = aweme.getAuthorUid();
        Intrinsics.checkNotNullExpressionValue(authorUid, "getAuthorUid(...)");
        ((RecyclerView) _$_findCachedViewById(R.id.spn)).scrollToPosition(Y3(authorUid));
    }

    public final void Z3(long j) {
        if (j > 0 && AnonymousClass0188.LIZ) {
            ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(C19470610zl.LIZ(j));
            return;
        }
        if (j > 99) {
            TextView textView = (TextView) _$_findCachedViewById(R.id.tv_title);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.e);
            sb.append(" (99+)");
            textView.setText(StringBuilderCache.release(sb));
            return;
        }
        if (j > 0) {
            TextView textView2 = (TextView) _$_findCachedViewById(R.id.tv_title);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.e);
            sb2.append(" (");
            sb2.append(j);
            sb2.append(')');
            textView2.setText(StringBuilderCache.release(sb2));
            return;
        }
        ((TextView) _$_findCachedViewById(R.id.tv_title)).setText(this.e);
    }

    @Override // X.C0XE4, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        String name = RecentUpdateActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        String stringExtra = getIntent().getStringExtra("enter_from");
        if (stringExtra == null) {
            stringExtra = "following";
        }
        this.d = stringExtra;
        String stringExtra2 = getIntent().getStringExtra(MiPushMessage.KEY_TITLE);
        String str = "";
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        this.e = stringExtra2;
        this.f = getIntent().getLongExtra("unread_count", 0L);
        String stringExtra3 = getIntent().getStringExtra("insert_unread_uids");
        if (stringExtra3 != null) {
            str = stringExtra3;
        }
        this.g = str;
        this.c = new C19457510xe(this, X3(), this.d, this.g, "");
        int i = 0;
        this.h = getIntent().getIntExtra("update_count", 0);
        C19457510xe c19457510xe = this.c;
        if (c19457510xe == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457510xe = null;
        }
        c19457510xe.o = new InterfaceC1512505pI() { // from class: X.10zI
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
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(_$_findCachedViewById(R.id.lf8), new ACListenerS40S0100000_2(this, 2221));
        RecyclerView recyclerView = (RecyclerView) _$_findCachedViewById(R.id.spn);
        C19457510xe c19457510xe2 = this.c;
        if (c19457510xe2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAdapter");
            c19457510xe2 = null;
        }
        recyclerView.setAdapter(c19457510xe2);
        recyclerView.setLayoutManager(new WrapLinearLayoutManager(this));
        DmtStatusView dmtStatusView = (DmtStatusView) _$_findCachedViewById(R.id.uje);
        C1226860hvF c1226860hvF = C1226860hvF.LIZ;
        RecentlyUpdateViewModel recentlyUpdateViewModelX3 = X3();
        c1226860hvF.getClass();
        dmtStatusView.setBuilder(C1226860hvF.LIZ(this, recentlyUpdateViewModelX3));
        ViewGroup.LayoutParams layoutParams3 = _$_findCachedViewById(R.id.uje).getLayoutParams();
        if ((layoutParams3 instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3) != null) {
            int i2 = marginLayoutParams.topMargin;
            View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.status_bar);
            if (view_$_findCachedViewById2 != null && (layoutParams = view_$_findCachedViewById2.getLayoutParams()) != null) {
                i = layoutParams.height;
            }
            marginLayoutParams.topMargin = i2 + i;
            _$_findCachedViewById(R.id.uje).requestLayout();
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.e)) {
            Z3(this.f);
        }
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.gbb)).setOnRefreshListener(new SwipeRefreshLayout.OnRefreshListener() { // from class: X.10zJ
            @Override // com.ss.android.ugc.aweme.base.opensourcemodified.android.support.v4.widget.SwipeRefreshLayout.OnRefreshListener
            public final void onRefresh() {
                this.a.X3().refresh();
            }
        });
        ((DoubleBallSwipeRefreshLayout) _$_findCachedViewById(R.id.gbb)).setDistanceToTriggerSync(UnitUtils.dp2px(112.0d));
        X3().d.observe(this, new AObjectS175S0100000_38(this, 37));
        if (TextUtils.equals(this.d, "homepage_follow")) {
            X3().e.observe(this, new AObjectS175S0100000_38(this, 38));
        }
        X3().refresh();
        C140Q.b.LIZ(this, new C140W<String>() { // from class: X.10zL
            @Override // X.C140W
            public final void LJJIII(String uid) {
                Intrinsics.checkNotNullParameter(uid, "uid");
            }

            @Override // X.C140W
            public final void LJJJJL(IUnwatchStateMachine.WatchedScene watchedScene, String str2) {
                C566360M3b.LIZIZ(watchedScene, str2);
            }

            @Override // X.C140W
            public final void LJJLIIIJLJLI(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                RecentUpdateActivity recentUpdateActivity = this.a;
                recentUpdateActivity.getClass();
                ThreadUtils.LIZIZ(new RunnableC19467610zH(recentUpdateActivity, uid));
            }

            @Override // X.C140W
            public final void LJJIL(String uid, Collection<C19470910zo<String>> items) {
                Intrinsics.checkNotNullParameter(uid, "uid");
                Intrinsics.checkNotNullParameter(items, "items");
                RecentUpdateActivity recentUpdateActivity = this.a;
                recentUpdateActivity.getClass();
                ThreadUtils.LIZIZ(new RunnableC19467610zH(recentUpdateActivity, uid));
                RecentUpdateActivity recentUpdateActivity2 = this.a;
                int size = items.size();
                if (!Intrinsics.areEqual(recentUpdateActivity2.d, "following")) {
                    ThreadUtils.LIZIZ(new RunnableC19467910zK(recentUpdateActivity2, size));
                }
            }

            @Override // X.C140W
            public final void LJJJJI(IUnwatchStateMachine.WatchedScene scene, C19470910zo<String> item) {
                Intrinsics.checkNotNullParameter(scene, "scene");
                Intrinsics.checkNotNullParameter(item, "item");
                RecentUpdateActivity recentUpdateActivity = this.a;
                String str2 = item.LIZIZ;
                recentUpdateActivity.getClass();
                ThreadUtils.LIZIZ(new RunnableC19467610zH(recentUpdateActivity, str2));
                RecentUpdateActivity recentUpdateActivity2 = this.a;
                if (!Intrinsics.areEqual(recentUpdateActivity2.d, "following")) {
                    ThreadUtils.LIZIZ(new RunnableC19467910zK(recentUpdateActivity2, 1));
                }
            }
        });
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), RecentUpdateActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
