package com.bytedance.ott.sourceui.api.plugin.loader;

import android.content.Context;
import android.os.Looper;
import android.os.SystemClock;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ott.sourceui.api.CastSourceUIManager;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.view.CastSourceLandscapePluginLoadingActivity;
import com.bytedance.ott.sourceui.api.plugin.view.CastSourcePluginLoadingActivity;
import com.bytedance.ott.sourceui.api.plugin.view.DYFeedCastPluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.DYFeedCastPluginLoadingView;
import com.bytedance.ott.sourceui.api.plugin.view.LVCastSourcePluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.LiveCastSourcePluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.TTCastPluginLoadingDialog;
import com.bytedance.ott.sourceui.api.utils.extension.CastSourceUIDepndExtKt;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes44.dex */
public final class CastPluginLoader implements ICastPluginLoader {
    public static ICastSourceUIController castSourceUIController;
    public static CastSourceUIConfig config;
    public static boolean hasLoadPlugin;
    public static volatile boolean hasPreLoadPlugin;
    public static volatile boolean needPluginLoaded;
    public static IPluginLoadListener pluginLoadListener;
    public static final CastPluginLoader INSTANCE = new CastPluginLoader();
    public static final ArrayList<MethodStore> pendingMethods = new ArrayList<>();

    public final ICastSourceUIController getCastSourceUIController() {
        return castSourceUIController;
    }

