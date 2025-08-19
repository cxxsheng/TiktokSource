package com.ss.android.ugc.aweme.search.halfscreen;

import X.C1163440gGx;
import X.C1164450gIa;
import X.C1261510ip8;
import X.C1261570ipE;
import android.os.Build;
import android.os.Bundle;
import android.os.PersistableBundle;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ipc.IPCLiveOptAB;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.lancet.ipc.OrientationLancet;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.util.List;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchResultCommodityActivityForDialog extends SearchResultForCommodityActivity {
    public C1164450gIa Q;

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d2ec0;
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, android.app.Activity
    public final void finish() {
        super.finish();
        C1164450gIa c1164450gIa = this.Q;
        if (c1164450gIa != null) {
            c1164450gIa.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        C1164450gIa c1164450gIa = this.Q;
        if (c1164450gIa != null && c1164450gIa.LJIIJ) {
            super.setStatusBarColor();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity, com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModeActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, X.AbstractActivityC336610D1k, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.halfscreen.SearchResultCommodityActivityForDialog", "com_ss_android_ugc_aweme_search_halfscreen_SearchResultCommodityActivityForDialog_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.halfscreen.SearchResultCommodityActivityForDialog", "com_ss_android_ugc_aweme_search_halfscreen_SearchResultCommodityActivityForDialog_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, android.app.Activity, android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        boolean zDispatchTouchEvent = true;
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            C1164450gIa c1164450gIa = this.Q;
            if (c1164450gIa != null && c1164450gIa.LIZLLL(motionEvent)) {
                return true;
            }
            return super.dispatchTouchEvent(motionEvent);
        }
        C1164450gIa c1164450gIa2 = this.Q;
        if (c1164450gIa2 == null || !c1164450gIa2.LIZLLL(motionEvent)) {
            zDispatchTouchEvent = super.dispatchTouchEvent(motionEvent);
        }
        OperateMonitor.LIZJ(motionEvent);
        return zDispatchTouchEvent;
    }

    @Override // androidx.core.app.ComponentActivity, android.app.Activity
    public final void setRequestedOrientation(int i) {
        if (Build.VERSION.SDK_INT == 26) {
            super.setRequestedOrientation(1);
            return;
        }
        if (IPCLiveOptAB.INSTANCE.optGetRequestedOrientation() && ("SearchResultCommodityActivityForDialog".equals("LivePlayActivity") || "SearchResultCommodityActivityForDialog".equals("LivePlayActivityV2"))) {
            OrientationLancet.mOrientation = 1;
        }
        super.setRequestedOrientation(1);
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultForCommodityActivity, com.ss.android.ugc.aweme.search.activity.SearchResultWithAssignUiModeActivity, com.ss.android.ugc.aweme.search.activity.SearchResultActivity, com.ss.android.ugc.aweme.search.swipeback.SearchSwipeBaseActivity, com.ss.android.ugc.aweme.base.activity.AmeSSActivity, com.ss.android.ugc.aweme.base.AmeActivity, com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = SearchResultCommodityActivityForDialog.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        FrameLayout frameLayout = (FrameLayout) findViewById(R.id.e26);
        View viewFindViewById = findViewById(R.id.gid);
        View viewFindViewById2 = findViewById(R.id.b0v);
        q4();
        C1164450gIa c1164450gIa = new C1164450gIa();
        this.Q = c1164450gIa;
        q4();
        c1164450gIa.LIZJ(bundle, this, frameLayout, viewFindViewById, viewFindViewById2, new ALambdaS857S0100000_26(this, 909));
        C1164450gIa c1164450gIa2 = this.Q;
        if (c1164450gIa2 != null) {
            c1164450gIa2.LJ();
        }
    }

    @Override // com.ss.android.ugc.aweme.search.activity.SearchResultActivity
    public final void d4(SearchResultParam param, SearchEnterParam searchEnterParam) {
        Intrinsics.checkNotNullParameter(param, "param");
        Bundle bundle = new Bundle();
        bundle.putSerializable("searchParam", param);
        bundle.putSerializable("search_enter_param", searchEnterParam);
        SearchResultCommodityFragmentForDialog searchResultCommodityFragmentForDialog = new SearchResultCommodityFragmentForDialog();
        searchResultCommodityFragmentForDialog.setArguments(bundle);
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        FragmentTransaction fragmentTransactionBeginTransaction = supportFragmentManager.beginTransaction();
        Intrinsics.checkNotNullExpressionValue(fragmentTransactionBeginTransaction, "beginTransaction(...)");
        fragmentTransactionBeginTransaction.replace(R.id.hkp, searchResultCommodityFragmentForDialog, "container");
        fragmentTransactionBeginTransaction.commitAllowingStateLoss();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchResultCommodityActivityForDialog.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    @Override // android.app.Activity
    public final void onSaveInstanceState(Bundle outState, PersistableBundle outPersistentState) {
        ViewStatus viewStatusYk1;
        int i;
        Intrinsics.checkNotNullParameter(outState, "outState");
        Intrinsics.checkNotNullParameter(outPersistentState, "outPersistentState");
        super.onSaveInstanceState(outState, outPersistentState);
        C1164450gIa c1164450gIa = this.Q;
        if (c1164450gIa != null) {
            C1163440gGx c1163440gGx = c1164450gIa.LJIIIIZZ;
            if (c1163440gGx != null) {
                viewStatusYk1 = c1163440gGx.Yk1();
            } else {
                viewStatusYk1 = null;
            }
            if (viewStatusYk1 == ViewStatus.EXPANDED) {
                i = 0;
            } else {
                i = 1;
            }
            outState.putInt("half_screen_page_status", i);
        }
    }
}
