package com.minigame.merge.miniapp.subscribe;

import X.C0J9U;
import X.C0JC2;
import X.C0JC7;
import X.C0JEW;
import X.C0JHA;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C492230JBy;
import X.C492520JDb;
import X.C492540JDd;
import Y.AObjectS302S0100000_11;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.core.IAppInfo;
import com.bytedance.bdp.appbase.ui.toast.ToastManager;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.minigame.merge.appbase.service.protocol.subscribe.entity.SubscribeMsgError;
import com.bytedance.minigame.merge.appbase.util.ResUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.tt.miniapp.view.AppbrandSwitch;
import com.tt.miniapphost.AppBrandLogger;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes4.dex */
public class SubscriptionSettingsActivity extends C0JHA {
    public BdpAppContext f;
    public SubscribeMsgService g;
    public boolean h;
    public boolean i;
    public boolean j;
    public final List<C492230JBy> k = new LinkedList();

    @Override // X.C0JHA, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        SubscribeMsgService subscribeMsgService;
        super.onStop();
        if ((this.i != this.h || !this.k.isEmpty()) && (subscribeMsgService = this.g) != null) {
            subscribeMsgService.updateSubscriptions(this.i, this.k, new C0JC2() { // from class: X.0JCB
                @Override // X.C0JC2
                public void LIZJ(String str) {
                    AppBrandLogger.i("SubscriptionSettingsActivity", "update subscription fail ,onNetworkError:", str);
                }

                @Override // X.C0JC2
                public void onInternalError(String str) {
                    AppBrandLogger.i("SubscriptionSettingsActivity", "update subscription fail ,onInternalError:", str);
                }

                @Override // X.C0JC2
                public void LIZIZ(SubscribeMsgError subscribeMsgError, String str) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update subscription fail onServerError , errMsg = ");
                    sb.append(str);
                    AppBrandLogger.i("SubscriptionSettingsActivity", StringBuilderCache.release(sb));
                }

                @Override // X.C0JC2
                public final void LIZ(List list, boolean z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("update subscription success, mainSwitch = ");
                    sb.append(z);
                    sb.append(" subscriptions = ");
                    sb.append(list);
                    AppBrandLogger.i("SubscriptionSettingsActivity", StringBuilderCache.release(sb));
                }
            });
        }
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.mi.me.m.sub.SubscriptionSettingsActivity", "com_minigame_merge_miniapp_subscribe_SubscriptionSettingsActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.mi.me.m.sub.SubscriptionSettingsActivity", "com_minigame_merge_miniapp_subscribe_SubscriptionSettingsActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.C0JHA, X.AbstractActivityC494880JMd, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        String name = getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        Intent intent = getIntent();
        if (intent == null) {
            finish();
            return;
        }
        BdpAppContext appContextByUniqueId = AppContextManager.getAppContextByUniqueId(intent.getStringExtra("key.app.context.unique.id"));
        this.f = appContextByUniqueId;
        if (appContextByUniqueId == null) {
            finish();
            return;
        }
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ActivityLancet_setContentView(this, R.layout.__res_0x7f0d2577);
        Window window = getWindow();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 67108864);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window, Integer.MIN_VALUE);
        window.setStatusBarColor(ResUtils.getColor(R.color.__res_0x7f06134d));
        ((ViewGroup) findViewById(R.id.uwk)).addView(C0JEW.LIZIZ(this, getString(R.string.__res_0x7f115aed), new AObjectS302S0100000_11(this, 13)).getRootView(), 0);
        C492540JDd c492540JDd = new C492540JDd(this, new C492520JDb());
        c492540JDd.LIZIZ(true);
        c492540JDd.LIZ(true);
        SubscribeMsgService subscribeMsgService = (SubscribeMsgService) this.f.getService(SubscribeMsgService.class);
        this.g = subscribeMsgService;
        if (subscribeMsgService == null) {
            return;
        }
        AppbrandSwitch appbrandSwitch = (AppbrandSwitch) findViewById(R.id.np8);
        final RecyclerView recyclerView = (RecyclerView) findViewById(R.id.npg);
        IAppInfo appInfo = this.f.getAppInfo();
        final TextView textView = (TextView) findViewById(R.id.np7);
        textView.setText(String.format(getString(R.string.__res_0x7f115911), appInfo.getAppName()));
        appbrandSwitch.setChecked(this.g.isLocalMainSwitchOn());
        appbrandSwitch.setToggleInterceptor(new AppbrandSwitch.ToggleInterceptor() { // from class: X.0JCA
            @Override // com.tt.miniapp.view.AppbrandSwitch.ToggleInterceptor
            public final boolean intercept() {
                Application hostApplication = HostAppInfoUtil.getHostApplication();
                boolean zIsNetworkAvailable = NetUtil.isNetworkAvailable(hostApplication);
                if (!zIsNetworkAvailable) {
                    ToastManager.getGlobalInstance().showToast(hostApplication, this.LIZ.getString(R.string.__res_0x7f115af1));
                }
                return !zIsNetworkAvailable;
            }
        });
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener(appbrandSwitch, new CompoundButton.OnCheckedChangeListener() { // from class: X.0JC8
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onMainSwitchChecked = ");
                sb.append(z);
                AppBrandLogger.i("SubscriptionSettingsActivity", StringBuilderCache.release(sb));
                this.c.i = z;
                if (z) {
                    if (recyclerView.getVisibility() != 0 && this.c.j) {
                        textView.setVisibility(0);
                        recyclerView.setVisibility(0);
                        return;
                    }
                    return;
                }
                if (recyclerView.getVisibility() != 0) {
                    return;
                }
                textView.setVisibility(8);
                recyclerView.setVisibility(8);
            }
        });
        C0J9U.LJFF(new C0JC7(this, appbrandSwitch, textView, recyclerView), ThreadPools.defaults(), true);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), getClass().getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
