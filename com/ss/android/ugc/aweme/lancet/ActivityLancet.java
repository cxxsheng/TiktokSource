package com.ss.android.ugc.aweme.lancet;

import X.C1275970jCS;
import X.C1E8F;
import X.C1E8G;
import X.C1E8H;
import X.C1E8I;
import X.C709802j7;
import X.C818160VwR;
import android.app.Activity;
import android.content.ComponentCallbacks;
import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.os.Looper;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.experiment.ResourceOptExp;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.homepage.experiment.FixGetColorExperiment;
import com.ss.android.ugc.aweme.lancet.live.LiveLeakOpt;
import com.ss.android.ugc.aweme.lancet.miuiwidget.MiuiOptLancet;
import com.ss.android.ugc.aweme.ml.api.MLCommonService;
import com.ss.android.ugc.aweme.ml.video.channel.api.IMLVideoChannelService;
import com.ss.android.ugc.aweme.mute.mutebusiness.serviceimpl.MuteModeServiceImpl;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.setting.DyLiteThemeAdapter;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.utils.VideoBrightHelper;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import me.ele.lancet.base.Origin;
import me.ele.lancet.base.This;

/* loaded from: classes46.dex */
public class ActivityLancet {
    public static boolean hasAdaptedForDyLite;
    public static boolean hasRegisterListener;
    public static Object lastActivityCls;
    public static WeakReference<Resources> lastHasUpdateResourcesRef;
    public static ComponentCallbacks configurationChangedListener = new ComponentCallbacks() { // from class: com.ss.android.ugc.aweme.lancet.ActivityLancet.1
        @Override // android.content.ComponentCallbacks
        public void onLowMemory() {
        }

        @Override // android.content.ComponentCallbacks
        public void onConfigurationChanged(Configuration configuration) {
            ActivityLancet.lastHasUpdateResourcesRef = null;
            ActivityLancet.lastActivityCls = null;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onConfigurationChanged:");
            sb.append(configuration);
            CrashlyticsWrapper.log("ATheme_ActivityLancet", StringBuilderCache.release(sb));
        }
    };
    public static final Map<String, Integer> permissionMap = new ConcurrentHashMap();

    public static void cleanPermissionMap() {
        permissionMap.clear();
    }

    public void onPause() {
        cleanPermissionMap();
        Origin.callVoid();
    }

    public void onResume() {
        cleanPermissionMap();
        Origin.callVoid();
    }

    public void onDestroy() {
        Object obj = This.get();
        if (obj instanceof Activity) {
            LiveLeakOpt.INSTANCE.exit((Activity) obj);
        }
        Origin.callVoid();
    }

