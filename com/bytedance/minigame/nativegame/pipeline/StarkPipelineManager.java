package com.bytedance.minigame.nativegame.pipeline;

import X.C01ZG;
import X.C472300IXh;
import X.C472330IXk;
import X.C472370IXo;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class StarkPipelineManager {
    public static final StarkPipelineManager INSTANCE = new StarkPipelineManager();
    public static final String TAG = "StarkPipelineManager";

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[GameEngineVersion.values().length];
            try {
                iArr[GameEngineVersion.Unity2019_4_4_LTS.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.mi.nat.pip1.StarkPipelineManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[GameEngineVersion.Unreal_4_26.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.mi.nat.pip1.StarkPipelineManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public final AbsStarkPipeline getLaunchPipeline(MiniAppFileDao fileDao, C472300IXh gameEngineInfo, String loadType) {
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(loadType, "loadType");
        if (C472330IXk.LJ(fileDao)) {
            return new SinglePackagePipeline(gameEngineInfo, loadType);
        }
        int i = WhenMappings.$EnumSwitchMapping$0[gameEngineInfo.LIZJ.ordinal()];
        if (i != 1) {
            if (i != 2) {
                String mpMinVer = (String) C472370IXo.LIZ("mp_min_version", "3.9.0");
                Intrinsics.checkNotNullExpressionValue(mpMinVer, "mpMinVer");
                if (C01ZG.LIZ(mpMinVer)) {
                    String str = TAG;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Pipeline MultiPackagePipeline, mp_min_version:");
                    sb.append(mpMinVer);
                    sb.append(", current:");
                    sb.append("6.12.0");
                    BdpLogger.i(str, StringBuilderCache.release(sb));
                    return new MultiPackagePipeline(gameEngineInfo, loadType);
                }
                String str2 = TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("Pipeline fallback to SinglePackagePipeline, mp_min_version:");
                sb2.append(mpMinVer);
                sb2.append(", current:");
                sb2.append("6.12.0");
                BdpLogger.i(str2, StringBuilderCache.release(sb2));
                return new SinglePackagePipeline(gameEngineInfo, loadType);
            }
            BdpLogger.i(TAG, "Pipeline Unreal_4_26 SinglePackagePipeline");
            return new SinglePackagePipeline(gameEngineInfo, loadType);
        }
        BdpLogger.i(TAG, "Pipeline Unity2019_4_4_LTS SinglePackagePipeline");
        return new SinglePackagePipeline(gameEngineInfo, loadType);
    }
}
