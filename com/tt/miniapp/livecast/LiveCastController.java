package com.tt.miniapp.livecast;

import android.app.Activity;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.Surface;
import com.bytedance.bdp.app.miniapp.bdpservice.livecast.BdpMiniAppLiveCastService;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.livecast.core.ILiveCastStateListener;
import com.tt.miniapp.livecast.core.LiveBizActionHandler;
import com.tt.miniapp.livecast.core.LiveCastStatus;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.livecast.core.reader.CustomerProcessFrameReader;
import com.tt.miniapp.livecast.core.reader.IFrameReader;
import com.tt.miniapp.process.bridge.InnerMiniAppProcessBridge;
import com.tt.miniapp.util.ProcessUtils;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS145S1000000_11;
import kotlin.jvm.internal.ALambdaS230S1100000_11;
import kotlin.jvm.internal.ALambdaS244S1100000_11;
import kotlin.jvm.internal.ALambdaS536S0200000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS5S1111000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class LiveCastController {
    public static final LiveCastController INSTANCE = new LiveCastController();
    public static final ConcurrentHashMap<String, IFrameReader> mHostReader = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, MiniAppLiveCastWrapper> mLiveCasterMap = new ConcurrentHashMap<>();
    public static final List<String> commandList = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"command_live_cast_start", "command_live_cast_stop", "command_live_cast_set_fps", "command_update_live_cast_surface"});

    public interface OnBeforeBackgroundListener {
        void onBeforeBackground(String str, ExitReason exitReason, Function0<Unit> function0);

        void onSlideScrollEnd(String str, boolean z);

        void onSlideScrollStart(String str);
    }

    public final List<String> getCommandList() {
        return commandList;
    }

    public final ConcurrentHashMap<String, MiniAppLiveCastWrapper> getMLiveCasterMap() {
        return mLiveCasterMap;
    }

    public static final class UnsupportedOsVersionException extends IllegalStateException {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public UnsupportedOsVersionException(String s) {
            super(s);
            Intrinsics.checkNotNullParameter(s, "s");
        }
    }

    @JvmStatic
    public static final IFrameReader getHostReader(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        return mHostReader.get(appId);
    }

    @JvmStatic
    public static final IFrameReader removeHostReader(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpLogger.i("live_cast_importance_key", "removeHostReader appId:", appId);
        return mHostReader.remove(appId);
    }

    public final synchronized BdpAppContext getCurCastAppContext(String appId) {
        BdpAppContext mAppContext;
        Intrinsics.checkNotNullParameter(appId, "appId");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper != null) {
            mAppContext = miniAppLiveCastWrapper.getMAppContext();
        } else {
            mAppContext = null;
        }
        return mAppContext;
    }

    public final synchronized boolean isLiveCasting(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        boolean z = false;
        if (miniAppLiveCastWrapper == null) {
            return false;
        }
        if (Intrinsics.areEqual(miniAppLiveCastWrapper.appId, appId)) {
            if (miniAppLiveCastWrapper.isLiveCasting()) {
                z = true;
            }
        }
        return z;
    }

    public final void pauseLiveCastManual(String appId) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseLiveCastManual appId:");
        sb.append(appId);
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper != null && miniAppLiveCastWrapper.isLiveCasting()) {
            miniAppLiveCastWrapper.pauseScreencast(null);
        }
    }

    public final synchronized void resumeLiveCastIfNeeded(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            return;
        }
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper == null) {
            return;
        }
        if (Intrinsics.areEqual(miniAppLiveCastWrapper.appId, appId) && miniAppLiveCastWrapper.isLiveCasting()) {
            Chain<Object> chainCreate = Chain.Companion.create();
            chainCreate.runOnAsync();
            chainCreate.map(new ALambdaS587S0200000_11(miniAppLiveCastWrapper, appContext, 242)).start();
        }
    }

    public final synchronized void addStateChangedListener(String appId, ILiveCastStateListener listener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper != null) {
            miniAppLiveCastWrapper.addStateChangedListener(listener);
        }
    }

    public final synchronized void removeStateChangedListener(String appId, ILiveCastStateListener listener) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(listener, "listener");
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper != null) {
            miniAppLiveCastWrapper.removeStateChangedListener(listener);
        }
    }

    public final MiniAppLiveCastWrapper createLiveCaster(BdpAppContext bdpAppContext, int i) {
        if (i == 2 && Build.VERSION.SDK_INT < 26) {
            throw new UnsupportedOsVersionException("UnsupportedOsVersionException");
        }
        String appId = bdpAppContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        return ((BdpMiniAppLiveCastService) BdpManager.getInst().getService(BdpMiniAppLiveCastService.class)).obtainScreenCaster(bdpAppContext.getApplicationContext(), i, appId, bdpAppContext.getAppInfo().getTechType(), null);
    }

    public final synchronized Chain<Throwable> stopLiveCast(BdpAppContext appContext, String str) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        String appId = appContext.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalidate appId:");
            sb.append(appId);
            return companion.simple(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper == null) {
            return Chain.Companion.simple(new IllegalStateException("liveCaster is null"));
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.join(new ALambdaS230S1100000_11(miniAppLiveCastWrapper, str, 107)).certain(new ALambdaS145S1000000_11(appId, 4));
    }

    @JvmStatic
    public static final void setLiveCoreSurface(String appId, Surface surface, CustomerProcessFrameReader customerProcessFrameReader) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("liveCoreSurface");
        sb.append(surface);
        BdpLogger.i("live_cast_importance_key", "setHostSurface appId:", appId, StringBuilderCache.release(sb));
        ConcurrentHashMap<String, IFrameReader> concurrentHashMap = mHostReader;
        if (customerProcessFrameReader == null) {
            customerProcessFrameReader = new CustomerProcessFrameReader(appId);
        }
        customerProcessFrameReader.setLiveCoreSurface(surface);
        concurrentHashMap.put(appId, customerProcessFrameReader);
    }

    public final boolean executeCommand(String appId, String command, Bundle bundle) {
        Intrinsics.checkNotNullParameter(appId, "appId");
        Intrinsics.checkNotNullParameter(command, "command");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeCommand appId:");
        sb.append(appId);
        sb.append(" command:");
        sb.append(command);
        sb.append(" process:");
        sb.append(ProcessUtils.getProcessIdentify());
        BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
        if (!commandList.contains(command)) {
            return false;
        }
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(appId);
        if (miniAppLiveCastWrapper != null && Intrinsics.areEqual(miniAppLiveCastWrapper.appId, appId)) {
            return executeCommandInternal(appId, command, bundle);
        }
        if (!ProcessUtils.isMainProcess(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication())) {
            return false;
        }
        InnerMiniAppProcessBridge.notifyLiveCastCommand(appId, command, bundle);
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private final boolean executeCommandInternal(String str, String str2, Bundle bundle) {
        Surface surface;
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = mLiveCasterMap.get(str);
        if (miniAppLiveCastWrapper == null) {
            return false;
        }
        JSONObject jSONObject = null;
        JSONObject jSONObject2 = null;
        Parcelable parcelable = null;
        Integer numValueOf = null;
        switch (str2.hashCode()) {
            case -1754425117:
                if (str2.equals("command_live_cast_stop") && bundle != null) {
                    boolean z = bundle.getBoolean("key_is_success");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("executeCommand delegate onReceivedLiveBizCastStop appId:");
                    sb.append(str);
                    sb.append(" success:");
                    sb.append(z);
                    BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb));
                    String string = bundle.getString("key_extra");
                    LiveBizActionHandler liveBizActionHandler = miniAppLiveCastWrapper.actionHandler;
                    if (string != null) {
                        jSONObject = new JSONObject(string);
                    }
                    liveBizActionHandler.onReceivedLiveBizCastStop(z, jSONObject);
                    return true;
                }
                return true;
            case -1046860021:
                if (str2.equals("command_live_cast_set_fps")) {
                    Object[] objArr = new Object[1];
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("executeCommand setPreferredFps appId:");
                    sb2.append(str);
                    sb2.append(" mCaster");
                    sb2.append(miniAppLiveCastWrapper);
                    sb2.append(" fps:");
                    if (bundle != null) {
                        numValueOf = Integer.valueOf(bundle.getInt("key_fps"));
                    }
                    sb2.append(numValueOf);
                    objArr[0] = StringBuilderCache.release(sb2);
                    BdpLogger.i("live_cast_importance_key", objArr);
                    if (bundle != null) {
                        miniAppLiveCastWrapper.setPreferredFps(bundle.getInt("key_fps"));
                        return true;
                    }
                }
                return true;
            case 1216071838:
                if (str2.equals("command_update_live_cast_surface")) {
                    Object[] objArr2 = new Object[1];
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("executeCommand updateLiveCastSurface appId:");
                    sb3.append(str);
                    sb3.append(" surface:");
                    if (bundle != null) {
                        parcelable = bundle.getParcelable("key_surface");
                    }
                    sb3.append(parcelable);
                    objArr2[0] = StringBuilderCache.release(sb3);
                    BdpLogger.i("live_cast_importance_key", objArr2);
                    if (bundle != null && (surface = (Surface) bundle.getParcelable("key_surface")) != null) {
                        IFrameReader hostReader = getHostReader(str);
                        if (hostReader instanceof CustomerProcessFrameReader) {
                            CustomerProcessFrameReader customerProcessFrameReader = (CustomerProcessFrameReader) hostReader;
                            setLiveCoreSurface(str, surface, customerProcessFrameReader);
                            customerProcessFrameReader.pushFrameWhenSurfaceUpdated();
                            return true;
                        }
                    }
                }
                return true;
            case 1447382945:
                if (str2.equals("command_live_cast_start") && bundle != null) {
                    boolean z2 = bundle.getBoolean("key_is_success");
                    Surface surface2 = (Surface) bundle.getParcelable("key_surface");
                    String string2 = bundle.getString("key_extra");
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("executeCommand delegate onReceivedLiveBizCastStart appId:");
                    sb4.append(str);
                    sb4.append("  surface:");
                    sb4.append(surface2);
                    BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb4));
                    LiveBizActionHandler liveBizActionHandler2 = miniAppLiveCastWrapper.actionHandler;
                    if (string2 != null) {
                        jSONObject2 = new JSONObject(string2);
                    }
                    liveBizActionHandler2.onReceivedLiveBizCastStart(z2, surface2, jSONObject2);
                    return true;
                }
                return true;
            default:
                return true;
        }
    }

    public final synchronized Chain<Throwable> startLiveCast(BdpAppContext appContext, boolean z, int i) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Activity currentActivity = appContext.getCurrentActivity();
        if (currentActivity == null) {
            return Chain.Companion.simple(new IllegalStateException("current activity is null"));
        }
        if (currentActivity.isFinishing()) {
            return Chain.Companion.simple(new IllegalStateException("activity is finishing"));
        }
        String appId = appContext.getAppInfo().getAppId();
        if (TextUtils.isEmpty(appId)) {
            Chain.Companion companion = Chain.Companion;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("invalidate appId:");
            sb.append(appId);
            return companion.simple(new IllegalArgumentException(StringBuilderCache.release(sb)));
        }
        ConcurrentHashMap<String, MiniAppLiveCastWrapper> concurrentHashMap = mLiveCasterMap;
        MiniAppLiveCastWrapper miniAppLiveCastWrapper = concurrentHashMap.get(appId);
        if (miniAppLiveCastWrapper != null) {
            LiveCastStatus status = miniAppLiveCastWrapper.getStatus();
            if (miniAppLiveCastWrapper.isValidate() && status.compareTo(LiveCastStatus.PREPARING) >= 0 && status.compareTo(LiveCastStatus.STOPPING) < 0) {
                if (DebugUtil.DEBUG) {
                    BdpPool.runOnMain(new ALambdaS536S0200000_11(appContext, status, 126));
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("appId:");
                sb2.append(appId);
                sb2.append(" is preparing or liveCasting status");
                sb2.append(status.getValue());
                BdpLogger.i("live_cast_importance_key", StringBuilderCache.release(sb2));
                Chain.Companion companion2 = Chain.Companion;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("appId:");
                sb3.append(appId);
                sb3.append(" is preparing or liveCasting status");
                sb3.append(status.getValue());
                return companion2.simple(new IllegalStateException(StringBuilderCache.release(sb3)));
            }
            if (!miniAppLiveCastWrapper.isValidate() || status == LiveCastStatus.STOPPED) {
                TypeIntrinsics.asMutableMap(concurrentHashMap).remove(appId);
                miniAppLiveCastWrapper.stopLiveCast(true, "invalidate liveCaster").start();
            }
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.runOnAsync();
        return chainCreate.join(new ALambdaS5S1111000_11(appContext, i, appId, z, 1)).certain(new ALambdaS244S1100000_11(appContext, appId, 6));
    }
}
