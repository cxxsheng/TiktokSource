package com.bytedance.minigame.merge.app.minigame.live.module.living;

import X.C0JJ3;
import X.C485420Iu1;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback;
import com.bytedance.bdp.bdpbase.util.DevicesUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.GameLiveServiceImpl;
import com.bytedance.minigame.merge.app.minigame.live.api.stream.ILivePushStream;
import com.bytedance.minigame.merge.app.minigame.live.impl.GameLiveStreamManagerLynxKrypton;
import com.bytedance.minigame.merge.app.minigame.live.ipc.binder.GLiveIPCBridge;
import com.bytedance.minigame.merge.app.minigame.live.module.bi.GLiveMonitorUtil;
import com.bytedance.minigame.merge.app.minigame.live.module.living.stream.ILiveStreamManager;
import com.bytedance.minigame.merge.app.minigame.live.module.living.stream.LiveStreamClient;
import com.bytedance.minigame.merge.appbase.service.protocol.engine.GameEngineType;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxH;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import com.tt.miniapphost.util.TimeMeter;
import java.io.IOException;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class GLiveStreamHelper {
    public static final Companion Companion = new Companion();
    public final BdpAppContext ctx;
    public final LiveStreamClient mLiveStreamClient;
    public final ILiveStreamManager mLiveStreamManager;
    public boolean mLivingStarted;
    public ILivePushStream.PushParams mPushParams;
    public final GameLiveServiceImpl service;

    public static final class Companion {
    }

    public final BdpAppContext getCtx() {
        return this.ctx;
    }

    public final GameLiveServiceImpl getService() {
        return this.service;
    }

    public final void initHostEnv() {
        GLiveIPCBridge.INSTANCE.initHostEnv(new IpcBaseCallback<Bundle>() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper.initHostEnv.1
            @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
            public void onResponse(int i, String str, Bundle bundle) throws IOException {
                boolean z;
                boolean z2;
                if (i == 100) {
                    if (bundle != null) {
                        z = bundle.getBoolean("live_init_result", false);
                        if (z) {
                            GLiveStreamHelper.this.getService().getMDataHelper$minigame_ext_live_stream_release().getMIPCClient$minigame_ext_live_stream_release().tryConnectServer();
                        }
                        if (bundle != null) {
                            z2 = bundle.getBoolean("live_is_living", false);
                            if (z2) {
                                GLiveStreamHelper.this.getService().triggerAutoLive();
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init_host_env callback: ready=");
                        sb.append(z);
                        sb.append(", living=");
                        sb.append(z2);
                        BdpLogger.d("GLive.client.m.living.stream", StringBuilderCache.release(sb));
                        return;
                    }
                    z = false;
                    z2 = false;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("init_host_env callback: ready=");
                    sb2.append(z);
                    sb2.append(", living=");
                    sb2.append(z2);
                    BdpLogger.d("GLive.client.m.living.stream", StringBuilderCache.release(sb2));
                    return;
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("init_host_env callback: ipc error, message=");
                sb3.append(str);
                BdpLogger.e("GLive.client.m.living.stream", StringBuilderCache.release(sb3));
            }
        });
    }

    public final void onLiveStopped() {
        synchronized (this) {
            if (!this.mLivingStarted) {
                return;
            }
            this.mLiveStreamManager.stopStreaming();
            this.mLiveStreamManager.stopMicrophoneCapture();
            this.mLivingStarted = false;
        }
    }

    public final void onBackground(boolean z) {
        synchronized (this) {
            if (!this.mLivingStarted) {
                return;
            }
            this.mLiveStreamManager.stopStreaming();
            if (z) {
                this.mLiveStreamManager.stopMicrophoneCapture();
            }
        }
    }

    public final void onForeground(boolean z) {
        synchronized (this) {
            if (!this.mLivingStarted) {
                return;
            }
            this.mLiveStreamManager.startStreaming();
            if (z) {
                this.mLiveStreamManager.startMicrophoneCapture();
            }
        }
    }

    public final String buildLiveTitle(MetaInfo metaInfo) {
        String string;
        C0JJ3 userInfo$minigame_ext_live_stream_release = this.service.getMPrepareHelper$minigame_ext_live_stream_release().getUserInfo$minigame_ext_live_stream_release();
        String string2 = null;
        if (userInfo$minigame_ext_live_stream_release != null) {
            string = userInfo$minigame_ext_live_stream_release.LIZIZ;
        } else {
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            string = this.ctx.getApplicationContext().getString(R.string.__res_0x7f1158cf);
        }
        if (metaInfo != null) {
            string2 = metaInfo.appName;
        }
        if (TextUtils.isEmpty(string2)) {
            string2 = this.ctx.getApplicationContext().getString(R.string.__res_0x7f1158ce);
        }
        String string3 = this.ctx.getApplicationContext().getString(R.string.__res_0x7f1158d0, string, string2);
        Intrinsics.checkNotNullExpressionValue(string3, "ctx.applicationContext.g…itle, nickName, gameName)");
        return string3;
    }

    public final void startLive(final Function1<? super Integer, Unit> onLiving) {
        double dMin;
        int iMax;
        int iMin;
        int iMax2;
        String appId;
        Intrinsics.checkNotNullParameter(onLiving, "onLiving");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startLive mLivingStarted=");
        sb.append(this.mLivingStarted);
        BdpLogger.i("GLive.client.m.living.stream", StringBuilderCache.release(sb));
        synchronized (this) {
            if (this.mLivingStarted) {
                onLiving.invoke(-1);
                return;
            }
            this.service.getAppContext().getApplicationContext();
            JSONObject jSONObjectLIZLLL = C485420Iu1.LIZLLL(GameSettings.BDP_GAME_LIVE_CONFIG, GameSettings.BdpGameLiveConfig.LIVE_PUSH_PARAMS);
            if (jSONObjectLIZLLL.has("defaultBitrate")) {
                jSONObjectLIZLLL.put("defaultBitrate", jSONObjectLIZLLL.optInt("defaultBitrate", 1200000) / 1000);
            }
            if (jSONObjectLIZLLL.has("minBitrate")) {
                jSONObjectLIZLLL.put("minBitrate", jSONObjectLIZLLL.optInt("minBitrate", 800000) / 1000);
            }
            if (jSONObjectLIZLLL.has("maxBitrate")) {
                jSONObjectLIZLLL.put("maxBitrate", jSONObjectLIZLLL.optInt("maxBitrate", 2000000) / 1000);
            }
            boolean zIsLandScape = this.service.getAppContext().getAppInfo().isLandScape();
            if (zIsLandScape) {
                dMin = Math.max(jSONObjectLIZLLL.optInt("width", this.mPushParams.getWidth()), jSONObjectLIZLLL.optInt("height", this.mPushParams.getHeight()));
                iMax = Math.min(jSONObjectLIZLLL.optInt("width", this.mPushParams.getWidth()), jSONObjectLIZLLL.optInt("height", this.mPushParams.getHeight()));
            } else {
                dMin = Math.min(jSONObjectLIZLLL.optInt("width", this.mPushParams.getWidth()), jSONObjectLIZLLL.optInt("height", this.mPushParams.getHeight()));
                iMax = Math.max(jSONObjectLIZLLL.optInt("width", this.mPushParams.getWidth()), jSONObjectLIZLLL.optInt("height", this.mPushParams.getHeight()));
            }
            double dCeil = iMax;
            int screenWidth = DevicesUtil.getScreenWidth(this.ctx.getApplicationContext());
            int screenHeight = DevicesUtil.getScreenHeight(this.ctx.getApplicationContext());
            if (zIsLandScape) {
                iMin = Math.max(screenWidth, screenHeight);
                iMax2 = Math.min(iMin, screenHeight);
            } else {
                iMin = Math.min(screenWidth, screenHeight);
                iMax2 = Math.max(iMin, screenHeight);
            }
            if (jSONObjectLIZLLL.optBoolean("screenAdapt", true) && iMin > 0) {
                if (zIsLandScape) {
                    dMin = (iMin * dCeil) / iMax2;
                } else {
                    dCeil = (iMax2 * dMin) / iMin;
                }
            }
            if (jSONObjectLIZLLL.optBoolean("resizeTo16x", true)) {
                double d = 16;
                dMin = Math.ceil(dMin / d) * d;
                dCeil = Math.ceil(dCeil / d) * d;
            }
            BdpLogger.i("GLive.client.m.living.stream", "startLive pushWidth:", Double.valueOf(dMin), "pushHeight:", Double.valueOf(dCeil));
            ILivePushStream.PushParams pushParams = new ILivePushStream.PushParams((int) dMin, (int) dCeil, jSONObjectLIZLLL.optInt("defaultBitrate", this.mPushParams.getDefaultBitrate()), jSONObjectLIZLLL.optInt("minBitrate", this.mPushParams.getMinBitrate()), jSONObjectLIZLLL.optInt("maxBitrate", this.mPushParams.getMaxBitrate()), jSONObjectLIZLLL.optInt("fps", this.mPushParams.getFps()), jSONObjectLIZLLL.optInt("gopSec", this.mPushParams.getGopSec()));
            this.mPushParams = pushParams;
            this.mLiveStreamClient.setLiveCoreParams(pushParams);
            Bundle bundle = new Bundle();
            bundle.putString("live_push_params", pushParams.toJson());
            bundle.putString("live_title", buildLiveTitle(this.ctx.getAppInfo().getMetaInfo()));
            bundle.putString("live_cover", "");
            MetaInfo metaInfo = this.ctx.getAppInfo().getMetaInfo();
            if (metaInfo == null || (appId = metaInfo.appId) == null) {
                appId = this.ctx.getAppInfo().getAppId();
            }
            bundle.putString("live_app_id", appId);
            bundle.putString("live_app_name", this.ctx.getAppInfo().getAppName());
            final TimeMeter timeMeterNewAndStart = TimeMeter.newAndStart();
            GLiveIPCBridge.INSTANCE.startLiving(this.service, bundle, new IpcBaseCallback<Bundle>() { // from class: com.bytedance.minigame.merge.app.minigame.live.module.living.GLiveStreamHelper$startLive$1$1
                @Override // com.bytedance.bdp.bdpbase.ipc.IpcBaseCallback
                public void onResponse(int i, String str, Bundle bundle2) {
                    if (i != 100) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("startLiving ipc error, message=");
                        sb2.append(str);
                        BdpLogger.d("GLive.client.m.living.stream", StringBuilderCache.release(sb2));
                    }
                    int i2 = -255;
                    if (bundle2 != null) {
                        i2 = bundle2.getInt("live_action_code", -255);
                        String string = bundle2.getString("live_push_params");
                        if (string != null) {
                            this.this$0.mLiveStreamClient.setLiveCoreParams(ILivePushStream.PushParams.fromJson(string));
                        }
                        if (i2 == 0) {
                            GLiveMonitorUtil.INSTANCE.duration(this.this$0.getService().getAppContext(), "create_room", timeMeterNewAndStart.stop());
                            GLiveStreamHelper gLiveStreamHelper = this.this$0;
                            Function1<Integer, Unit> function1 = onLiving;
                            synchronized (gLiveStreamHelper) {
                                if (gLiveStreamHelper.mLivingStarted) {
                                    function1.invoke(-1);
                                    return;
                                }
                                gLiveStreamHelper.mLivingStarted = true;
                                gLiveStreamHelper.getService().getMDataHelper$minigame_ext_live_stream_release().getMIPCClient$minigame_ext_live_stream_release().tryConnectServer();
                                gLiveStreamHelper.mLiveStreamManager.startStreaming();
                                gLiveStreamHelper.mLiveStreamManager.startMicrophoneCapture();
                            }
                        }
                    }
                    onLiving.invoke(Integer.valueOf(i2));
                }
            });
        }
    }

    private final ILiveStreamManager createLiveStreamManager(GameEngineType gameEngineType, Object obj) {
        return new GameLiveStreamManagerLynxKrypton(obj, this.mLiveStreamClient);
    }

    public GLiveStreamHelper(GameLiveServiceImpl service, GameEngineType type, Object dora, BdpAppContext ctx) {
        Intrinsics.checkNotNullParameter(service, "service");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(dora, "dora");
        Intrinsics.checkNotNullParameter(ctx, "ctx");
        this.service = service;
        this.ctx = ctx;
        this.mLiveStreamClient = new LiveStreamClient(service.getMDataHelper$minigame_ext_live_stream_release().getMIPCClient$minigame_ext_live_stream_release());
        this.mLiveStreamManager = createLiveStreamManager(type, dora);
        this.mPushParams = new ILivePushStream.PushParams(OpenOptimizeTakePhotoMaxW.OPTION_W, OpenOptimizeTakePhotoMaxH.OPTION_H, 800, 320, ReportExperiment.REPORT_RANDOM_MAX, 60, 4);
    }
}
