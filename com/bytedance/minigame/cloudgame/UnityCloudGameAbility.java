package com.bytedance.minigame.cloudgame;

import X.AbstractC484120Irv;
import X.C0J5K;
import X.C0JFL;
import X.C472300IXh;
import X.C472780IZd;
import X.C489900J2z;
import android.widget.FrameLayout;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.ipc.BdpIpcService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IpcInterface;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LoadStateManager;
import com.minigame.merge.launch.ui.MiniGameLaunchViewService;
import com.minigame.merge.miniapp.business.aweme.AwemeMainIpcProvider;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.tt.miniapp.container.LaunchData;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS140S1200000_11;
import kotlin.jvm.internal.ALambdaS285S0300000_11;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class UnityCloudGameAbility extends AbstractC484120Irv {
    public final BdpAppContext LIZ;
    public final MiniAppFileDao LIZIZ;
    public final C472300IXh LIZJ;
    public final int LIZLLL;
    public final FrameLayout LJ;
    public final Function0<Unit> LJFF;
    public final Function1<Integer, Unit> LJI;
    public final Function0<Unit> LJII;
    public String LJIIIIZZ;
    public final boolean LJIIIZ;

    @Override // X.AbstractC484120Irv
    public final BdpAppContext getAppContext() {
        return this.LIZ;
    }

    @Override // X.AbstractC484120Irv
    public final MiniAppFileDao getFileDao() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC484120Irv
    public final C472300IXh getGameEngineInfo() {
        return this.LIZJ;
    }

    @Override // X.C0J2A
    public final String getRenderType() {
        return this.LJIIIIZZ;
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public final void doPause() {
        super.doPause();
        C489900J2z.LIZ().doPause();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public final void doResume() {
        super.doResume();
        C489900J2z.LIZ().doResume();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public final void onDestroy() {
        super.onDestroy();
        C489900J2z.LIZ().onDestroy();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public final void onPause() {
        super.onPause();
        C489900J2z.LIZ().onPause();
        doPause();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public final void onResume() {
        super.onResume();
        C489900J2z.LIZ().onResume();
        doResume();
    }

    public final void LIZIZ() {
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "imczy initCloudGame: ");
        final IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        iBatManMangerLIZ.LJIJJ(this.LIZ, this.LIZIZ, this.LJ, this.LIZLLL, new C0JFL() { // from class: com.bytedance.minigame.cloudgame.UnityCloudGameAbility$initCloudGame$1
            @Override // X.C0JFL
            public final void onPlaySuccess() {
                UnityCloudGameAbility unityCloudGameAbility = this.LIZ;
                if (!unityCloudGameAbility.LJIIIZ) {
                    unityCloudGameAbility.LJFF.invoke();
                }
                this.LIZ.setNpthParams(6669);
            }

            @Override // X.C0JFL
            public final void onFirstFrame() {
                AbstractC484120Irv.Companion.getClass();
                BdpLogger.i(AbstractC484120Irv.TAG, "cloud game onFirstFrame");
                ((MiniGameLaunchViewService) this.LIZ.LIZ.getService(MiniGameLaunchViewService.class)).updateGameLoadProgress(100);
                UnityCloudGameAbility unityCloudGameAbility = this.LIZ;
                if (unityCloudGameAbility.LJIIIZ) {
                    unityCloudGameAbility.LJFF.invoke();
                }
                this.LIZ.LJI.invoke(0);
            }

            @Override // X.C0JFL
            public final void LIZ(String str) {
                AbstractC484120Irv.Companion.getClass();
                BdpLogger.i(AbstractC484120Irv.TAG, "cloud game onInitFail");
                BdpPool.runOnMain(new ALambdaS140S1200000_11(iBatManMangerLIZ, this.LIZ, str, 5));
            }

            @Override // X.C0JFL
            public final void LIZIZ(String str) {
                AbstractC484120Irv.Companion.getClass();
                BdpLogger.i(AbstractC484120Irv.TAG, "cloud game onPlayFail");
                BdpPool.runOnMain(new ALambdaS140S1200000_11(iBatManMangerLIZ, this.LIZ, str, 6));
            }
        });
    }

    public final void LIZ() {
        IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
        if (iBatManMangerLIZ.LJIIJJI() && !iBatManMangerLIZ.LIZIZ(this.LIZ.getApplicationContext())) {
            BdpIPC mainBdpIPC = ((BdpIpcService) BdpManager.getInst().getService(BdpIpcService.class)).getMainBdpIPC();
            Intrinsics.checkNotNullExpressionValue(mainBdpIPC, "getInst().getService(Bdp…e::class.java).mainBdpIPC");
            IpcInterface ipcInterfaceCreate = mainBdpIPC.create(AwemeMainIpcProvider.class);
            Intrinsics.checkNotNullExpressionValue(ipcInterfaceCreate, "bdpIpc.create(AwemeMainIpcProvider::class.java)");
            AwemeMainIpcProvider awemeMainIpcProvider = (AwemeMainIpcProvider) ipcInterfaceCreate;
            AbstractC484120Irv.Companion.getClass();
            String str = AbstractC484120Irv.TAG;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("imczy testHost: provider = ");
            sb.append(awemeMainIpcProvider);
            BdpLogger.i(str, StringBuilderCache.release(sb));
            BdpPool.execute(new ALambdaS285S0300000_11(awemeMainIpcProvider, iBatManMangerLIZ, this, 11));
            return;
        }
        LIZIZ();
    }

    @Override // X.AbstractC484120Irv, X.C0J2A
    public final void onCreate(SchemaInfo schemaInfo, LaunchData launchData) {
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        Intrinsics.checkNotNullParameter(launchData, "launchData");
        super.onCreate(schemaInfo, launchData);
        AbstractC484120Irv.Companion.getClass();
        BdpLogger.i(AbstractC484120Irv.TAG, "onCreate");
        setNpthParams(6669);
        ((LoadStateManager) this.LIZ.getService(LoadStateManager.class)).startRenderTime();
        BdpPool.runOnMain(new ALambdaS842S0100000_11(this, 297));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityCloudGameAbility(BdpAppContext appContext, MiniAppFileDao fileDao, C472300IXh gameEngineInfo, int i, C0J5K rootView, Function0 cloudGameEnvReady, Function1 cloudFirstFrameCallback, Function0 cloudGameLaunchFailed) {
        super(appContext, fileDao, gameEngineInfo);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(fileDao, "fileDao");
        Intrinsics.checkNotNullParameter(gameEngineInfo, "gameEngineInfo");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(cloudGameEnvReady, "cloudGameEnvReady");
        Intrinsics.checkNotNullParameter(cloudFirstFrameCallback, "cloudFirstFrameCallback");
        Intrinsics.checkNotNullParameter(cloudGameLaunchFailed, "cloudGameLaunchFailed");
        this.LIZ = appContext;
        this.LIZIZ = fileDao;
        this.LIZJ = gameEngineInfo;
        this.LIZLLL = i;
        this.LJ = rootView;
        this.LJFF = cloudGameEnvReady;
        this.LJI = cloudFirstFrameCallback;
        this.LJII = cloudGameLaunchFailed;
        this.LJIIIIZZ = "cloud";
        String appId = appContext.getAppInfo().getAppId();
        JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("sc_cloud_loading_time_switch");
        boolean zOptBoolean = false;
        if (jSONObjectLIZLLL != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("settingJson -->");
            sb.append(jSONObjectLIZLLL);
            BdpLogger.i("UnityCloudLoadingHideSettings", StringBuilderCache.release(sb));
            boolean zOptBoolean2 = jSONObjectLIZLLL.optBoolean("switch", false);
            if (appId != null && jSONObjectLIZLLL.has(appId)) {
                zOptBoolean = jSONObjectLIZLLL.optBoolean(appId, false);
            } else {
                zOptBoolean = zOptBoolean2;
            }
        }
        this.LJIIIZ = zOptBoolean;
    }
}
