package com.bytedance.ott.sourceui.api.plugin.loader;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ott.cast.entity.api.IInitCallback;
import com.bytedance.ott.cast.entity.play.PlayInfo;
import com.bytedance.ott.cast.entity.play.PlayState;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.common.CastSourceUIConfig;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceImpl;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPlayerListener;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginDepend;
import com.bytedance.ott.sourceui.api.common.interfaces.StartCastSendPlayCallBack;
import com.bytedance.ott.sourceui.api.common.utils.CastSourceUILog;
import com.bytedance.ott.sourceui.api.interfaces.ICastBridgeCallback;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourcePlayControlListener;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import com.bytedance.ott.sourceui.api.interfaces.ICloudSourceUIBindDeviceCallback;
import com.bytedance.ott.sourceui.api.live.base.LiveScreenMode;
import com.bytedance.ott.sourceui.api.live.base.ScreenMode;
import com.bytedance.ott.sourceui.api.log.CastSourceUIApiAppLogEvent;
import com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader;
import com.bytedance.ott.sourceui.api.plugin.view.CastSourceLandscapePluginLoadingActivity;
import com.bytedance.ott.sourceui.api.plugin.view.CastSourcePluginLoadingActivity;
import com.bytedance.ott.sourceui.api.plugin.view.DYFeedCastPluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.DYFeedCastPluginLoadingView;
import com.bytedance.ott.sourceui.api.plugin.view.LVCastSourcePluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.LiveCastSourcePluginLoadingDialog;
import com.bytedance.ott.sourceui.api.plugin.view.TTCastPluginLoadingDialog;
import com.bytedance.ott.sourceui.api.utils.extension.CastSourceUIDepndExtKt;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class CastSourceUIPluginController implements ICastSourceUIController, ICastPluginLoader {
    public static final Companion Companion = new Companion();
    public ICastSourceUIController castSourceUIController;
    public CastSourceUIConfig config;
    public IPluginLoadListener controllerLoadedListener;
    public boolean hasLoadPlugin;
    public volatile boolean hasPreLoadPlugin;
    public long loadPluginTimestamp;
    public volatile boolean needPluginLoaded;
    public ArrayList<IMethodAction> pendingActions = new ArrayList<>();
    public boolean lazyLoadPlugin = true;

    public static final class Companion {
    }

    public interface IMethodAction {
        void call();
    }

    public final boolean hasLoadedPlugin() {
        return this.hasLoadPlugin;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void tryReflectController() {
        tryLoadPlugin();
    }

    public final class AddGlobalPlayListenerMethodAction implements IMethodAction {
        public final ICastSourceUIPlayerListener listener;

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            CastSourceUIPluginController.this.addGlobalPlayListener(this.listener);
        }

        public AddGlobalPlayListenerMethodAction(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
            this.listener = iCastSourceUIPlayerListener;
        }
    }

    public final class AddInitCallbackMethodAction implements IMethodAction {
        public final IInitCallback callback;

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            CastSourceUIPluginController.this.addInitCallback(this.callback);
        }

        public AddInitCallbackMethodAction(IInitCallback iInitCallback) {
            this.callback = iInitCallback;
        }
    }

    public final class InitMethodAction implements IMethodAction {
        public final CastSourceUIConfig config;

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            CastSourceUIPluginController.this.init(this.config);
        }

        public InitMethodAction(CastSourceUIConfig castSourceUIConfig) {
            this.config = castSourceUIConfig;
        }
    }

    public final class PreSearchAction implements IMethodAction {
        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            CastSourceUIPluginController.this.preSearchDevice();
        }

        public PreSearchAction() {
        }
    }

    public final class RemoveGlobalPlayListenerMethodAction implements IMethodAction {
        public final ICastSourceUIPlayerListener listener;

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            CastSourceUIPluginController.this.removeGlobalPlayListener(this.listener);
        }

        public RemoveGlobalPlayListenerMethodAction(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
            this.listener = iCastSourceUIPlayerListener;
        }
    }

    public final class RemoveInitCallbackMethodAction implements IMethodAction {
        public final IInitCallback callback;

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            CastSourceUIPluginController.this.removeInitCallback(this.callback);
        }

        public RemoveInitCallbackMethodAction(IInitCallback iInitCallback) {
            this.callback = iInitCallback;
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void clearCompatibleResolution() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.clearCompatibleResolution();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void closeAllCastActivity() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.closeAllCastActivity();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void closeSearchActivity() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.closeSearchActivity();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public boolean hasLoadedController() {
        if (this.castSourceUIController != null) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void hideCastBalls() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.hideCastBalls();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void liveGoRealTime() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.liveGoRealTime();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void refreshCast() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.refreshCast();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void resetHasPlayerInfo() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.resetHasPlayerInfo();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void stopPreSearchDevice() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.stopPreSearchDevice();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void stopSearchDevice() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.stopSearchDevice();
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourceImpl getCastSourceImpl() {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastSourceImpl();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourceUIDepend getCastingDepend() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastingDepend();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourceUIDevice getCastingDevice() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastingDevice();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public PlayInfo getCastingPlayInfo() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastingPlayInfo();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public int getCurrentCastingSceneId() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCurrentCastingSceneId();
        }
        return -1;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public long getCurrentPlayPosition() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCurrentPlayPosition();
        }
        return 0L;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public ICastSourcePlayControlListener getHostPlayControlListener() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getHostPlayControlListener();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public PlayState getPlayState() {
        PlayState playState;
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null && (playState = iCastSourceUIController.getPlayState()) != null) {
            return playState;
        }
        return PlayState.UNKNOWN;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public long getVideoDuration() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getVideoDuration();
        }
        return 0L;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean hasInit() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.hasInit();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean hasSdkInit() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null && iCastSourceUIController.hasSdkInit()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isCasting() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.isCasting();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isQuickCastOpen() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.isQuickCastOpen();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public Boolean isSearchDialogShowing() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.isSearchDialogShowing();
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean performChangeLiveFlow() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.performChangeLiveFlow();
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean performOpenFeedBack() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.performOpenFeedBack();
        }
        return false;
    }

    public final class SendWebCastEventMethodAction implements IMethodAction {
        public final JSONObject data;
        public final long ddl;

        @Override // com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController.IMethodAction
        public void call() {
            if (System.currentTimeMillis() <= this.ddl) {
                CastSourceUIPluginController.this.sendWebCastEvent(this.data);
            }
        }

        public SendWebCastEventMethodAction(JSONObject jSONObject, long j) {
            this.data = jSONObject;
            this.ddl = j;
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public JSONObject getCastUISettings() {
        JSONObject castUISettings;
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null && (castUISettings = iCastSourceUIController.getCastUISettings()) != null) {
            return castUISettings;
        }
        return new JSONObject();
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public Boolean isGuideDialogShowing() {
        boolean zBooleanValue;
        Boolean boolIsGuideDialogShowing;
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null && (boolIsGuideDialogShowing = iCastSourceUIController.isGuideDialogShowing()) != null) {
            zBooleanValue = boolIsGuideDialogShowing.booleanValue();
        } else {
            zBooleanValue = false;
        }
        return Boolean.valueOf(zBooleanValue);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void preSearchDevice() {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.preSearchDevice();
        } else {
            this.pendingActions.add(new PreSearchAction());
        }
    }

    private final void tryLoadPlugin() {
        CastSourceUIConfig castSourceUIConfig;
        ICastSourceUIPluginDepend pluginDepend;
        if (this.castSourceUIController == null && (castSourceUIConfig = this.config) != null && (pluginDepend = castSourceUIConfig.getPluginDepend()) != null && pluginDepend.isPluginLoaded()) {
            CastSourceUIConfig castSourceUIConfig2 = this.config;
            if (castSourceUIConfig2 == null || castSourceUIConfig2.getPluginLoadingTest() == 0) {
                onPluginLoaded();
            }
        }
    }

    public final void onPluginLoaded() {
        if (this.castSourceUIController == null) {
            CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPluginLoaded：castSourceUIController is null. ");
            sb.append(Log.getStackTraceString(new Throwable()));
            castSourceUILog.d("CastSourceUIPluginContr", StringBuilderCache.release(sb));
            this.castSourceUIController = CastPluginLoader.INSTANCE.createSourceUIControllerReflect();
        }
        if (this.castSourceUIController != null) {
            CastSourceUILog castSourceUILog2 = CastSourceUILog.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("onPluginLoaded：");
            Thread threadCurrentThread = ThreadMethodProxy.currentThread();
            Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
            sb2.append(threadCurrentThread.getStackTrace());
            castSourceUILog2.d("CastSourceUIPluginContr", StringBuilderCache.release(sb2));
            Iterator<IMethodAction> it = this.pendingActions.iterator();
            while (it.hasNext()) {
                it.next().call();
            }
            this.pendingActions.clear();
            IPluginLoadListener iPluginLoadListener = this.controllerLoadedListener;
            if (iPluginLoadListener != null) {
                iPluginLoadListener.onSuccess();
                return;
            }
            return;
        }
        this.hasLoadPlugin = false;
        IPluginLoadListener iPluginLoadListener2 = this.controllerLoadedListener;
        if (iPluginLoadListener2 != null) {
            iPluginLoadListener2.onFailed(1, "reflect error");
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void setPluginLoadListener(IPluginLoadListener iPluginLoadListener) {
        this.controllerLoadedListener = iPluginLoadListener;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void exitCasting(String str) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.exitCasting(str);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void forceReplay(ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.forceReplay(iCastSourceUIDepend);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void hideCastBall(Activity activity) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.hideCastBall(activity);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public String getFeedBackSchema(ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getFeedBackSchema(iCastSourceUIDepend);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean getOfficialDeviceOnly(ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getOfficialDeviceOnly(iCastSourceUIDepend);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public Object getOptions(int i) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getOptions(i);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean getShowControlFeedback(ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getShowControlFeedback(iCastSourceUIDepend);
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void hideCastBall(ViewGroup viewGroup) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.hideCastBall(viewGroup);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isCastingDepend(ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.isCastingDepend(iCastSourceUIDepend);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean isOfficialDevice(ICastSourceUIDevice iCastSourceUIDevice) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.isOfficialDevice(iCastSourceUIDevice);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void addInitCallback(IInitCallback iInitCallback) {
        if (!this.lazyLoadPlugin) {
            tryLoadPlugin();
        }
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.addInitCallback(iInitCallback);
        } else {
            this.pendingActions.add(new AddInitCallbackMethodAction(iInitCallback));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void removeGlobalPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
        if (!this.lazyLoadPlugin) {
            tryLoadPlugin();
        }
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.removeGlobalPlayListener(iCastSourceUIPlayerListener);
        } else {
            this.pendingActions.add(new RemoveGlobalPlayListenerMethodAction(iCastSourceUIPlayerListener));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void removeInitCallback(IInitCallback iInitCallback) {
        if (!this.lazyLoadPlugin) {
            tryLoadPlugin();
        }
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.removeInitCallback(iInitCallback);
        } else {
            this.pendingActions.add(new RemoveInitCallbackMethodAction(iInitCallback));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void addGlobalPlayListener(ICastSourceUIPlayerListener iCastSourceUIPlayerListener) {
        CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addGlobalPlayListener：lazyLoadPlugin=");
        sb.append(this.lazyLoadPlugin);
        castSourceUILog.d("CastSourceUIPluginContr", StringBuilderCache.release(sb));
        if (!this.lazyLoadPlugin) {
            tryLoadPlugin();
        }
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.addGlobalPlayListener(iCastSourceUIPlayerListener);
        } else {
            this.pendingActions.add(new AddGlobalPlayListenerMethodAction(iCastSourceUIPlayerListener));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendWebCastEvent(JSONObject jSONObject) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.sendWebCastEvent(jSONObject);
            return;
        }
        this.pendingActions.add(new SendWebCastEventMethodAction(jSONObject, System.currentTimeMillis() + 20000));
        setPluginLoadListener(new IPluginLoadListener() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController$sendWebCastEvent$1$1
            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onSuccess() throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(null, SystemClock.uptimeMillis() - this.$this_run.loadPluginTimestamp, true, 0, null, "cast");
            }

            @Override // com.bytedance.ott.sourceui.api.plugin.loader.IPluginLoadListener
            public void onFailed(int i, String str) throws JSONException {
                CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadResult(null, SystemClock.uptimeMillis() - this.$this_run.loadPluginTimestamp, false, i, str, "cast");
            }
        });
        this.loadPluginTimestamp = SystemClock.uptimeMillis();
        ICastPluginLoader.DefaultImpls.loadPlugin$default(this, false, 1, null);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void init(CastSourceUIConfig castSourceUIConfig) {
        this.config = castSourceUIConfig;
        if (castSourceUIConfig.getDebugMode()) {
            CastSourceUILog.INSTANCE.d("CastSourceUIPluginContr", "init(): init in debug mode.");
            if (this.castSourceUIController == null && castSourceUIConfig.getPluginLoadingTest() == 0) {
                ICastSourceUIController iCastSourceUIControllerCreateSourceUIControllerReflect = CastPluginLoader.INSTANCE.createSourceUIControllerReflect();
                this.castSourceUIController = iCastSourceUIControllerCreateSourceUIControllerReflect;
                if (iCastSourceUIControllerCreateSourceUIControllerReflect != null) {
                    onPluginLoaded();
                }
            }
        }
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.init(castSourceUIConfig);
        } else {
            CastSourceUILog.INSTANCE.d("CastSourceUIPluginContr", "init(): add init actions.");
            this.pendingActions.add(new InitMethodAction(castSourceUIConfig));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public void loadPlugin(final boolean z) throws JSONException {
        final ICastSourceUIPluginDepend pluginDepend;
        if (!z) {
            if (this.hasPreLoadPlugin) {
                onPluginLoaded();
                this.hasPreLoadPlugin = false;
                return;
            } else if (this.hasLoadPlugin) {
                this.needPluginLoaded = true;
                return;
            }
        } else if (this.hasLoadPlugin) {
            return;
        }
        this.hasLoadPlugin = true;
        CastSourceUIConfig castSourceUIConfig = this.config;
        if (castSourceUIConfig != null && (pluginDepend = castSourceUIConfig.getPluginDepend()) != null) {
            if (!pluginDepend.isPluginInstalled()) {
                final long jUptimeMillis = SystemClock.uptimeMillis();
                ICastSourceUIPluginCallback iCastSourceUIPluginCallback = new ICastSourceUIPluginCallback() { // from class: com.bytedance.ott.sourceui.api.plugin.loader.CastSourceUIPluginController$loadPlugin$pluginCallback$1
                    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
                    public void onSuccess() throws JSONException {
                        CastSourceUILog.INSTANCE.d("CastSourceUIPluginContr", "loadPlugin#pluginCallback：pluginCallback");
                        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginDownloadResult(SystemClock.uptimeMillis() - jUptimeMillis, true, 0, null);
                        this.this$0.loadPluginAsync(pluginDepend, z);
                    }

                    @Override // com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIPluginCallback
                    public void onFailed(String str) throws JSONException {
                        CastSourceUILog castSourceUILog = CastSourceUILog.INSTANCE;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("loadPlugin#pluginCallback：onFailed reason=");
                        sb.append(str);
                        castSourceUILog.e("CastSourceUIPluginContr", StringBuilderCache.release(sb));
                        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginDownloadResult(SystemClock.uptimeMillis() - jUptimeMillis, false, -1, str);
                        CastSourceUIPluginController castSourceUIPluginController = this.this$0;
                        castSourceUIPluginController.hasLoadPlugin = false;
                        IPluginLoadListener iPluginLoadListener = castSourceUIPluginController.controllerLoadedListener;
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
        this.hasLoadPlugin = false;
        IPluginLoadListener iPluginLoadListener = this.controllerLoadedListener;
        if (iPluginLoadListener != null) {
            iPluginLoadListener.onFailed(2, "pluginDepend is null");
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void appendCastSDKLogCommonParams(String str, JSONObject jSONObject) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.appendCastSDKLogCommonParams(str, jSONObject);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void fetchVideoListDeviceOnly(int i, List<? extends JSONObject> list) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.fetchVideoListDeviceOnly(i, list);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void playNewCastInfo(View view, ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.playNewCastInfo(view, iCastSourceUIDepend);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendBusinessEvent(int i, JSONObject jSONObject) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.sendBusinessEvent(i, jSONObject);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendToast(ICastSourceUIDevice iCastSourceUIDevice, String str) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.sendToast(iCastSourceUIDevice, str);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void showCastBall(Activity activity, ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.showCastBall(activity, iCastSourceUIDepend);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void startCastGuideDialog(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.startCastGuideDialog(context, iCastSourceUIDepend);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void updateCastCtrlViewStatus(View view, boolean z) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.updateCastCtrlViewStatus(view, z);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void updateCastCtrlViewUIDepend(ICastSourceUIDepend iCastSourceUIDepend, View view) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.updateCastCtrlViewUIDepend(iCastSourceUIDepend, view);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastControlView(context, iCastSourceUIDepend);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastHalfControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastHalfControlView(context, iCastSourceUIDepend);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastLandscapeControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastLandscapeControlView(context, iCastSourceUIDepend);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastSearchView(context, iCastSourceUIDepend);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getInnerCastControlView(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getInnerCastControlView(context, iCastSourceUIDepend);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void sendWebCastEventWithResult(JSONObject jSONObject, ICastBridgeCallback iCastBridgeCallback) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.sendWebCastEventWithResult(jSONObject, iCastBridgeCallback);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void showCastBall(ViewGroup viewGroup, ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.showCastBall(viewGroup, iCastSourceUIDepend);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastControlActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.startCastControlActivity(context, iCastSourceUIDepend);
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastLandscapeControlActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.startCastLandscapeControlActivity(context, iCastSourceUIDepend);
        }
        return false;
    }

    public final void loadPluginAsync(ICastSourceUIPluginDepend iCastSourceUIPluginDepend, boolean z) throws JSONException {
        if (iCastSourceUIPluginDepend.isPluginLoaded() && !z) {
            onPluginLoaded();
            return;
        }
        CastSourceUIPluginController$loadPluginAsync$pluginCallback$1 castSourceUIPluginController$loadPluginAsync$pluginCallback$1 = new CastSourceUIPluginController$loadPluginAsync$pluginCallback$1(this, SystemClock.uptimeMillis(), z);
        CastSourceUIApiAppLogEvent.INSTANCE.sendPluginLoadStart();
        iCastSourceUIPluginDepend.loadPluginAsync(castSourceUIPluginController$loadPluginAsync$pluginCallback$1);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void setOptions(int i, Object... objArr) {
        if (i == 200001) {
            this.lazyLoadPlugin = !Intrinsics.areEqual(ArraysKt___ArraysKt.getOrNull(objArr, 0), Boolean.FALSE);
        }
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.setOptions(i, Arrays.copyOf(objArr, objArr.length));
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastLandscapeSearchActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.startCastLandscapeSearchActivity(context, iCastSourceUIDepend);
        }
        CastSourceUIConfig castSourceUIConfig = this.config;
        if (castSourceUIConfig != null && castSourceUIConfig.getPluginDepend() != null) {
            if (!CastSourceUIDepndExtKt.isDYFeed(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isDYMiddleVideoNewUI(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isJXAppFeed(iCastSourceUIDepend) && !CastSourceUIDepndExtKt.isHubbleAPPFeed(iCastSourceUIDepend)) {
                startSearchActivityCommon(context, iCastSourceUIDepend, true);
            } else if (iCastSourceUIDepend != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DYFeedCastPluginLoadingDialog(context, this, iCastSourceUIDepend, ScreenMode.LANDSCAPE));
                return true;
            }
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean startCastSearchActivity(Context context, ICastSourceUIDepend iCastSourceUIDepend) {
        ICastSourceUIPluginDepend pluginDepend;
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.startCastSearchActivity(context, iCastSourceUIDepend);
        }
        CastSourceUIConfig castSourceUIConfig = this.config;
        if (castSourceUIConfig != null) {
            pluginDepend = castSourceUIConfig.getPluginDepend();
        } else {
            pluginDepend = null;
        }
        if (pluginDepend == null) {
            return false;
        }
        if (CastSourceUIDepndExtKt.isDYFeed(iCastSourceUIDepend)) {
            if (iCastSourceUIDepend != null) {
                ScreenMode screenMode = ScreenMode.PORTRAIT;
                if (!iCastSourceUIDepend.showHostPortraitSearchDialog(new DYFeedCastPluginLoadingView(context, null, 0, this, iCastSourceUIDepend, screenMode))) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new DYFeedCastPluginLoadingDialog(context, this, iCastSourceUIDepend, screenMode));
                    return true;
                }
                return true;
            }
            return true;
        }
        startSearchActivityCommon(context, iCastSourceUIDepend, false);
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.plugin.loader.ICastPluginLoader
    public View getCastLandscapeSearchView2(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        return getCastLandscapeSearchView(context, iCastSourceUIDepend, z);
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public void startCastSendPlay(View view, ICastSourceUIDepend iCastSourceUIDepend, StartCastSendPlayCallBack startCastSendPlayCallBack) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            iCastSourceUIController.startCastSendPlay(view, iCastSourceUIDepend, startCastSendPlayCallBack);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getCastLandscapeSearchView(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getCastLandscapeSearchView(context, iCastSourceUIDepend, z);
        }
        return null;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public int startCast(Context context, ICastSourceUIDepend iCastSourceUIDepend, boolean z) {
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.startCast(context, iCastSourceUIDepend, z);
        }
        return -1;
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
        if (iCastSourceUIDepend != null && (CastSourceUIDepndExtKt.isDYSeriesVideo(iCastSourceUIDepend) || CastSourceUIDepndExtKt.isDYTeen(iCastSourceUIDepend))) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new LVCastSourcePluginLoadingDialog(context, this, iCastSourceUIDepend, screenMode));
        } else if (z) {
            CastSourceLandscapePluginLoadingActivity.Companion.start(context, iCastSourceUIDepend, this);
        } else {
            CastSourcePluginLoadingActivity.Companion.start(context, iCastSourceUIDepend, this);
        }
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public boolean bindDeviceWithQrCodeInfo(Context context, String str, boolean z, ICloudSourceUIBindDeviceCallback iCloudSourceUIBindDeviceCallback) {
        if (hasLoadedController()) {
            ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
            if (iCastSourceUIController == null || !iCastSourceUIController.bindDeviceWithQrCodeInfo(context, str, z, iCloudSourceUIBindDeviceCallback)) {
                return false;
            }
        } else {
            this.loadPluginTimestamp = SystemClock.uptimeMillis();
            ICastPluginLoader.DefaultImpls.loadPlugin$default(this, false, 1, null);
        }
        return true;
    }

    @Override // com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIController
    public View getLiveCastResolutionView(Context context, LiveScreenMode liveScreenMode, ICastSourceUIDepend iCastSourceUIDepend, String str, List<ResolutionInfo> list, Function1<? super ResolutionInfo, Boolean> function1, Function0<Unit> function0) {
        tryLoadPlugin();
        ICastSourceUIController iCastSourceUIController = this.castSourceUIController;
        if (iCastSourceUIController != null) {
            return iCastSourceUIController.getLiveCastResolutionView(context, liveScreenMode, iCastSourceUIDepend, str, list, function1, function0);
        }
        return null;
    }
}
