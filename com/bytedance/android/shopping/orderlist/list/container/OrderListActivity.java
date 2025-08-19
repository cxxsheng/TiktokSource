package com.bytedance.android.shopping.orderlist.list.container;

import X.C1261510ip8;
import X.C1261570ipE;
import X.InterfaceC359690Dwi;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.shopping.orderlist.common.monitor.error.OrderCommonErrorMonitorKt;
import com.bytedance.android.shopping.orderlist.common.monitor.firstscreen.OrderCommonFirstScreenMonitorKt;
import com.bytedance.android.shopping.orderlist.common.utils.OrderCommonLog;
import com.bytedance.android.shopping.orderlist.list.container.OrderListFragment;
import com.bytedance.android.shopping.orderlist.list.starter.OrderListParams;
import com.bytedance.android.shopping.orderlist.list.tracker.OrderListTracker;
import com.bytedance.android.shopping.orderlist.list.viewmodel.OrderListViewModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.uikit.base.AbsActivity;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.gyf.barlibrary.ImmersionBar;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import java.io.Serializable;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class OrderListActivity extends AbsActivity implements InterfaceC359690Dwi {
    public static final /* synthetic */ int c = 0;
    public ImmersionBar a;
    public OrderListFragment b;

    @Override // X.InterfaceC359690Dwi
    public final void close() {
        finish();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity
    public final void setStatusBarColor() {
        OrderCommonFirstScreenMonitorKt.LIZ("setStatusBarColor", new ALambdaS838S0100000_7(this, 820));
    }

    @Override // android.app.Activity
    public final void finish() {
        Lazy lazy = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListActivity", AFLambdaS303S0000000_7.get$arr$(515));
        super.finish();
        overridePendingTransition(0, R.anim.__res_0x7f01012b);
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onDestroy() {
        OrderListTracker orderListTracker;
        OrderListViewModel orderListViewModelZV;
        OrderListFragment orderListFragment = this.b;
        if (orderListFragment != null && (orderListViewModelZV = orderListFragment.zV()) != null) {
            orderListTracker = orderListViewModelZV.c;
        } else {
            orderListTracker = null;
        }
        OrderCommonErrorMonitorKt.LIZJ(orderListTracker, "onDestroy", new ALambdaS838S0100000_7(this, 818));
        super.onDestroy();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sh.ord1.lis.con.OrderListActivity", "com_bytedance_android_shopping_orderlist_list_container_OrderListActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.sh.ord1.lis.con.OrderListActivity", "com_bytedance_android_shopping_orderlist_list_container_OrderListActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        OrderListParams orderListParams;
        String string;
        Bundle extras;
        String name = OrderListActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        overridePendingTransition(R.anim.__res_0x7f01013d, R.anim.__res_0x7f010130);
        super.onCreate(bundle);
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2759);
        Lazy lazy = UIUtils.LIZ;
        UIUtils.LJFF(getWindow(), "#F5F6F9");
        OrderListFragment orderListFragment = null;
        Uri uri = null;
        if (bundle == null) {
            Serializable serializableExtra = getIntent().getSerializableExtra("ORDER_LIST_PARAM");
            if (serializableExtra instanceof OrderListParams) {
                orderListParams = (OrderListParams) serializableExtra;
            } else {
                orderListParams = null;
            }
            Intent intent = getIntent();
            if (intent != null && (extras = intent.getExtras()) != null) {
                string = extras.getString("PrefetchSessionId");
            } else {
                string = null;
            }
            Intent intent2 = getIntent();
            if (intent2 != null) {
                uri = (Uri) intent2.getParcelableExtra("ORDER_LIST_URI");
            }
            OrderListFragment orderListFragmentLIZ = OrderListFragment.Companion.LIZ(orderListParams, string, uri);
            this.b = orderListFragmentLIZ;
            FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
            fragmentTransactionBeginTransaction.replace(R.id.so9, orderListFragmentLIZ);
            fragmentTransactionBeginTransaction.commit();
        } else {
            Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(R.id.so9);
            if (fragmentFindFragmentById instanceof OrderListFragment) {
                orderListFragment = (OrderListFragment) fragmentFindFragmentById;
            }
            this.b = orderListFragment;
        }
        Lazy lazy2 = OrderCommonLog.LIZ;
        OrderCommonLog.LIZJ("OrderListActivity", AFLambdaS303S0000000_7.get$arr$(516));
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), OrderListActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public static final class Companion {
        public static void LIZ(Context context, OrderListParams orderListParams, String sessionId, Uri uri) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            Intrinsics.checkNotNullParameter(uri, "uri");
            Lazy lazy = OrderCommonLog.LIZ;
            OrderCommonLog.LIZJ("OrderListActivity", new ALambdaS105S1000000_7(sessionId, 69));
            Intent intent = new Intent(context, (Class<?>) OrderListActivity.class);
            Bundle bundle = new Bundle();
            bundle.putSerializable("ORDER_LIST_PARAM", orderListParams);
            bundle.putSerializable("PrefetchSessionId", sessionId);
            intent.putExtra("ORDER_LIST_URI", uri);
            intent.putExtras(bundle);
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, intent);
        }
    }
}
