package com.ss.android.ugc.aweme.video.simplayer;

import X.C0I2A;
import X.C20059413Tx;
import X.C20089413cH;
import X.C464150I1y;
import android.app.Application;
import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.player.sdk.api.IPlayInfoCallback;
import com.ss.android.ugc.aweme.playkit.common.ServiceManager;
import com.ss.android.ugc.aweme.video.config.SimPlayerConfigCenter;
import com.ss.android.ugc.aweme.video.config.SimPlayerServiceConfig;
import com.ss.android.ugc.playerkit.config.DefaultGlobalConfig;
import com.ss.android.ugc.playerkit.exp.PlayerSettingService;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.PlayerConfig;
import com.ss.android.ugc.playerkit.simapicommon.reporter.IReporter;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.ReplaceWith;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public interface ISimPlayerService {
    public static final Companion Companion = Companion.LIZ;

    public interface OutputLogListener {
        void onLog(String str);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use createPlayer instead.", replaceWith = @ReplaceWith(expression = "createPlayer", imports = {}))
    ISimPlayer build();

    IPlayInfoCallback createPlayInfoCallback(boolean z);

    ISimPlayer createPlayer();

    ISimPlayer createPlayer(boolean z, boolean z2);

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use createPlayer instead.", replaceWith = @ReplaceWith(expression = "createPlayer", imports = {}))
    ISimPlayer createSimPlayer();

    @Deprecated(level = DeprecationLevel.WARNING, message = "Use createPlayer instead.", replaceWith = @ReplaceWith(expression = "createPlayer(singleThreadModeV3: Boolean, isSuperResolutionEnabled: Boolean)", imports = {}))
    ISimPlayer createSimPlayerFromBuilder(boolean z, boolean z2);

    ISimPlayer createSimPlayerFromBuilderV2(C20089413cH c20089413cH);

    PlayerConfig.Type getPlayerType();

    String getPlayerVersion();

    IPowerThermalTransmitter getPowerThermalTransmitter();

    boolean isStrategyCenterInitialized();

    void preloadPlayerLib();

    void release();

    void releaseTextureRender();

    void setAppInfo(Map<?, ?> map);

    void setIOExecutor(ExecutorService executorService);

    void setLogLevel(int i);

    void setOutputLogListener(OutputLogListener outputLogListener);

    void setUsePlugin(boolean z);

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        @JvmStatic
        public final ISimPlayerService get() {
            ISimPlayerService iSimPlayerService;
            int playerType = SimPlayerConfigCenter.instance().playerConfig().getPlayerType();
            if (playerType != 0) {
                if (playerType != 1) {
                    iSimPlayerService = (ISimPlayerService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.video.simplayer.exo.ExoSimPlayerServiceImpl");
                } else {
                    iSimPlayerService = (ISimPlayerService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.video.simplayer.exo.ExoSimPlayerServiceImpl");
                }
            } else {
                if (SimPlayerConfigCenter.instance().playerConfig().getTTPlayerPlan() == 1) {
                    iSimPlayerService = (ISimPlayerService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.playerkit.engineexo.TTSimPlayerServiceImpl");
                } else {
                    iSimPlayerService = (ISimPlayerService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.video.simplayer.tt.TTSimPlayerServiceImpl");
                }
                if (iSimPlayerService == null) {
                    iSimPlayerService = (ISimPlayerService) ServiceManager.getCompatService("com.ss.android.ugc.aweme.video.simplayer.ttcrop.TTCropSimPlayerServiceImpl");
                }
                return iSimPlayerService;
            }
            if (iSimPlayerService == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cannot find match player service, please check config: getPlayerType. need:");
                sb.append(playerType);
                throw new IllegalStateException(StringBuilderCache.release(sb));
            }
            return iSimPlayerService;
        }
    }

    /* renamed from: com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService$-CC, reason: invalid class name */
    public final /* synthetic */ class CC {
        @JvmStatic
        public static ISimPlayerService get() {
            return ISimPlayerService.Companion.get();
        }

        @JvmStatic
        public static void init(Context context, final SimPlayerServiceConfig simPlayerServiceConfig) {
            Companion companion = ISimPlayerService.Companion;
            companion.getClass();
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(simPlayerServiceConfig, "simPlayerServiceConfig");
            Application application = C20059413Tx.LIZ;
            C20059413Tx c20059413Tx = C464150I1y.LIZ;
            Context applicationContext = context.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
            Application application2 = (Application) applicationContext;
            c20059413Tx.getClass();
            if (C20059413Tx.LIZ == null) {
                DefaultGlobalConfig.LIZ = application2;
                C20059413Tx.LIZ = application2;
                application2.registerActivityLifecycleCallbacks(C0I2A.a);
            }
            C20059413Tx.LJFF = simPlayerServiceConfig.LIZIZ;
            IReporter iReporter = simPlayerServiceConfig.LIZ;
            C20059413Tx.LJI = iReporter;
            C20059413Tx.LJII = iReporter;
            C20059413Tx.LJIIIIZZ = iReporter;
            SimPlayerConfigCenter simPlayerConfigCenterInstance = SimPlayerConfigCenter.instance();
            simPlayerConfigCenterInstance.LIZ = simPlayerServiceConfig.LJFF;
            simPlayerConfigCenterInstance.LIZIZ = simPlayerServiceConfig.LJ;
            PlayerSettingService.init(simPlayerServiceConfig.LIZJ, simPlayerServiceConfig.LIZIZ.isDebug());
            Config.getInstance().setConfig(simPlayerServiceConfig.LIZLLL);
            companion.get().setOutputLogListener(new OutputLogListener() { // from class: X.13U2
                @Override // com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService.OutputLogListener
                public final void onLog(String str) {
                    simPlayerServiceConfig.LIZ.d(str);
                }
            });
            simPlayerServiceConfig.LJFF.getClass();
            PlayerLog.LIZ = simPlayerServiceConfig.LIZIZ.isDebug();
        }
    }
}
