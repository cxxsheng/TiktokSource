package com.tt.miniapphost.view;

import android.content.Context;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.LocaleList;
import androidx.fragment.app.FixSpecialEffectControllerSetting;
import androidx.fragment.app.IgnoreAttachWindowSpecialEffectController;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.language.LanguageChangeListener;
import com.bytedance.bdp.appbase.base.language.LanguageUtils;
import com.bytedance.bdp.appbase.base.language.LocaleManager;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.tt.miniapphost.util.DynamicAppAssetsCompat;
import java.util.List;
import java.util.Locale;

/* loaded from: classes4.dex */
public abstract class BaseActivity extends WindowAdapterActivity implements LanguageChangeListener {
    public static boolean hasSyncLocaleConfig;

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        boolean zPush = SceneContextTracker.push(this, "attachBaseContext", "activity");
        com_tt_miniapphost_view_BaseActivity_fork_by_sceneContext_attachBaseContext(context);
        SceneContextTracker.pop(zPush);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity
    public boolean isAutoSizeChangeAdapter() {
        return false;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        com_tt_miniapphost_view_BaseActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(this, bundle);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onStop() {
        com_tt_miniapphost_view_BaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(this);
    }

    @Override // android.app.Activity
    public void finish() {
        super.finish();
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
        return super.getAssets();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
        return super.getResources();
    }

    public void com_tt_miniapphost_view_BaseActivity__onStop$___twin___() {
        super.onStop();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onStop this=");
        sb.append(this);
        BdpLogger.i("BaseActivity", StringBuilderCache.release(sb));
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Context getApplicationContext() {
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(super.getApplicationContext(), super.getApplicationContext().getAssets());
        return super.getApplicationContext();
    }

    public void onLanguageChange() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onLanguageChange this=");
        sb.append(this);
        BdpLogger.i("BaseActivity", StringBuilderCache.release(sb));
        LanguageUtils.updateResourceLocale(this);
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onDestroy this=");
        sb.append(this);
        BdpLogger.i("BaseActivity", StringBuilderCache.release(sb));
        LocaleManager.getInst().unreigsterLangChangeListener(this);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        super.onStart();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onStart this=");
        sb.append(this);
        BdpLogger.i("BaseActivity", StringBuilderCache.release(sb));
        if (hasSyncLocaleConfig) {
            return;
        }
        hasSyncLocaleConfig = true;
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.ui.base.WindowAdapterActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        INVOKESPECIAL_com_tt_miniapphost_view_BaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(this, configuration);
        LanguageUtils.updateResourceLocale(this);
    }

    public static Context generateBaseContext(Context context) {
        if (Build.VERSION.SDK_INT >= 24) {
            return updateResources(context);
        }
        return context;
    }

    public static void com_tt_miniapphost_view_BaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop(BaseActivity baseActivity) {
        baseActivity.com_tt_miniapphost_view_BaseActivity__onStop$___twin___();
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(baseActivity.getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.tt.min1.v.bas183", "com_tt_miniapphost_view_BaseActivity_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static Context updateResources(Context context) {
        Resources resources = ResUtils.getResources();
        Locale currentHostSetLocale = LocaleManager.getInst().getCurrentHostSetLocale();
        if (currentHostSetLocale == null) {
            return context;
        }
        Configuration configuration = resources.getConfiguration();
        configuration.setLocale(currentHostSetLocale);
        configuration.setLayoutDirection(currentHostSetLocale);
        configuration.setLocales(new LocaleList(currentHostSetLocale));
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ContextCreateLancet_createConfigurationContext(context, configuration);
    }

    public void com_tt_miniapphost_view_BaseActivity__onCreate$___twin___(Bundle bundle) {
        super.onCreate(bundle);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#onCreate this=");
        sb.append(this);
        BdpLogger.i("BaseActivity", StringBuilderCache.release(sb));
        LanguageUtils.updateResourceLocale(this);
    }

    public void com_tt_miniapphost_view_BaseActivity_fork_by_sceneContext_attachBaseContext(Context context) {
        super.attachBaseContext(generateBaseContext(context));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#attachBaseContext this=");
        sb.append(this);
        BdpLogger.i("BaseActivity", StringBuilderCache.release(sb));
        DynamicAppAssetsCompat.ensureDynamicFeatureAssets(this, super.getAssets());
        LocaleManager.getInst().registerLangChangeListener(this, true);
    }

    public static void INVOKESPECIAL_com_tt_miniapphost_view_BaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged(WindowAdapterActivity windowAdapterActivity, Configuration configuration) {
        super.onConfigurationChanged(configuration);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return;
        }
        try {
            PadCommonServiceImpl.LIZJ().setOrientationForBehind(windowAdapterActivity, configuration);
        } catch (ClassCastException e) {
            CatcherTrace.reportThrowable(e, "c.tt.min1.v.bas183", "INVOKESPECIAL_com_tt_miniapphost_view_BaseActivity_com_ss_android_ugc_aweme_lancet_pad_PadLancet_onConfigurationChanged", "java/lang/ClassCastException", ProfileManager.VERSION);
            ALog.e("PadLancet", "setOrientationForBehind error:can't cast to Activity");
        }
    }

    public static void com_tt_miniapphost_view_BaseActivity_androidx_fragment_app_FixSpecialEffectControllerLancet_onCreate(BaseActivity baseActivity, Bundle bundle) {
        String name = baseActivity.getClass().getName();
        List<String> activityList = FixSpecialEffectControllerSetting.INSTANCE.getActivityList();
        if (activityList != null && !activityList.isEmpty() && activityList.contains(name)) {
            IgnoreAttachWindowSpecialEffectController.setController(baseActivity.getSupportFragmentManager());
        }
        baseActivity.com_tt_miniapphost_view_BaseActivity__onCreate$___twin___(bundle);
    }
}
