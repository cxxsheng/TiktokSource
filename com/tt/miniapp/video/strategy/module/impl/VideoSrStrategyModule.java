package com.tt.miniapp.video.strategy.module.impl;

import com.bytedance.bdp.appbase.base.utils.BatteryUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.PlaybackParams;
import com.tt.miniapp.video.strategy.module.IVideoStrategyModule;
import com.tt.miniapp.video.utils.VideoLogger;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class VideoSrStrategyModule implements IVideoStrategyModule {
    public static final Companion Companion = new Companion();
    public int openSrCount;
    public int videoCount;
    public final Lazy enabled$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 679));
    public final Lazy abConfig$delegate = LazyKt__LazyJVMKt.lazy((VideoSrStrategyModule$abConfig$2) new Function0<JSONObject>() { // from class: com.tt.miniapp.video.strategy.module.impl.VideoSrStrategyModule$abConfig$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ JSONObject invoke() {
            return ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_sr_resolution_strategy");
        }
    });
    public final Lazy srConfig$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(634));
    public final Lazy appIdBlockList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 677));
    public final Lazy sceneBlockList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 681));
    public final Lazy playbackRateBlockList$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 680));
    public final Lazy algorithmType$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 676));
    public final Lazy checkDelayTime$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 678));

    public static final class Companion {
    }

    public final void addOpenSrCount() {
        this.openSrCount++;
    }

    public final void addVideoCount() {
        this.videoCount++;
    }

    private final List<String> getAppIdBlockList() {
        return (List) this.appIdBlockList$delegate.getValue();
    }

    private final List<Float> getPlaybackRateBlockList() {
        return (List) this.playbackRateBlockList$delegate.getValue();
    }

    private final List<String> getSceneBlockList() {
        return (List) this.sceneBlockList$delegate.getValue();
    }

    public final JSONObject getAbConfig() {
        return (JSONObject) this.abConfig$delegate.getValue();
    }

    public final int getAlgorithmType() {
        return ((Number) this.algorithmType$delegate.getValue()).intValue();
    }

    public final long getCheckDelayTime() {
        return ((Number) this.checkDelayTime$delegate.getValue()).longValue();
    }

    public final boolean getEnabled() {
        return ((Boolean) this.enabled$delegate.getValue()).booleanValue();
    }

    public final JSONObject getSrConfig() {
        return (JSONObject) this.srConfig$delegate.getValue();
    }

    public final boolean isSupportedPlaybackRate(float f) {
        return !getPlaybackRateBlockList().contains(Float.valueOf(f));
    }

    public final boolean isSupportSr(BdpAppContext appContext) {
        boolean z;
        String enterFromMerge;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        if (!getEnabled()) {
            return false;
        }
        String appId = appContext.getAppInfo().getAppId();
        if (appId != null && appId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z && !getAppIdBlockList().contains(appId)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(appContext.getAppInfo().getEntranceForm());
            sb.append('_');
            SchemaInfo schemeInfo = appContext.getAppInfo().getSchemeInfo();
            String enterPosition = null;
            if (schemeInfo != null) {
                enterFromMerge = schemeInfo.getEnterFromMerge();
            } else {
                enterFromMerge = null;
            }
            sb.append(enterFromMerge);
            sb.append('_');
            SchemaInfo schemeInfo2 = appContext.getAppInfo().getSchemeInfo();
            if (schemeInfo2 != null) {
                enterPosition = schemeInfo2.getEnterPosition();
            }
            sb.append(enterPosition);
            String strRelease = StringBuilderCache.release(sb);
            if (getSceneBlockList().contains(strRelease)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("app is in scene list: ");
                sb2.append(strRelease);
                VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb2));
                return false;
            }
            JSONObject srConfig = getSrConfig();
            int iOptInt = 10;
            if (srConfig != null) {
                iOptInt = srConfig.optInt("common_percent", 10);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("video count: ");
            sb3.append(this.videoCount);
            sb3.append(", video sr count: ");
            sb3.append(this.openSrCount);
            sb3.append(", threshold: ");
            sb3.append(iOptInt);
            VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb3));
            if ((this.openSrCount * 10.0f) / this.videoCount <= iOptInt) {
                return true;
            }
            VideoLogger.i("VideoSrStrategyModule", "exceed open sr threshold");
            return false;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("app is in block list: ");
        sb4.append(appId);
        VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb4));
        return false;
    }

    public final int checkVideoIsSupportSr(BdpAppContext appContext, PlaybackParams params, int i, int i2, float f) {
        Pair pair;
        int iOptInt;
        int iOptInt2;
        int iOptInt3;
        int iOptInt4;
        int iOptInt5;
        int iOptInt6;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(params, "params");
        if (!isSupportedPlaybackRate(params.getSpeed())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("playback rate: ");
            sb.append(params.getSpeed());
            sb.append(", in block list");
            VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb));
            return 8;
        }
        if (i > i2) {
            pair = TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2));
        } else {
            pair = TuplesKt.to(Integer.valueOf(i2), Integer.valueOf(i));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        JSONObject srConfig = getSrConfig();
        if (srConfig != null) {
            iOptInt = srConfig.optInt("long_lower", 0);
        } else {
            iOptInt = 0;
        }
        JSONObject srConfig2 = getSrConfig();
        if (srConfig2 != null) {
            iOptInt2 = srConfig2.optInt("long_upper", 0);
        } else {
            iOptInt2 = 0;
        }
        JSONObject srConfig3 = getSrConfig();
        if (srConfig3 != null) {
            iOptInt3 = srConfig3.optInt("short_lower", 0);
        } else {
            iOptInt3 = 0;
        }
        JSONObject srConfig4 = getSrConfig();
        if (srConfig4 != null) {
            iOptInt4 = srConfig4.optInt("short_upper", 0);
        } else {
            iOptInt4 = 0;
        }
        if (iOptInt > 0 && iOptInt2 > 0 && (iIntValue < iOptInt || iIntValue > iOptInt2)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("long side: ");
            sb2.append(iIntValue);
            sb2.append(", not in range: ");
            sb2.append(iOptInt);
            sb2.append(", ");
            sb2.append(iOptInt2);
            VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb2));
            return 5;
        }
        if (iOptInt3 > 0 && iOptInt4 > 0 && (iIntValue2 < iOptInt3 || iIntValue2 > iOptInt4)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("short side: ");
            sb3.append(iIntValue2);
            sb3.append(", not in range: ");
            sb3.append(iOptInt3);
            sb3.append(", ");
            sb3.append(iOptInt4);
            VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb3));
            return 5;
        }
        JSONObject srConfig5 = getSrConfig();
        if (srConfig5 != null && (iOptInt6 = srConfig5.optInt("fps_threshold", 0)) > 0 && f > iOptInt6) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("fps: ");
            sb4.append(f);
            sb4.append(", exceed threshold: ");
            sb4.append(iOptInt6);
            VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb4));
            return 4;
        }
        double capacity = BatteryUtil.INSTANCE.getInstance(appContext.getApplicationContext()).getCapacity();
        JSONObject srConfig6 = getSrConfig();
        if (srConfig6 == null || (iOptInt5 = srConfig6.optInt("battery_threshold", 0)) <= 0 || capacity >= iOptInt5) {
            return 0;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("battery: ");
        sb5.append(capacity);
        sb5.append(", lower than threshold: ");
        sb5.append(iOptInt5);
        VideoLogger.i("VideoSrStrategyModule", StringBuilderCache.release(sb5));
        return 6;
    }
}
