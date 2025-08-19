package com.tt.miniapp.video.optimize;

import android.content.SharedPreferences;
import android.media.MediaCodecList;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttvideoengine.TTVideoEngine;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class TTVideoOptimizeLogic {
    public static boolean performedSaveCodecName;
    public static final TTVideoOptimizeLogic INSTANCE = new TTVideoOptimizeLogic();
    public static final Lazy spCache$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(629));

    private final SharedPreferences getSpCache() {
        return (SharedPreferences) spCache$delegate.getValue();
    }

    public final void getCodecCount() {
        if (TTVideoExperiment.INSTANCE.enableGetCodecCount()) {
            BdpLogger.i("TTVideoOptimizeLogic", "getCodecCount");
            MediaCodecList.getCodecCount();
        }
    }

    public final void openSocketReuse() {
        if (TTVideoExperiment.INSTANCE.enableSocketReuse()) {
            BdpLogger.i("TTVideoOptimizeLogic", "openSocketReuse");
            TTVideoEngine.setIntValue(8, 1);
        }
    }

    public final void openPreConnect() {
        if (TTVideoExperiment.INSTANCE.enablePreConnect()) {
            BdpLogger.i("TTVideoOptimizeLogic", "openPreConnect");
            TTVideoEngine.setIntValue(1001, 1);
            TTVideoEngine.setIntValue(1002, 2);
        }
    }

    public final void createAudioTraceEarly(TTVideoEngine videoEngine) {
        Intrinsics.checkNotNullParameter(videoEngine, "videoEngine");
        if (TTVideoExperiment.INSTANCE.enableCreateAudioTraceEarly()) {
            BdpLogger.i("TTVideoOptimizeLogic", "createAudioTraceEarly");
            videoEngine.setIntOption(1110, 1);
        }
    }

    public final void initCodecName(TTVideoEngine tTVideoEngine) {
        if (TTVideoExperiment.INSTANCE.enablePrivCodecName()) {
            BdpLogger.i("TTVideoOptimizeLogic", "initCodecName");
            if (tTVideoEngine != null) {
                tTVideoEngine.setIntOption(956, 1);
            }
        }
    }

    public final void optimizePts(TTVideoEngine videoEngine) {
        Intrinsics.checkNotNullParameter(videoEngine, "videoEngine");
        if (TTVideoExperiment.INSTANCE.enablePts()) {
            BdpLogger.i("TTVideoOptimizeLogic", "optimizePts");
            videoEngine.setIntOption(994, 1);
        }
    }

    public final void applyCodecName(TTVideoEngine tTVideoEngine) {
        if (TTVideoExperiment.INSTANCE.enablePrivCodecName()) {
            if (System.currentTimeMillis() - getSpCache().getLong("save_time", 0L) > 2592000000L) {
                BdpLogger.i("TTVideoOptimizeLogic", "applyCodecName, not apply");
                return;
            }
            String string = getSpCache().getString("codec_name", null);
            if (string == null) {
                BdpLogger.i("TTVideoOptimizeLogic", "applyCodecName, codecName = null");
                return;
            }
            if (tTVideoEngine != null) {
                tTVideoEngine.setStringOption(957, string);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyCodecName, codecName = ");
            sb.append(string);
            BdpLogger.i("TTVideoOptimizeLogic", StringBuilderCache.release(sb));
        }
    }

    public final void openCodecPool(TTVideoEngine videoEngine) {
        Intrinsics.checkNotNullParameter(videoEngine, "videoEngine");
        if (TTVideoExperiment.INSTANCE.enableCodecPool()) {
            BdpLogger.i("TTVideoOptimizeLogic", "openCodecPool");
            videoEngine.setIntOption(332, 1);
            videoEngine.setIntOption(986, 3);
            videoEngine.setIntOption(1112, 100);
            videoEngine.setIntOption(1113, 800);
            videoEngine.setIntOption(1125, 2);
            videoEngine.setIntOption(1126, 1);
            videoEngine.setIntOption(1127, 1);
            videoEngine.setIntOption(1128, 4);
            videoEngine.setIntOption(1129, 15);
            videoEngine.setIntOption(1130, 1);
            videoEngine.setIntOption(42039, 1);
        }
    }

    public final void saveCodecName(TTVideoEngine tTVideoEngine) {
        String stringOption;
        if (TTVideoExperiment.INSTANCE.enablePrivCodecName() && !performedSaveCodecName) {
            performedSaveCodecName = true;
            long j = getSpCache().getLong("save_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (jCurrentTimeMillis - j < 2592000000L) {
                BdpLogger.i("TTVideoOptimizeLogic", "saveCodecName, not save");
                return;
            }
            if (tTVideoEngine != null && (stringOption = tTVideoEngine.getStringOption(957)) != null && stringOption.length() != 0) {
                getSpCache().edit().putString("codec_name", stringOption).putLong("save_time", jCurrentTimeMillis).apply();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("saveCodecName, codeName = ");
                sb.append(stringOption);
                BdpLogger.i("TTVideoOptimizeLogic", StringBuilderCache.release(sb));
                return;
            }
            BdpLogger.i("TTVideoOptimizeLogic", "saveCodecName, codeName is null");
        }
    }
}
