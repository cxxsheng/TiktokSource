package kotlin.jvm.internal;

import X.C484090Irs;
import X.C491500J9d;
import android.graphics.Bitmap;
import android.os.Bundle;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.exit.ExitReason;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.minigame.merge.app.miniapp.core.event.MiniGameEventBridge;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.game.PlayableMiniGameService;
import com.ss.android.ugc.aweme.miniapp.bdp.service.anchor.LiveShelfAnchorView;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS39S0100100_11 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS39S0100100_11 aLambdaS39S0100100_11, Object obj) {
        ((LiveShelfAnchorView) aLambdaS39S0100100_11.l0).LJIILJJIL(-1, aLambdaS39S0100100_11.j1, String.valueOf((Throwable) obj));
        ((LiveShelfAnchorView) aLambdaS39S0100100_11.l0).LJFF();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS39S0100100_11 aLambdaS39S0100100_11, Object obj) throws JSONException {
        JSONObject extra = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(extra, "extra");
        extra.put("meta_update_time", aLambdaS39S0100100_11.j1);
        extra.put("meta_service_resp_time", ((MetaInfo) aLambdaS39S0100100_11.l0).currentTimeStamp);
        extra.put("tech_type", ((MetaInfo) aLambdaS39S0100100_11.l0).type);
        extra.put(Constants.EXTRA_KEY_APP_VERSION_CODE, ((MetaInfo) aLambdaS39S0100100_11.l0).versionCode);
        JSONObject jSONObjectPut = extra.put(Constants.EXTRA_KEY_APP_VERSION, ((MetaInfo) aLambdaS39S0100100_11.l0).version);
        Intrinsics.checkNotNullExpressionValue(jSONObjectPut, "extra.put(MiniAppFileMan…ERSION, metaInfo.version)");
        return jSONObjectPut;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS39S0100100_11 aLambdaS39S0100100_11, Object obj) {
        Bitmap bitmap = (Bitmap) obj;
        String appId = ((PlayableMiniGameService) aLambdaS39S0100100_11.l0).getAppContext().getAppInfo().getAppId();
        if (appId != null) {
            long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS39S0100100_11.j1;
            Bundle bundle = new Bundle();
            if (bitmap != null) {
                File ctxCacheDir = MglStorageUtils.getCtxCacheDir(((PlayableMiniGameService) aLambdaS39S0100100_11.l0).getAppContext().getApplicationContext(), "mgl-snapshot");
                if (!ctxCacheDir.exists()) {
                    ctxCacheDir.mkdirs();
                }
                try {
                    byte[] bArrLIZIZ = C491500J9d.LIZIZ(bitmap);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(System.currentTimeMillis());
                    sb.append(".playable_snapshot");
                    File file = new File(ctxCacheDir, StringBuilderCache.release(sb));
                    IOUtils.writeBytesToFile(file.getAbsolutePath(), bArrLIZIZ);
                    bundle.putString("playable_snapshot_path", file.getAbsolutePath());
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.PlayableMiniGameService$onCountdownFinish$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("getScreenshot exception = ");
                    sb2.append(e.getMessage());
                    BdpLogger.e("FeedDirectPlayCardService", StringBuilderCache.release(sb2));
                }
            }
            long jCurrentTimeMillis2 = System.currentTimeMillis() - aLambdaS39S0100100_11.j1;
            MiniGameEventBridge.INSTANCE.dispatchEvent(appId, "on_playable_game_finish", bundle);
            String str = ((PlayableMiniGameService) aLambdaS39S0100100_11.l0).TAG;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("notifyPlayableFinish getSnapShotCost=");
            sb3.append(jCurrentTimeMillis);
            sb3.append("ms totalCost=");
            sb3.append(jCurrentTimeMillis2);
            sb3.append("ms");
            BdpLogger.i(str, StringBuilderCache.release(sb3));
            ((MiniAppStatusService) ((PlayableMiniGameService) aLambdaS39S0100100_11.l0).getAppContext().getService(MiniAppStatusService.class)).setStopReason("click_close_btn");
            C484090Irs.LIZ = "btn";
            C484090Irs.LIZIZ = false;
            ((LaunchScheduler) ((PlayableMiniGameService) aLambdaS39S0100100_11.l0).getAppContext().getService(LaunchScheduler.class)).tryFinishApp(1, ExitReason.CAPSULE_BTN, "");
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0100100_11(PlayableMiniGameService playableMiniGameService, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = playableMiniGameService;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0100100_11(LiveShelfAnchorView liveShelfAnchorView, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveShelfAnchorView;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS39S0100100_11(long j, MetaInfo metaInfo, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = metaInfo;
    }
}
