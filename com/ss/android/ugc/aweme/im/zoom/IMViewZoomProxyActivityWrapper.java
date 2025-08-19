package com.ss.android.ugc.aweme.im.zoom;

import X.AbstractC1846960y3P;
import X.ActivityC20710815uJ;
import X.C1261510ip8;
import X.C1261570ipE;
import X.C1846730y32;
import X.C1846740y33;
import X.C20644915jg;
import X.C619270OAo;
import X.InterfaceC19307410Yr;
import android.app.Fragment;
import android.app.FragmentManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuInflater;
import android.view.Window;
import android.view.WindowManager;
import androidx.core.view.KeyEventDispatcher;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStore;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sysoptimizer.EnterTransitionCrashOptimizer;
import com.ss.android.ugc.aweme.im.abtest.ImBigFontModeLockAndMemOpt;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner;
import com.ss.android.ugc.aweme.lancet.jarvis.UserActionLancet;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS567S0200000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class IMViewZoomProxyActivityWrapper extends FragmentActivity implements InterfaceC19307410Yr, QViewModelOwner {
    public final FragmentActivity a;
    public final Resources b;
    public final Resources.Theme c;
    public final float d;
    public final C1846730y32 e;
    public final Boolean f;
    public final Lazy g;
    public final ConcurrentHashMap<Thread, C20644915jg> h;

    @Override // X.InterfaceC19307410Yr
    public final boolean c0() {
        return true;
    }

    @Override // android.app.Activity
    public final void finish() {
        this.a.finish();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final ApplicationInfo getApplicationInfo() {
        ApplicationInfo applicationInfo = this.a.getApplicationInfo();
        Intrinsics.checkNotNullExpressionValue(applicationInfo, "getApplicationInfo(...)");
        return applicationInfo;
    }

    @Override // android.app.Activity
    public final FragmentManager getFragmentManager() {
        FragmentManager fragmentManager = this.a.getFragmentManager();
        Intrinsics.checkNotNullExpressionValue(fragmentManager, "getFragmentManager(...)");
        return fragmentManager;
    }

    @Override // android.app.Activity
    public final Intent getIntent() {
        Intent intent = this.a.getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }

    @Override // android.app.Activity
    public final MenuInflater getMenuInflater() {
        MenuInflater menuInflater = this.a.getMenuInflater();
        Intrinsics.checkNotNullExpressionValue(menuInflater, "getMenuInflater(...)");
        return menuInflater;
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final androidx.fragment.app.FragmentManager getSupportFragmentManager() {
        androidx.fragment.app.FragmentManager supportFragmentManager = this.a.getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        return supportFragmentManager;
    }

    @Override // androidx.activity.ComponentActivity, androidx.lifecycle.ViewModelStoreOwner
    public final ViewModelStore getViewModelStore() {
        ViewModelStore viewModelStore = this.a.getViewModelStore();
        Intrinsics.checkNotNullExpressionValue(viewModelStore, "<get-viewModelStore>(...)");
        return viewModelStore;
    }

    @Override // android.app.Activity
    public final Window getWindow() {
        Window window = this.a.getWindow();
        Intrinsics.checkNotNullExpressionValue(window, "getWindow(...)");
        return window;
    }

    @Override // android.app.Activity
    public final WindowManager getWindowManager() {
        WindowManager windowManager = this.a.getWindowManager();
        Intrinsics.checkNotNullExpressionValue(windowManager, "getWindowManager(...)");
        return windowManager;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final AssetManager getAssets() {
        AssetManager assets;
        Resources resources = this.b;
        if (resources == null || (assets = resources.getAssets()) == null) {
            return ((ActivityC20710815uJ) this.g.getValue()).getAssets();
        }
        return assets;
    }

    @Override // android.app.Activity
    public final ComponentName getComponentName() {
        if (IMLargeFontModelLocalClassFix.LIZ()) {
            return this.a.getComponentName();
        }
        return super.getComponentName();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModelOwner
    public final ViewModelProvider.Factory getFactory() {
        KeyEventDispatcher.Component component = this.a;
        if (component instanceof QViewModelOwner) {
            return ((QViewModelOwner) component).getFactory();
        }
        return new ViewModelProvider.NewInstanceFactory();
    }

    @Override // android.app.Activity
    public final LayoutInflater getLayoutInflater() {
        if (IMLargeFontModeOptSwitcher.LIZ().getHookInflater()) {
            return new C20644915jg(this);
        }
        LayoutInflater layoutInflaterCloneInContext = this.a.getLayoutInflater().cloneInContext(this);
        Intrinsics.checkNotNullExpressionValue(layoutInflaterCloneInContext, "cloneInContext(...)");
        return layoutInflaterCloneInContext;
    }

    @Override // androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, androidx.lifecycle.LifecycleOwner
    public final Lifecycle getLifecycle() {
        FragmentActivity fragmentActivity = this.a;
        if (fragmentActivity != null) {
            Lifecycle lifecycle = fragmentActivity.getLifecycle();
            Intrinsics.checkNotNullExpressionValue(lifecycle, "<get-lifecycle>(...)");
            return lifecycle;
        }
        Lifecycle lifecycle2 = super.getLifecycle();
        Intrinsics.checkNotNullExpressionValue(lifecycle2, "<get-lifecycle>(...)");
        return lifecycle2;
    }

    @Override // android.app.Activity
    public final String getLocalClassName() {
        if (IMLargeFontModelLocalClassFix.LIZ()) {
            String localClassName = this.a.getLocalClassName();
            Intrinsics.checkNotNull(localClassName);
            return localClassName;
        }
        String localClassName2 = super.getLocalClassName();
        Intrinsics.checkNotNull(localClassName2);
        return localClassName2;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources getResources() {
        Resources resources = this.b;
        if (resources == null) {
            return ((ActivityC20710815uJ) this.g.getValue()).getResources();
        }
        return resources;
    }

    @Override // android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Resources.Theme getTheme() {
        Resources.Theme theme = this.c;
        if (theme == null) {
            return ((ActivityC20710815uJ) this.g.getValue()).getTheme();
        }
        return theme;
    }

    public final int hashCode() {
        return super.hashCode() + Float.floatToIntBits(this.e.LIZIZ) + Float.floatToIntBits(this.e.LIZ);
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onResume() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreResumeAop(this);
        super.onResume();
    }

    @Override // androidx.fragment.app.FragmentActivity, android.app.Activity
    public final void onStart() {
        BtmSDK.INSTANCE.getService().getActivityLifeCycleAopListener().onActivityPreStartAop(this);
        super.onStart();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public final void onStop() {
        super.onStop();
        if (EnterTransitionCrashOptimizer.getContext() != null) {
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.zo.IMViewZoomProxyActivityWrapper", "com_ss_android_ugc_aweme_im_zoom_IMViewZoomProxyActivityWrapper_com_bytedance_sysoptimizer_EnterTransitionLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        try {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(getWindow()).getViewTreeObserver().dispatchOnPreDraw();
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.i.zo.IMViewZoomProxyActivityWrapper", "com_ss_android_ugc_aweme_im_zoom_IMViewZoomProxyActivityWrapper_com_ss_android_ugc_aweme_lancet_ActivityEnterTransitionCoordinatorLancet_onStop", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public final boolean equals(Object obj) {
        return super.equals(obj);
    }

    @Override // android.app.Activity
    public final void finishActivity(int i) {
        this.a.finishActivity(i);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public final String getSystemServiceName(Class<?> serviceClass) {
        Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
        return this.a.getSystemServiceName(serviceClass);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent);
    }

    @Override // android.app.Activity, android.view.ContextThemeWrapper, android.content.ContextWrapper, android.content.Context
    public final Object getSystemService(String name) {
        C20644915jg c20644915jgPutIfAbsent;
        Intrinsics.checkNotNullParameter(name, "name");
        if (ImBigFontModeLockAndMemOpt.LIZ()) {
            if (Intrinsics.areEqual(name, "layout_inflater")) {
                if (IMLargeFontModeOptSwitcher.LIZ().getHookInflater()) {
                    if (ImBigFontModeLockAndMemOpt.LIZ()) {
                        ConcurrentHashMap<Thread, C20644915jg> concurrentHashMap = this.h;
                        Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                        C20644915jg c20644915jg = concurrentHashMap.get(threadCurrentThread);
                        if (c20644915jg == null && (c20644915jgPutIfAbsent = concurrentHashMap.putIfAbsent(threadCurrentThread, (c20644915jg = new C20644915jg(this)))) != null) {
                            return c20644915jgPutIfAbsent;
                        }
                        return c20644915jg;
                    }
                    return new C20644915jg(this);
                }
                return LayoutInflater.from(this.a).cloneInContext(this);
            }
            return this.a.getSystemService(name);
        }
        if (Intrinsics.areEqual(name, "layout_inflater")) {
            if (IMLargeFontModeOptSwitcher.LIZ().getHookInflater()) {
                return new C20644915jg(this);
            }
            return LayoutInflater.from(this.a).cloneInContext(this);
        }
        return this.a.getSystemService(name);
    }

    @Override // android.app.Activity, android.content.ContextWrapper, android.content.Context
    public final void startActivity(Intent intent, Bundle bundle) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(this.a, intent, bundle);
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivityForResult(this.a, intent, i);
    }

    @Override // android.app.Activity, android.view.KeyEvent.Callback
    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        long interactionEventType = UserActionLancet.getInteractionEventType(i);
        if (C1261570ipE.LIZIZ() && interactionEventType > 0 && C1261510ip8.LIZ) {
            C1261570ipE.LJ(interactionEventType, System.currentTimeMillis(), IMViewZoomProxyActivityWrapper.class.getName(), null);
        }
        return super.onKeyDown(i, keyEvent);
    }

    public IMViewZoomProxyActivityWrapper(FragmentActivity delegate, AbstractC1846960y3P scene) throws IllegalAccessException, IllegalArgumentException {
        Resources resources;
        Resources.Theme themeNewTheme;
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = delegate;
        this.d = 1.0f;
        this.e = new C1846730y32(new C1846740y33());
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS567S0200000_42(this, scene, 33));
        this.g = lazy;
        ((Field) Reflect.LIZIZ.getValue()).LIZIZ(this, delegate);
        ((Field) Reflect.LIZJ.getValue()).LIZIZ(this, delegate.getApplication());
        Object objLIZ = Reflect.LIZ().LIZ(delegate);
        Intrinsics.checkNotNull(objLIZ, "null cannot be cast to non-null type kotlin.Int");
        Reflect.LIZ().LIZIZ(this, objLIZ);
        if (ImBigFontModeLockAndMemOpt.LIZ()) {
            Resources resources2 = ((ActivityC20710815uJ) lazy.getValue()).getResources();
            if (resources2 != null) {
                C1846730y32 c1846730y32LIZLLL = IMViewZoomHelper.LIZLLL(resources2, scene);
                this.e = c1846730y32LIZLLL;
                this.d = c1846730y32LIZLLL.LIZIZ;
            }
        } else {
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayMetrics.setTo(delegate.getResources().getDisplayMetrics());
            Configuration configuration = new Configuration();
            configuration.setTo(delegate.getResources().getConfiguration());
            if (OldPluginService.createIPluginServicebyMonsterPlugin(false).isMiraResources(delegate.getResources())) {
                resources = OldPluginService.createIPluginServicebyMonsterPlugin(false).wrapperWithMira(new Resources(delegate.getAssets(), displayMetrics, configuration));
            } else {
                resources = new Resources(delegate.getAssets(), displayMetrics, configuration);
            }
            this.b = resources;
            if (resources != null && (themeNewTheme = resources.newTheme()) != null) {
                themeNewTheme.setTo(delegate.getTheme());
            } else {
                themeNewTheme = null;
            }
            this.c = themeNewTheme;
            if (resources != null) {
                C1846730y32 c1846730y32LIZLLL2 = IMViewZoomHelper.LIZLLL(resources, scene);
                this.e = c1846730y32LIZLLL2;
                this.d = c1846730y32LIZLLL2.LIZIZ;
            }
            this.f = Boolean.valueOf(C619270OAo.LIZ(this));
        }
        this.h = new ConcurrentHashMap<>();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void startActivityForResult(Intent intent, int i, Bundle bundle) {
        this.a.startActivityForResult(intent, i, bundle);
    }

    @Override // android.app.Activity
    public final void startActivityFromFragment(Fragment fragment, Intent intent, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a.startActivityFromFragment(fragment, intent, i);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void startActivityFromFragment(androidx.fragment.app.Fragment fragment, Intent intent, int i) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a.startActivityFromFragment(fragment, intent, i);
    }

    @Override // android.app.Activity
    public final void startActivityFromFragment(Fragment fragment, Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a.startActivityFromFragment(fragment, intent, i, bundle);
    }

    @Override // androidx.fragment.app.FragmentActivity
    public final void startActivityFromFragment(androidx.fragment.app.Fragment fragment, Intent intent, int i, Bundle bundle) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a.startActivityFromFragment(fragment, intent, i, bundle);
    }
}
