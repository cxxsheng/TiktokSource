package com.ss.android.ugc.aweme.search.widget.configure;

import X.C1118320f6B;
import X.C1118330f6C;
import X.C1118380f6H;
import X.C1118690f6m;
import X.C1118830f70;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C464620I3t;
import X.InterfaceC1255480ifP;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.KeyEvent;
import android.widget.RemoteViews;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.squirtle.security.inlet.entry.ExportedComposeEntry;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.signal.config.DesktopSignal;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.search.widget.appwidget.actions.DySearchWidgetWordWithToolsAction2;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class SearchWidgetToolsStyleV2LaunchActivity extends AppCompatActivity implements InterfaceC1255480ifP {
    public int a;

    @Override // X.InterfaceC1255480ifP
    public final boolean s1(Activity finishActivity) {
        Intrinsics.checkNotNullParameter(finishActivity, "finishActivity");
        return true;
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sea.w.con26.sea273", "com_ss_android_ugc_aweme_search_widget_configure_SearchWidgetToolsStyleV2LaunchActivity_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.sea.w.con26.sea273", "com_ss_android_ugc_aweme_search_widget_configure_SearchWidgetToolsStyleV2LaunchActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onCreate(Bundle bundle) {
        int i;
        Bundle extras;
        ExportedComposeEntry.onExportedActivityInlet(this);
        String name = SearchWidgetToolsStyleV2LaunchActivity.class.getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(getSupportFragmentManager());
        }
        super.onCreate(bundle);
        setResult(0);
        Intent intent = getIntent();
        if (intent != null && (extras = intent.getExtras()) != null) {
            i = extras.getInt("appWidgetId", 0);
        } else {
            i = 0;
        }
        this.a = i;
        if (i == 0) {
            finish();
        }
        int i2 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("search_business_queue_signal_strategy_");
        sb.append(i2);
        String strRelease = StringBuilderCache.release(sb);
        Keva keva = C1118320f6B.LIZ;
        keva.storeString(strRelease, keva.getString("search_business_queue_signal_strategy_new", ""));
        List<DesktopSignal> listLIZ = C1118830f70.LIZ.LIZ(String.valueOf(i2), "search_business");
        C1118330f6C.LIZ.LIZ(i2, listLIZ);
        DySearchWidgetWordWithToolsAction2 dySearchWidgetWordWithToolsAction2 = DySearchWidgetWordWithToolsAction2.g;
        AppWidgetKey appWidgetKey = AppWidgetKey.SEARCH_WORD_WITH_TOOLS_WIDGET_V2;
        String packageName = getPackageName();
        dySearchWidgetWordWithToolsAction2.getClass();
        RemoteViews remoteViews = new RemoteViews(packageName, C1118690f6m.LIZIZ());
        DySearchWidgetWordWithToolsAction2.LJJLIIIJ(this, i2, appWidgetKey, listLIZ, remoteViews, true);
        C464620I3t.LJ(i2, remoteViews, null);
        Intent intent2 = new Intent();
        intent2.putExtra("appWidgetId", this.a);
        setResult(-1, intent2);
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        if (applicationContext != null) {
            C1118380f6H.LJFF.LJIIJ(applicationContext, "type_task_click", "unknow");
            finish();
            try {
                if (dySearchWidgetWordWithToolsAction2.f) {
                    int appId = appContextManager.getAppId();
                    Intent intent3 = new Intent();
                    intent3.setAction("android.intent.action.VIEW");
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("snssdk");
                    sb2.append(appId);
                    sb2.append("://");
                    intent3.setData(Uri.parse(StringBuilderCache.release(sb2)));
                    Activity validTopActivity = ActivityStack.getValidTopActivity();
                    if (validTopActivity != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(validTopActivity, intent3);
                    }
                    dySearchWidgetWordWithToolsAction2.f = false;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.con26.sea273", "com_ss_android_ugc_aweme_search_widget_configure_SearchWidgetToolsStyleV2LaunchActivity__onCreate$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "search widget error.");
            }
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), SearchWidgetToolsStyleV2LaunchActivity.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }
}