    public Resources getResources() throws NoSuchFieldException, NoSuchMethodException, SecurityException {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return (Resources) Origin.call();
        }
        Resources resources = (Resources) Origin.call();
        Activity activity = (Activity) This.get();
        Class<?> cls = activity.getClass();
        WeakReference<Resources> weakReference = lastHasUpdateResourcesRef;
        if (weakReference != null && lastActivityCls == cls && weakReference.get() == resources && lastActivityCls == cls) {
            return resources;
        }
        Object obj = This.get();
        if (obj instanceof C1E8I) {
            ((C1E8I) obj).LJIIL();
        } else if (obj instanceof C1E8F) {
            ((C1E8F) obj).LJIIL();
        } else if (obj instanceof C1E8G) {
            ((C1E8G) obj).LJIIL();
        } else if (obj instanceof C1E8H) {
            ((C1E8H) obj).LJIIL();
        } else {
            TiktokSkinHelper.supportResourceNightMode(resources);
        }
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (appContextManager.isDouyinLite() && Build.VERSION.SDK_INT >= 30) {
            DyLiteThemeAdapter dyLiteThemeAdapter = DyLiteThemeAdapter.INSTANCE;
            if (!dyLiteThemeAdapter.getHasAdapted().booleanValue() && AccountProxyService.userService().isLogin()) {
                Resources realResources = OldPluginService.createIPluginServicebyMonsterPlugin(false).getRealResources(resources);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(realResources, realResources.getConfiguration(), realResources.getDisplayMetrics());
                dyLiteThemeAdapter.setHasAdapted(Boolean.TRUE);
            }
        }
        if (appContextManager.isJingXuan() && Build.VERSION.SDK_INT >= 31 && JXDarkModeFixExperiment.INSTANCE.isEnabled()) {
            Resources realResources2 = OldPluginService.createIPluginServicebyMonsterPlugin(false).getRealResources(resources);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(realResources2, realResources2.getConfiguration(), realResources2.getDisplayMetrics());
        }
        C1275970jCS.LIZIZ((Context) This.get(), resources);
        if (((Boolean) ResourceOptExp.LIZ.getValue()).booleanValue()) {
            lastHasUpdateResourcesRef = new WeakReference<>(resources);
            lastActivityCls = cls;
            if (!hasRegisterListener && activity.getApplication() != null) {
                activity.getApplication().registerComponentCallbacks(configurationChangedListener);
                hasRegisterListener = true;
            }
        }
        return resources;
    }

    public static void flush(Resources resources) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
        } else {
            TiktokSkinHelper.flush(resources);
        }
    }

    public void onCreate(Bundle bundle) {
        Object obj = This.get();
        if (obj instanceof Activity) {
            LiveLeakOpt.INSTANCE.enter((Activity) obj);
        }
        Origin.callVoid();
    }

    public static int getPermission(String str) {
        Integer num;
        if (!PermissionCheckOpt.isEnable() || !C709802j7.LIZIZ() || str == null || (num = permissionMap.get(str)) == null) {
            return UserPublishActiveness.INVALID_VALUE;
        }
        return num.intValue();
    }

    public final int getColor1(int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ((Integer) Origin.call()).intValue();
        }
        Context context = (Context) This.get();
        int iIntValue = ((Integer) Origin.call()).intValue();
        if (forceUpdateConfiguration(context.getResources(), i, iIntValue)) {
            return ((Integer) Origin.call()).intValue();
        }
        return iIntValue;
    }

    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatch key event: ");
        sb.append(keyEvent.getKeyCode());
        CrashlyticsWrapper.log("mute_open_douyin", StringBuilderCache.release(sb));
        if (!MuteModeServiceImpl.LJJ().LJ(keyEvent.getKeyCode())) {
            IMLVideoChannelService.CC.get().LJ(keyEvent.getKeyCode());
            if (!((Boolean) Origin.call()).booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    public <T extends View> T findViewById(int i) {
        T t2;
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper() != Looper.myLooper()) {
            synchronized (C818160VwR.g) {
                t2 = (T) OdViewStubUtil.handleOdViewById((View) Origin.call(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) This.get()).getWindow()), i);
            }
            return t2;
        }
        return (T) OdViewStubUtil.handleOdViewById((View) Origin.call(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) This.get()).getWindow()), i);
    }

    public int getColor(int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ((Integer) Origin.call()).intValue();
        }
        if (MiuiOptLancet.INSTANCE.isMiuiWidget()) {
            return ((Integer) Origin.call()).intValue();
        }
        Resources resources = (Resources) This.get();
        int iIntValue = ((Integer) Origin.call()).intValue();
        if (forceUpdateConfiguration(resources, i, iIntValue)) {
            return ((Integer) Origin.call()).intValue();
        }
        return iIntValue;
    }

    public void onWindowFocusChanged(boolean z) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        if (This.get() instanceof Activity) {
            if (PlayerSettingCenter.getHandleBrightOnWindowFocusChanged()) {
                VideoBrightHelper.getInstance().recoverSystemAdjust((Activity) This.get(), z);
            }
            MLCommonService.instance().onWindowFocusChanged((Activity) This.get(), z);
            SplashAdServices.getSplashServiceV2().onWindowFocusChanged((Activity) This.get(), z);
        }
        Origin.callVoid();
    }

    public static void updatePermission(String str, int i) {
        if (str != null) {
            permissionMap.put(str, Integer.valueOf(i));
        }
    }

    public static void updatePermissions(String[] strArr, int[] iArr) {
        if (strArr == null || iArr == null || strArr.length != iArr.length) {
            return;
        }
        for (int i = 0; i < strArr.length; i++) {
            updatePermission(strArr[i], iArr[i]);
        }
    }

    public static int checkSelfPermission(Context context, String str) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ((Integer) Origin.call()).intValue();
        }
        int permission = getPermission(str);
        if (permission == Integer.MAX_VALUE) {
            int iIntValue = ((Integer) Origin.call()).intValue();
            updatePermission(str, iIntValue);
            return iIntValue;
        }
        return permission;
    }

    public static int getColor2(Context context, int i) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            return ((Integer) Origin.call()).intValue();
        }
        int iIntValue = ((Integer) Origin.call()).intValue();
        System.currentTimeMillis();
        if (forceUpdateConfiguration(context.getResources(), i, iIntValue)) {
            iIntValue = ((Integer) Origin.call()).intValue();
        }
        System.currentTimeMillis();
        return iIntValue;
    }

    public void updateConfiguration(Configuration configuration, DisplayMetrics displayMetrics) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            Origin.callVoid();
            return;
        }
        TiktokSkinHelper.supportResUpdateConfig(configuration);
        Origin.callVoid();
        if (Build.VERSION.SDK_INT >= 26) {
            TiktokSkinHelper.flush((Resources) This.get());
        }
        lastHasUpdateResourcesRef = null;
        lastActivityCls = null;
    }

    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        updatePermissions(strArr, iArr);
        Origin.callVoid();
    }

    public static boolean forceUpdateConfiguration(Resources resources, int i, int i2) throws NoSuchFieldException, Resources.NotFoundException, NoSuchMethodException, SecurityException {
        String resourceName;
        Lazy lazy = FixGetColorExperiment.LIZ;
        if (((Boolean) FixGetColorExperiment.LIZ.getValue()).booleanValue() && AppContextManager.INSTANCE.isDouyinLite() && TiktokSkinHelper.isNightMode()) {
            try {
                resourceName = resources.getResourceName(i);
            } catch (Resources.NotFoundException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.la.ActivityLancet", "forceUpdateConfiguration", "android/content/res/Resources$NotFoundException", ProfileManager.VERSION);
                resourceName = "";
            }
            if (!"com.ss.android.ugc.aweme:color/TextPrimary".equals(resourceName) && !"com.ss.android.ugc.aweme.lite:color/TextPrimary".equals(resourceName)) {
                if (("com.ss.android.ugc.aweme:color/BGSecondary".equals(resourceName) || "com.ss.android.ugc.aweme.lite:color/BGSecondary".equals(resourceName)) && "ffffffff".equalsIgnoreCase(Integer.toHexString(i2))) {
                    TiktokSkinHelper.supportResourceNightMode(resources, true);
                    CrashlyticsWrapper.log("ATheme_ActivityLancet", "forceUpdateConfiguration triggered.");
                    return true;
                }
            } else if ("ff161823".equalsIgnoreCase(Integer.toHexString(i2))) {
                TiktokSkinHelper.supportResourceNightMode(resources, true);
                CrashlyticsWrapper.log("ATheme_ActivityLancet", "forceUpdateConfiguration triggered.");
                return true;
            }
        }
        return false;
    }
}