    public final ArrayList<MethodStore> getPendingMethods() {
        return pendingMethods;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public boolean hasLoadedController() {
        if (castSourceUIController != null) {
            return true;
        }
        return false;
    }

    public final ICastSourceUIController createSourceUIControllerReflect() {
        try {
            SystemClock.uptimeMillis();
            Object objNewInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.ott.sourceui.service.CastSourceUIController").newInstance();
            if (!(objNewInstance instanceof ICastSourceUIController)) {
                objNewInstance = null;
            }
            ICastSourceUIController iCastSourceUIController = (ICastSourceUIController) objNewInstance;
            SystemClock.uptimeMillis();
            return iCastSourceUIController;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ott.sou1.api.plu.loa.CastPluginLoader", "createSourceUIControllerReflect", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    public final void reflectController() {
        ICastSourceUIController iCastSourceUIControllerCreateSourceUIControllerReflect = castSourceUIController;
        if (iCastSourceUIControllerCreateSourceUIControllerReflect == null && (iCastSourceUIControllerCreateSourceUIControllerReflect = createSourceUIControllerReflect()) == null) {
            hasLoadPlugin = false;
            IPluginLoadListener iPluginLoadListener = pluginLoadListener;
            if (iPluginLoadListener != null) {
                iPluginLoadListener.onFailed(1, "reflect error");
                return;
            }
            return;
        }
        castSourceUIController = iCastSourceUIControllerCreateSourceUIControllerReflect;
        Iterator<MethodStore> it = pendingMethods.iterator();
        while (it.hasNext()) {
            it.next().call(iCastSourceUIControllerCreateSourceUIControllerReflect);
        }
        pendingMethods.clear();
        IPluginLoadListener iPluginLoadListener2 = pluginLoadListener;
        if (iPluginLoadListener2 == null) {
            return;
        }
        iPluginLoadListener2.onSuccess();
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void tryReflectController() {
        CastSourceUIConfig castSourceUIConfig;
        ICastSourceUIPluginDepend pluginDepend;
        if (castSourceUIController == null && (castSourceUIConfig = config) != null && (pluginDepend = castSourceUIConfig.getPluginDepend()) != null && pluginDepend.isPluginLoaded()) {
            CastSourceUIConfig castSourceUIConfig2 = config;
            if (castSourceUIConfig2 == null || castSourceUIConfig2.getPluginLoadingTest() == 0) {
                reflectController();
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void setPluginLoadListener(IPluginLoadListener iPluginLoadListener) {
        pluginLoadListener = iPluginLoadListener;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void init(CastSourceUIConfig castSourceUIConfig) {
        config = castSourceUIConfig;
        if (castSourceUIConfig.getDebugMode() && castSourceUIController == null && castSourceUIConfig.getPluginLoadingTest() == 0) {
            ICastSourceUIController iCastSourceUIControllerCreateSourceUIControllerReflect = createSourceUIControllerReflect();
            castSourceUIController = iCastSourceUIControllerCreateSourceUIControllerReflect;
            if (iCastSourceUIControllerCreateSourceUIControllerReflect != null) {
                reflectController();
            }
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void loadPlugin(final boolean z) throws JSONException {
        final ICastSourceUIPluginDepend pluginDepend;
        if (!z) {
            if (hasPreLoadPlugin) {
                reflectController();
                hasPreLoadPlugin = false;
                return;
            } else if (hasLoadPlugin) {
                needPluginLoaded = true;
                return;
            }
        } else if (hasLoadPlugin) {
            return;
        }
        hasLoadPlugin = true;
        CastSourceUIConfig castSourceUIConfig = config;
        if (castSourceUIConfig != null && (pluginDepend = castSourceUIConfig.getPluginDepend()) != null) {
            if (!pluginDepend.isPluginInstalled()) {
                final long jUptimeMillis = SystemClock.uptimeMillis();
                ICastSourceUIPluginCallback iCastSourceUIPluginCallback = new ICastSourceUIPluginCallback() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastPluginLoader$loadPlugin$pluginCallback$1
                    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
                    public void onSuccess() throws JSONException {
                        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginDownloadResult(SystemClock.uptimeMillis() - jUptimeMillis, true, 0, null);
                        CastPluginLoader.INSTANCE.loadPluginAsync(pluginDepend, z);
                    }

                    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
                    public void onFailed(String str) throws JSONException {
                        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginDownloadResult(SystemClock.uptimeMillis() - jUptimeMillis, false, -1, str);
                        CastPluginLoader castPluginLoader = CastPluginLoader.INSTANCE;
                        CastPluginLoader.hasLoadPlugin = false;
                        IPluginLoadListener iPluginLoadListener = CastPluginLoader.pluginLoadListener;
                        if (iPluginLoadListener != null) {
                            iPluginLoadListener.onFailed(3, str);
                        }
                    }
                };
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginDownloadStart();
                pluginDepend.installPlugin(iCastSourceUIPluginCallback);
                return;
            }
            loadPluginAsync(pluginDepend, z);
            return;
        }
        hasLoadPlugin = false;
        IPluginLoadListener iPluginLoadListener = pluginLoadListener;
        if (iPluginLoadListener != null) {
            iPluginLoadListener.onFailed(2, "pluginDepend is null");
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public View getCastSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        return CastSourceUIManager.INSTANCE.getCastSearchView(context, iCastSourceUIDepend);
    }

    public final void loadPluginAsync(ICastSourceUIPluginDepend iCastSourceUIPluginDepend, final boolean z) throws JSONException {
        if (iCastSourceUIPluginDepend.isPluginLoaded() && !z) {
            reflectController();
            return;
        }
        final long jUptimeMillis = SystemClock.uptimeMillis();
        ICastSourceUIPluginCallback iCastSourceUIPluginCallback = new ICastSourceUIPluginCallback() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastPluginLoader$loadPluginAsync$pluginCallback$1
            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
            public void onSuccess() throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(SystemClock.uptimeMillis() - jUptimeMillis, true, 0, null);
                if (z) {
                    CastPluginLoader castPluginLoader = CastPluginLoader.INSTANCE;
                    if (!CastPluginLoader.needPluginLoaded) {
                        CastPluginLoader.hasPreLoadPlugin = true;
                        return;
                    } else {
                        CastPluginLoader.hasPreLoadPlugin = false;
                        CastPluginLoader.needPluginLoaded = false;
                    }
                }
                if (!Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "CastPluginLoader$loadPluginAsync$pluginCallback$1_onSuccess");
                    transmitHandler.post(new Runnable() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastPluginLoader$loadPluginAsync$pluginCallback$1$onSuccess$1
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            CastPluginLoader.INSTANCE.reflectController();
                        }
                    });
                    return;
                }
                CastPluginLoader.INSTANCE.reflectController();
            }

            @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
            public void onFailed(String str) throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(SystemClock.uptimeMillis() - jUptimeMillis, false, -1, str);
                CastPluginLoader castPluginLoader = CastPluginLoader.INSTANCE;
                CastPluginLoader.hasLoadPlugin = false;
                IPluginLoadListener iPluginLoadListener = CastPluginLoader.pluginLoadListener;
                if (iPluginLoadListener != null) {
                    iPluginLoadListener.onFailed(3, str);
                }
            }
        };
        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadStart();
        iCastSourceUIPluginDepend.loadPluginAsync(iCastSourceUIPluginCallback);
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public View getCastLandscapeSearchView2(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        return CastSourceUIManager.INSTANCE.getCastLandscapeSearchView(context, iCastSourceUIDepend, z);
    }

    private final void startSearchActivityCommon(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        ScreenMode screenMode;
        Integer numValueOf;
        LiveScreenMode liveScreenMode;
        if (z) {
            screenMode = ScreenMode.LANDSCAPE;
        } else {
            screenMode = ScreenMode.PORTRAIT;
        }
        if (iCastSourceUIDepend != null && iCastSourceUIDepend.isTTStyle()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new TTCastPluginLoadingDialog(context, this, iCastSourceUIDepend, screenMode));
            return;
        }
        Integer[] numArr = {104, 106, 107};
        if (iCastSourceUIDepend != null) {
            numValueOf = Integer.valueOf(iCastSourceUIDepend.getSceneId());
        } else {
            numValueOf = null;
        }
        if (ArraysKt___ArraysKt.contains(numArr, numValueOf)) {
            if (iCastSourceUIDepend == null || (liveScreenMode = iCastSourceUIDepend.getLiveScreenMode()) == null) {
                if (z) {
                    liveScreenMode = LiveScreenMode.FULL_SCREEN;
                } else {
                    liveScreenMode = LiveScreenMode.PORTRAIT_SCREEN;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LiveCastSourcePluginLoadingDialog(context, this, iCastSourceUIDepend, liveScreenMode));
            return;
        }
        if (iCastSourceUIDepend != null && CastSourceUIDepndExtKt.isDYSeriesVideo(iCastSourceUIDepend)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LVCastSourcePluginLoadingDialog(context, this, iCastSourceUIDepend, screenMode));
        } else if (z) {
            CastSourceLandscapePluginLoadingActivity.Companion.start(context, iCastSourceUIDepend, this);
        } else {
            CastSourcePluginLoadingActivity.Companion.start(context, iCastSourceUIDepend, this);
        }
    }

    public final void showPluginLoadingDialog(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        CastSourceUIConfig castSourceUIConfig;
        if (context != null && iCastSourceUIDepend != null && (castSourceUIConfig = config) != null && castSourceUIConfig.getPluginDepend() != null) {
            if (z) {
                if (!CastSourceUIDepndExtKt.isDYFeed(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isDYMiddleVideoNewUI(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isJXAppFeed(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isHubbleAPPFeed(iCastSourceUIDepend)) {
                    startSearchActivityCommon(context, iCastSourceUIDepend, true);
                    return;
                } else {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DYFeedCastPluginLoadingDialog(context, this, iCastSourceUIDepend, ScreenMode.LANDSCAPE));
                    return;
                }
            }
            if (!CastSourceUIDepndExtKt.isDYFeed(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isJXAppFeed(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isHubbleAPPFeed(iCastSourceUIDepend)) {
                startSearchActivityCommon(context, iCastSourceUIDepend, false);
                return;
            }
            ScreenMode screenMode = ScreenMode.PORTRAIT;
            if (iCastSourceUIDepend.showHostPortraitSearchDialog(new DYFeedCastPluginLoadingView(context, null, 0, this, iCastSourceUIDepend, screenMode))) {
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DYFeedCastPluginLoadingDialog(context, this, iCastSourceUIDepend, screenMode));
        }
    }
}
