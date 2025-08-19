package com.bytedance.minigame.merge.app.miniapp.core.appinst;

import Y.ARunnableS14S2100000_11;
import Y.ARunnableS37S1200000_11;
import Y.ARunnableS39S1000000_11;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance;
import com.bytedance.bdp.bdpbase.core.BdpAppInstanceEventListener;
import com.bytedance.bdp.bdpbase.core.BdpResultListener;
import com.bytedance.bdp.bdpbase.core.BdpStartUpParam;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventDispatcher;
import com.bytedance.minigame.merge.appbase.service.protocol.media.AudioService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.directplay.FeedDirectPlayController;
import com.minigame.merge.miniapp.game.directplay.MiniGameActivityProxyHelper;
import com.minigame.merge.miniapp.game.directplay.MiniGameViewService;
import com.minigame.merge.miniapp.livecast.MiniGameLiveCastController;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.process.manager.base.LaunchInfo;
import java.io.ByteArrayOutputStream;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class MiniAppInstance extends AbsBdpAppInstance {
    public static final Companion Companion = new Companion();
    public BdpAppContext appContext;
    public final Lazy eventDispatcher$delegate;
    public final String launchId;
    public final SchemaInfo schemeInfo;

    public static final class Companion {
    }

    public final String getLaunchId() {
        return this.launchId;
    }

    public final SchemaInfo getSchemeInfo() {
        return this.schemeInfo;
    }

    public static final Bundle executeCommand$success() {
        return executeCommand$buildBundle$default(0, null, 2, null);
    }

    private final BdpAppContext getAppContext() {
        BdpAppContext bdpAppContext = this.appContext;
        if (bdpAppContext != null) {
            return bdpAppContext;
        }
        return AppContextManager.getAppContextByAppId(this.schemeInfo.getAppId());
    }

    private final MiniGameEventDispatcher getEventDispatcher() {
        return (MiniGameEventDispatcher) this.eventDispatcher$delegate.getValue();
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void finish() {
        BdpAppContext appContext = getAppContext();
        if (appContext != null) {
            AppContextManager.finishAppContext(appContext, 1);
        }
    }

    public final void bindAppContext(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.appContext = appContext;
    }

    public static final Bundle executeCommand$buildBundle(int i, String str) {
        Bundle bundle = new Bundle();
        bundle.putInt("error_code", i);
        bundle.putString("error_msg", str);
        return bundle;
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void addEventListener(String event, BdpAppInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventDispatcher().addEventListener(event, listener);
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void removeEventListener(String event, BdpAppInstanceEventListener listener) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(listener, "listener");
        getEventDispatcher().removeEventListener(event);
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public Bundle executeCommand(String str, Bundle bundle) {
        BdpAppContext appContextByAppId;
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("executeCommand, command=");
        sb.append(str);
        sb.append(", params=");
        sb.append(bundle);
        BdpLogger.i("MiniAppInstance", StringBuilderCache.release(sb));
        if (str == null || TextUtils.isEmpty(str)) {
            return executeCommand$buildBundle(-1, "command is empty");
        }
        try {
            ConcurrentHashMap<String, Bundle> concurrentHashMap = FeedDirectPlayController.LIZ;
            if (FeedDirectPlayController.LIZIZ.contains(str)) {
                BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS14S2100000_11(this.schemeInfo.getAppId(), str, bundle, 1));
            } else {
                MiniGameLiveCastController miniGameLiveCastController = MiniGameLiveCastController.LIZ;
                if (MiniGameLiveCastController.LJ.contains(str)) {
                    BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS14S2100000_11(this.schemeInfo.getAppId(), str, bundle, 0));
                } else if (Intrinsics.areEqual("command_kill_minigame", str)) {
                    LaunchInfo launchInfoLJIIIIZZ = MiniGameLaunchInfoPool.LJIIIIZZ(this.schemeInfo.getAppId());
                    if (launchInfoLJIIIIZZ != null) {
                        launchInfoLJIIIIZZ.forceReleaseAndKillBindProcess();
                    }
                } else if (Intrinsics.areEqual("command_close_minigame", str)) {
                    BdpPool.execute(BdpTask.TaskType.CPU, new ARunnableS39S1000000_11(this.schemeInfo.getAppId(), 0));
                } else if (Intrinsics.areEqual("command_game_audio_mute", str) && (appContextByAppId = AppContextManager.getAppContextByAppId(this.schemeInfo.getAppId())) != null) {
                    AudioService audioService = (AudioService) appContextByAppId.getService(AudioService.class);
                    if (bundle != null) {
                        z = bundle.getBoolean("is_mute");
                    } else {
                        z = false;
                    }
                    audioService.setGameAudioMute(z);
                }
            }
            return executeCommand$success();
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.app54.MiniAppInstance", "execom5", "org/json/JSONException", ProfileManager.VERSION);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("executeCommand error: ");
            sb2.append(e);
            BdpLogger.e("MiniAppInstance", StringBuilderCache.release(sb2));
            return executeCommand$buildBundle(-1, "params exception");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MiniAppInstance(String launchId, SchemaInfo schemeInfo, BdpStartUpParam startUpParam) {
        super(schemeInfo.toSchema(), startUpParam);
        Intrinsics.checkNotNullParameter(launchId, "launchId");
        Intrinsics.checkNotNullParameter(schemeInfo, "schemeInfo");
        Intrinsics.checkNotNullParameter(startUpParam, "startUpParam");
        this.launchId = launchId;
        this.schemeInfo = schemeInfo;
        this.eventDispatcher$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 307));
    }

    @Override // com.bytedance.bdp.bdpbase.core.AbsBdpAppInstance, com.bytedance.bdp.bdpbase.core.IBdpAppInstance
    public void executeCommandAsync(String str, Bundle bundle, final BdpResultListener<Bundle> bdpResultListener) {
        if (str == null) {
            return;
        }
        if (Intrinsics.areEqual(str, "command_subscribe_direct_play")) {
            if (bundle != null) {
                BdpPool.execute(BdpTask.TaskType.IO, new ARunnableS37S1200000_11(this.schemeInfo.getAppId(), bundle, new IpcBaseCallback<String>() { // from class: com.bytedance.minigame.merge.app.miniapp.core.appinst.MiniAppInstance$executeCommandAsync$1$1
                    @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                    public void onResponse(int i, String str2, String str3) {
                        BdpResultListener<Bundle> bdpResultListener2 = bdpResultListener;
                        if (bdpResultListener2 != null) {
                            bdpResultListener2.onResult(i, str2, null);
                        }
                    }
                }, 1));
                return;
            }
            return;
        }
        if (!Intrinsics.areEqual(str, "command_get_game_snapshot")) {
            return;
        }
        final String appId = this.schemeInfo.getAppId();
        final ALambdaS895S0100000_11 aLambdaS895S0100000_11 = new ALambdaS895S0100000_11(bdpResultListener, (BdpResultListener<Bundle>) 41);
        Intrinsics.checkNotNullParameter(appId, "appId");
        BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: X.0IsV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
                if (appContextByAppId != null) {
                    Function1<String, Unit> function1 = aLambdaS895S0100000_11;
                    MiniGameActivityProxyHelper miniGameActivityProxy = ((MiniGameViewService) appContextByAppId.getService(MiniGameViewService.class)).getMiniGameActivityProxy();
                    if (miniGameActivityProxy instanceof InterfaceC473960IbX) {
                        Bitmap snapshot = miniGameActivityProxy.getSnapshot(false);
                        if (snapshot == null) {
                            function1.invoke("");
                            return;
                        }
                        try {
                            int pixelRadio = (int) DevicesUtil.getPixelRadio(appContextByAppId.getApplicationContext());
                            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(snapshot, snapshot.getWidth() / pixelRadio, snapshot.getHeight() / pixelRadio, true);
                            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.compress(Bitmap.CompressFormat.JPEG, 75, byteArrayOutputStream);
                            String strEncodeToString = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                            Intrinsics.checkNotNullExpressionValue(strEncodeToString, "encodeToString(byteArray, Base64.DEFAULT)");
                            function1.invoke(strEncodeToString);
                            snapshot.recycle();
                            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap.recycle();
                            return;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.dir.PlayableGameHelper$getGameSnapshotBase64$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            function1.invoke("");
                            return;
                        }
                    }
                    function1.invoke("");
                }
            }
        });
    }

    public static /* synthetic */ Bundle executeCommand$buildBundle$default(int i, String str, int i2, Object obj) {
        if (obj == null) {
            if ((i2 & 2) != 0) {
                str = "";
            }
            return executeCommand$buildBundle(i, str);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executeCommand$buildBundle");
    }
}
