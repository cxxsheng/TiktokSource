package kotlin.jvm.internal;

import X.C0IQ1;
import X.C483280IqZ;
import X.C483300Iqb;
import X.C483430Iqo;
import com.byted.mgl.merge.service.api.starkcontainer.BdpStarkMergeService;
import com.byted.mgl.minigame.merge.interaction.preload.InteractionPreloader;
import com.byted.mgl.minigame.merge.interaction.view.InteractionLaunchViewManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppTTWebLoadStateManager;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.platform.BdpPlatformService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.process.manager.MiniGameLaunchInfoPool;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.ttvideoengine.DataLoaderHelper;
import com.tt.miniapp.process.bridge.InnerHostProcessBridge;
import com.tt.miniapp.util.ProcessUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS109S1000000_11 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        InteractionLaunchViewManager.launchViewCache.set(InteractionLaunchViewManager.INSTANCE.createLoadView(aLambdaS109S1000000_11.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS109S1000000_11 aLambdaS109S1000000_11) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", aLambdaS109S1000000_11.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        C483300Iqb.b.tryDownloadKernel(true, MiniAppTTWebLoadStateManager.LJIILL, aLambdaS109S1000000_11.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS109S1000000_11.s0);
        sb.append(" parse error");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        if (PlayerSettingCenter.isMdlLaunchCacheLockFile().booleanValue()) {
            int i = DataLoaderHelper.LJJLIL;
            C0IQ1.LIZ.LJJJ(aLambdaS109S1000000_11.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        InnerHostProcessBridge.notifyMiniAppProcessCrash(ProcessUtils.getCurProcessName(BdpBaseApp.getApplication()), aLambdaS109S1000000_11.s0);
        BdpLogger.flush();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload game meta combine schema :");
        sb.append(aLambdaS109S1000000_11.s0);
        BdpLogger.i("InteractionPreloader", StringBuilderCache.release(sb));
        ((BdpPlatformService) BdpManager.getInst().getService(BdpPlatformService.class)).preload(new BdpAppPreloadEntity(aLambdaS109S1000000_11.s0, 0), null, InteractionPreloader.preloadListener);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        try {
            BdpLogger.i("MiniGameBaseIniter", "finish all miniapp by ", aLambdaS109S1000000_11.s0);
            MiniGameLaunchInfoPool.LJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.lau.MiniGameBaseIniter$finishAllMiniApp$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MiniGameBaseIniter", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS109S1000000_11 aLambdaS109S1000000_11) {
        try {
            BdpLogger.i("MergeMiniGameIniter", "finish all miniapp by ", aLambdaS109S1000000_11.s0);
            MiniGameLaunchInfoPool.LJI();
            if (C483280IqZ.LIZIZ == null) {
                C483280IqZ.LIZIZ = new C483430Iqo();
            }
            C483280IqZ.LIZIZ.LIZ();
            ((BdpStarkMergeService) BdpManager.getInst().getService(BdpStarkMergeService.class)).cleanScStorage(100);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.mi.me.ap.m.co.MiniAppIniter$finishAllMiniApp$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("MergeMiniGameIniter", e);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S1000000_11(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
